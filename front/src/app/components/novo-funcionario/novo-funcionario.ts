import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Funcionario } from '../../model/Funcionario';
import { AbstractControl, FormBuilder, FormGroup, ReactiveFormsModule, ValidationErrors, Validators } from '@angular/forms';

@Component({
  selector: 'app-novo-funcionario',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './novo-funcionario.html',
  styleUrl: './novo-funcionario.scss',
})
export class NovoFuncionario {
  @Input() funcionarioParaAtualizar: Funcionario | null = null;
  
  @Output() aoSalvar = new EventEmitter<Funcionario>();
  @Output() aoCancelar = new EventEmitter<void>();

  formFuncionario: FormGroup;

  constructor(private fb: FormBuilder) {
    this.formFuncionario = this.fb.group({
      nome: ['', Validators.required],
      telefone: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      documento: ['', Validators.required],
      senha: ['', [Validators.required, Validators.minLength(6)]],
      confirmarSenha: ['', [Validators.required, Validators.minLength(6)]]
    }, { validators: this.senhasIguaisValidator });
  }

  ngOnInit(): void {
    if (this.funcionarioParaAtualizar) {
      this.formFuncionario.patchValue(this.funcionarioParaAtualizar);
    }
  }

  senhasIguaisValidator(formGroup: AbstractControl): ValidationErrors | null {
    const senha = formGroup.get('senha')?.value;
    const confirmarSenha = formGroup.get('confirmarSenha')?.value;

    if (senha && confirmarSenha && senha !== confirmarSenha) {
      return { senhasDiferentes: true };
    }
    return null;
  }

  salvar() {
    if (this.formFuncionario.valid) {
      const { confirmarSenha, ...dadosFuncionario } = this.formFuncionario.value;
      this.aoSalvar.emit(dadosFuncionario as Funcionario);
    } else {
      alert('Por favor, preencha todos os campos obrigatórios.');
    }
  }

  cancelar() {
    this.aoCancelar.emit();
  }
}
