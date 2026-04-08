package br.com.escola.servlet;

import br.com.escola.modelo.Aluno;
import br.com.escola.servico.AlunoServico;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/alunos")
public class AlunoServlet extends HttpServlet {

    private final AlunoServico alunoServico = new AlunoServico();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String acao = req.getParameter("acao");

        if ("novo".equals(acao)) {
            req.getRequestDispatcher("/aluno-form.jsp").forward(req, resp);
            return;
        }

        try {
            List<Aluno> alunos = alunoServico.listarTodos();
            req.setAttribute("alunos", alunos);
            req.getRequestDispatcher("/aluno-lista.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Erro ao listar alunos.", e);
        } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Aluno aluno = new Aluno();

        aluno.setNome(req.getParameter("nome"));
        aluno.setEmail(req.getParameter("email"));
        aluno.setMatricula(req.getParameter("matricula"));

        String data = req.getParameter("dataNascimento");
        if (data != null && !data.isEmpty()) {
            aluno.setDataNascimento(LocalDate.parse(data));
        }

        aluno.setAtivo(req.getParameter("ativo") != null);

        try {
            alunoServico.salvar(aluno);
            resp.sendRedirect(req.getContextPath() + "/alunos");
        } catch (IllegalArgumentException e) {
            req.setAttribute("mensagemErro", e.getMessage());
            req.getRequestDispatcher("/aluno-form.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Erro ao salvar aluno.", e);
        } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}