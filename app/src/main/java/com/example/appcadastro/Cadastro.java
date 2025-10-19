package com.example.appcadastro;

import android.app.AlertDialog;
import android.widget.Button;
import android.widget.EditText;
import com.example.appcadastro.MainActivity;
import com.example.appcadastro.R;
import com.example.appcadastro.Registro;


public class Cadastro {

    private MainActivity act;
    private EditText edNome, edTelefone, edEndereco;
    private Button btnCadastrar, btnCancelar;

    public Cadastro(MainActivity act) {
        this.act = act;
    }

    public void carregarTela() {
        act.setContentView(R.layout.cadastro);

        edNome = act.findViewById(R.id.ednome);
        edTelefone = act.findViewById(R.id.edtelefone);
        edEndereco = act.findViewById(R.id.edendereco);
        btnCadastrar = act.findViewById(R.id.btcadastrar);
        btnCancelar = act.findViewById(R.id.btcancelar_cadastro);

        btnCadastrar.setOnClickListener(view -> {
            AlertDialog.Builder dialog = new AlertDialog.Builder(act);
            dialog.setTitle("Aviso")
                    .setMessage("Cadastrar usuário?")
                    .setNegativeButton("Não", null)
                    .setPositiveButton("Sim", (d, w) -> {
                        String nome = edNome.getText().toString();
                        String telefone = edTelefone.getText().toString();
                        String endereco = edEndereco.getText().toString();

                        act.adicionarRegistro(new com.example.appcadastro.Registro(nome, endereco, telefone));
                        act.exibirMensagem("Cadastro efetuado!");
                        act.recreate();
                    }).show();
        });

        btnCancelar.setOnClickListener(view -> act.recreate());
    }
}