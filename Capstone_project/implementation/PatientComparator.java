
/**
 *
 * @author gladysarias
 */
import java.util.Comparator;

public class PatientComparator implements Comparator<patient>{
    //were going to compare the both patients
    public int compare(patient p1, patient p2) {
        //booleans to determine who goes first
        boolean p1First = false;
        boolean p2First = false;
        
        //if patient one has lower number, that means higher severity so they go first
        if(p1.getSeverity()< p2.getSeverity()){
            p1First = true;
        }
        //if not then patient 2 needs to go first
        else if(p1.getSeverity()>p2.getSeverity()){
             p2First = true;
        }
        //if they both have the same severity level, then it is up to their arrival time
        else if(p1.getSeverity()== p2.getSeverity()){
            if(p1.getArrivalTime()<p2.getArrivalTime()){
                p1First=true;
            }else if (p1.getArrivalTime() > p2.getArrivalTime()){
                p2First=true;
            }else{
                return 0;
            }
        }
        
        //patient 1 will be -1
        //if p1 is true, then they will go first so they we return patient 1
       if(p1First == true){
          return -1; 
       }else if(p2First){
           //patient 2 will be 1
           //if p2FIrst is true, then they go first so we return patient 2
           return 1;
         }
        return 0;       
    }
}
