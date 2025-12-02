import java.util.ArrayList;
import java.util.List;

/**
 * Il giudice gestisce la partenza della gara,
 * registrare gli arrivi e determinare la classifica finale.
 */
public class Giudice {

    private boolean partenza = false;
    private boolean garaTerminata = false;
    private final List<String> classifica = new ArrayList<>();

    
     //Dà il via ufficiale alla gara e risveglia tutti i partecipanti in attesa.
     
    public synchronized void daiIlVia() {
        System.out.println("Il giudice segnala la partenza della competizione!");
        partenza = true;
        notifyAll();
    }

    
     //I partecipanti attendono qui finché il giudice non dà l'autorizzazione

    public synchronized void attendiPartenza() throws InterruptedException {
        while (!partenza) {
            wait();
        }
    }

      //Registra l'arrivo di un concorrente e aggiorna la classifica.
     
    public synchronized void registraArrivo(String nome) {
        if (!classifica.contains(nome)) {
            classifica.add(nome);
            System.out.println(nome + " ha tagliato il traguardo!");

            // se almeno uno è arrivato, la gara viene conclusa 
            garaTerminata = true;
        }
    }


    public synchronized boolean garaFinita() {
        return garaTerminata;
    }

    
     // Stampa la classifica
     
    public void stampaClassifica() {
        System.out.println("\n--- CLASSIFICA FINALE ---");
        for (int i = 0; i < classifica.size(); i++) {
            System.out.println((i + 1) + ") " + classifica.get(i));
        }
    }
}
