# Reconhecimento Facial Desktop - unip.br

Projeto desktop em Java com Swing, webcam, OpenCV/JavaCV e SQLite para cadastro de usuários com rosto e identificação automática por reconhecimento facial para a organização unip.br.

## O que mudou
Esta versão não depende mais de MySQL. O sistema agora usa SQLite, que é um banco embarcado em arquivo local. Isso facilita rodar em outras máquinas e futuramente gerar um executável com o banco já junto da aplicação. [web:158][web:166]

## Banco de dados
O banco agora é criado automaticamente no arquivo:
- `data/unipbr-face.db`

Não é necessário instalar MySQL, criar usuário, configurar senha ou subir serviço de banco. O SQLite funciona diretamente por JDBC em um arquivo local. [web:158][web:170]

## Estrutura gerada automaticamente
Ao iniciar a aplicação, o sistema cria se não existirem:
- pasta `data/`
- pasta `data/faces/`
- arquivo `data/unipbr-face.db`
- tabelas `usuarios`, `faces_cadastradas` e `acessos_reconhecimento`

## Requisitos para rodar na sua máquina
Você só precisa ter:
- Java instalado
- Maven instalado
- Webcam disponível

Você não precisa mais instalar MySQL. [web:158][web:166]

## Como executar
```bash
mvn clean compile exec:java
```

## O que você precisa mudar na sua máquina
1. Remover a dependência mental do MySQL: ele não será mais usado por este projeto. [web:158]
2. Atualizar o projeto com esta nova versão. [web:167]
3. Rodar normalmente com Maven. [web:164]
4. Verificar se a pasta `data/` foi criada ao lado do projeto. [web:166]

## Fluxo de uso
1. Digite o nome do usuário.
2. Clique em `Cadastrar usuário`.
3. Selecione o usuário na lista.
4. Clique em `Abrir webcam`.
5. Clique em `Capturar rostos`.
6. Clique em `Treinar modelo`.
7. Clique em `Reconhecer usuário`.
8. Se quiser, clique em `Excluir usuário`.

## Arquivos importantes
- Banco: `data/unipbr-face.db`
- Faces capturadas: `data/faces/`
- Modelo treinado: `data/lbph-model.yml`

## Próximo passo
Depois de validar esta versão com SQLite, o próximo passo ideal é gerar um `.exe` com `jpackage`, empacotando a runtime do Java junto com a aplicação. [web:145][web:150][web:169]
