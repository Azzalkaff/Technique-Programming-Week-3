public class EmployeeTest {
    public static void main(String[] args) {

        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Employee("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);

        for (int i = 0; i < 3; i++) {
            staff[i].raiseSalary(5);
        }

        System.out.println("=== Data Karyawan ===");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }

        // Test compare()
        System.out.println("\n=== Test compare() ===");
        int hasil = staff[0].compare(staff[1]);
        if (hasil < 0)
            System.out.println("staff[0] gajinya LEBIH KECIL dari staff[1]");
        else if (hasil > 0)
            System.out.println("staff[0] gajinya LEBIH BESAR dari staff[1]");
        else
            System.out.println("Gaji staff[0] dan staff[1] SAMA");

        // Test shell_sort
        System.out.println("\n=== Setelah shell_sort (urut gaji) ===");
        Sortable.shell_sort(staff);
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }
    }
}