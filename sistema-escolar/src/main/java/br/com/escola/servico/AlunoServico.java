package br.com.escola.servico;

import br.com.escola.modelo.Aluno;
import br.com.escola.persistencia.AlunoRepositorio;

import java.sql.SQLException;
import java.util.List;

public class AlunoServico {

    private final AlunoRepositorio alunoRepositorio = new AlunoRepositorio();

    public void salvar(Aluno aluno) throws SQLException, ClassNotFoundException {

        if (aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do aluno é obrigatório.");
        }

        if (aluno.getEmail() == null || aluno.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("O email do aluno é obrigatório.");
        }

        if (aluno.getMatricula() == null || aluno.getMatricula().trim().isEmpty()) {
            throw new IllegalArgumentException("A matrícula do aluno é obrigatória.");
        }

        if (aluno.getAtivo() == null) {
            aluno.setAtivo(true);
        }

        alunoRepositorio.salvar(aluno);
    }

    public List<Aluno> listarTodos() throws SQLException, ClassNotFoundException {
        return alunoRepositorio.listarTodos();
    }
}
