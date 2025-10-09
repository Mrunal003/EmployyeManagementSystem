import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PayRollSystemTest {
  PayRollSystem payRollSystem = new PayRollSystem();
  FullTimeEmployee fullTimeEmployee;

  @Test
  public void addEmployee(){
    fullTimeEmployee = new FullTimeEmployee(1, "Mrunal", 2000);
    payRollSystem.addEmployee(fullTimeEmployee);
    assertEquals(1, fullTimeEmployee.getId());
    assertEquals("Mrunal", fullTimeEmployee.getName());
  }

  @Test
  public void deleteEmployee(){
    payRollSystem.removeEmployee(1);
    assertEquals(0,payRollSystem.employeeList.size());
  }

}
