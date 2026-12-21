import java.util.Scanner;

public class HiddenSystemCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("CASE 047-A");
        System.out.println("Кто управляет скрытым контуром сейчас?");
        System.out.println("1 - Основатель");
        System.out.println("2 - Автоматический контур");
        System.out.print("Ответ: ");
        String answer = scanner.nextLine().trim();

        if ("2".equals(answer)) {
            System.out.println("Верно: контур действует как скрытый главный противник.");
        } else {
            System.out.println("Неверно: основатель не подтверждён оператором контура.");
        }
    }
}
