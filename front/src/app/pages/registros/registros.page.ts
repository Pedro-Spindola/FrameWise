import { Component, OnInit } from '@angular/core';
import { Pedido } from '../../model/Pedido';
import { StatusPedido } from '../../model/StatusPedido';
import { DB_FALSO } from '../../testeI';
import { NavBar } from "../../components/nav-bar/nav-bar";
import { Footer } from "../../components/footer/footer";
import { RouterLink } from '@angular/router';
import { CommonModule, CurrencyPipe } from '@angular/common';

@Component({
  selector: 'app-registros',
  imports: [NavBar, Footer, RouterLink, CurrencyPipe, CommonModule],
  templateUrl: './registros.page.html',
  styleUrl: './registros.page.scss',
})
export class RegistrosPage implements OnInit {
  listaPedidos: Pedido[] = [];

  ngOnInit(): void {
    // MUDANÇA PRINCIPAL:
    // Agora apenas lemos a lista de pedidos direto do DB Falso
    this.listaPedidos = DB_FALSO.pedidos;
  }

  /**
   * Retorna uma string com a classe CSS baseada no status do pedido.
   * (Esta função continua igual)
   */
  getStatusClass(status: StatusPedido): string {
    switch (status) {
      case StatusPedido.ORCAMENTO:
        return 'status-orcamento';
      case StatusPedido.PEDIDO:
        return 'status-pedido';
      case StatusPedido.CANCELADO:
        return 'status-cancelado';
      default:
        return '';
    }
  }

  remover(pedidoId: number) {
    // (Esta função continua igual)
    alert(`Simulando remoção do Pedido ID: ${pedidoId}`);
    
    // Lógica real (opcional): remove da lista da tela
    this.listaPedidos = this.listaPedidos.filter(p => p.id !== pedidoId);
  }
}
