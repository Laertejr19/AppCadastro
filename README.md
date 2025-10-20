# 📝 App Cadastro

Aplicativo Android simples desenvolvido em **Java + XML** no **Android Studio**, que permite ao usuário cadastrar informações pessoais e visualizá-las em uma lista.  
Projeto criado como parte dos estudos de **desenvolvimento mobile nativo** e para praticar manipulação de formulários e listas no Android.

---

## 🧠 Sobre o Projeto

O **App Cadastro** oferece uma interface onde o usuário pode inserir dados como nome, idade e e-mail, e ao clicar em um botão, esses dados são adicionados a uma lista exibida na tela.  
O objetivo é demonstrar como coletar entradas do usuário e exibir os dados dinamicamente em uma lista.

---

## 🛠️ Tecnologias Utilizadas

| Categoria         | Ferramenta                         |
|-------------------|------------------------------------|
| IDE               | Android Studio                     |
| Linguagem         | Java                               |
| Layouts           | XML                                |
| Versão mínima Android | API 21 (Android 5.0)             |
| Estrutura de UI   | ConstraintLayout / LinearLayout    |

---

## 📱 Estrutura do Projeto

```
app/
 ├── java/
 │    └── br/ulbra/appcadastro/
 │         └── MainActivity.java
 ├── res/
 │    ├── layout/
 │    │     └── activity_main.xml
 │    ├── drawable/
 │    │     └── (ícones ou imagens do app)
 │    └── values/
 │          └── strings.xml
 └── AndroidManifest.xml
```

---

## 🧩 Lógica de Cadastro

```java
EditText edtNome = findViewById(R.id.edtNome);
EditText edtIdade = findViewById(R.id.edtIdade);
EditText edtEmail = findViewById(R.id.edtEmail);
Button btnCadastrar = findViewById(R.id.btnCadastrar);
ListView listView = findViewById(R.id.listView);

btnCadastrar.setOnClickListener(v -> {
    String nome = edtNome.getText().toString();
    String idade = edtIdade.getText().toString();
    String email = edtEmail.getText().toString();
    if (!nome.isEmpty() && !idade.isEmpty() && !email.isEmpty()) {
        String cadastro = "Nome: " + nome + "\nIdade: " + idade + "\nE-mail: " + email;
        listaCadastros.add(cadastro);
        adapter.notifyDataSetChanged();
        edtNome.setText("");
        edtIdade.setText("");
        edtEmail.setText("");
    }
});
```

---

## 🏗️ Funcionalidades Implementadas

✅ Cadastro de informações pessoais (nome, idade, e-mail)  
✅ Exibição dos cadastros em uma lista  
✅ Interface simples e funcional  
✅ Código comentado para entendimento  

---

## 💡 Possíveis Melhorias

- Implementar funcionalidade para editar ou remover cadastros  
- Adicionar persistência de dados utilizando banco de dados local (SQLite)  
- Implementar validação de e-mail e idade  
- Criar categorias para os cadastros (ex: amigos, familiares, colegas de trabalho)  
- Adicionar suporte para diferentes idiomas (internacionalização)  

---

## 👩‍💻 Autor

**Nome:** *Laerte Ferraz da Silva Júnior*  
**Instituição:** *Curso Técnico em Informática – Escola Ulbra São Lucas*  
**Disciplina:** *Desenvolvimento Mobile Android*  
**Professor:** *Jeferson Leon*  

---

## 📚 Licença

Projeto desenvolvido para fins **educacionais**.  
Livre para uso e modificação, desde que mantidos os créditos ao autor.

---

> “A melhor forma de aprender é construindo. Então... bora codar!”
