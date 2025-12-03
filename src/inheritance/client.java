package inheritance;

public class client {
     public static void main(String[] args){
         student student = new  student("John Doe", "12345", "Computer Science");
         student.login("" , "");
         student.solveProblems();

         TA ta = new TA();
         ta.login(" ", "");
         ta.acceptHR();

         instructor instructor = new instructor();

         instructor.login("" , "");
         instructor.takeclass();

         System.out.println();
     }
}
