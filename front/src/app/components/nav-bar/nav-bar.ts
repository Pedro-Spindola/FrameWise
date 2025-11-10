import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Funcionario } from '../../model/Funcionario';
import { LoginService } from '../../services/login-service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-nav-bar',
  imports: [CommonModule],
  templateUrl: './nav-bar.html',
  styleUrl: './nav-bar.scss',
})
export class NavBar implements OnInit {
  userName: string = '';
  funcionario: Funcionario | null = null;

  constructor(private authService: LoginService, private router: Router) {}

  ngOnInit(): void {
    // Busca o usuário do LocalStorage
    this.funcionario = this.authService.getUsuarioLogado();

    if (this.funcionario) {
      this.userName = this.funcionario.nome;
    }
  }

  logout() {
    console.log('Usuário saiu do sistema');
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
