# Calculadora Java
### Este é um projeto de exemplo de uma calculadora básica desenvolvida em Java. A aplicação é executada via linha de comando e realiza as quatro operações matemáticas principais: adição, subtração, multiplicação e divisão. Criado usando Java, Git e Docker.

[![My Skills](https://skillicons.dev/icons?i=java,git,docker&theme=light)](https://skillicons.dev)

#### Tecnologias Utilizadas:
- Java: Linguagem de programação principal.
- Git: Sistema de controle de versão.
- Docker: Ferramenta para empacotar e executar a aplicação em um contêiner.

#### Pré-requisitos
Para rodar este projeto, você precisa ter as seguintes ferramentas instaladas na sua máquina:

- [Java Development Kit](https://www.oracle.com/br/java/technologies/downloads/)
- [Docker](https://www.docker.com/)
- [Git](https://git-scm.com/downloads)

Como Rodar o Projeto
Você pode rodar a aplicação de duas maneiras: diretamente com o Java ou usando o Docker.

Opção 1: Rodar com Java
1.Clone o repositório:

```sh
git clone https://github.com/LuizCampedelli/my_first_jv_calc.git
cd my_first_jv_calc
```

2.Compile o código-fonte:
Navegue até a pasta src e compile o arquivo .java.

```sh
cd src
javac Calculadora.java
```
3.Execute a aplicação:
Agora, execute o arquivo compilado (.class).
```sh
java Calculadora
```

Opção 2: Rodar com Docker (Recomendado)
1.Usar o Docker garante que a aplicação rode de forma consistente, sem se preocupar com a versão do Java instalada na sua máquina.
```sh
git clone https://github.com/LuizCampedelli/my_first_jv_calc.git
cd my_first_jv_calc
```

2.Construa a imagem Docker:
No diretório raiz do projeto, execute o comando de build para criar a imagem Docker da aplicação.
```sh
docker build -t calculadora .
```
- O -t dá um nome à imagem (calculadora).

- O ponto (.) indica que o Dockerfile está no diretório atual.

3.Execute o contêiner:
Agora, execute a imagem para iniciar o contêiner.

```sh
docker run -it --rm calculadora
```
- O -it permite a interação com a aplicação via terminal.
- O --rm remove o contêiner automaticamente quando a execução termina.

### Contato:
- Desenvolvido por: Luiz Campedelli
- [GitHub](github.com/LuizCampedelli)
- [LinkedIn](https://www.linkedin.com/in/luiz-otavio-campedelli/)

### License

MIT
**Free Software, Hell Yeah!**
