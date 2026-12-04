# Alterações - Dupla 01 (Localizador de Inscrições)

## Banco de Dados
- **Migração `V3__criar_historico_pesquisa.sql`**: Criação da tabela `historico_pesquisa` (`id`, `termo_busca`, `quantidade_resultados`, `data_hora`) sem alterar a tabela `inscricao`.

## Backend
- **`HistoricoPesquisa`**: Entidade JPA mapeando a tabela `historico_pesquisa`.
- **`HistoricoPesquisaRepository`**: Consulta de inscrições por nome, e-mail, nível ou telefone e listagem das 10 pesquisas mais recentes.
- **`PesquisaController`**:
  - `GET /pesquisa` (com parâmetro opcional `?termo=`): Realiza a busca de inscrições, registra a pesquisa no histórico e exibe os resultados.
  - `POST /pesquisa/limpar-historico`: Remove os registros do histórico de pesquisas.

## Frontend
- **`pesquisa.html`**: Interface do localizador de inscrições e histórico de buscas recentes seguindo o layout padrão da aplicação.