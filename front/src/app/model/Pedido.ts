import { Cliente } from "./Cliente";
import { Funcionario } from "./Funcionario";
import { Instituicao } from "./Instituicao";
import { Item } from "./Item";
import { StatusPedido } from "./StatusPedido";

export interface Pedido{
    id: number,
    valor: number,
    data: string,
    instituicao: Instituicao,
    cliente: Cliente,
    funcionario: Funcionario,
    status: StatusPedido,
    item: Item[]
}