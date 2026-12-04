package array;
import java.util.ArrayList;
import java.util.Collections;
public class arraylist {
	public static void main(String[]args) {
	ArrayList<String> list=new ArrayList<>();
	 list.add("X-Ray Machine");
     list.add("ECG Machine");
     list.add("Ventilator");
     list.add("Ultrasound Machine");
     list.add("MRI Scanner");

     System.out.println("Original List: " + list);
     Collections.swap(list,0,list.size()-1);
     System.out.println("After Swap: " + list);

     // 3. Remove all equipment names containing "Machine"
     list.removeIf(name -> name.contains("Machine"));

     System.out.println("After Remove: " +list);

     // 4. Create another ArrayList containing Ventilator and MRI Scanner
     ArrayList<String> requiredEquipment = new ArrayList<>();

     requiredEquipment.add("Ventilator");
     requiredEquipment.add("MRI Scanner");

     System.out.println("Required Equipment: " + requiredEquipment);

     // 5. Display total number of equipment elements
     System.out.println("Total Equipment: " + list.size());


}}
