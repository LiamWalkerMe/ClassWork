#define _GNU_SOURCE
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int main(void) {
    char *line = NULL;
    char *lines[3] = {NULL, NULL, NULL};
    size_t n = 0;

    int i = 0;
    while(i < 3 && getline(&line, &n, stdin) != -1) {
        lines[i] = strdup(line);
        i++;
    }


    // End your stack diagram here

    for (int j = 0; j < i; j++) {
        printf("%s", lines[j]);
    }

    free(line);
    free(lines[0]);
    free(lines[1]);
    free(lines[2]);

    return 0;
}
