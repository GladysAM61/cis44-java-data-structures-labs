/**
 *
 * @author gladysarias
 */
public class patient {
    //patients first name,their severity level, their arrival time,their patient ID, their priority
   private String firstName;
   private int severity;
   private int effectivePriority;
   private String patientId;
   private long arrivalTime;
   
   //constructor
   public patient(String patientId, String firstName, int severity, long arrivalTime){
       this.patientId = patientId;
       this.firstName = firstName;
       setSeverity(severity);
       this.effectivePriority = severity;
       this.arrivalTime = arrivalTime;
   }
   
   
    // getting the patient ID
    public String getPatientId() {
        return patientId;
    }

   
   //getting the first name
   public String getFirstName()
      {
        return firstName;
     }
   
   //getting the severity level of the patient 
   public int getSeverity(){
       return severity;
   }
   
   
   // getting current priority after aging
    public int getEffectivePriority() {
        return effectivePriority;
    }
   
   // updating the priority after aging
    public void setEffectivePriority(int priority) {
        if (priority >= 1 && priority <= 5) {
            effectivePriority = priority;
        }
    }

   
   //getting their arrival time
   public long getArrivalTime(){
       return arrivalTime;
   } 
  
   //making sure there severity level is between 1 & 5 
   public void setSeverity(int severity){
        if (severity >= 1 && severity <= 5) {
            this.severity = severity;
        } else {
            throw new IllegalArgumentException("Severity must be between 1 and 5.");
        }
    }
   
   // return String representation of patient object
     @Override
     public String toString()
     {
         return String.format("ID: %s,First Name: %s, Severity Level: %s, Arrival Time: %s",
           getPatientId(), getFirstName(), getSeverity(), getArrivalTime());
      }
}
