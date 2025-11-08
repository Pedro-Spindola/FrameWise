import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Funcionario } from '../../model/Funcionario';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-novo-funcionario',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './novo-funcionario.html',
  styleUrl: './novo-funcionario.scss',
})
export class NovoFuncionario {
  @Input() funcionarioParaEditar: Funcionario | null = null;
  
  @Output() aoSalvar = new EventEmitter<Funcionario>();
  @Output() aoCancelar = new EventEmitter<void>();

  formFuncionario: FormGroup;

  constructor(private fb: FormBuilder) {
    this.formFuncionario = this.fb.group({
      nome: ['', Validators.required],
      telefone: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      documento: ['', Validators.required] 
    });
  }

  ngOnInit(): void {
    if (this.funcionarioParaEditar) {
      this.formFuncionario.patchValue(this.funcionarioParaEditar);
    }
  }

  salvar() {
    if (this.formFuncionario.valid) {
      this.aoSalvar.emit(this.formFuncionario.value as Funcionario);
    } else {
      alert('Por favor, preencha todos os campos obrigatórios.');
    }
  }

  cancelar() {
    this.aoCancelar.emit();
  }
}
