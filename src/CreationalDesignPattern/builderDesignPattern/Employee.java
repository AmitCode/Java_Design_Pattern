package CreationalDesignPattern.builderDesignPattern;

public class Employee {
    private String name;
    private String emailId;

    private Employee(EmployeeBuilder employeeBuilder){
        this.name = employeeBuilder.name;
        this.emailId = employeeBuilder.emailId;
    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }

    public EmployeeBuilder getEmployee() {
        return new EmployeeBuilder();
    }

    static  class EmployeeBuilder{
        private String name;
        private String emailId;

        public EmployeeBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public EmployeeBuilder setEmailId(String emailId) {
            this.emailId = emailId;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", emailId='" + emailId + '\'' +
                '}';
    }
}
