#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <unistd.h>
#include <stdlib.h>

#define SIZE 8192

int main() {
	
	int file = open("/usr/lib/locale/locale-archive", O_RDONLY);

	char *buffer = (char *)malloc(SIZE);
	
	while(read(file, buffer, SIZE) > 0) {
	}
	

	close(file);

	free(buffer);

	return(0);
}
