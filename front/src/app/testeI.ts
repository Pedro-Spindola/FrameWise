// src/app/testeI.ts

// --- 1. IMPORTS (Adicionando os que faltavam) ---
import { Cliente } from './model/Cliente';
import { CorPerfil } from './model/CorPerfil';
import { Funcionario } from './model/Funcionario';
import { Instituicao } from './model/Instituicao';
import { StatusPedido } from './model/StatusPedido';
import { TipoPerfil } from './model/TipoPerfil';
import { TipoPuxador } from './model/TipoPuxador';
import { TipoVidro } from './model/TipoVidro';
import { Item } from './model/Item';
import { Pedido } from './model/Pedido';
import { LadoPorta } from './model/LadoPorta';


// --- 2. MOCKS DE DADOS (Definidos como constantes) ---

const mockInstituicao: Instituicao = {
  nome: 'Minha Vidraçaria Legal',
  telefone: '62 9999-9999',
  email: 'contato@vidracaria.com',
  documento: '00.000.000/0001-99'
};

const mockClientes: Cliente[] = [
  { nome: 'João Silva', telefone: '11 99999-0000', email: 'joao@gmail.com', documento: '123.456.789-00' },
  { nome: 'Maria Oliveira', telefone: '21 98888-7777', email: 'maria@hotmail.com', documento: '987.654.321-11' }
];

const mockFuncionarios: Funcionario[] = [
  { nome: 'Carlos Vendedor', telefone: '11 99999-0000', email: 'joao@gmail.com', documento: '123.456.789-00', senha: '123123123'},
  { nome: 'Ana Gerente', telefone: '21 98888-7777', email: 'maria@hotmail.com', documento: '987.654.321-11', senha: '123123123'}
];

const mockPerfis: TipoPerfil[] = [
  { id: 1, nome: 'Alumínio Branco', valor: 100 },
  { id: 2, nome: 'Alumínio Preto', valor: 120 }
];

const mockCores: CorPerfil[] = [
  { id: 1, nome: 'Branco', valor: 0 },
  { id: 2, nome: 'Fosco', valor: 10 }
];

const mockVidros: TipoVidro[] = [
  { id: 1, nome: 'Temperado 8mm Incolor', valor: 200 },
  { id: 2, nome: 'Temperado 10mm Verde', valor: 250 }
];

const mockPuxadores: TipoPuxador[] = [
  { id: 1, nome: 'Puxador H Cromado', valor: 50 },
  { id: 2, nome: 'Puxador Bola', valor: 30 }
];


// --- 3. MOCKS DE ITENS (Usam os dados acima) ---

const mockItem1: Item = {
  id: 101,
  descricao: "Porta de Correr 2 Folhas",
  largura: 1800,
  altura: 2100,
  perfil: mockPerfis[0], // Alumínio Branco
  lado: LadoPorta.DIREITO,
  cor: mockCores[0], // Branco
  vidro: mockVidros[0], // 8mm Incolor
  puxador: mockPuxadores[0], // H Cromado
  mascara: false,
  lapidacao: true,
  furos: 4
};

const mockItem2: Item = {
  id: 102,
  descricao: "Box Banheiro Frontal",
  largura: 1200,
  altura: 1900,
  perfil: mockPerfis[1], // Alumínio Preto
  lado: LadoPorta.ESQUERDO,
  cor: mockCores[1], // Fosco
  vidro: mockVidros[0], // 8mm Incolor
  puxador: mockPuxadores[1], // Bola
  mascara: true,
  lapidacao: false,
  furos: 4
};

const mockItem3: Item = {
  id: 103,
  descricao: "Janela Cozinha 4 Folhas",
  largura: 1500,
  altura: 1000,
  perfil: mockPerfis[0], // Alumínio Branco
  lado: LadoPorta.DIREITO,
  cor: mockCores[0], // Branco
  vidro: mockVidros[1], // 10mm Verde
  puxador: mockPuxadores[1], // Bola
  mascara: false,
  lapidacao: false,
  furos: 5
};


// --- 4. EXPORTAÇÃO PRINCIPAL (Junta tudo) ---

export const DB_FALSO = {
  instituicao: mockInstituicao,
  clientes: mockClientes,
  funcionarios: mockFuncionarios,

  status: [
    StatusPedido.ORCAMENTO,
    StatusPedido.PEDIDO,
    StatusPedido.CANCELADO
  ],

  // Itens para os combobox
  perfis: mockPerfis,
  cores: mockCores,
  vidros: mockVidros,
  puxadores: mockPuxadores,

  // Lista de Pedidos (Agora 100% correta e sem erros)
  pedidos: [
    {
      id: 1001,
      valor: 830.00,
      data: '05/11/2025',
      instituicao: mockInstituicao,
      cliente: mockClientes[0], // João Silva
      funcionario: mockFuncionarios[0], // Carlos Vendedor
      status: StatusPedido.PEDIDO,
      item: [mockItem2]
    },
    {
      id: 1002,
      valor: 3150.00,
      data: '06/11/2025',
      instituicao: mockInstituicao,
      cliente: mockClientes[1], // Maria Oliveira
      funcionario: mockFuncionarios[1], // Ana Gerente
      status: StatusPedido.ORCAMENTO,
      item: [mockItem1, mockItem3]
    },
    {
      id: 1003,
      valor: 1500.75,
      data: '07/11/2025',
      instituicao: mockInstituicao,
      cliente: mockClientes[0], // João Silva
      funcionario: mockFuncionarios[0], // Carlos Vendedor
      status: StatusPedido.CANCELADO,
      item: [mockItem1]
    }
  ] as Pedido[]
};