#include <stdio.h>

int main(void) {
    int character;
    
    int count = 0;
    while ((character = getchar()) != -1) count++;

    printf("%d\n", count);

    return 0;
}