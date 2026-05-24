# unipbr-face-recognition-desktop

Sistema desktop de reconhecimento facial desenvolvido em Java com o objetivo de realizar o cadastro e a identificação de usuários por biometria facial, utilizando captura por webcam e armazenamento local em banco de dados SQLite.

## Descrição

Este projeto foi desenvolvido como uma aplicação desktop para demonstrar o uso de técnicas de visão computacional e autenticação biométrica em um sistema de controle de acesso. A aplicação permite cadastrar usuários, capturar imagens faciais, treinar um modelo de reconhecimento e identificar automaticamente o usuário por meio da câmera do computador.

A proposta do sistema é simular um cenário de autenticação biométrica em que apenas usuários previamente cadastrados podem ser reconhecidos pela aplicação. O projeto também serve como estudo prático de integração entre interface gráfica, banco de dados embarcado, processamento de imagem e reconhecimento facial em ambiente Java. [web:314][web:321]

## Objetivo

O objetivo principal deste projeto é implementar um sistema de reconhecimento facial em ambiente desktop, integrando:

- cadastro de usuários;
- captura de imagens faciais;
- treinamento de modelo de reconhecimento;
- identificação de usuários pela webcam;
- armazenamento local dos dados da aplicação.

Além disso, o sistema busca demonstrar a viabilidade do uso de biometria facial como mecanismo de autenticação em aplicações computacionais. [web:314][web:322]

## Funcionalidades

- Cadastro de usuários pelo nome.
- Listagem de usuários cadastrados.
- Exclusão de usuários.
- Captura de múltiplas imagens faciais por usuário.
- Treinamento do modelo de reconhecimento facial.
- Reconhecimento facial em tempo real por webcam.
- Armazenamento local do banco de dados e dos arquivos do modelo.

## Tecnologias utilizadas

O projeto foi desenvolvido com as seguintes tecnologias e bibliotecas:

- **Java**: linguagem principal da aplicação.
- **Swing**: construção da interface gráfica desktop.
- **Maven**: gerenciamento de dependências e automação de build. [web:318][web:322]
- **SQLite**: banco de dados embarcado para persistência local dos dados. [web:314][web:321]
- **OpenCV / JavaCV**: captura, processamento de imagem e reconhecimento facial.
- **FlatLaf**: biblioteca utilizada para melhorar a aparência visual da interface Swing.

## Estrutura geral do sistema

A aplicação está organizada em camadas para separar responsabilidades entre interface, regras de negócio e persistência de dados.

```text
src/main/java/br/gov/mma/facerec
├── config      -> configurações gerais da aplicação
├── db          -> conexão e inicialização do banco de dados
├── model       -> classes de modelo
├── repo        -> acesso aos dados
├── service     -> regras de negócio
├── ui          -> interface gráfica
└── util        -> classes utilitárias
```

## Banco de dados

O sistema utiliza SQLite como banco de dados embarcado. Essa escolha permite que a aplicação funcione localmente sem necessidade de instalação e configuração de um servidor de banco, o que facilita a execução e a portabilidade do projeto. [web:314][web:322]

Os dados gerados pela aplicação são armazenados localmente, incluindo:
- arquivo de banco de dados;
- imagens faciais capturadas;
- arquivo do modelo treinado.

## Requisitos para execução

Para executar o projeto, é necessário ter instalado:

- Java
- Maven
- Webcam disponível no computador

Também é necessário permitir o acesso da aplicação à câmera, caso o sistema operacional solicite autorização.

## Como executar

Após clonar o repositório, execute o comando abaixo na raiz do projeto:

```bash
mvn clean compile exec:java
```

## Fluxo de uso da aplicação

1. Informar o nome do usuário.
2. Cadastrar o usuário no sistema.
3. Selecionar o usuário desejado.
4. Abrir a webcam.
5. Capturar as imagens faciais.
6. Treinar o modelo de reconhecimento.
7. Executar o reconhecimento facial.

## Finalidade acadêmica

Este projeto possui finalidade acadêmica e demonstrativa, com foco no estudo de autenticação biométrica, visão computacional e desenvolvimento de aplicações desktop em Java. Sua implementação busca integrar conceitos de banco de dados, programação orientada a objetos, interface gráfica e processamento de imagens em um único sistema. [web:314][web:322]
