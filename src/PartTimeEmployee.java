public class PartTimeEmployee extends Employee{

  private int hoursWorked;

  private double hourlyRate;

  public PartTimeEmployee(int id, String name, int hoursWorked, int hourlyRate){
    super(id, name);
    this.hoursWorked = hoursWorked;
    this.hourlyRate = hourlyRate;
  }

  @Override
  public double calculateSalary() {
    return hourlyRate*hoursWorked;
  }
}
