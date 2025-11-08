import { ComponentFixture, TestBed } from '@angular/core/testing';

import { NovoCliente } from './novo-cliente';

describe('NovoCliente', () => {
  let component: NovoCliente;
  let fixture: ComponentFixture<NovoCliente>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NovoCliente]
    })
    .compileComponents();

    fixture = TestBed.createComponent(NovoCliente);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
