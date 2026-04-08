package br.com.escola.persistencia;

import br.com.escola.modelo.Aluno;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepositorio {

    private final ConexaoBanco conexaoBanco = new ConexaoBanco();

    public void salvar(Aluno aluno) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO aluno (nome, email, data_nascimento, matricula, ativo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = conexaoBanco.abrirConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, aluno.getNome());
            comando.setString(2, aluno.getEmail());

            if (aluno.getDataNascimento() != null) {
                comando.setDate(3, Date.valueOf(aluno.getDataNascimento()));
            } else {
                comando.setDate(3, null);
            }

            comando.setString(4, aluno.getMatricula());
            comando.setBoolean(5, aluno.getAtivo() != null ? aluno.getAtivo() : true);

            comando.executeUpdate();
        }
    }

    public List<Aluno> listarTodos() throws SQLException, ClassNotFoundException {
        String sql = "SELECT id, nome, email, data_nascimento, matricula, ativo FROM aluno ORDER BY nome";
        List<Aluno> alunos = new ArrayList<>();

        try (Connection conexao = conexaoBanco.abrirConexao();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                Aluno aluno = new Aluno();

                aluno.setId(resultado.getInt("id"));
                aluno.setNome(resultado.getString("nome"));
                aluno.setEmail(resultado.getString("email"));

                Date data = resultado.getDate("data_nascimento");
                if (data != null) {
                    aluno.setDataNascimento(data.toLocalDate());
                }

                aluno.setMatricula(resultado.getString("matricula"));
                aluno.setAtivo(resultado.getBoolean("ativo"));

                alunos.add(aluno);
            }
        }

        return alunos;
    }
}
