<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="br.com.escola.modelo.Aluno" %>
<html>
<head>
    <title>Lista de Alunos</title>
</head>
<body>

  <h1>Alunos cadastrados</h1>
    <a href="${pageContext.request.contextPath}/alunos?acao=novo">Novo aluno</a>
    <br/><br/>
    <table border="1" cellpadding="6" cellspacing="0">
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Email</th>
            <th>Data de nascimento</th>
            <th>Matrícula</th>
            <th>Ativo</th>
        </tr>
        <%
        List<Aluno> alunos = (List<Aluno>) request.getAttribute("alunos");
        if (alunos != null) {
        for (Aluno aluno : alunos) {
        %>
        <tr>
        	 <td><%= aluno.getId() %></td>
            <td><%= aluno.getNome() %></td>
            <td><%= aluno.getEmail() %></td>
            <td><%= aluno.getDataNascimento() %></td>
            <td><%= aluno.getMatricula() %></td>
            <td><%= aluno.getAtivo() ? "Sim" : "Não" %></td>
        </tr>
        <%
                }
            }
        %>
    </table>
</body>
</html>