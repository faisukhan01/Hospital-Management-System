import java.util.Scanner;

public interface Manageable {
    void add(Scanner scanner);
    void view();
    void update(Scanner scanner);
    void delete(Scanner scanner);
}