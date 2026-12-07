import java.util.Locale;

public class Aluno {
    private String nome;
    private int idade;
    private float peso;
    private float altura;
    private String objetivo;

    public Aluno(String nome, int idade, float peso, float altura, String objetivo) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.objetivo = objetivo;
    }

    public String getNome() {
        return nome;
    }

    public void SetNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    private String escaparJson(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    public String toJson() {
        return String.format(
                Locale.US,
                "{\n" +
                        "  \"nome\": \"%s\",\n" +
                        "  \"idade\": %d,\n" +
                        "  \"peso\": %.2f,\n" +
                        "  \"altura\": %.2f,\n" +
                        "  \"objetivo\": \"%s\"\n" +
                        "}",
                escaparJson(nome),
                idade,
                peso,
                altura,
                escaparJson(objetivo));
    }
}

//Gustavo Cardoso Muniz e Izadora Santos Silva
