import { Routes } from '@angular/router';
import { HomePage } from './pages/home/home.page';
import { NovoPedidoPage } from './pages/novo-pedido/novo-pedido.page';
import { NovoItemPage } from './components/novo-item/novo-item.page';
import { RegistrosPage } from './pages/registros/registros.page';
import { ClientePage } from './pages/cliente/cliente.page';
import { NovoCliente } from './components/novo-cliente/novo-cliente';
import { FuncionarioPage } from './pages/funcionario/funcionario.page';
import { ProdutoPage } from './pages/produto/produto.page';
import { LoginPage } from './pages/login/login.page';

export const routes: Routes = [
    { path: '', component: HomePage},
    { path: 'pedido', component: NovoPedidoPage},
    { path: 'item', component: NovoItemPage},
    { path: 'registro', component: RegistrosPage},
    { path: 'pedido/:id', component: NovoPedidoPage },
    { path: 'cliente', component: ClientePage},
    { path: 'funcionario', component: FuncionarioPage},
    { path: 'produto', component: ProdutoPage},
    { path: 'login', component: LoginPage}
];
