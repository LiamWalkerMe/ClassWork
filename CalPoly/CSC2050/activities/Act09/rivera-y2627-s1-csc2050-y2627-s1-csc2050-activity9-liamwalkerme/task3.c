#define _GNU_SOURCE
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define NAME_SIZE 8

struct person {
    char name[NAME_SIZE];
    int age;
};

void copy_text(char *destination, char *source) {
    int i = 0;
    while (source[i] != '\0' && i < NAME_SIZE) {
        destination[i] = source[i];
        i++;
    }

   
}

int main(int argc, char *argv[]) {
    FILE *file = fopen(argv[1], "r");

    struct person person = {"", 0};
    
    // Prepare getline
    char *line = NULL;
    size_t n = 0;

    // Get Age
    getline(&line, &n, file);
    person.age = atoi(line);

    // Get Name
    getline(&line, &n, file);
    copy_text(person.name, line);

    // Print only up to NAME_SIZE characters
    printf("Name: %.*s\nAge: %d\n", NAME_SIZE, person.name, person.age);

    free(line);

    return 0;
}
