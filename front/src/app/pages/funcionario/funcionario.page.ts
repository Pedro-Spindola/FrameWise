import { Component, OnInit } from '@angular/core';
import { Footer } from "../../components/footer/footer";
import { NovoFuncionario } from "../../components/novo-funcionario/novo-funcionario";
import { NavBar } from "../../components/nav-bar/nav-bar";
import { CommonModule } from '@angular/common';
import { Funcionario } from '../../model/Funcionario';
import { RouterLink } from '@angular/router';
import { FuncionarioService } from '../../services/funcionario-service';

@Component({
  selector: 'app-funcionario',
  imports: [CommonModule, Footer, NovoFuncionario, NavBar, RouterLink],
  templateUrl: './funcionario.page.html',
  styleUrl: './funcionario.page.scss',
})
export class FuncionarioPage implements OnInit{
  listaFuncionarios: Funcionario[] = [];

  // Variáveis para controlar o modal
  exibirModal: boolean = false;
  funcionarioSendoEditado: boolean = false;
  funcionarioParaAtualizar: Funcionario | null = null;

  constructor(private funcionarioService: FuncionarioService) { }

  ngOnInit(): void {
    this.funcionarioService.findAll().subscribe({
      next: (dadosApi) => {
        this.listaFuncionarios = dadosApi;
        this.funcionarioService.adicionarFuncionario(dadosApi);
        console.log('Funcionario carregado com sucesso: ', this.listaFuncionarios);
      },
      error: (erro) => {
        console.error('Falha ao carregar a lista de funcionario.', erro);
      }
    })
  }

  // --- Funções de Controle do Modal ---

  abrirModalNovo() {
    this.funcionarioParaAtualizar = null;
    this.exibirModal = true;
    this.funcionarioSendoEditado = false;
  }

  abrirModalEditar(funcionario: Funcionario) {
    this.funcionarioParaAtualizar = funcionario; 
    this.exibirModal = true;
    this.funcionarioSendoEditado = true;
  }

  fecharModal() {
    this.exibirModal = false;
    this.funcionarioParaAtualizar = null;
    this.funcionarioSendoEditado = false;
  }

  // --- Funções de Ação (CRUD) ---

  salvarFuncionario(funcionarioSalvo: Funcionario) {
    if(this.funcionarioSendoEditado){
      if (this.funcionarioParaAtualizar?.id == null) {
        throw new Error('O ID do funcionario não pode ser nulo ao tentar salvar.');
      }
      this.funcionarioService.update(funcionarioSalvo, this.funcionarioParaAtualizar.id).subscribe({
        next: (resposta) => {
          console.log('funcionario atualizar com sucesso! Nome do funcionario:', resposta.nome);
          this.funcionarioService.findAll().subscribe({
            next: (dadosApi) => this.listaFuncionarios = dadosApi
          });
          this.fecharModal();
        },
        error: (erro) => {
          console.error('Erros ao atualizar um funcionario: ', erro);
        }
      })
    }else{
      this.funcionarioService.create(funcionarioSalvo).subscribe({
        next: (resposta) => {
          console.log('funcionario cadastrado com sucesso! Nome do funcionario:', resposta.nome);
          this.funcionarioService.findAll().subscribe({
            next: (dadosApi) => this.listaFuncionarios = dadosApi
          });
          this.fecharModal();
        },
        error: (erro) => {
          console.error('Erros ao cadastrar um funcionario: ', erro);
        }
      })
    }
  }

  removerFuncionario(funcionarioParaRemover: Funcionario) {
    console.log("Metodo para inativa um funcionario.")
  }
}
