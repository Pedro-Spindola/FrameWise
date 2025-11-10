import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import { Cliente } from '../../model/Cliente';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-novo-cliente',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './novo-cliente.html',
  styleUrl: './novo-cliente.scss',
})
export class NovoCliente implements OnInit {
  // 1. Recebe o cliente para editar (se for null, é um novo cliente)
  @Input() clienteParaAtualizar: Cliente | null = null;
  
  // 2. Eventos para avisar a página-pai
  @Output() aoSalvar = new EventEmitter<Cliente>();
  @Output() aoCancelar = new EventEmitter<void>();

  formCliente: FormGroup;

  constructor(private fb: FormBuilder) {
    this.formCliente = this.fb.group({
      // Definimos os campos e as validações
      nome: ['', Validators.required],
      telefone: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]], // Validação de email
      documento: ['', Validators.required] // Usaremos como "ID"
    });
  }

  ngOnInit(): void {
    // 3. Se recebemos um cliente, preenchemos o formulário
    if (this.clienteParaAtualizar) {
      this.formCliente.patchValue(this.clienteParaAtualizar);
    }
  }

  salvar() {
    if (this.formCliente.valid) {
      // 4. Se o formulário for válido, emite o objeto Cliente
      this.aoSalvar.emit(this.formCliente.value as Cliente);
    } else {
      alert('Por favor, preencha todos os campos obrigatórios.');
    }
  }

  cancelar() {
    this.aoCancelar.emit();
  }
}
