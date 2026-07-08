import java.security.InvalidKeyException;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

class EmployeeManagement{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        try {

            ArrayList<Employee> employees=new ArrayList<>();
            employees.add(new Employee(1,20,"shivu",20000));
            employees.add(new Employee(2,22,"kavii",55000));
            employees.add(new Employee(3,23,"ravi",18000));
            employees.add(new Employee(4,25,"ramu",25000));
            employees.add(new Employee(5,28,"ajay",50000));
            employees.add(new Employee(6,12,"rajii",55000));
            employees.add(new Employee(7,23,"ramu",65000));
            employees.add(new Employee(8,25,"sohan",75000));
            employees.add(new Employee(9,24,"kamesh",43000));


            for(Employee emp:employees) {
                System.out.println(emp);
            }
            boolean found=false;

            System.out.println("enter the employee name:");
            String name=sc.next();
            if (!name.matches("[a-zA-Z]+")) {
                throw new InvalidEmployeeNameException("Employee name must contain only letters.");
            }
            for(Employee emp:employees) {
                if(emp.getName().equals(name)) {
                    System.out.println(emp);
                    found =true;
                }

            }
            if(!found) {
                System.out.println("employee not found:");
            }
        }

        catch (Exception e) {
            System.out.println(e);
        }
        finally {
            sc.close();
        }



    }
}