FitTrack

O FitTrack é um sistema voltado ao acompanhamento, organização e controle de treinos físicos, desenvolvido com foco em qualidade de software, segurança, validação de requisitos e boa experiência do usuário.

A proposta do sistema é permitir que treinadores e atletas tenham uma plataforma mais organizada para criação de treinos, registro de execuções, acompanhamento de desempenho e controle da evolução dos exercícios ao longo do tempo.

Objetivo do Projeto

O objetivo principal do FitTrack é oferecer uma solução prática para o gerenciamento de treinos, permitindo que usuários acompanhem sua rotina de exercícios de forma simples, segura e eficiente.

Além da implementação das funcionalidades principais, o projeto também busca aplicar boas práticas de desenvolvimento, como validação de dados, segurança no armazenamento de senhas, arquitetura organizada, testes e controle de qualidade.

Funcionalidades Principais
Cadastro e autenticação de usuários;
Criação e gerenciamento de treinos;
Associação de exercícios a treinos;
Definição de séries, repetições e carga;
Registro de execução dos exercícios;
Validação de entradas inválidas, como cargas negativas ou valores não numéricos;
Acompanhamento da evolução do atleta;
Organização dos dados de treino por usuário;
Comunicação segura entre cliente e servidor;
Estrutura preparada para futuras melhorias e expansão do sistema.
Regras e Validações

O sistema foi pensado para evitar inconsistências durante o uso. Algumas validações importantes incluem:

Bloqueio de carga negativa;
Bloqueio de valores não numéricos em campos de carga;
Mensagens claras para o usuário em caso de erro;
Proteção de senhas utilizando hashing;
Separação adequada entre treino, exercício e item de treino;
Padronização da comunicação por meio de API REST.
Arquitetura do Sistema

O FitTrack segue uma arquitetura organizada em camadas, facilitando a manutenção, evolução e testes do projeto.

A estrutura do sistema pode ser organizada em:

Controller: responsável por receber as requisições da aplicação;
Service: responsável pelas regras de negócio;
Repository: responsável pela comunicação com o banco de dados;
Model/Entity: representação das entidades do sistema;
DTO: objetos utilizados para transferência de dados;
Security: camada responsável por autenticação e proteção dos dados.
Modelagem Principal

Entre as principais entidades do sistema, destacam-se:

Usuário: representa atletas, treinadores ou administradores;
Treino: representa um plano de treino criado para o usuário;
Exercício: representa os exercícios disponíveis no sistema;
ItemTreino: classe associativa entre Treino e Exercício, contendo informações como séries, repetições e carga;
Registro de Execução: responsável por armazenar o histórico de execução dos exercícios pelo atleta.

A criação da classe ItemTreino permite uma modelagem mais correta, pois um treino pode possuir vários exercícios, e cada exercício pode ter configurações específicas dentro de cada treino.

Segurança

O sistema considera boas práticas de segurança, como:

Armazenamento de senhas com hash utilizando BCrypt;
Comunicação segura via HTTPS;
Validação de dados recebidos pela API;
Separação de responsabilidades entre as camadas do sistema;
Proteção contra dados inválidos no registro de execução dos exercícios.
Qualidade de Software

O projeto também foi desenvolvido considerando práticas de Garantia da Qualidade, Verificação e Validação.

Entre os pontos considerados estão:

Revisão dos requisitos funcionais e não funcionais;
Correção de inconsistências na modelagem;
Padronização de código;
Uso de convenções como CamelCase e PascalCase;
Organização em padrão MVC;
Testes unitários;
Revisão por pares;
Controle de alterações por Merge Requests;
Validação de desempenho e responsividade.
Requisitos Não Funcionais

Alguns requisitos não funcionais considerados no projeto:

O dashboard deve carregar em até 2 segundos em uma rede 4G estável;
As senhas devem ser armazenadas de forma ilegível no banco de dados;
A comunicação deve ser criptografada;
A interface deve ser responsiva para diferentes tamanhos de tela;
O sistema deve apresentar mensagens claras em situações de erro.
Tecnologias Utilizadas

Ajuste esta parte conforme as tecnologias exatas usadas no seu projeto.

Java;
Spring Boot;
Spring Security;
Spring Data JPA;
API REST;
JSON;
BCrypt;
Banco de dados relacional, como MySQL ou PostgreSQL;
Maven;
Git e GitHub.
