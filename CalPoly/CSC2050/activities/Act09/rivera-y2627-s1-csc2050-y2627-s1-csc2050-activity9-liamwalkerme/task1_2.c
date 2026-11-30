#include <stdio.h>
#include <stdlib.h>

int main(int argc, char *argv[]) {
    int character;

    FILE *fptr = fopen(argv[1], "r");
    
    int count = 0;
    while ((character = fgetc(fptr)) != -1) count++;

    printf("%d\n", count);

    return 0;
}
