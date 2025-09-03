package exercise;

public class EmployeeCSVAdapter implements Employee {
    private EmployeeCSV csvEmployee;
    
    public EmployeeCSVAdapter(EmployeeCSV csvEmployee) {
        this.csvEmployee = csvEmployee;
    }
    
    @Override
    public String getId() {
        String[] parts = csvEmployee.tokens();
        return parts[0];
    }
    
    @Override
    public String getFirstName() {
        String[] parts = csvEmployee.tokens();
        return parts[1];
    }
    
    @Override
    public String getLastName() {
        String[] parts = csvEmployee.tokens();
        return parts[2];
    }
    
    @Override
    public String getEmail() {
        String[] parts = csvEmployee.tokens();
        return parts[3];
    }
}
