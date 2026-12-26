import java.util.*;

class emp implements Comparator<Employee> {
  public int compare(Employee e1, Employee e2) {
    return e1.name.compareTo(e2.name);
  }

  // @Override
  // public String toString() {
  // return id + " " + name + " " + salary;
  // }
}

public class comparator {
  public static void main(String[] args) {
    ArrayList<Employee> l = new ArrayList<>();
    l.add(new Employee(1, "nikkey", 30000));
    l.add(new Employee(2, "khuss", 40000));
    l.add(new Employee(3, "muss", 50000));
    Collections.sort(l, new emp());
    for (Employee e : l) {
      System.out.println(e);
    }
  }
}