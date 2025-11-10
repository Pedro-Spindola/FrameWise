import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { catchError, Observable, throwError } from 'rxjs';
import { Cliente } from '../model/Cliente';

@Injectable({
  providedIn: 'root',
})
export class ClienteService {
  private readonly apiUrl = 'http://localhost:8080/api/v1/cliente';
  private clientes: Cliente[] = [];

  constructor(private http: HttpClient) {}

  findAll(): Observable<Cliente[]>{
    return this.http.get<Cliente[]>(this.apiUrl).pipe(catchError(this.handleError));
  }

  create(novoCliente: Cliente): Observable<Cliente> {
    return this.http.post<Cliente>(this.apiUrl, novoCliente).pipe(catchError(this.handleError));
  }

  update(atualizarCliente: Cliente, id: number): Observable<Cliente> {
    return this.http.put<Cliente>(`${this.apiUrl}/${id}`, atualizarCliente).pipe(catchError(this.handleError));
  }

  obterClientes(): Cliente[]{
    return this.clientes;
  }

  adicionarClientes(cliente: Cliente[]): void{
    this.clientes = cliente;
  }

  private handleError(error: any){
    console.error('Erro na API: ', error);
    return throwError(() => new Error('Erro ao consultar a API de cliente.'))
  }
}
