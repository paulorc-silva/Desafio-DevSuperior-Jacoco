# Desafio 4 DevSuperior - Cobertura de Testes com JaCoCo
Quarto desafio do curso Java Spring Expert do Professor Nélio Alves - Dev Superior.

## Descrição do desafio:
Você deve implementar todos os testes unitários de service para o projeto DSMovie.

Este é um projeto de filmes e avaliações de filmes. A visualização dos dados dos filmes é pública (não necessita login), porém as alterações de filmes (inserir, atualizar, deletar) são permitidas apenas para usuários ADMIN. As avaliações de filmes podem ser registradas por qualquer usuário logado CLIENT ou ADMIN. A entidade Score armazena uma nota de 0 a 5 (score) que cada usuário deu a cada filme. Sempre que um usuário registra uma nota, o sistema calcula a média das notas de todos usuários, e armazena essa nota média (score) na entidade Movie, juntamente com a contagem de votos (count).

![Diagrama de classe UML](uml_class.png)

Abaixo estão os testes unitários que você deverá implementar. Com todos os testes, o Jacoco deve reportar pelo menos 90% de cobertura, mas o mínimo para aprovação no desafio são 12 dos 15 testes.

**MovieServiceTests:**
- findAllShouldReturnPagedMovieDTO
- findByIdShouldReturnMovieDTOWhenIdExists
- findByIdShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist
- insertShouldReturnMovieDTO
- updateShouldReturnMovieDTOWhenIdExists
- updateShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist
- deleteShouldDoNothingWhenIdExists
- deleteShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist
- deleteShouldThrowDatabaseExceptionWhenDependentId

**ScoreServiceTests:**
- saveScoreShouldReturnMovieDTO
- saveScoreShouldThrowResourceNotFoundExceptionWhenNonExistingMovieId

**UserServiceTests:**
- authenticatedShouldReturnUserEntityWhenUserExists
- authenticatedShouldThrowUsernameNotFoundExceptionWhenUserDoesNotExists
- loadUserByUsernameShouldReturnUserDetailsWhenUserExists
- loadUserByUsernameShouldThrowUsernameNotFoundExceptionWhenUserDoesNotExists

## Critérios de avaliação:
- [x] MovieService.findAll() deve retornar uma página de filmes
- [x] MovieService.findById(id) deve retornar um filme quando o id existir
- [x] MovieService.findById(id) deve lançar ResourceNotFoundException quando o id não existir
- [x] MovieService.insert(dto) deve retornar um filme
- [x] MovieService.update(id, dto) deve retornar um filme quando o id existir
- [x] MovieService.update(id, dto) deve lançar ResourceNotFoundException quando o id não existir
- [x] MovieService.delete(id) deve fazer nada quando o id existir
- [x] MovieService.delete(id) deve lançar ResourceNotFoundException quando o id não existir
- [x] MovieService.delete(id) deve lançar DatabaseException quando o id for dependente
- [x] UserService.authenticated() deve retornar um usuário quando houver usuário logado
- [x] UserService.authenticated() deve lançar UsernameNotFoundException quando não houver usuário logado
- [x] UserService.loadUserByUsername(username) deve retornar um UserDetails quando o username existir
- [x] UserService.loadUserByUsername(username) deve lançar UsernameNotFoundException quando o username não existir
- [x] ScoreService.saveScore(dto) deve retornar os dados do filme quando o id existir
- [x] ScoreService.saveScore(dto) deve lançar ResourceNotFoundException quando o id do filme não existir

## Competências avaliadas:
- Testes unitários em projeto Spring Boot com Java;
- Implementação de testes unitários com JUnit e Mockito;
- Cobertura de código com Jacoco.