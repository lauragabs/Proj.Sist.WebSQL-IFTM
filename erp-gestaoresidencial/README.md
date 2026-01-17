# ERP - Gestão Residencial

## Descrição
Este projeto é um sistema de ERP para gestão residencial, desenvolvido para facilitar o controle de transações financeiras e cadastro de pessoas. Ele permite que os usuários registrem receitas e despesas, associem essas transações a pessoas específicas e visualizem relatórios financeiros detalhados.

## Estrutura do Projeto
O projeto está organizado da seguinte forma:
- `src/main/java/test/gest/finan/gestaoresidencial`: Contém os pacotes principais do projeto.
  - `controller`: Controladores responsáveis por gerenciar as requisições HTTP.
  - `domain`: Classes de domínio que representam as entidades do sistema.
  - `repository`: Repositórios que simulam a persistência de dados.
- `src/main/resources/templates`: Contém os templates Thymeleaf para as páginas HTML.
  - `Transacao`: Páginas relacionadas a transações.
  - `Pessoa`: Páginas relacionadas a pessoas.
- `src/main/resources/static/css`: Arquivo de estilos CSS.
- `src/main/resources/static/ts`: Scripts TypeScript para validação dos formulários.

## Funcionalidades

### Cadastro de Transações
- **Verificação de valor positivo**: Garante que o valor inserido seja maior que zero.
- **Verificação de descrição não vazia**: Garante que a descrição não esteja vazia e siga o formato correto.
- **Verificação de seleção de tipo**: Garante que um tipo válido (receita ou despesa) seja selecionado.
- **Verificação de seleção de pessoa**: Garante que uma pessoa válida seja selecionada.

### Cadastro de Pessoas
- **Verificação de nome não vazio**: Garante que o nome não esteja vazio e siga o formato correto.
- **Verificação de idade positiva**: Garante que a idade inserida seja maior que zero.

### Relatórios
- **Totais por pessoa**: Exibe o total de receitas, despesas e saldo para cada pessoa.
- **Totais gerais**: Exibe o total de receitas, despesas e saldo geral.

## Como Executar
1. Clone o repositório para sua máquina local:
   ```sh
   git clone https://github.com/lauragabs/erp-gestaoresidencial.git
   ```
2. Navegue até o diretório do projeto:
   ```sh
   cd erp-gestaoresidencial
   ```
3. Execute o servidor para iniciar a aplicação:
   ```sh
   ./mvnw spring-boot:run
   ```
4. Acesse `http://localhost:8080` no seu navegador.

## Tecnologias Utilizadas
- **Java**: Linguagem de programação principal.
- **Spring Boot**: Framework para criação de aplicações Java.
- **Thymeleaf**: Motor de templates para renderização de páginas HTML.
- **TypeScript**: Linguagem de programação para validação de formulários.
- **CSS**: Linguagem de estilo para estilização das páginas.

## Contribuição
1. Faça um fork do projeto.
2. Crie uma branch para sua feature (`git checkout -b feature/nova-feature`).
3. Commit suas mudanças (`git commit -m 'Adiciona nova feature'`).
4. Faça um push para a branch (`git push origin feature/nova-feature`).
5. Abra um Pull Request.

## Licença
Este projeto está licenciado sob a Licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.
