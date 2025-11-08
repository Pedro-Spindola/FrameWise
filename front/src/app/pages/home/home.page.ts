import { Component } from '@angular/core';
import { NavBar } from "../../components/nav-bar/nav-bar";
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-home',
  imports: [NavBar, RouterLink],
  templateUrl: './home.page.html',
  styleUrl: './home.page.scss'
})
export class HomePage {

}
