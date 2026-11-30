#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>

#define SIZE 8192

int main() {
	
	FILE *file = fopen("/usr/lib/locale/locale-archive", "rb");

	char buffer[SIZE];
	size_t bytes_read;
	
	while ((bytes_read = fread(buffer, 1, SIZE, file)) > 0) {
        
    	}


	fclose(file);


	return(0);
}
