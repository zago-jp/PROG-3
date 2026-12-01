# Cadastro de livros com Java e MySQL

O [programa de console](Main.java) insere *Dom Casmurro* e *O Hobbit* e lista todos os livros da tabela. Cada execução acrescenta os dois registros. O acesso ao banco fica em [LivroDAO.java](LivroDAO.java), que usa JDBC e parâmetros no comando de inserção.

## Preparar o banco

1. Com o MySQL em execução, abra [Biblioteca.sql](Biblioteca.sql) em um cliente SQL e execute o script uma vez para criar a base `biblioteca` e a tabela `livro`.
2. Configure o usuário e a senha no terminal que executará a aplicação. A URL padrão é `jdbc:mysql://localhost:3306/biblioteca`. Para usar outro servidor, defina também `BIBLIOTECA_DB_URL`.

No PowerShell, leia as credenciais na janela de autenticação:

```powershell
$credencial = Get-Credential -Message 'Conta do MySQL local'
$env:BIBLIOTECA_DB_USER = $credencial.UserName
$env:BIBLIOTECA_DB_PASSWORD = $credencial.GetNetworkCredential().Password
```

No Bash de Linux ou macOS:

```bash
read -r -p 'Usuário do MySQL: ' BIBLIOTECA_DB_USER
read -r -s -p 'Senha do MySQL: ' BIBLIOTECA_DB_PASSWORD
echo
export BIBLIOTECA_DB_USER BIBLIOTECA_DB_PASSWORD
```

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
