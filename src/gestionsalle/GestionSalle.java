/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionsalle;

import entities.Machine;
import entities.Salle;
import java.util.Date;
import java.util.List;
import services.MachineService;
import services.SalleService;
import ui.SalleFrame;

/**
 *
 * @author PC
 */
public class GestionSalle {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       /* SalleService ss= new SalleService();
        MachineService ms= new MachineService();
                
        Salle s=new Salle("Info015");
        Machine m= new Machine("Hp", new Date("12/05/2024"), s);
        ss.create(s);
        ms.create(m);
       
        m= new Machine("Hp", new Date("12/06/2024"), s);
        ms.create(m);
        List<Machine> machines= ms.findByDate(new Date("12/05/2024"), new Date("12/06/2024"));
        for( Machine machine :machines){
        System.out.print(machine);}*/
        
        
        
      new SalleFrame();
      
        }
    }
    

