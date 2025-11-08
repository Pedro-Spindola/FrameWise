import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import { TipoPerfil } from '../../model/TipoPerfil';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

@Component({
  selector: 'app-novo-produto',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './novo-produto.html',
  styleUrl: './novo-produto.scss',
})
export class NovoProduto implements OnInit{
  // 1. Recebe o item genérico para editar
  @Input() itemParaEditar: TipoPerfil | null = null;
  // 2. Recebe o "título" (ex: "Perfil", "Cor")
  @Input() tipoProduto: string = 'Produto'; 
  
  @Output() aoSalvar = new EventEmitter<TipoPerfil>();
  @Output() aoCancelar = new EventEmitter<void>();

  formProduto: FormGroup;

  constructor(private fb: FormBuilder) {
    this.formProduto = this.fb.group({
      id: [{ value: null, disabled: true }], // O ID será controlado pela página-pai
      nome: ['', Validators.required],
      valor: [0, [Validators.required, Validators.min(0)]]
    });
  }

  ngOnInit(): void {
    if (this.itemParaEditar) {
      this.formProduto.patchValue(this.itemParaEditar);
    }
  }

  salvar() {
    if (this.formProduto.valid) {
      // Retorna os valores do formulário (incluindo o ID desabilitado)
      this.aoSalvar.emit(this.formProduto.getRawValue() as TipoPerfil);
    } else {
      alert('Por favor, preencha nome e valor.');
    }
  }

  cancelar() {
    this.aoCancelar.emit();
  }
}
