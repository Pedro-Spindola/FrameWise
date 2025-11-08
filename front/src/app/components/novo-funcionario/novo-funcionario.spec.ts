import { ComponentFixture, TestBed } from '@angular/core/testing';

import { NovoFuncionario } from './novo-funcionario';

describe('NovoFuncionario', () => {
  let component: NovoFuncionario;
  let fixture: ComponentFixture<NovoFuncionario>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NovoFuncionario]
    })
    .compileComponents();

    fixture = TestBed.createComponent(NovoFuncionario);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
