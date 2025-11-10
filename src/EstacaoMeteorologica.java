import java.util.ArrayList;
import java.util.List;

public class EstacaoMeteorologica implements Subject {
    private List<Observer> observadores;
    private double temperatura;

    public EstacaoMeteorologica() {
        this.observadores = new ArrayList<>();
    }

    @Override
    public void adicionarObservador(Observer observer) {
        observadores.add(observer);
    }

    @Override
    public void removerObservador(Observer observer) {
        observadores.remove(observer);
    }

    @Override
    public void notificarObservadores() {
        for (Observer observer : observadores) {
            observer.update(temperatura);
        }
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
        System.out.println("[Estação] Temperatura atualizada para: " + temperatura + "°C");
        notificarObservadores();
    }

    public double getTemperatura() {
        return temperatura;
    }
}