package com.example.appcadastro;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.example.appcadastro.R;
import java.util.ArrayList;

public class Listagem {

    private MainActivity act;
    private int index = 0;

    private TextView txtNome, txtTelefone, txtEndereco, txtStatus;
    private Button btnAnterior, btnProximo, btnFechar;

    public Listagem(MainActivity act) {
        this.act = act;
    }

    public void carregarTela() {
        ArrayList<Registro> registros = act.getRegistros();
        if (registros.isEmpty()) {
            new AlertDialog.Builder(act)
                    .setTitle("Aviso")
                    .setMessage("Não há registros cadastrados.")
                    .setNeutralButton("OK", null)
                    .show();
            return;
        }

        act.setContentView(R.layout.listagem);

        txtNome = act.findViewById(R.id.txtnome);
        txtTelefone = act.findViewById(R.id.txttelefone);
        txtEndereco = act.findViewById(R.id.txtendereco);
        txtStatus = act.findViewById(R.id.txtstatus);

        btnAnterior = act.findViewById(R.id.btanterior);
        btnProximo = act.findViewById(R.id.btproximo);
        btnFechar = act.findViewById(R.id.btfechar);

        atualizarCampos();

        btnAnterior.setOnClickListener(v -> {
            if (index > 0) {
                index--;
                atualizarCampos();
            }
        });

        btnProximo.setOnClickListener(v -> {
            if (index < registros.size() - 1) {
                index++;
                atualizarCampos();
            }
        });

        btnFechar.setOnClickListener(v -> act.recreate());
    }

    private void atualizarCampos() {
        Registro r = act.getRegistros().get(index);
        txtNome.setText("Nome: " + r.getNome());
        txtTelefone.setText("Telefone: " + r.getTelefone());
        txtEndereco.setText("Endereço: " + r.getEndereco());
        txtStatus.setText("Registro: " + (index + 1) + "/" + act.getRegistros().size());
    }
}