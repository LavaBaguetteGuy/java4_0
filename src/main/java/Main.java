import java.io.IOException;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try {
            Service s = new Service();
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\nWybierz opcje:");
                System.out.println("1 - Dodaj nowego studenta");
                System.out.println("2 - Wypisz wszystkich studentow");
                System.out.println("3 - Wyszukaj studenta po imieniu");
                System.out.println("4 - Usun studenta");
                System.out.println("5 - Zaktualizuj dane studenta (wiek i data urodzenia)");
                System.out.println("0 - Wyjscie");
                int wybor = scanner.nextInt();

                if (wybor == 1) {
                    System.out.print("Podaj imie: ");
                    String name = scanner.next();
                    System.out.print("Podaj nazwisko: ");
                    String surname = scanner.next();
                    System.out.print("Podaj wiek: ");
                    int age = scanner.nextInt();
                    System.out.print("Podaj date urodzenia (np. 2004-05-12): ");
                    String birthDate = scanner.next();
                    s.addStudent(new Student(name, surname, age, birthDate));
                } else if (wybor == 2) {
                    var students = s.getStudents();
                    for (Student current : students) {
                        System.out.println(current.ToString());
                    }
                } else if (wybor == 3) {
                    System.out.print("Podaj imie studenta do wyszukania: ");
                    String searchName = scanner.next();
                    Student found = s.findStudentByName(searchName);
                    if (found != null) {
                        System.out.println("Znaleziono: " + found.ToString());
                    } else {
                        System.out.println("Nie znaleziono studenta o takim imieniu.");
                    }
                } else if (wybor == 4) {
                    System.out.print("Podaj imie studenta do usuniecia: ");
                    String name = scanner.next();
                    System.out.print("Podaj nazwisko studenta do usuniecia: ");
                    String surname = scanner.next();
                    s.removeStudent(name, surname);
                    System.out.println("Operacja usuwania zakonczona.");
                } else if (wybor == 5) {
                    System.out.print("Podaj imie studenta: ");
                    String name = scanner.next();
                    System.out.print("Podaj nazwisko studenta: ");
                    String surname = scanner.next();
                    System.out.print("Podaj nowy wiek: ");
                    int newAge = scanner.nextInt();
                    System.out.print("Podaj nowa date urodzenia (np. 2004-05-12): ");
                    String newBirthDate = scanner.next();
                    s.updateStudentData(name, surname, newAge, newBirthDate);
                    System.out.println("Operacja aktualizacji zakonczona.");
                } else if (wybor == 0) {
                    break;
                } else {
                    System.out.println("Nieznana opcja.");
                }
            }
        } catch (IOException e) {
            System.out.println("Blad operacji na pliku: " + e.getMessage());
        }
    }
}