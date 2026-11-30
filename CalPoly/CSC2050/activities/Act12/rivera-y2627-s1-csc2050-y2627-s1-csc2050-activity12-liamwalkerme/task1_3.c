#include <stdio.h>
#include <sys/types.h>
#include <unistd.h>
#include <stdlib.h>

#define N_TASKS 5

int main(void) {
    pid_t pid = fork();

    srand(pid);

    for (int i = 0; i < N_TASKS; i++) {
        sleep(rand() % 3);
        printf("%8d Task %d complete!\n", pid, i);
    }

   printf("%8d done!\n", pid);

    return 0;
}
