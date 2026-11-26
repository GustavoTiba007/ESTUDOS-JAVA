<h1 align="center">☕ ESTUDOS JAVA</h1>

<p align="center">
  Registro do meu aprendizado em Java, aula por aula: código, exercícios e anotações.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25%2B-orange?logo=openjdk&logoColor=white" alt="Java 25+">
  <img src="https://img.shields.io/badge/IDE-IntelliJ%20IDEA-000000?logo=intellijidea&logoColor=white" alt="IntelliJ IDEA">
  <img src="https://img.shields.io/badge/M%C3%B3dulo-Iniciante-blue" alt="Módulo Iniciante">
  <img src="https://img.shields.io/badge/status-em%20andamento-yellow" alt="Em andamento">
</p>

---

## 📌 Sobre

Este repositório guarda os materiais do curso **Java10x**, começando pelo **módulo Iniciante**.
Os exercícios usam o universo de **Naruto** e outros animes como tema (ninjas, missões, ranks), o que deixa a lógica mais fácil de visualizar.

Cada aula tem um arquivo `.java` próprio dentro de `src/`, separado por assunto.

## 🗂️ Estrutura

```
ESTUDOS-JAVA/
├── Material de Apoio.odt        # anotações escritas durante as aulas
├── scripts/                     # verificador de dados sensíveis (roda antes de cada commit)
└── src/
    ├── TiposDeDados/            # aulas 1 e 2
    ├── Condicoes/               # aulas 3 a 7
    ├── Arrays/                  # aula 8
    └── Desafios/                # exercícios práticos
```

## 📚 Aulas

| # | Aula | Conceitos | Código |
|:-:|------|-----------|--------|
| 1 | Dados primitivos e o erro de 50 milhões | `int`, `double`, `char`, `boolean`, `long` e por que escolher o tipo certo importa | [DadosPrimitivos.java](src/TiposDeDados/DadosPrimitivos.java) |
| 2 | Dados não primitivos e métodos | `String` e seus métodos (`toUpperCase()`); diferença entre tipos primitivos e objetos | [DadosNaoPrimitivos.java](src/TiposDeDados/DadosNaoPrimitivos.java) |
| 3 | Condicionais: lógica para o Narutinho | `if`, `else if`, `else`, operadores lógicos `&&` e de comparação | [IfEEslse.java](src/Condicoes/IfEEslse.java) |
| 4 | Scanner e validação de dados | Ler dados do usuário com `Scanner`, `nextLine()`, `nextInt()`, `nextDouble()` e fechar com `close()` | [ScannerDoUsuario.java](src/Condicoes/ScannerDoUsuario.java) |
| 5 | Switch case e tratamento de dados | `switch`, `case`, `break` e `default` num menu de animes | [SwitchCase.java](src/Condicoes/SwitchCase.java) |
| 6 | Ternários: diminuindo código | Operador `condição ? verdadeiro : falso` no lugar de um `if/else` simples | [Ternarios.java](src/Condicoes/Ternarios.java) |
| 7 | Laços de repetição | `while` e `for`, contadores e condição de parada | [LacosDeRepeticao.java](src/Condicoes/LacosDeRepeticao.java) |
| 8 | Arrays | Declarar arrays de tamanho fixo, atribuir e ler posições por índice | [Array.java](src/Arrays/Array.java) |

## 🥷 Desafios

| Desafio | O que pratica | Código |
|---------|---------------|--------|
| **01 – Ficha de ninjas** | Variáveis de vários tipos (`String`, `int`, `char`, `boolean`) e saída formatada com `System.out.println` | [Desafio01.java](src/Desafios/Desafio01.java) |
| **02 – Menu de cadastro de ninjas** | Junta tudo: `Scanner`, `while`, `switch`, `if/else`, array e `for` num menu para cadastrar e listar ninjas | [Desafio02.java](src/Desafios/Desafio02.java) |

## 📝 Anotações rápidas

<details>
<summary><b>Atalho do IntelliJ</b></summary>

`psvm` + Tab gera `public static void main(String[] args)`.
</details>

<details>
<summary><b>Primitivo x não primitivo</b></summary>

Tipos primitivos (`int`, `double`, `char`, `boolean`...) guardam só o valor.
Tipos não primitivos, como `String`, são objetos e têm métodos (`nome.toUpperCase()`).
</details>

<details>
<summary><b>Scanner</b></summary>

```java
Scanner sc = new Scanner(System.in);
String nome = sc.nextLine();
sc.close(); // sempre fechar no final
```
</details>

<details>
<summary><b>Switch</b></summary>

```java
switch (opcao) {
    case 1:
        // faz algo
        break;
    default:
        // nenhum caso foi atendido
}
```
</details>

<details>
<summary><b>Ternário</b></summary>

```java
String resultado = (missoes >= 10) ? "Pode virar CHUNIN" : "Ainda não";
```
</details>

As anotações completas estão em [`Material de Apoio.odt`](Material%20de%20Apoio.odt).

## ▶️ Como rodar

1. Instale o **JDK 25** ou mais novo. Alguns arquivos usam `static void main()` sem `String[] args`, recurso que só existe a partir do Java 25.
2. Clone o repositório e abra a pasta no **IntelliJ IDEA**.
3. Abra qualquer arquivo dentro de `src/` e clique em ▶ **Run**.

## 🚀 Próximos passos

- [ ] Módulo Iniciante *(em andamento)*
- [ ] Orientação a Objetos
- [ ] Coleções
- [ ] Projetos maiores

---

<p align="center">Feito por <a href="https://github.com/GustavoTiba007">Gustavo Tiba</a> 🥷</p>
