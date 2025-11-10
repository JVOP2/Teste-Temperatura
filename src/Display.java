public class Display implements Observer {
    private String nome;

    public Display(String nome) {
        this.nome = nome;
    }

    @Override
    public void update(double temperatura) {
        System.out.println(nome + " exibindo nova temperatura: " + temperatura + "°C");
    }

    public String getNome() {
        return nome;
    }
}