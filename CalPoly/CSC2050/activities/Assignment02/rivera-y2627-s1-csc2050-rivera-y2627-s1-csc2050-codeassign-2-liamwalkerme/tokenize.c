
#include <stdio.h>
#include <stdlib.h>
#include <string.h> 

int main(void) {
	
	char *line = NULL;
    	size_t len = 0;


	while (getline(&line, &len, stdin) != -1) {
		char *token = strtok(line, " \t\n\r");
    
    		// Loop through the rest of the tokens
		while (token != NULL) {
			printf("%s\n", token);
			
			// Pass NULL to continue parsing the same string
			token = strtok(NULL, " \t\n\r");
		}
	}

	free(line);

}
