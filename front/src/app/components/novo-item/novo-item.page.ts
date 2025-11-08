import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { DB_FALSO } from '../../testeI';
import { Item } from '../../model/Item';
import { LadoPorta } from '../../model/LadoPorta';
import { CommonModule } from '@angular/common';

@Component({
 selector: 'app-novo-item',
 imports: [CommonModule, ReactiveFormsModule],
 templateUrl: './novo-item.page.html',
 styleUrl: './novo-item.page.scss',
})
export class NovoItemPage {
 // NOVO: Recebe o item para editar. Se for null, é um item novo.
 @Input() itemParaEditar: Item | null = null;

 @Output() aoSalvarItem = new EventEmitter<Item>();
 @Output() aoCancelar = new EventEmitter<void>();

 formItem: FormGroup;

 //... (propriedades perfis, cores, etc. continuam iguais) ...
 perfis = DB_FALSO.perfis;
 cores = DB_FALSO.cores;
 vidros = DB_FALSO.vidros;
 puxadores = DB_FALSO.puxadores;
 lados = Object.values(LadoPorta);

 constructor(private fb: FormBuilder) {
  // Definimos a ESTRUTURA do form no construtor
  this.formItem = this.fb.group({
   descricao: ['', Validators.required],
   largura: [null, [Validators.required, Validators.min(0)]],
   altura: [null, [Validators.required, Validators.min(0)]],
   perfil: [null, Validators.required],
   lado: [null, Validators.required],
   cor: [null, Validators.required],
   vidro: [null, Validators.required],
   puxador: [null, Validators.required],
   mascara: [false],
   lapidacao: [false],
   furos: [null, [Validators.required, Validators.min(2)]],
  });
 }

 // NOVO: Usamos ngOnInit para PREENCHER o formulário
 ngOnInit(): void {
  if (this.itemParaEditar) {
   // Se recebemos um item, usamos patchValue para carregar os dados
   // no formulário que já foi criado.
   this.formItem.patchValue(this.itemParaEditar);
  }
  // Se itemParaEditar for null, o formulário ficará em branco (padrão)
 }

 getDesenhoEstilo() {
    // 1. Pega os valores do formulário (com valores padrão)
    const largura = this.formItem.get('largura')?.value || 1000;
    const altura = this.formItem.get('altura')?.value || 2100;
    
    // 2. Define os limites da "Prancheta"
    const maxWidth = 300;
    const maxHeight = 515;

    // 3. Calcula a proporção
    const ratio = largura / altura;

    // 4. Começa com os valores digitados
    let larguraExibida = largura;
    let alturaExibida = altura;

    // 5. O desenho está mais largo que a prancheta?
    if (larguraExibida > maxWidth) {
      larguraExibida = maxWidth;
      // Recalcula a altura baseado na nova largura
      alturaExibida = larguraExibida / ratio;
    }
    
    // 6. A altura (original ou recalculada) ainda está mais alta que a prancheta?
    if (alturaExibida > maxHeight) {
      alturaExibida = maxHeight;
      // Recalcula a largura baseado na nova altura
      larguraExibida = alturaExibida * ratio;
    }

    // 7. Retorna o objeto de estilo para o [ngStyle]
    return {
      'width.px': larguraExibida,
      'height.px': alturaExibida
    };
  }
  
 salvar() {
  if (this.formItem.valid) {
  
   // Pegamos o ID do item existente OU criamos um novo
   const idFinal = this.itemParaEditar
           ? this.itemParaEditar.id
           : new Date().getTime();
  
   const itemSalvo: Item = {
    id: idFinal,
    ...this.formItem.value
   };

   // Emitimos o item (novo ou atualizado) para a página pai
   this.aoSalvarItem.emit(itemSalvo);

  } else {
   alert('Preencha todos os campos obrigatórios do item!');
  }
 }

 cancelar() {
  // Apenas emitimos o evento de cancelar.
  // Não precisamos mais do formItem.reset() aqui.
  this.aoCancelar.emit();
 }
}