package CreationalDesignPattern.builderDesignPattern;

public class BuilderDesignPattern {
    //Builder design pattern is a creational design pattern that helps to create complex
    // object step by step. Suppose we want to create the object which have the optional
    // parameter in this case the factory pattern can be hard to use. this is where this pattern
    // is useful.
    //Steps
    //1.Create class with private field with private constructor and only getter method.
    //2.Create an inner class  with same field but with setter method and each setter method should return
    // object on that inner builder class.
    //3. Create a build method that creates the object of that builder class.

    //Why we need this:-
    //Create immutable objects.
    //Create object where the variable initialization order does not matter.
    public static void main(String[] args) {
        Employee employee = new Employee.EmployeeBuilder()//for this we can have a static method that returns the object of builder class.
                .setName("Amit")
                .setEmailId("amitkumar.pandey052001@gmail.com")
                .build();
        //We can't change the employee object and all fields are private and no setter method is there.

        Employee employee1 = new Employee.EmployeeBuilder()
                .setEmailId("Aman@gamil.com")
                .setName("Aman Kumar Pandey")
                .build();
        //Order of initializing the variable doesn't matter.

        Employee employee2 = new Employee.EmployeeBuilder()
                .setName("Shivam Kumar Pandey")
                .build();
        //No need to initialize all details.


        System.out.println(employee);
        System.out.println(employee1);

        //String builder is a good example.
        //Session factory in hibernate.
        //Criteria query builder in hibernate.
    }
}
