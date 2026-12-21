#include <algorithm>
#include <array>
#include <iostream>
#include <string>

class NexusCaseEngine {
public:
    NexusCaseEngine() : trust_(50), resources_(3) {}

    void printMissions() const {
        std::array<std::string, 24> missions = {
            "Нулевой кадр", "Клон голоса", "Три показания", "Копия карточки",
            "Неверная локация", "Код основания", "Сигнал-клон", "Контур основания",
            "Цена доверия", "Фальшивый авторитет", "Псевдо-близость", "Маршрутная ловушка",
            "Разрыв времени", "Отключённый переключатель", "Релейный импульс", "Утечка памяти",
            "Архив после пожара", "Двойной агент", "Безопасная комната", "Скрытая передача",
            "Аудит контура", "Зеркальная запись", "Финальная трасса", "Вердикт NEXUS"
        };
        for (std::size_t i = 0; i < missions.size(); ++i) {
            std::cout << i + 1 << ". " << missions[i] << '\n';
        }
    }

    void verifyChannel() {
        trust_ = std::min(100, trust_ + 15);
        resources_ = std::min(99, resources_ + 1);
        std::cout << "Рациональная ветка сохранена.\n";
    }

    void acceptUrgency() {
        trust_ = std::max(0, trust_ - 18);
        std::cout << "Манипулятор получил зацепку.\n";
    }

    void printStatus() const {
        std::cout << "Доверие: " << trust_ << ", ресурсы: " << resources_ << '\n';
    }

private:
    int trust_;
    int resources_;
};

int main() {
    NexusCaseEngine engine;
    std::cout << "PROJECT MISSING // NEXUS 047-A\n";
    engine.printMissions();
    std::cout << "\n1 - проверить источник\n2 - принять срочность\nВыбор: ";

    std::string choice;
    std::getline(std::cin, choice);
    if (choice == "1") {
        engine.verifyChannel();
    } else {
        engine.acceptUrgency();
    }
    engine.printStatus();
    return 0;
}
