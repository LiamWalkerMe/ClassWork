#define _GNU_SOURCE
#include <stdio.h>
#include <stdlib.h>
#include <string.h>


int main(int argc, char *argv[]) {
	


	char *line = NULL;
    	size_t len = 0;
    	ssize_t read;
	
	char *last = NULL;
	char *second_to_last = NULL;
	
	while ((read = getline(&line, &len, stdin)) != -1) {
		free(second_to_last);
        	second_to_last = last;

		last = strdup(line);
	}

	free(line);

	if (second_to_last != NULL) {
		printf("%s", second_to_last);
       		free(second_to_last);
	}
	
	if (last != NULL) {
	    printf("%s", last);
	    free(last);
	}
    
    return(0);
}
