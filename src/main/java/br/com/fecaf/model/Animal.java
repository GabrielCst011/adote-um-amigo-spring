package br.com.fecaf.model;

public class Animal {
    private long id;
    private String nome, idade, raca, cor, sexo, porte, url_imagem, vacinas_dose;
    private boolean castrado;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIdade() {
        return idade;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public boolean isCastrado() {
        return castrado;
    }

    public void setCastrado(boolean castrado) {
        this.castrado = castrado;
    }

    public String getUrl_imagem() {
        return url_imagem;
    }

    public void setUrl_imagem(String url_imagem) {
        this.url_imagem = url_imagem;
    }

    public String getVacinas_dose() {
        return vacinas_dose;
    }

    public void setVacinas_dose(String vacinas_dose) {
        this.vacinas_dose = vacinas_dose;
    }

    @Override
    public String toString() {
        return "🐾 Animal {" +
                "\n  ID: " + id +
                "\n  Nome: '" + nome + '\'' +
                "\n  Idade: " + idade +
                "\n  Raça: '" + raca + '\'' +
                "\n  Cor: '" + cor + '\'' +
                "\n  Sexo: " + sexo +
                "\n  Porte: " + porte +
                "\n  Castrado: " + (castrado ? "Sim ✓" : "Não ✗") +
                "\n  Vacinas: " + vacinas_dose +
                "\n  URL: " + url_imagem +
                "\n}";
    }
}
