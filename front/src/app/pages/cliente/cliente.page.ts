import { Component } from '@angular/core';
import { Cliente } from '../../model/Cliente';
import { DB_FALSO } from '../../testeI';
import { Footer } from "../../components/footer/footer";
import { NavBar } from "../../components/nav-bar/nav-bar";
import { NovoCliente } from "../../components/novo-cliente/novo-cliente";
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-cliente',
  imports: [CommonModule, Footer, NavBar, NovoCliente],
  templateUrl: './cliente.page.html',
  styleUrl: './cliente.page.scss',
})
export class ClientePage {
  listaClientes: Cliente[] = [];

  // Variáveis para controlar o modal
  exibirModal: boolean = false;
  clienteSendoEditado: Cliente | null = null;

  constructor() { }

  ngOnInit(): void {
    // Carrega a lista de clientes do nosso DB Falso
    this.listaClientes = [...DB_FALSO.clientes]; // Cria uma cópia
  }

  // --- Funções de Controle do Modal ---

  abrirModalNovo() {
    this.clienteSendoEditado = null;
    this.exibirModal = true;
  }

  abrirModalEditar(cliente: Cliente) {
    this.clienteSendoEditado = cliente; // Guarda a referência do cliente original
    this.exibirModal = true;
  }

  fecharModal() {
    this.exibirModal = false;
    this.clienteSendoEditado = null;
  }

  // --- Funções de Ação (CRUD) ---

  salvarCliente(clienteSalvo: Cliente) {
    if (this.clienteSendoEditado) {
      // MODO EDIÇÃO
      // Encontra o índice do cliente original e o substitui
      const index = this.listaClientes.indexOf(this.clienteSendoEditado);
      if (index > -1) {
        this.listaClientes[index] = clienteSalvo;
      }
    } else {
      // MODO NOVO
      // Adiciona o novo cliente na lista
      this.listaClientes.push(clienteSalvo);
    }

    this.fecharModal(); // Fecha o popup
  }

  removerCliente(clienteParaRemover: Cliente) {
    // Simplesmente filtra a lista, removendo o cliente
    this.listaClientes = this.listaClientes.filter(c => c !== clienteParaRemover);
    
    // Alerta (como combinado)
    alert(`Cliente "${clienteParaRemover.nome}" removido (simulação).`);
  }
}
