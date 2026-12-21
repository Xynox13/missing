MISSIONS = [
    ("Нулевой кадр", "21:17 — человек не идентифицирован"),
    ("Клон голоса", "Подпись записи не совпадает"),
    ("Три показания", "Leon называет проверяемую камеру"),
    ("Копия карточки", "Подписанная карточка личного дела"),
    ("Неверная локация", "Служебный вход за архивом"),
    ("Код основания", "Формат ДДММ"),
    ("Сигнал-клон", "Числовой алфавит"),
    ("Контур основания", "Независимая ветка управления"),
    ("Цена доверия", "Проверяемый источник"),
    ("Фальшивый авторитет", "Официальная цепочка проверки"),
    ("Псевдо-близость", "Частное знание может быть подложным"),
    ("Маршрутная ловушка", "Тихий маршрут сохраняет доступ"),
    ("Разрыв времени", "Логи задают диапазон"),
    ("Отключённый переключатель", "Схема нужна до действия"),
    ("Релейный импульс", "Сигнатура станции объективна"),
    ("Утечка памяти", "Нужна происхождение копии"),
    ("Архив после пожара", "Метаданные и резервные копии"),
    ("Двойной агент", "Мотив и подтверждение"),
    ("Безопасная комната", "Камера покрывает помещение"),
    ("Скрытая передача", "Нужна подпись отправителя"),
    ("Аудит контура", "Независимый контур изменяет ветку"),
    ("Зеркальная запись", "Проверенное лучше нового"),
    ("Финальная трасса", "Трассировка сохраняет контроль"),
    ("Вердикт NEXUS", "Перекрёстная проверка"),
]

MANIPULATION_TECHNIQUES = (
    "false urgency",
    "false authority",
    "pseudo-intimacy",
    "false dilemma",
    "social proof",
)


class NexusCaseEngine:
    def __init__(self):
        self.trust = 50
        self.resources = 3
        self.completed = set()
        self.detected_techniques = set()

    def complete_mission(self, mission_index):
        if not 0 <= mission_index < len(MISSIONS):
            raise IndexError("mission index is outside CASE 047-A")
        self.completed.add(mission_index)
        self.resources = min(99, self.resources + 1)

    def respond_to_channel(self, choice):
        if choice == "verify":
            self.trust = min(100, self.trust + 15)
            self.resources = min(99, self.resources + 1)
            return "Рациональная ветка сохранена."
        if choice == "urgent":
            self.detected_techniques.add("false urgency")
            self.trust = max(0, self.trust - 18)
            return "Манипулятор получил зацепку."
        if choice == "authority":
            self.detected_techniques.add("false authority")
            self.trust = max(0, self.trust - 14)
            return "Авторитет не подтверждён."
        if choice == "intimate":
            self.detected_techniques.add("pseudo-intimacy")
            self.trust = max(0, self.trust - 16)
            return "Частное знание могло быть подложным."
        raise ValueError("unknown channel response")

    def status(self):
        state = "опасно" if self.trust < 35 else "повышено" if self.trust > 65 else "нейтрально"
        return {
            "missions": len(self.completed),
            "trust": self.trust,
            "trust_state": state,
            "resources": self.resources,
            "techniques": sorted(self.detected_techniques),
        }


if __name__ == "__main__":
    engine = NexusCaseEngine()
    print("PROJECT MISSING // NEXUS 047-A")
    for index, (title, clue) in enumerate(MISSIONS, start=1):
        print(f"{index:02d}. {title} — {clue}")
    print("1 - проверить источник")
    print("2 - принять срочность")
    choice = input("Выбор: ").strip()
    print(engine.respond_to_channel("verify" if choice == "1" else "urgent"))
    print(engine.status())
