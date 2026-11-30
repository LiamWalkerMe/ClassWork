#include <unistd.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <stdio.h>

int main(void) {
    pid_t pid = fork();

    if (pid > 0) {
        wait(NULL);
        printf("Let's go home!\n");
    } else {
        pause();
    }

    return 0;
}
