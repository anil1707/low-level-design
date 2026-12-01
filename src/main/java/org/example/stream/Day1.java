package org.example.stream;

import java.util.*;
import java.util.stream.Collectors;

public class Day1 {

    public static void main(String[] args) {
        Queue<Employee> que = new PriorityQueue<>(
                (emp1, emp2) -> {
                    if(emp1.getSalary() == emp2.getSalary()){
                        return emp1.getName().compareTo(emp2.getName());
                    }
                    return emp2.getSalary() - emp1.getSalary();
                }
        );

        Employee e1 = new Employee("anil", "IT", 2);
        Employee e2 = new Employee("sunil", "IT", 3);
        Employee e3 = new Employee("raju", "IT", 2);
        Employee e4 = new Employee("mohan", "IT", 4);
        Employee e5 = new Employee("sohan", "IT", 10);

        que.offer(e1);
        que.offer(e2);
        que.offer(e3);
        que.offer(e4);
        que.offer(e5);

        for(Employee emp : que){
            System.out.println(emp.getSalary() + ": " + emp.getName());
        }

        while (!que.isEmpty()) {
            Employee emp = que.poll();

            System.out.println(
                    emp.getSalary() + ": " + emp.getName()
            );
        }

        List<Integer> list = new ArrayList<>(Arrays.asList(4,2, 6, 5, 2, 1));

        int[] arr2 = {1,2, 7, 3, 9, 4};

        Arrays.sort(arr2);

        System.out.println(Arrays.toString(arr2));

       Collections.sort(list, (num1, num2) -> num2 - num1);

        System.out.println(list);
    }

}


class Employee {
    private String name;
    private String department;
    private int salary;

    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

}
