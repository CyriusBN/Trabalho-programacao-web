# Testes - Dupla 01 (Localizador de Inscrições)

## Cenários Validados
1. **Acesso à tela inicial do localizador (`GET /pesquisa`)**: Carregamento do formulário de busca e exibição do histórico de pesquisas recentes.
2. **Busca com resultados (`GET /pesquisa?termo=Ana`)**: Retorno das inscrições correspondentes por nome, e-mail, telefone ou nível e gravação automática do registro em `historico_pesquisa`.
3. **Busca sem resultados (`GET /pesquisa?termo=Inexistente`)**: Exibição de mensagem amigável e registro da busca com `quantidade_resultados = 0`.
4. **Reexecução pelo histórico**: Clique em "Buscar novamente" preenchendo e executando o termo salvo.
5. **Limpeza do histórico (`POST /pesquisa/limpar-historico`)**: Remoção dos registros e redirecionamento para `/pesquisa`.