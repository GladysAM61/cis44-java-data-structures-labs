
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
        patientRecords.put(patient.getPatientId(), patient);
    }
    
    //proccess the next patient
    public patient processNextPatient() { 
        // we remove the highest priority patient from the PriorityQueue
        //so we can move into the next patient
         patient p = patientQueue.poll();

        if (p != null) {
            patientList.remove(p);
            patientRecords.remove(p.getPatientId());
        }
        return p;
    }
    
    
    //finding patients with their id
    public patient findPatient(String id) {
        return patientRecords.get(id);
    }
    
    
    // changing priority for patients who have waited too long
    public void applyAging(long currentTime, long threshold) {
        // temporarily stores patients
        ArrayList<patient> updatedPatients = new ArrayList<>();
        // removes patients from the queue one at a time
        while (!patientQueue.isEmpty()) {

            patient p = patientQueue.poll();
            // checks if patient has waited long enough
            if (currentTime - p.getArrivalTime() >= threshold) {

                // Improves priority if it is not already 1
                if (p.getEffectivePriority() > 1) {
                    p.setEffectivePriority(p.getEffectivePriority() - 1);
                }
            }
          updatedPatients.add(p);
            
        }
      patientQueue.addAll(updatedPatients);
        
    }
}
