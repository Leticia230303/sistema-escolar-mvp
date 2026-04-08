<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Novo Aluno</title>
</head>
<body>

    <h1>Cadastrar aluno</h1>

    <% if (request.getAttribute("mensagemErro") != null) { %>
        <p style="color:red;">
            <%= request.getAttribute("mensagemErro") %>
        </p>
    <% } %>

    <form action="${pageContext.request.contextPath}/alunos" method="post">

        <label>Nome:</label><br/>
        <input type="text" name="nome"/><br/><br/>

        <label>Email:</label><br/>
        <input type="email" name="email"/><br/><br/>

        <label>Data de nascimento:</label><br/>
        <input type="date" name="dataNascimento"/><br/><br/>

        <label>Matrícula:</label><br/>
        <input type="text" name="matricula"/><br/><br/>

        <label>
            <input type="checkbox" name="ativo" checked="checked"/>
            Ativo
        </label><br/><br/>

        <button type="submit">Salvar</button>
    </form>

    <br/>
    <a href="${pageContext.request.contextPath}/alunos">
        Voltar para listagem
    </a>

</body>
</html>