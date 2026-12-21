import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NexusCaseEngine {
    private static final class Mission {
        final String title;
        final String clue;
        final String answer;
        Mission(String title, String clue, String answer) {
            this.title = title;
            this.clue = clue;
            this.answer = answer;
        }
    }

    private final List<Mission> missions = new ArrayList<>();
    private int trust = 50;
    private int resources = 3;

    public NexusCaseEngine() {
        missions.add(new Mission("Нулевой кадр", "21:17 — человек, личность не установлена", "2"));
        missions.add(new Mission("Клон голоса", "Подпись записи не совпадает", "2"));
        missions.add(new Mission("Три показания", "Leon называет проверяемую камеру", "2"));
        missions.add(new Mission("Копия карточки", "Подписанная карточка личного дела", "2"));
        missions.add(new Mission("Неверная локация", "Служебный вход за архивом", "2"));
        missions.add(new Mission("Код основания", "Формат ДДММ", "1"));
        missions.add(new Mission("Сигнал-клон", "Числовой алфавит", "1"));
        missions.add(new Mission("Контур основания", "Независимая ветка управления", "2"));
        missions.add(new Mission("Цена доверия", "Проверяемый источник", "2"));
        missions.add(new Mission("Фальшивый авторитет", "Проверка официальной цепочки", "2"));
        missions.add(new Mission("Псевдо-близость", "Частное знание может быть подложным", "2"));
        missions.add(new Mission("Маршрутная ловушка", "Тихий маршрут сохраняет доступ", "2"));
        missions.add(new Mission("Разрыв времени", "Логи задают диапазон", "2"));
        missions.add(new Mission("Отключённый переключатель", "Схема нужна до действия", "2"));
        missions.add(new Mission("Релейный импульс", "Сигнатура станции объективна", "1"));
        missions.add(new Mission("Утечка памяти", "Нужна происхождение копии", "2"));
        missions.add(new Mission("Архив после пожара", "Метаданные и резервные копии", "2"));
        missions.add(new Mission("Двойной агент", "Мотив и подтверждение", "2"));
        missions.add(new Mission("Безопасная комната", "Камера покрывает помещение", "2"));
        missions.add(new Mission("Скрытая передача", "Требуется подпись отправителя", "1"));
        missions.add(new Mission("Аудит контура", "Независимый контур изменяет ветку", "2"));
        missions.add(new Mission("Зеркальная запись", "Проверенное лучше нового", "2"));
        missions.add(new Mission("Финальная трасса", "Трассировка сохраняет контроль", "2"));
        missions.add(new Mission("Вердикт NEXUS", "Перекрёстная проверка", "2"));
    }

    public void run(Scanner scanner) {
        System.out.println("PROJECT MISSING // NEXUS 047-A");
        for (int i = 0; i < missions.size(); i++) {
            Mission mission = missions.get(i);
            System.out.printf("%02d. %s — %s%n", i + 1, mission.title, mission.clue);
        }

        System.out.println();
        System.out.println("1 - Считать запись фактом");
        System.out.println("2 - Проверить источник");
        System.out.print("Выбор манипулятивного канала: ");
        String choice = scanner.nextLine().trim();
        if ("2".equals(choice)) {
            trust = Math.min(100, trust + 15);
            resources = Math.min(99, resources + 1);
            System.out.println("Рациональная ветка сохранена.");
        } else {
            trust = Math.max(0, trust - 18);
            System.out.println("Канал получил зацепку. Доверие снижено.");
        }
        System.out.printf("Доверие: %d, ресурсы: %d%n", trust, resources);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new NexusCaseEngine().run(scanner);
        }
    }
}
