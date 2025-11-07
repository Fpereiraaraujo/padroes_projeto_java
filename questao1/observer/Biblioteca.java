package observer;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Observador> observadores = new ArrayList<>();

    public void adicionarObservador(Observador o) {
        observadores.add(o);
    }

    public void removerObservador(Observador o) {
        observadores.remove(o);
    }

    public void notificarObservadores(String mensagem) {
        for (Observador o : observadores) {
            o.atualizar(mensagem);
        }
    }

    public void livroDisponivel(String titulo) {
        notificarObservadores("O livro '" + titulo + "' está disponível para retirada!");
    }
}
