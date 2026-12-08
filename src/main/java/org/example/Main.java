package org.example; // diz qual pasta a classe está

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner entrada = new Scanner(System.in);
        Connection conexao = Conexao.conectar();


        System.out.println("Digite sua senha:");
        String senha = entrada.nextLine(); //

        // prepara a pergunta ao banco
        PreparedStatement busca = conexao.prepareStatement(
                "SELECT * FROM usuarios WHERE usuario = 'admin' AND senha = ?");
                busca.setString(1, senha);
                ResultSet resultado = busca.executeQuery(); // faz a pergunta e guarda a resposta

            if (resultado.next()) {
                System.out.println("Senha correta! Digite a nova senha:");
                String novasenha = entrada.nextLine();

                PreparedStatement troca = conexao.prepareStatement(
                        "UPDATE usuarios SET senha = ? WHERE usuario = 'admin'");

                troca.setString(1, novasenha);
                troca.executeUpdate(); // salva a mudança no banco


                System.out.println("Senha alterada!");
            } else {
                System.out.println("Senha incorreta!");
            }

          conexao.close();
    }
}






