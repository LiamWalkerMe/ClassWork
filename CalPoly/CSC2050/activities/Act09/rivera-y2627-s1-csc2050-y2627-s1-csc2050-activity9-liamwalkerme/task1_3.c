#include <stdio.h>
#include <stdlib.h>

int main(int argc, char *argv[]) {
    int character;
    int count = 0;

    if(argc < 2) {
        while ((character = getchar()) != -1) count++;
	printf("%d\n", count);	
    } else {

        FILE *fptr = fopen(argv[1], "r");
    
    
        while ((character = fgetc(fptr)) != -1) count++;

        printf("%d\n", count);
    }

    return 0;
}
