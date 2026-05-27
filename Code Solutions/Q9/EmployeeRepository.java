// EmployeeRepository.java
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT MAX(e.salary) FROM Employee e WHERE e.salary < " +
           "(SELECT MAX(e2.salary) FROM Employee e2)")
    Double findSecondHighestSalary();
}