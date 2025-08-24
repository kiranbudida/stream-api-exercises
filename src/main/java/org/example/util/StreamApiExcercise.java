package org.example.util;

import org.example.entity.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class StreamApiExcercise {

    public void printAllEmpNames(List<Employee> employees) {

        List<String> empNames = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());

        empNames.forEach(System.out::println);
    }

    public void getEmpByGtGivenSal(List<Employee> employees) {

        List<Employee> filteredEmps = employees.stream()
                .filter(e->e.getSalary() > 60000)
                .collect(Collectors.toList());

        filteredEmps.forEach(System.out::println);
    }

    public void getITDeptEmpNames(List<Employee> employees) {

        List<String> itDeptEmps = employees.stream()
                .filter(e->e.getDepartment().equals("IT"))
                .map(Employee::getName)
                .collect(Collectors.toList());

        itDeptEmps.forEach(System.out::println);
    }

    public void getHREmployeesCount(List<Employee> employees) {
        long count = employees.stream()
                .filter(e->e.getDepartment().equals("HR"))
                .count();
        System.out.println("HR employees count: "+count);
    }

    public void getHighestSalEmp(List<Employee> employees) {
        Optional<Employee> highestSalEmp = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));

        highestSalEmp.ifPresent(System.out::println);
    }

    public void getMinAgeEmployee(List<Employee> employees) {
        Optional<Employee> minAgeEmployee = employees.stream()
                .min(Comparator.comparingInt(Employee::getAge));

        minAgeEmployee.ifPresent(System.out::println);
    }

    public void sortEmpsBySalDesc(List<Employee> employees) {
        List<Employee> sortedEmpsBySalDesc = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .collect(Collectors.toList());

        sortedEmpsBySalDesc.forEach(System.out::println);
    }

    public void checkAnyEmpEarnsGtGivenSal(List<Employee> employees) {
        boolean status = employees.stream().anyMatch(e->e.getSalary()>100000);
        if (status) {
            System.out.println("Employee exist with salary > 100000");
        }
        else {
            System.out.println("No employee exist with salary > 100000");
        }
    }


    public void checkAllEmpsOlderThanGivenAge(List<Employee> employees) {
        boolean status = employees.stream()
                .allMatch(e->e.getAge() > 20);
        System.out.println("All employees are greater than age 20?: "+status);
    }

    public void getDistinctDeptNames(List<Employee> employees) {
       List<String> distinctDeptNames = employees.stream()
                .map(Employee::getDepartment)
                .distinct().collect(Collectors.toList());

       distinctDeptNames.forEach(System.out::println);
    }

    public void getAllEmpAvgSal(List<Employee> employees) {
        double empAvgSal = employees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));

        System.out.println("All employees average salary: "+empAvgSal);
    }

    public void getITDeptEmpAvgSalary(List<Employee> employees) {
        double itDeptEmpAvgSal = employees.stream()
                .filter(e->e.getDepartment().equals("IT"))
                .collect(Collectors.averagingDouble(Employee::getSalary));

        System.out.println("IT Department employee average salary:"+itDeptEmpAvgSal);
    }

    public void getEmpsGroupByDept(List<Employee> employees) {
        Map<String, List<Employee>> empGroupByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        empGroupByDept.forEach((dept, empList) -> {
            System.out.println("Dept:"+dept);

            System.out.println("Employees:");
            empList.forEach(System.out::println);
        });
    }

    public void getEmpCountByDept(List<Employee> employees) {
        Map<String, Long> empCountByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment, Collectors.counting()
                ));

        empCountByDept.forEach((dept, empCount)->
                System.out.println("Dept:"+dept+", Emp count:"+empCount));
    }

    public void getDeptHighestPaidEmp(List<Employee> employees) {
        Map<String, Optional<Employee>> deptHighPaidEmp = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
                        ));

        deptHighPaidEmp.forEach((dept, optEmp)-> {
            System.out.println("Dept:"+dept);

            System.out.println("Highest paid employee:");
            optEmp.ifPresent(System.out::println);
        });
    }

    public void getEmpsGtGivenSalSort(List<Employee> employees) {
        List<String> empNames = employees.stream()
                .filter(e->e.getSalary() > 60000)
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                        .map(Employee::getName)
                .collect(Collectors.toList());

        empNames.forEach(System.out::println);
    }

    public void increaseSalByTenPctForITDept(List<Employee> employees) {
        employees.stream()
                .filter(e->e.getDepartment().equals("IT"))
                .map(e->e.getSalary() * 1.10)
                .forEach(System.out::println);
    }

    public void partitionEmpsByGivenSal(List<Employee> employees) {
        Map<Boolean, List<Employee>> paritionBySal = employees.stream()
                .collect(Collectors.partitioningBy(e->e.getSalary() > 70000));
        System.out.println("Employees with salary greater than 70000: "+paritionBySal.get(true));
        System.out.println("Employees with salary less than or equal to 70000: "+paritionBySal.get(false));
    }

    public void getSalaryStatistics(List<Employee> employees) {
        DoubleSummaryStatistics stats = employees.stream()
                .collect(Collectors.summarizingDouble(Employee::getSalary));

        System.out.println("Salary statistics");
        System.out.println(stats);
    }

    public void collectEmpsIntoMap(List<Employee> employees) {
        employees.stream()
                .collect(Collectors.toMap(Employee::getId, Employee::getName))
                .forEach((id, name)-> System.out.println("Emp Id:"+id+" name:"+name));
    }
}
