import java.util.ArrayList;
import java.util.List;

public class PayRollSystem {
  private ArrayList<Employee> employeeList;

  public PayRollSystem(){
    employeeList = new ArrayList<>();
  }

  public void addEmployee(Employee employee){
    employeeList.add(employee);
  }

  public void removeEmployee(int id){
    Employee employeeToRemove = null;
    for(Employee employee : employeeList){
       if(employee.getId() == id){
         employeeToRemove = employee;
         break;
       }
    }
    if(employeeToRemove != null){
      employeeList.remove(employeeToRemove);
    }
  }

 // This is for the displayEmployees
  public void displayEmployees(){
    for(Employee employee: employeeList){
      System.out.println(employee.toString());
    }
  }
}
