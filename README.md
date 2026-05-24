# unipbr-face-recognition-desktop

Sistema desktop de reconhecimento facial desenvolvido em Java para cadastro, captura e identificação de usuários por meio de webcam, com armazenamento local de dados e interface gráfica. 
​

## Descrição

Este projeto foi desenvolvido como uma aplicação desktop para demonstrar o uso de técnicas de visão computacional e autenticação biométrica em um sistema de controle de acesso. A aplicação permite cadastrar usuários, capturar imagens faciais, treinar um modelo de reconhecimento e identificar automaticamente o usuário por meio da câmera do computador.

A proposta do sistema é simular um cenário de autenticação biométrica em que apenas usuários previamente cadastrados podem ser reconhecidos pela aplicação. O projeto também serve como estudo prático de integração entre interface gráfica, banco de dados embarcado, processamento de imagem e reconhecimento facial em ambiente Java.

A aplicação permite cadastrar usuários, capturar imagens faciais pela webcam, treinar o reconhecimento facial e identificar automaticamente um usuário cadastrado. O empacotamento com app-image gera uma estrutura com executável, aplicação e runtime, que devem ser mantidos juntos para que o programa funcione corretamente. 

## Objetivo

O objetivo principal deste projeto é implementar um sistema de reconhecimento facial em ambiente desktop, integrando:

- cadastro de usuários;
- captura de imagens faciais;
- treinamento de modelo de reconhecimento;
- identificação de usuários pela webcam;
- armazenamento local dos dados da aplicação.

Além disso, o sistema busca demonstrar a viabilidade do uso de biometria facial como mecanismo de autenticação em aplicações computacionais.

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

O sistema utiliza SQLite como banco de dados embarcado. Essa escolha permite que a aplicação funcione localmente sem necessidade de instalação e configuração de um servidor de banco, o que facilita a execução e a portabilidade do projeto.

Os dados gerados pela aplicação são armazenados localmente, incluindo:
- arquivo de banco de dados;
- imagens faciais capturadas;
- arquivo do modelo treinado.

## Requisitos para execução (Apenas Windows)

Link do download: https://drive.google.com/file/d/14V760_sOgz4FxuEY8TdV1OcvtFk4tFtY/view?usp=sharing

Tutorial de uso
1. Baixe o arquivo
Baixe o pacote disponibilizado no link acima. 

2. Extraia o conteúdo
Extraia o .zip para uma pasta no computador, por exemplo na área de trabalho. Não execute o programa diretamente de dentro do arquivo compactado. 
​

3. Verifique a estrutura
Após extrair, a pasta deve conter pelo menos estes itens:

text
FaceRecognitionDesktop/
├── app/
├── runtime/
└── FaceRecognitionDesktop.exe
O executável precisa permanecer junto com as pastas app e runtime, porque a imagem gerada pelo jpackage usa essa estrutura para localizar os arquivos da aplicação e o runtime Java embutido. 

4. Abra o sistema
Dê dois cliques em FaceRecognitionDesktop.exe. Se o Windows exibir um aviso de segurança, confirme a execução do aplicativo.

5. Cadastre um usuário
Ao abrir o sistema, informe o nome do usuário no campo de cadastro e confirme a operação. O sistema foi pensado para trabalhar com um cadastro simples antes da etapa de captura facial.

6. Abra a webcam
Use o botão da interface destinado à abertura da câmera. A webcam precisa estar conectada e liberada no Windows para que a aplicação consiga capturar imagem corretamente.

7. Capture as imagens faciais
Com o usuário selecionado, faça a captura das amostras faciais. Essas imagens serão usadas pelo sistema para associar o rosto ao cadastro e permitir o reconhecimento posterior.

8. Treine o reconhecimento
Depois de capturar as imagens, execute a opção de treinamento do modelo. Essa etapa é necessária para que o sistema processe as amostras cadastradas antes da identificação. 

9. Faça o reconhecimento
Após o treinamento, utilize a opção de reconhecimento facial para identificar o usuário diante da webcam. O sistema compara a imagem capturada com os dados previamente cadastrados.

10. Exclua um usuário, se necessário
Caso queira remover um cadastro, use a funcionalidade de exclusão disponível na interface. Depois disso, pode ser necessário refazer o treinamento dependendo de como o projeto estiver estruturado.

## Finalidade acadêmica

Este projeto possui finalidade acadêmica e demonstrativa, com foco no estudo de autenticação biométrica, visão computacional e desenvolvimento de aplicações desktop em Java. Sua implementação busca integrar conceitos de banco de dados, programação orientada a objetos, interface gráfica e processamento de imagens em um único sistema. [web:314][web:322]
