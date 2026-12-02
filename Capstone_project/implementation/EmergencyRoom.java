
/**
 *
 * @author gladysarias
 */
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.HashMap;

public class EmergencyRoom {
    private PriorityQueue<patient> patientQueue;
    private ArrayList<patient> patientList;
    private HashMap<String, patient> patientRecords;
    
    public EmergencyRoom() {
         //creating a priority queue and array list of patients snd a hashmap
        patientQueue = new PriorityQueue<>(new PatientComparator());
        patientList = new ArrayList<>();
        patientRecords = new HashMap<>();
        
    }
    
    // Adds a patient to both the list and queue
    public void addPatient(patient patient) {
        patientQueue.add(patient);
        patientList.add(patient);
    }
    
    //proccess the next patient
    public patient processNextPatient() { 
        // we remove the highest priority patient from the PriorityQueue
        //so we can move into the next patient
        return patientQueue.poll();
    }
    
    //registering patients by adding their id
    public void registerPatient(String id, patient patient) {
        patientRecords.put(id, patient);
    }
    
    //finding patients with their id
    public patient findPatient(String id) {
        return patientRecords.get(id);
    }
}
