/**
 *
 * @author gladysarias
 */
public class tester2 {
        public static void main(String[] args) {

            SeparateChainingMap<String, Integer> map = new SeparateChainingMap<>();
            map.put("Aa", 10);
            map.put("BB", 20);
            map.put("AaAa", 30);
            map.put("BBBB", 40);

            System.out.println("Aa: " + map.get("Aa"));
            System.out.println("BB: " + map.get("BB"));
            System.out.println("AaAa: " + map.get("AaAa"));
            System.out.println("BBBB: " + map.get("BBBB")); 
       }
}
