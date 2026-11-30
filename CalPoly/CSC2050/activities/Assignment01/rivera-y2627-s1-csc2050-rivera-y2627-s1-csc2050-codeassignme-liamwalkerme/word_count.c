#include <stdio.h>
#include "assist.h"

int main(void) {
	long lines = 0;
	long words = 0;
	long chars = 0;
 	int in_word = 0;
	int c;
	
	while((c = getchar()) != EOF) {
		chars++;
	
		if(c =='\n') {
			lines++;
		}
		if (is_whitespace(c)) {
			in_word = 0;
		} else if (!in_word) {
			in_word = 1;
			words++;
		}
	
	}
	
	printf("%8ld %8ld %8ld\n", lines, words, chars);
	return 0;
	
}
