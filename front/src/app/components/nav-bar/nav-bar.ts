import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  selector: 'app-nav-bar',
  imports: [CommonModule],
  templateUrl: './nav-bar.html',
  styleUrl: './nav-bar.scss',
})
export class NavBar {
  // Apenas um mock de usuário, no futuro isso virá de um serviço
  usuarioLogado = {
    nome: 'Usuário Admin'
  };

  sair() {
    // Como combinado, apenas um alerta por enquanto
    alert('Simulando logout...');
    // Mais tarde, você colocaria aqui seu authService.logout()
  }
}
