#include <stdio.h>

int weighted_score(int homework, int exam) {
    int homework_points = homework * 40;
    int exam_points = exam * 60;
    int total_points = homework_points + exam_points;

    return total_points / 100;
}

void report_score(char name[], int homework, int exam) {
    int final_score = weighted_score(homework, exam);

    printf("%s's final score is %d\n", name, final_score);
}

int main(void) {
    int homework = 90;
    int exam = 80;

    report_score("Mochi", homework, exam);

    return 0;
}
