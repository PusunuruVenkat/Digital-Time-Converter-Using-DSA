import java.util.*;

class TimeRecord {
    String input;
    String output;

    TimeRecord(String in, String out) {
        input = in;
        output = out;
    }

    public String toString() {
        return input + " -> " + output;
    }
}

public class DigitalTimeDSA {

    // CO2: Linked List for history
    static LinkedList<TimeRecord> history = new LinkedList<>();

    // CO3: Stack for undo
    static Stack<TimeRecord> undoStack = new Stack<>();

    // CO3: Queue for processing
    static Queue<String> requestQueue = new LinkedList<>();

    // CO4: HashMap for fast lookup
    static HashMap<String,String> cache = new HashMap<>();


    // 24 -> 12 conversion
    static String convert24to12(int hour, int minute){

        String key = hour + ":" + minute + "_24";
        if(cache.containsKey(key))
            return cache.get(key);

        String period = (hour >= 12) ? "PM" : "AM";

        hour = hour % 12;
        if(hour == 0) hour = 12;

        String result = hour + ":" + minute + " " + period;

        cache.put(key,result);

        return result;
    }


    // 12 -> 24 conversion
    static String convert12to24(int hour,int minute,String ampm){

        String key = hour + ":" + minute + "_" + ampm;

        if(cache.containsKey(key))
            return cache.get(key);

        if(ampm.equals("PM") && hour != 12)
            hour += 12;

        if(ampm.equals("AM") && hour == 12)
            hour = 0;

        String result = hour + ":" + minute;

        cache.put(key,result);

        return result;
    }


    // CO1: Linear Search in history
    static void searchHistory(String value){

        for(TimeRecord r : history){
            if(r.output.equals(value)){
                System.out.println("Found: " + r);
                return;
            }
        }

        System.out.println("Not Found");
    }


    // CO1: Bubble Sort example
    static void sortHistory(){

        List<TimeRecord> list = new ArrayList<>(history);

        for(int i=0;i<list.size();i++){
            for(int j=0;j<list.size()-i-1;j++){

                if(list.get(j).output.compareTo(list.get(j+1).output) > 0){

                    TimeRecord temp = list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,temp);

                }
            }
        }

        System.out.println("Sorted History:");
        for(TimeRecord r : list)
            System.out.println(r);
    }


    static void showHistory(){
        System.out.println("Conversion History:");
        for(TimeRecord r : history)
            System.out.println(r);
    }


    static void undoLast(){

        if(!undoStack.isEmpty()){

            TimeRecord r = undoStack.pop();
            history.remove(r);

            System.out.println("Undo: " + r);

        } else {

            System.out.println("Nothing to undo");

        }
    }


    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n--- Digital Time DSA System ---");

            System.out.println("1. Convert 24 -> 12");
            System.out.println("2. Convert 12 -> 24");
            System.out.println("3. Show History");
            System.out.println("4. Search History");
            System.out.println("5. Sort History");
            System.out.println("6. Undo Last");
            System.out.println("7. Exit");

            int ch = sc.nextInt();

            switch(ch){

                case 1:

                    System.out.print("Hour: ");
                    int h = sc.nextInt();

                    System.out.print("Minute: ");
                    int m = sc.nextInt();

                    requestQueue.add("24to12");

                    String res = convert24to12(h,m);

                    TimeRecord r1 = new TimeRecord(h+":"+m,res);

                    history.add(r1);
                    undoStack.push(r1);

                    System.out.println("Result: "+res);

                    break;

                case 2:

                    System.out.print("Hour: ");
                    int h2 = sc.nextInt();

                    System.out.print("Minute: ");
                    int m2 = sc.nextInt();

                    System.out.print("AM/PM: ");
                    String ap = sc.next();

                    requestQueue.add("12to24");

                    String res2 = convert12to24(h2,m2,ap);

                    TimeRecord r2 = new TimeRecord(h2+":"+m2+" "+ap,res2);

                    history.add(r2);
                    undoStack.push(r2);

                    System.out.println("Result: "+res2);

                    break;

                case 3:
                    showHistory();
                    break;

                case 4:

                    System.out.print("Enter result to search: ");
                    String key = sc.next();

                    searchHistory(key);

                    break;

                case 5:
                    sortHistory();
                    break;

                case 6:
                    undoLast();
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}