package org.example;

import org.example.entity.Employee;
import org.example.util.StreamApiExcercise;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 70000,28),
                new Employee(2, "Bob", "HR", 50000,35),
                new Employee(3, "Charlie", "IT", 80000,30),
                new Employee(4, "David", "Finance", 60000,40),
                new Employee(5, "Eve", "IT", 90000,25),
                new Employee(6, "Frank", "HR", 55000,29)
        );

        StreamApiExcercise excercise = new StreamApiExcercise();

        // 1. Print all employee names
        // excercise.printAllEmpNames(employees);

        // 2. Employees with salary > 60000
        // excercise.getEmpByGtGivenSal(employees);

        // 3. Names of IT employees
        // excercise.getITDeptEmpNames(employees);

        // 4. Count HR employees
        // excercise.getHREmployeesCount(employees);

        // 5. Max salary employee
        // excercise.getHighestSalEmp(employees);

        // 6. Minimum age employee
        // excercise.getMinAgeEmployee(employees);

        // 7. Sort employees by salary descending
        // excercise.sortEmpsBySalDesc(employees);

        // 8. Any employee earns > 100000
        // excercise.checkAnyEmpEarnsGtGivenSal(employees);

        // 9. Check if all employees are older than 20
        // excercise.checkAllEmpsOlderThanGivenAge(employees);

        // 10. Distinct department names
        // excercise.getDistinctDeptNames(employees);

        // 11. Average salary of all employees
        // excercise.getAllEmpAvgSal(employees);

        // 12. Average salary of IT employees
        // excercise.getITDeptEmpAvgSalary(employees);

        // 13. Group by department
        // excercise.getEmpsGroupByDept(employees);

        // 14. Count by department
        // excercise.getEmpCountByDept(employees);

        // 15. Highest paid employee in each department
        // excercise.getDeptHighestPaidEmp(employees);

        // 16. Names of employees > 60000 sorted by salary
        // excercise.getEmpsGtGivenSalSort(employees);

        // 17. Increase salary by 10% for IT employees
        // excercise.increaseSalByTenPctForITDept(employees);

        // 18. Partition employees based on salary > 70000
        // excercise.partitionEmpsByGivenSal(employees);

        // 19. Salary statistics
        excercise.getSalaryStatistics(employees);

        // 20. Collect employees into Map<id, name>
        // excercise.collectEmpsIntoMap(employees);
    }
}