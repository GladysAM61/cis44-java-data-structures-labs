
/**
 *
 * @author gladysarias
 */
public class patient {
    //patients first name,their severity level, and their arrival time
   private String firstName;
   private int severity;
   private long arrivalTime;
   
   //constructor
   public patient(String firstName, int severity, long arrivalTime){
       this.firstName = firstName;
       setSeverity(severity);
       this.arrivalTime = arrivalTime;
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
         return String.format("First Name: %s, Severity Level: %s, Arrival Time: %s",
            getFirstName(), getSeverity(), getArrivalTime());
      }
}
