package Exercise1;

public class PayrollSystem {
        public static void main(String[] args) {
            FullTimeEmployee fte = new FullTimeEmployee(101,  "Mohamed mukhtar",1000);
            PartTimeEmployee pte = new PartTimeEmployee(102, "Adna ismail", 20, 70);

            System.out.println("FullTime Employee:"+  fte.name +" Salary: " + fte.calculateSalary());
            System.out.println("PartTime Employee:"+  pte.name +" Salary: " + pte.calculateSalary());
        }


}
