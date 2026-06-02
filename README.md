# Sistema de Auditoria SMT Orientado a Objetos 

# Desenvolvimento 
Projeto desenvolvido pelas alunas da Escola Superior de Tecnologia, da disciplina de Programação orientada à máquinas virtuais do professor doutor Fábio Cardoso.

Alunas: Annyele Barbosa de Castro (2215300009)
        Núbia Fernandes Serique (2215300045)
        Iasmim de Sousa Araújo (1815300035)

# Sobre o Projeto
Este sistema em Java foi desenvolvido para o controle e registro de inspeções de qualidade em uma linha de produção SMT (Surface Mount Technology). O objetivo principal do projeto é aplicar os pilares da Programação Orientada a Objetos (POO) em uma simulação de um ambiente industrial, garantindo um código limpo, escalável e de fácil manutenção.

O grande diferencial deste sistema é a geração automatizada de um *dashboard* de indicadores em HTML puro, sem a necessidade de bibliotecas externas.

# Arquitetura e Pilares da POO
O projeto traduz componentes de uma fábrica real para classes no Java, aplicando:
* **Abstração e Encapsulamento:** Proteção da integridade dos dados da produção através de atributos privados e métodos *Getters*.
* **Herança:** Especialização de testes com `AuditoriaVisual` e `AuditoriaFuncional`.
* **Polimorfismo:** Comportamento dinâmico do método `realizarAuditoria()` dependendo do tipo de placa inspecionada.
* **Design Patterns:** Implementação do padrão **Factory Method** (`AuditoriaFactory`) para criação desacoplada de novas inspeções.

# Como Executar
1. Clone este repositório em sua máquina local.
2. Abra o projeto em sua IDE de preferência (recomendado: VS Code com Extension Pack for Java).
3. Execute o arquivo `Main.java`.
4. O sistema irá compilar os dados e gerar um arquivo chamado `dashboard_qualidade.html` na raiz do projeto.
5. Abra este arquivo HTML em qualquer navegador web para visualizar o painel de resultados.

# Tecnologias Utilizadas
* **Linguagem:** Java
* **Conceitos:** Programação Orientada a Objetos (POO), Manipulação de Arquivos (I/O)
* **Saída de Dados:** HTML dinâmico