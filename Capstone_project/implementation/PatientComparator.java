
/**
 *
 * @author gladysarias
 */
import java.util.Comparator;

public class PatientComparator implements Comparator<patient>{
    //were going to compare the both patients
    public int compare(patient p1, patient p2) {
         //patient 1 will be -1
         //patient 2 will be 1
        // lower priority number goes first
        if (p1.getEffectivePriority() < p2.getEffectivePriority()) {
            return -1;
        }
        
        //if second patient has a higher priority, then return patient 2
        if (p1.getEffectivePriority() > p2.getEffectivePriority()) {
            return 1;
        }

        // If priorities are equal, earlier arrival goes first
        if (p1.getArrivalTime() < p2.getArrivalTime()) {
            return -1;
        }

        if (p1.getArrivalTime() > p2.getArrivalTime()) {
            return 1;
        }

        return 0;  
    }
}
