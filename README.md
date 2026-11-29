# Tempero 🌿

Sua cozinha, suas possibilidades.

Aplicativo Android de receitas culinárias, desenvolvido em dupla para a disciplina de Dispositivos Móveis (IFSP Araraquara). O usuário navega pelas receitas, cadastra as suas, edita, exclui, favorita, compartilha e, quando quiser ver o passo a passo em vídeo, abre a receita no canal [Receitas de Pai](https://www.youtube.com/@ReceitasdePai) no YouTube.

## Funcionalidades

- Lista de receitas com foto, nome e categoria (RecyclerView com layout personalizado)
- Busca por nome e filtro de favoritas
- Tela de detalhes com ingredientes e modo de preparo
- Cadastro, edição e exclusão de receitas, com foto escolhida da galeria
- Botão **Assistir no YouTube** (Intent implícita `ACTION_VIEW`) e botão para o canal na tela inicial
- Botão **Compartilhar** (Intent implícita `ACTION_SEND`)
- Receitas iniciais do canal Receitas de Pai, com o link de cada vídeo
- Idioma e tema (claro/escuro) seguem as configurações do sistema

## Requisitos atendidos

| Requisito | Onde está |
|---|---|
| RF01 Listagem e detalhes | `MainActivity`, `ReceitaAdapter`, `DetalheActivity` (Intent explícita) |
| RF02 Intents implícitas | `IntentsExternas.kt` (`ACTION_VIEW` e `ACTION_SEND`) |
| RF03 Cadastro, edição e exclusão | `CadastroActivity`, `DetalheActivity` |
| RF04 Persistência com Room | `data/AppDatabase`, `data/ReceitaDao`, `model/Receita` (imagem salva como URI em String) |
| RF05 pt-BR e en | `values/strings.xml` e `values-pt-rBR/strings.xml` |
| RF06 Tema claro e escuro | `values/themes.xml`, `values-night/themes.xml`, `colors.xml` |

## Tecnologias

- Kotlin, XML, ViewBinding e ConstraintLayout (sem Jetpack Compose)
- RecyclerView com `ListAdapter`
- Room (com KSP), Coroutines e Flow
- Glide para carregar imagens

## Estrutura do projeto

```
br.com.tempero
├── adapter   ReceitaAdapter
├── data      AppDatabase, ReceitaDao, ReceitasIniciais
├── model     Receita, Categoria
└── ui        MainActivity, DetalheActivity, CadastroActivity, IntentsExternas
```

## Como executar

1. Abra a pasta no Android Studio e aguarde o sync do Gradle.
2. Rode em um emulador ou aparelho com Android 7.0 (API 24) ou superior.
3. As receitas iniciais são criadas na primeira execução. Para recriá-las, desinstale o app ou limpe os dados.

## Divisão do trabalho

- **Murilo:** estrutura inicial do projeto, tema, paleta de cores, textos em dois idiomas e lista de receitas.
- **Sarah:** persistência com Room, telas de detalhes e cadastro, Intents, receitas do canal e README.

## Limitações e melhorias futuras

- As receitas iniciais estão apenas em português.
- Não há ordenação por categoria nem busca por ingredientes.
- Possível evolução: sincronizar receitas por uma API.

## Créditos

Os vídeos e as receitas iniciais são do canal [Receitas de Pai](https://www.youtube.com/@ReceitasdePai), do Diego Assalve. O app apenas leva o usuário até o canal e não hospeda nenhum vídeo.
