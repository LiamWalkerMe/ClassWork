# Variable for gcc flags
CFLAGS = -g -Wall --pedantic

# Default target
all: word_count unique_lines

# Task 1 Target
word_count: word_count.c assist.c
	gcc ${CFLAGS} word_count.c assist.c  -o word_count

# Task 2 Target
unique_lines: unique_lines.c assist.c
	gcc ${CFLAGS} unique_lines.c assist.c -o unique_lines

clean:
	rm word_count unique_lines
