#include <unistd.h>
#include <sys/types.h>
#include <stdio.h>

int main(void) {
    pid_t pid = fork();

    printf("%d\n", pid);

    return 0;
}
