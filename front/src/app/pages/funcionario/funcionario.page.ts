import { Component } from '@angular/core';
import { Footer } from "../../components/footer/footer";
import { NovoFuncionario } from "../../components/novo-funcionario/novo-funcionario";
import { NavBar } from "../../components/nav-bar/nav-bar";
import { CommonModule } from '@angular/common';
import { Funcionario } from '../../model/Funcionario';
import { DB_FALSO } from '../../testeI';

@Component({
  selector: 'app-funcionario',
  imports: [CommonModule, Footer, NovoFuncionario, NavBar],
  templateUrl: './funcionario.page.html',
  styleUrl: './funcionario.page.scss',
})
export class FuncionarioPage {
  listaFuncionarios: Funcionario[] = [];

  // Variáveis para controlar o modal
  exibirModal: boolean = false;
  funcionarioSendoEditado: Funcionario | null = null;

  constructor() { }

  ngOnInit(): void {
    // Carrega a lista de funcionários do nosso DB Falso
    this.listaFuncionarios = [...DB_FALSO.funcionarios]; // Cria uma cópia
  }

  // --- Funções de Controle do Modal ---

  abrirModalNovo() {
    this.funcionarioSendoEditado = null;
    this.exibirModal = true;
  }

  abrirModalEditar(funcionario: Funcionario) {
    this.funcionarioSendoEditado = funcionario; 
    this.exibirModal = true;
  }

  fecharModal() {
    this.exibirModal = false;
    this.funcionarioSendoEditado = null;
  }

  // --- Funções de Ação (CRUD) ---

  salvarFuncionario(funcionarioSalvo: Funcionario) {
    if (this.funcionarioSendoEditado) {
      // MODO EDIÇÃO
      const index = this.listaFuncionarios.indexOf(this.funcionarioSendoEditado);
      if (index > -1) {
        this.listaFuncionarios[index] = funcionarioSalvo;
      }
    } else {
      // MODO NOVO
      this.listaFuncionarios.push(funcionarioSalvo);
    }

    this.fecharModal(); 
  }

  removerFuncionario(funcionarioParaRemover: Funcionario) {
    this.listaFuncionarios = this.listaFuncionarios.filter(f => f !== funcionarioParaRemover);
    alert(`Funcionário "${funcionarioParaRemover.nome}" removido (simulação).`);
  }
}
