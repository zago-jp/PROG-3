# Programação III · Java

Exercícios e projetos em Java desenvolvidos na disciplina de Programação III.

| Projeto | Conteúdo |
| --- | --- |
| [Cadastro de livros](atividade_sql/) | Aplicação de console com Java, JDBC e MySQL. Veja o [guia de execução](atividade_sql/README.md) |
| [Simulação de combate](src/) | Classes de personagens, inimigos e cenários de combate em Java |
| [Aula 1](aula_01/) e [Aula 2](aula_2/) | Exercícios introdutórios |
| [Aula 3](aula_3/), [Aula 4](aula_4/), [Aula 5](aula_5/), [Aula 6](aula_6/) e [Aula 7](aula_7/) | Exercícios organizados por aula |

## Executar a simulação de combate

No Windows, instale o JDK e o GNU Make. Use o Prompt de Comando para executar o [Makefile](src/Makefile) a partir da raiz do repositório.

```bat
cd src
make test1
make test2
```

`test1` executa o cenário de uma classe de personagem, e `test2` executa o combate contra o Rei Demônio. Ambos compilam o projeto antes de rodar.

Com JDK 17 e Maven, a execução insere dois livros e exibe a lista da tabela. Os comandos de configuração e compilação estão no [guia do cadastro](atividade_sql/README.md).
