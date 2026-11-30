#include <unistd.h>
#include <sys/types.h>

int main(void) {
    pid_t pid = fork();

    if (pid) {
        pause();
    }

    return 0;
}
