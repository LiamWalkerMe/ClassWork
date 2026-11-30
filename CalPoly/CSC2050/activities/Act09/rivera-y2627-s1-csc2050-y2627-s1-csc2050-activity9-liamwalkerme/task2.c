#define _GNU_SOURCE
#include <stdio.h>
#include <string.h>
#include <errno.h>


int main(int argc, char *argv[]) {
    FILE *file = fopen(argv[1], "w");
	
    if (file == NULL) { 
	perror("Error opening file");
	return errno;
    }

    // Prepare getline
    char *line = NULL;
    size_t n = 0;
    getline(&line, &n, stdin);
    fwrite(line, 1, strlen(line), file);

    return 0;
}
