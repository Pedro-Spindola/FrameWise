import { Component, OnInit } from '@angular/core';
import { Cliente } from '../../model/Cliente';
import { DB_FALSO } from '../../testeI';
import { Footer } from "../../components/footer/footer";
import { NavBar } from "../../components/nav-bar/nav-bar";
import { NovoCliente } from "../../components/novo-cliente/novo-cliente";
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ClienteService } from '../../services/cliente-service';

@Component({
  selector: 'app-cliente',
  imports: [CommonModule, Footer, NavBar, NovoCliente, RouterLink],
  templateUrl: './cliente.page.html',
  styleUrl: './cliente.page.scss',
})
export class ClientePage implements OnInit {
  listaClientes: Cliente[] = [];

  // Variáveis para controlar o modal
  exibirModal: boolean = false;
  clienteSendoEditado: boolean = false;
  clienteParaAtualizar: Cliente | null = null;

  constructor(private clienteService: ClienteService) { }

  ngOnInit(): void {
    this.clienteService.findAll().subscribe({
      next: (dadosApi) => {
        this.listaClientes = dadosApi;
        this.clienteService.adicionarClientes(dadosApi);
        console.log('Clientes carregado com sucesso: ', this.listaClientes);
      },
      error: (erro) => {
        console.error('Falha ao carregar a lista de clientes.', erro);
      }
    })
  }

  // --- Funções de Controle do Modal ---

  abrirModalNovo() {
    this.clienteParaAtualizar = null;
    this.exibirModal = true;
    this.clienteSendoEditado = false;
  }

  abrirModalEditar(cliente: Cliente) {
    this.clienteParaAtualizar = cliente;
    this.exibirModal = true;
    this.clienteSendoEditado = true;
  }

  fecharModal() {
    this.exibirModal = false;
    this.clienteParaAtualizar = null;
    this.clienteSendoEditado = false;
  }

  // --- Funções de Ação (CRUD) ---

  salvarCliente(clienteSalvo: Cliente) {
    if(this.clienteSendoEditado){
      if (this.clienteParaAtualizar?.id == null) {
        throw new Error('O ID do cliente não pode ser nulo ao tentar salvar.');
      }
      this.clienteService.update(clienteSalvo, this.clienteParaAtualizar.id).subscribe({
        next: (resposta) => {
          console.log('Cliente atualizar com sucesso! Nome do Cliente:', resposta.nome);
          this.clienteService.findAll().subscribe({
            next: (dadosApi) => this.listaClientes = dadosApi
          });
          this.fecharModal();
        },
        error: (erro) => {
          console.error('Erros ao atualizar um cliente: ', erro);
        }
      })
    }else{
      this.clienteService.create(clienteSalvo).subscribe({
        next: (resposta) => {
          console.log('Cliente cadastrado com sucesso! Nome do Cliente:', resposta.nome);
          this.clienteService.findAll().subscribe({
            next: (dadosApi) => this.listaClientes = dadosApi
          });
          this.fecharModal();
        },
        error: (erro) => {
          console.error('Erros ao cadastrar um cliente: ', erro);
        }
      })
    }
  }

  removerCliente(clienteParaRemover: Cliente) {
    console.log("Metodo para inativa um cliente.")
  }
}
