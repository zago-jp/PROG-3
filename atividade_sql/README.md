# Cadastro de livros com Java e MySQL

O [programa de console](Main.java) insere *Dom Casmurro* e *O Hobbit* e lista todos os livros da tabela. Cada execução acrescenta os dois registros. O acesso ao banco fica em [LivroDAO.java](LivroDAO.java), que usa JDBC e parâmetros no comando de inserção.

## Preparar o banco

1. Com o MySQL em execução, abra [Biblioteca.sql](Biblioteca.sql) em um cliente SQL e execute o script uma vez para criar a base `biblioteca` e a tabela `livro`.
2. Na sua cópia local de [Conexao.java](Conexao.java), confira os parâmetros de acesso. A URL do exemplo aponta para `localhost:3306/biblioteca`. Use as credenciais do seu banco de desenvolvimento apenas na cópia local.

## Compilar e executar

Use um JDK e abra um terminal na pasta `atividade_sql`. O driver MySQL Connector/J 9.6.0 está incluído nessa pasta.

No Windows:

```bat
javac -cp ".;mysql-connector-j-9.6.0.jar" *.java
java -cp ".;mysql-connector-j-9.6.0.jar" Main
```

No Linux ou macOS:

```bash
javac -cp ".:mysql-connector-j-9.6.0.jar" *.java
java -cp ".:mysql-connector-j-9.6.0.jar" Main
```

A saída começa com `=== LISTA DE LIVROS ===` após a inserção e a consulta concluírem.
