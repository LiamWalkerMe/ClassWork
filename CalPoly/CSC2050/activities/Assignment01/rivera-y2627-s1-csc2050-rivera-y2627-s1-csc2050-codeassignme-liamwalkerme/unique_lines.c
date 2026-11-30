#include <stdio.h>
#include "assist.h"

int main(void) {
	char current_line[511];
	char prev_line[511];

	int first_line = 1;

	while(fgets(current_line, sizeof(current_line), stdin) != 0) {
		if(first_line || !strings_equal(current_line, prev_line)) {
			fputs(current_line, stdout);
			

			// Replace old prev line with current line
			int i = 0;
			while (current_line[i] != '\0' && i < 511) {
				prev_line[i] = current_line[i];
				i++;
			}
			prev_line[i] = current_line[i];
			
			first_line = 0;
		}
	}
	return 0;
}



