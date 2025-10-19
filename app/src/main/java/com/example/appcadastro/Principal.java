package com.example.appcadastro;

import android.widget.Button;
import com.example.appcadastro.MainActivity;
import com.example.appcadastro.R;

public class Principal {

    private MainActivity act;
    private Cadastro telaCadastro;
    private Listagem telaListagem;

    private Button btnCadastrar, btnListar;

    public Principal(MainActivity act) {
        this.act = act;
    }

    public void carregarTela() {
        act.setContentView(R.layout.principal);

        btnCadastrar = act.findViewById(R.id.btcadastrar_usuario);
        btnListar = act.findViewById(R.id.bt_listar_usuarios_cadastrados);

        btnCadastrar.setOnClickListener(v -> {
            if (telaCadastro != null) telaCadastro.carregarTela();
        });

        btnListar.setOnClickListener(v -> {
            if (telaListagem != null) telaListagem.carregarTela();
        });
    }

    public void setCadastro(Cadastro cadastro) {
        this.telaCadastro = cadastro;
    }

    public void setListagem(Listagem listagem) {
        this.telaListagem = listagem;
    }
}