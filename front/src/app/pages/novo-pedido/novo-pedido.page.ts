import { Component, Input, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Item } from '../../model/Item';
import { DB_FALSO } from '../../testeI';
import { StatusPedido } from '../../model/StatusPedido';
import { Pedido } from '../../model/Pedido';
import { CommonModule } from '@angular/common';
import { NovoItemPage } from "../../components/novo-item/novo-item.page";
import { NavBar } from "../../components/nav-bar/nav-bar";
import { Footer } from "../../components/footer/footer";
import { ActivatedRoute, RouterLink } from '@angular/router';

@Component({
  selector: 'app-novo-pedido',
  imports: [CommonModule, ReactiveFormsModule, NovoItemPage, NavBar, Footer, RouterLink],
  templateUrl: './novo-pedido.page.html',
  styleUrl: './novo-pedido.page.scss',
})
export class NovoPedidoPage implements OnInit {
  
  // NOVO: Vamos usar esta variável local
  pedidoParaEditar: Pedido | null = null; 
  
  formPedido: FormGroup;
  listaItens: Item[] = [];
  exibirModalItem: boolean = false;
  itemSendoEditado: Item | null = null; 

  clientes = DB_FALSO.clientes;
  funcionarios = DB_FALSO.funcionarios;
  statusOpcoes = DB_FALSO.status;

  // Injetamos o ActivatedRoute para ler a URL
  constructor(private fb: FormBuilder, private route: ActivatedRoute) {
    this.formPedido = this.fb.group({
      id: [{ value: null, disabled: true }],
      data: [{ value: '', disabled: true }],
      instituicao: [{ value: '', disabled: true }],
      valorTotal: [{ value: 0, disabled: true }],
      cliente: [null, Validators.required],
      funcionario: [null, Validators.required],
      status: [null, Validators.required]
    });
  }

  // A MÁGICA ACONTECE AQUI!
  ngOnInit(): void {
    // 1. Tenta pegar o 'id' da URL (ex: /pedido/1001)
    const idParam = this.route.snapshot.paramMap.get('id');

    if (idParam) {
      // 2. Se achou um ID, converte para número
      const idNumerico = +idParam; // O '+' converte string para number
      
      // 3. Procura o pedido no nosso "banco de dados"
      this.pedidoParaEditar = DB_FALSO.pedidos.find(p => p.id === idNumerico) || null;
    }

    // 4. O resto da lógica é a mesma de antes
    if (this.pedidoParaEditar) {
      // MODO EDIÇÃO: Carregando dados
      this.formPedido.patchValue({
        id: this.pedidoParaEditar.id,
        data: this.pedidoParaEditar.data,
        instituicao: this.pedidoParaEditar.instituicao.nome,
        cliente: this.pedidoParaEditar.cliente,
        funcionario: this.pedidoParaEditar.funcionario,
        status: this.pedidoParaEditar.status
      });
      this.listaItens = [...this.pedidoParaEditar.item]; 
      this.recalcularValorTotal();

    } else {
      // MODO NOVO: Configurando padrões
      this.formPedido.patchValue({
        id: 0,
        data: new Date().toLocaleDateString(),
        instituicao: DB_FALSO.instituicao.nome,
        valorTotal: 0,
        status: StatusPedido.ORCAMENTO
      });
    }
  }

  // --- Métodos para controlar o Modal de Itens ---
  
  abrirModalNovoItem() {
    this.itemSendoEditado = null; // Garante que está no modo "novo"
    this.exibirModalItem = true;
  }

  // NOVO: Lógica para abrir o modal em modo de edição
  abrirModalParaEditar(item: Item) {
    this.itemSendoEditado = item; // Guarda o item
    this.exibirModalItem = true;  // Abre o modal
  }

  fecharModalItem() {
    this.exibirModalItem = false;
    this.itemSendoEditado = null; // Limpa o item em edição ao fechar
  }

  // ATUALIZADO: Agora salva (novo) ou atualiza (existente)
  salvarItemNaLista(itemSalvo: Item) {
    const index = this.listaItens.findIndex(i => i.id === itemSalvo.id);

    if (index > -1) {
      // Se achou o item (modo edição), atualiza ele na posição
      this.listaItens[index] = itemSalvo;
    } else {
      // Se não achou (modo novo), adiciona no final
      this.listaItens.push(itemSalvo);
    }

    this.recalcularValorTotal();
    this.fecharModalItem(); // Fecha o modal e limpa 'itemSendoEditado'
  }

  removerItem(itemParaRemover: Item) {
    this.listaItens = this.listaItens.filter(i => i.id !== itemParaRemover.id);
    this.recalcularValorTotal();
  }

  recalcularValorTotal() {
    // ... (lógica de cálculo continua a mesma) ...
    let total = 0;
    this.listaItens.forEach(item => {
       total += (item.perfil.valor + item.vidro.valor + item.puxador.valor + item.cor.valor);
    });
    this.formPedido.get('valorTotal')?.setValue(total);
  }

  salvarPedido() {
    // ... (validações continuam as mesmas) ...
    if (this.formPedido.invalid) {
      alert('Por favor, selecione o Cliente, Funcionário e Status.');
      return;
    }
    if (this.listaItens.length === 0) {
      alert('O pedido precisa ter pelo menos um item.');
      return;
    }
    
    const dadosFormulario = this.formPedido.getRawValue();

    // Ajusta o objeto 'instituicao' para o formato completo
    const instituicaoCompleta = this.pedidoParaEditar
                               ? this.pedidoParaEditar.instituicao
                               : DB_FALSO.instituicao;

    const pedidoFinal: Pedido = {
        id: dadosFormulario.id,
        data: dadosFormulario.data,
        valor: dadosFormulario.valorTotal,
        instituicao: instituicaoCompleta,
        cliente: dadosFormulario.cliente,
        funcionario: dadosFormulario.funcionario,
        status: dadosFormulario.status,
        item: this.listaItens
    };

    console.log('--- PEDIDO SALVO ---');
    console.log(pedidoFinal);
    alert('Pedido salvo com sucesso! Verifique o console (F12).');
  }
}
