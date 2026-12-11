class Employee {
    String name;
    int employeeId;
    double mSalary;

    void calculateAnnualSalary() {
        double annualSalary = mSalary * 12;
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Salary: " + mSalary);
        System.out.println("Annual Salary: " + annualSalary);
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Sharanu";
        emp.employeeId = 636043;
        emp.mSalary = 50000;
        emp.calculateAnnualSalary();

    }

}
