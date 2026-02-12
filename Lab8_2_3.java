
public class Lab8_2_3 {
     public static void main (String[]args) {
    	 System.out.println("This program to compute grade. ");
    	 Student s[] ;
    	 s = new Student[2];
    	 
    	 for (int i = 0 ; i<2 ; i++) {
    		 s[i] = new Student();
    		 s[i].Readdata();
    		 s[i].findtotal();
    		 s[i].computegrade();
    		 
    	 }
    	 for (int i = 0 ; i<2 ; i++) {
    		 s[i].Showreport();
    	 }
     
 }
}
