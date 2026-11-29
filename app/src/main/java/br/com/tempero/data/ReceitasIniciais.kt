package br.com.tempero.data

import br.com.tempero.model.Categoria
import br.com.tempero.model.Receita

object ReceitasIniciais {

    private fun miniatura(idVideo: String) = "https://img.youtube.com/vi/$idVideo/hqdefault.jpg"

    private fun video(idVideo: String) = "https://www.youtube.com/watch?v=$idVideo"

    val lista: List<Receita> = listOf(
        Receita(
            nome = "Bolo de rolo com goiabada",
            categoria = Categoria.DOCE.name,
            ingredientes = "6 ovos\n1 xícara de açúcar\n1 xícara de farinha de trigo\n2 colheres (sopa) de manteiga derretida\n1 pitada de sal\n400 g de goiabada cremosa\nAçúcar para polvilhar",
            modoPreparo = "Bata as claras em neve e reserve. Misture as gemas com o açúcar até clarear, junte a manteiga e a farinha aos poucos e, por fim, as claras com delicadeza.\n\nEspalhe a massa bem fina em uma assadeira forrada e leve ao forno a 180 °C por cerca de 15 minutos.\n\nDesenforme sobre um pano polvilhado com açúcar, espalhe a goiabada e enrole ainda morno.",
            imagemUri = miniatura("cjxtjUY4tK4"),
            linkVideo = video("cjxtjUY4tK4")
        ),
        Receita(
            nome = "Chocotone caseiro",
            categoria = Categoria.DOCE.name,
            ingredientes = "500 g de farinha de trigo\n100 g de açúcar\n10 g de fermento biológico seco\n2 ovos\n1/2 xícara de leite morno\n100 g de manteiga\n150 g de gotas de chocolate\n1 colher (chá) de essência de baunilha\n1 pitada de sal",
            modoPreparo = "Misture o leite, o fermento e o açúcar e deixe ativar por 10 minutos. Junte os ovos, a baunilha, a farinha e o sal e sove até a massa soltar das mãos.\n\nIncorpore a manteiga aos poucos e deixe descansar até dobrar de tamanho.\n\nAmasse com as gotas de chocolate, coloque na forma de panetone, espere crescer de novo e asse a 180 °C por 35 a 40 minutos.",
            imagemUri = miniatura("R-XtNy6xspw"),
            linkVideo = video("R-XtNy6xspw")
        ),
        Receita(
            nome = "Rocambole de carne moída",
            categoria = Categoria.SALGADO.name,
            ingredientes = "500 g de carne moída\n1 ovo\n1/2 cebola picada\n2 dentes de alho\n3 colheres (sopa) de farinha de rosca\n200 g de presunto fatiado\n200 g de queijo mussarela fatiado\nMolho de tomate\nSal e pimenta a gosto",
            modoPreparo = "Misture a carne com o ovo, a cebola, o alho, a farinha de rosca, o sal e a pimenta.\n\nAbra a massa sobre um plástico, cubra com o presunto e o queijo e enrole como um rocambole.\n\nColoque em uma travessa, cubra com molho de tomate e asse a 200 °C por cerca de 40 minutos.",
            imagemUri = miniatura("wXFhaN6e1n0"),
            linkVideo = video("wXFhaN6e1n0")
        ),
        Receita(
            nome = "Sobrecoxa no forno crocante",
            categoria = Categoria.SALGADO.name,
            ingredientes = "8 sobrecoxas de frango\nSuco de 1 limão\n4 dentes de alho amassados\n1 colher (sopa) de páprica\n2 colheres (sopa) de azeite\nSal e pimenta a gosto",
            modoPreparo = "Tempere as sobrecoxas com o limão, o alho, a páprica, o sal e a pimenta e deixe descansar por 30 minutos.\n\nSeque bem a pele, regue com azeite e distribua em uma assadeira.\n\nAsse a 200 °C por cerca de 50 minutos, virando na metade do tempo, até dourar e ficar crocante.",
            imagemUri = miniatura("ClCAi8tBW2M"),
            linkVideo = video("ClCAi8tBW2M")
        ),
        Receita(
            nome = "Escondidinho de carne moída",
            categoria = Categoria.SALGADO.name,
            ingredientes = "500 g de carne moída\n1 kg de batata\n1 cebola picada\n2 dentes de alho\n1 xícara de molho de tomate\n1/2 xícara de leite\n2 colheres (sopa) de manteiga\n200 g de queijo mussarela\nSal a gosto",
            modoPreparo = "Cozinhe as batatas, amasse com o leite e a manteiga e tempere com sal.\n\nRefogue a cebola e o alho, junte a carne e deixe cozinhar com o molho de tomate.\n\nMonte em camadas: carne, purê e queijo. Leve ao forno a 200 °C até gratinar.",
            imagemUri = miniatura("YKBWZp_9EUk"),
            linkVideo = video("YKBWZp_9EUk")
        ),
        Receita(
            nome = "Nhoque de batata",
            categoria = Categoria.SALGADO.name,
            ingredientes = "1 kg de batata\n1 ovo\n2 xícaras de farinha de trigo, ou o quanto a massa pedir\n1 colher (chá) de sal\nNoz-moscada a gosto\nMolho de sua preferência",
            modoPreparo = "Cozinhe as batatas com casca, descasque e passe ainda quentes pelo espremedor.\n\nMisture com o ovo, o sal e a noz-moscada e acrescente a farinha aos poucos, até a massa ficar macia e sem grudar.\n\nFaça rolinhos, corte em pedaços e cozinhe em água fervente até boiarem. Sirva com o molho.",
            imagemUri = miniatura("1WocbTz6cg0"),
            linkVideo = video("1WocbTz6cg0")
        ),
        Receita(
            nome = "Pizza caseira com borda recheada",
            categoria = Categoria.SALGADO.name,
            ingredientes = "500 g de farinha de trigo\n10 g de fermento biológico seco\n1 colher (sopa) de açúcar\n1 colher (chá) de sal\n1 xícara de água morna\n3 colheres (sopa) de azeite\nMolho de tomate\n300 g de mussarela\nCatupiry ou mussarela em tiras para a borda",
            modoPreparo = "Misture a farinha, o fermento, o açúcar e o sal, junte a água e o azeite e sove até ficar lisa. Deixe crescer por 40 minutos.\n\nAbra a massa em uma forma, coloque o recheio ao redor da borda e dobre a massa por cima para fechar.\n\nCubra com molho e mussarela e asse a 220 °C por cerca de 20 minutos.",
            imagemUri = miniatura("KN0XCRA0GjA"),
            linkVideo = video("KN0XCRA0GjA")
        ),
        Receita(
            nome = "Bolo de chocolate com casquinha perfeita",
            categoria = Categoria.DOCE.name,
            ingredientes = "3 ovos\n1 xícara de óleo\n2 xícaras de açúcar\n2 xícaras de farinha de trigo\n1 xícara de chocolate em pó\n1 xícara de leite\n1 colher (sopa) de fermento",
            modoPreparo = "Bata os ovos, o óleo, o açúcar e o leite no liquidificador.\n\nMisture a farinha com o chocolate em pó em uma tigela, junte o líquido e mexa até ficar homogêneo. Acrescente o fermento por último.\n\nAsse em forma untada a 180 °C por cerca de 40 minutos.",
            imagemUri = miniatura("lreB3V1Kb9Y"),
            linkVideo = video("lreB3V1Kb9Y")
        ),
        Receita(
            nome = "Bolo de cenoura",
            categoria = Categoria.DOCE.name,
            ingredientes = "3 cenouras médias\n4 ovos\n1/2 xícara de óleo\n2 xícaras de açúcar\n2 1/2 xícaras de farinha de trigo\n1 colher (sopa) de fermento\n\nCobertura:\n3 colheres (sopa) de chocolate em pó\n1 colher (sopa) de manteiga\n1 xícara de açúcar\n1/2 xícara de leite",
            modoPreparo = "Bata no liquidificador a cenoura, os ovos e o óleo. Misture com o açúcar e a farinha e acrescente o fermento.\n\nAsse em forma untada a 180 °C por cerca de 40 minutos.\n\nPara a cobertura, leve todos os ingredientes ao fogo até engrossar e despeje sobre o bolo.",
            imagemUri = miniatura("0DId7cgBPkk"),
            linkVideo = video("0DId7cgBPkk")
        )
    )
}
