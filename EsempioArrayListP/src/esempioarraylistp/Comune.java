package esempioarraylistp;
import java.util.ArrayList;

/**
 *
 * @author pasquetti.davide
 */
public class Comune {
    private String nome;
    private ArrayList<Persona> abitanti;

    public Comune(String nome) {
        this.nome = nome;
        this.abitanti = new ArrayList<Persona>();
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Persona> getAbitanti() {
        return abitanti;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "nome del Comune: " + nome + " abitanti: " + abitanti ;
    }
    
    public boolean aggiungiAbitante(Persona p) {
        if (!this.abitanti.contains(p)){
            this.abitanti.add(p);
            return true;
        }
        return false;
    }
    
    public ArrayList<Persona> abitantiConEta(int eta){
        ArrayList<Persona> al = new ArrayList<Persona>();
        for(int i = 0; i < this.abitanti.size(); i++){
            if (this.abitanti.get(i).getEta() == eta)al.add(this.abitanti.get(i));
        }
        return al;
    }
    
    public String stampaAbitantiConEta(ArrayList<Persona>ace, int eta){
        String result= "Abitanti" + eta + "anni \n" + ace;
        return result;
    }
    
    public boolean eliminaAbitante(Persona p) {
        return this.abitanti.remove(p);
    }
}
