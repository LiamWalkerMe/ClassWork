#include <unistd.h>
#include <sys/types.h>
#include <stdio.h>

int main(void) {
    pid_t pid = fork();

    if (pid == 0) {
        pause();
    } else {
        printf("%d\n", getpid());
    }

    return 0;
}
