import { CorPerfil } from "./CorPerfil"
import { LadoPorta } from "./LadoPorta"
import { TipoPerfil } from "./TipoPerfil"
import { TipoPuxador } from "./TipoPuxador"
import { TipoVidro } from "./TipoVidro"

export interface Item{
    id: number
    descricao: string,
    largura: number,
    altura: number,
    perfil: TipoPerfil,
    lado: LadoPorta,
    cor: CorPerfil,
    vidro: TipoVidro,
    puxador: TipoPuxador,
    mascara: boolean,
    lapidacao: boolean,
    furos: number
}