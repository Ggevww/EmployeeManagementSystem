import model.Employee;

import java.util.* ;

public class App {
    Map<Integer, Employee> employees = new HashMap<>();

    public void addEmployee(Employee e) {
        if (employees.containsKey(e.getId())) {
            System.out.println("Employee with id " + e.getId() + " already exists.");
        } else {
            employees.put(e.getId(), e);
            System.out.println("Employee added: " + e);
        }
    }


    public Employee getEmployee(int id) {
        return employees.get(id);
    }


    public void updateEmployee(int id, String name, double salary) {
        Employee e = employees.get(id);
        if (e != null) {
            e.setName(name);
            e.setSalary(salary);
            System.out.println("Employee updated: " + e);
        } else {
            System.out.println("Employee with id " + id + " not found.");
        }
    }


    public void deleteEmployee(int id) {
        Employee removed = employees.remove(id);
        if (removed != null) {
            System.out.println("Employee removed: " + removed);
        } else {
            System.out.println("Employee with id " + id + " not found.");
        }
    }


    public void viewBySalary() {
        List<Employee> list = new ArrayList<>(employees.values());
        list.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.getSalary(), e1.getSalary()); // descending
            }
        });

        for (Employee e : list) {
            System.out.println(e);
        }
    }


    public void viewByName() {
        List<Employee> list = new ArrayList<>(employees.values());
        list.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                int nameComp = e1.getName().compareTo(e2.getName());
                if (nameComp != 0) {
                    return nameComp;
                } else {
                    return Integer.compare(e1.getId(), e2.getId());
                }
            }
        });

        for (Employee e : list) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        App em = new App();
        em.addEmployee(new Employee(17, "Ana", 120000));
        em.addEmployee(new Employee(4, "Bo", 98000));
        em.addEmployee(new Employee(9, "Chen", 72000));

        System.out.println("\nBy salary:");
        em.viewBySalary();

        System.out.println("\nBy name:");
        em.viewByName();

        // Example update
        em.updateEmployee(4, "Bo", 100000);

        // Example delete
        em.deleteEmployee(9);

        System.out.println("\nAfter update and delete, by salary:");
        em.viewBySalary();
    }

}
