/**
 * Modella una vettura impegnata nella competizione.
 * Ogni vettura viene gestita tramite un thread e avanza in funzione della propria velocità.
 * L’avanzamento è reale ma non viene mostrato al pubblico.
 */
public class Auto implements Runnable {

    private String identificativo;
    private double progresso = 0;
    private double velocitaAttuale;
    private double lunghezzaGara;
    private Giudice arbitro;

    public Auto(String identificativo, double velocitaAttuale, double lunghezzaGara, Giudice arbitro) {
        this.identificativo = identificativo;
        this.velocitaAttuale = velocitaAttuale;
        this.lunghezzaGara = lunghezzaGara;
        this.arbitro = arbitro;
    }

    @Override
    public void run() {
        try {
            // Attende che il giudice dia il via
            arbitro.attendiPartenza();

            while (!arbitro.garaFinita() && progresso < lunghezzaGara) {

                Thread.sleep(1000);

                // Avanza di un valore casuale basato sulla velocità
                double incremento = velocitaAttuale * (0.8 + Math.random() * 0.4);  
                progresso += incremento;

                if (progresso >= lunghezzaGara) {
                    arbitro.registraArrivo(identificativo);
                }
            }

        } catch (InterruptedException e) {
            System.out.println(identificativo + " si è ritirata dalla gara.");
        }
    }
}
