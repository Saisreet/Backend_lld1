package inheritance;

public class student extends user{

        private double psp;

        student(String name , String email, String password){
            System.out.println("Student Constructor is executed");
            this.setName(name);
            this.setEmail(email);
            this.setPassword(password);
            psp = 100;
        }

        public void solveProblems(){
            System.out.println("Student is solving problems");
        }

}
