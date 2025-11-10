import { Component } from '@angular/core';
import { TipoPerfil } from '../../model/TipoPerfil';
import { CorPerfil } from '../../model/CorPerfil';
import { TipoVidro } from '../../model/TipoVidro';
import { TipoPuxador } from '../../model/TipoPuxador';
import { DB_FALSO } from '../../testeI';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { Footer } from "../../components/footer/footer";
import { NovoProduto } from "../../components/novo-produto/novo-produto";
import { NavBar } from "../../components/nav-bar/nav-bar";
import { RouterLink } from '@angular/router';


// Definimos um tipo para clareza
type ProdutoTipo = 'Perfil' | 'Cor' | 'Vidro' | 'Puxador';
// Usamos TipoPerfil como a interface genérica, já que todas têm a mesma estrutura
type ProdutoGenerico = TipoPerfil | CorPerfil | TipoVidro | TipoPuxador;

@Component({
  selector: 'app-produto',
  imports: [CommonModule, ReactiveFormsModule, Footer, NovoProduto, NavBar, RouterLink],
  templateUrl: './produto.page.html',
  styleUrl: './produto.page.scss',
})
export class ProdutoPage {
  // Controla qual botão está ativo e qual lista é mostrada
  tipoProdutoAtivo: ProdutoTipo = 'Perfil';
  listaProdutosExibida: ProdutoGenerico[] = [];

  // Variáveis para controlar o modal
  exibirModal: boolean = false;
  itemSendoEditado: ProdutoGenerico | null = null;

  constructor() { }

  ngOnInit(): void {
    // Carrega a lista inicial (Perfis)
    this.selecionarTipo('Perfil');
  }

  // Chamado quando um dos 4 botões de tipo é clicado
  selecionarTipo(tipo: ProdutoTipo) {
    this.tipoProdutoAtivo = tipo;
    // Com base no tipo, carrega a lista correta do DB_FALSO
    switch (tipo) {
      case 'Perfil':
        this.listaProdutosExibida = [...DB_FALSO.perfis]; // Cria uma cópia
        break;
      case 'Cor':
        this.listaProdutosExibida = [...DB_FALSO.cores];
        break;
      case 'Vidro':
        this.listaProdutosExibida = [...DB_FALSO.vidros];
        break;
      case 'Puxador':
        this.listaProdutosExibida = [...DB_FALSO.puxadores];
        break;
    }
  }

  // --- Funções de Controle do Modal ---

  abrirModalNovo() {
    this.itemSendoEditado = null;
    this.exibirModal = true;
  }

  abrirModalEditar(item: ProdutoGenerico) {
    this.itemSendoEditado = item;
    this.exibirModal = true;
  }

  fecharModal() {
    this.exibirModal = false;
    this.itemSendoEditado = null;
  }

  // --- Funções de Ação (CRUD) ---

  // Retorna o array correto do DB_FALSO com base no tipo ativo
  private getDbArray(): ProdutoGenerico[] {
    switch (this.tipoProdutoAtivo) {
      case 'Perfil': return DB_FALSO.perfis;
      case 'Cor': return DB_FALSO.cores;
      case 'Vidro': return DB_FALSO.vidros;
      case 'Puxador': return DB_FALSO.puxadores;
    }
  }

  salvarProduto(itemSalvo: ProdutoGenerico) {
    const dbArray = this.getDbArray();

    if (this.itemSendoEditado) {
      // MODO EDIÇÃO
      const index = dbArray.findIndex(i => i.id === this.itemSendoEditado?.id);
      if (index > -1) {
        dbArray[index] = itemSalvo;
      }
    } else {
      // MODO NOVO
      itemSalvo.id = new Date().getTime(); // Cria um ID novo (simulação)
      dbArray.push(itemSalvo);
    }
    
    this.selecionarTipo(this.tipoProdutoAtivo); // Atualiza a tabela
    this.fecharModal();
  }

  removerProduto(itemParaRemover: ProdutoGenerico) {
    let dbArray = this.getDbArray();
    
    // Filtra o array original
    const novoArray = dbArray.filter(i => i.id !== itemParaRemover.id);

    // Atualiza o DB_FALSO (sobrescrevendo o array)
    switch (this.tipoProdutoAtivo) {
      case 'Perfil': DB_FALSO.perfis = novoArray as TipoPerfil[]; break;
      case 'Cor': DB_FALSO.cores = novoArray as CorPerfil[]; break;
      case 'Vidro': DB_FALSO.vidros = novoArray as TipoVidro[]; break;
      case 'Puxador': DB_FALSO.puxadores = novoArray as TipoPuxador[]; break;
    }
    
    this.selecionarTipo(this.tipoProdutoAtivo); // Atualiza a tabela
    alert(`"${itemParaRemover.nome}" removido (simulação).`);
  }
}
