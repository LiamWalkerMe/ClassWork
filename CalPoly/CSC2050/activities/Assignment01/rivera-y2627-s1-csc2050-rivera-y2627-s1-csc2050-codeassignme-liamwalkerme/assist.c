#include "assist.h"
#include <ctype.h>

int is_whitespace(int c) {
	return isspace(c);
}


int strings_equal(const char *s1, const char *s2) {
	if (!s1 || !s2) {
		return 0;
	}
	while(*s1 != '\0' && *s2 != '\0') {
		if(*s1 != *s2) {
			return 0;
		}
	
		s1++;
		s2++;
	}
		
	return *s1 == *s2;

}
