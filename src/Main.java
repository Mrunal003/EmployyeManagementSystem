class Main{
  public static void main(String[] args) {
    PayRollSystem payRollSystem = new PayRollSystem();
    FullTimeEmployee emp1 = new FullTimeEmployee(1, "Mrunal", 1000);
    PartTimeEmployee pemp1 = new PartTimeEmployee(2, "Vikas", 40, 55);
    payRollSystem.addEmployee(emp1);
    payRollSystem.addEmployee(pemp1);
    payRollSystem.displayEmployees();
    payRollSystem.removeEmployee(1);
    payRollSystem.displayEmployees();
  }
}