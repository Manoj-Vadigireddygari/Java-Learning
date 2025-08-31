package Collections.Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class IterateHashMap {

    public static void main(String[] args) {

        Map<Integer,String> employee = new HashMap<Integer,String>();

        employee.put(1,"Manoj");
        employee.put(2,"Sekhar");
        employee.put(3,"Karan");
        employee.put(4,"Karan");
        employee.put(5,"Karan");

        for(Map.Entry<Integer, String> entry : employee.entrySet()){

            System.out.println(entry.getKey() + "->" + entry.getValue());
        }

        Iterator<Map.Entry<Integer, String>> iterator = employee.entrySet().iterator();

        while(iterator.hasNext()){

            Map.Entry<Integer, String> entry = iterator.next();

            System.out.println(entry.getKey() + "->" + entry.getValue());
        }
    }

}
