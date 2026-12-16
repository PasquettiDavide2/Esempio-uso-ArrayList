/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package esempioarraylistp;

import java.util.ArrayList;

/**
 *
 * @author pasquetti.davide
 */
public class EsempioArrayListP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Comune c = new Comune ("CDC");
        Persona p = new Persona ("ugo",15);
        Persona p1 = new Persona ("uga",16);
        Persona p2 = new Persona ("ubaldo",15);
        Persona p3 = new Persona ("gigi",15);
        System.out.println("Inserimento prima persona: " + c.aggiungiAbitante(p));
        System.out.println("Inserimento seconda persona: " + c.aggiungiAbitante(p1));
        System.out.println("Inserimento terza persona: " + c.aggiungiAbitante(p2));
        c.aggiungiAbitante(p3);
        System.out.println(c.toString());
        
        /*
        ArrayList<Persona> al = c.abitantiConEta(15);
        System.out.println("Elenco persone con queste eta");
        for (Persona pers : al){
            System.out.println(pers.toString());
        }*/
        /*
        System.out.println("Prima della cancellazione");
        System.out.println(c.toString());
        Persona p4 = new Persona ("ubaldo",15);
        c.eliminaAbitante(p2);
        System.out.println("dopo della cancellazione");
        System.out.println(c.toString());
        */
        ArrayList<Persona> ace = c.abitantiConEta(15);
        System.out.println(c.stampaAbitantiConEta(ace, 15));
    }
    
}
