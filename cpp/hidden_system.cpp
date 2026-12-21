#include <iostream>
#include <string>

int main() {
    std::string answer;
    std::cout << "CASE 047-A / Hidden control system\n";
    std::cout << "Who operates the hidden circuit now?\n";
    std::cout << "1 - The founder\n2 - The automatic circuit\n";
    std::getline(std::cin, answer);

    if (answer == "2") {
        std::cout << "Correct: the circuit is the hidden antagonist.\n";
    } else {
        std::cout << "Incorrect: the founder is not proven to operate the circuit.\n";
    }
    return 0;
}
