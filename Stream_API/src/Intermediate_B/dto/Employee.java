package Intermediate_B.dto;

public class Employee {
    private int id;
    private String name;
    private long salary;
    private String department;

    //Constructor
    public Employee(int id,String name,long salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    //Constructor for Group Department
    public Employee(int id,String name,String dept ,long salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = dept;
    }

    //getter method
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public long getSalary(){
        return salary;
    }
    public String getDepartment(){
        return department;
    }


    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}
