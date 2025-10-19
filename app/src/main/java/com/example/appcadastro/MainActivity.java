package com.example.appcadastro;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Lista de registros
    private ArrayList<Registro> registros;

    // Telas
    private Principal telaPrincipal;
    private Cadastro telaCadastro;
    private Listagem telaListagem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inicializa lista de registros
        registros = new ArrayList<>();

        // Inicializa a tela principal primeiro

        telaPrincipal = new Principal(this);
        telaCadastro = new Cadastro(this);
        telaListagem = new Listagem(this);

        // Conecta as telas à tela principal
        telaPrincipal.setCadastro(telaCadastro);
        telaPrincipal.setListagem(telaListagem);

        // Carrega a tela principal
        telaPrincipal.carregarTela(); // atenção ao "C" maiúsculo conforme sua classe
    }

    // Método para acessar registros
    public ArrayList<Registro> getRegistros() {
        return registros;
    }

    // Método para adicionar registro
    public void adicionarRegistro(Registro r) {
        registros.add(r);
    }

    // Método para exibir mensagens de alerta
    public void exibirMensagem(String msg) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Aviso");
        builder.setMessage(msg);
        builder.setNeutralButton("OK", null);
        builder.show();
    }
}