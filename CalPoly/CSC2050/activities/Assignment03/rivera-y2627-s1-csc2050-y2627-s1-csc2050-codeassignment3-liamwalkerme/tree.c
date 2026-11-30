//Included this because I used lstat and it is a POSTFIX extension
#define _DEFAULT_SOURCE
#include <stdio.h>
#include <stdlib.h>
#include <dirent.h>
#include <string.h>
#include <sys/stat.h>

int flag_a = 0;
int flag_s = 0;
int capacity = 1024;

int compare_names(const void *a, const void *b) {
    return strcmp(*(const char **)a, *(const char **)b);
}

void print_tree(char *dirpath, int depth) {
    //Open directory
    DIR *dir = opendir(dirpath);
    
    //Error check
    if(!dir) return;

    char *directory_contents[capacity];
    int count = 0;

    //Read directory contents
    struct dirent *entry;
    while ((entry = readdir(dir)) != NULL) {
        if (strcmp(entry->d_name, ".") == 0 || strcmp(entry->d_name, "..") == 0) {
            continue;
        }
        if (!flag_a && entry->d_name[0] == '.') {
            continue;
        }

        //Add item
        if (count < 1024) {
            directory_contents[count++] = strdup(entry->d_name);
        }
    }
    closedir(dir);

    //Alphabetical order
    qsort(directory_contents, count, sizeof(char *), compare_names);

    for (int i = 0; i < count; i++) {
        char fullpath[1024];

        //Use snprintf to safely create the full path
        snprintf(fullpath, sizeof(fullpath), "%s/%s", dirpath, directory_contents[i]);

        struct stat st;
        //Gather file metadata
        if (lstat(fullpath, &st) == 0) {
            //Print Formatting
            for (int d = 0; d < depth; d++) {
                printf("|  ");
            }

            //Print size data
            if (flag_s) {
                printf("|- %s [size: %ld]\n", directory_contents[i], (long)st.st_size);
            } else {
                printf("|- %s\n", directory_contents[i]);
            }

            //Check if entry is a subdirectory
            if (S_ISDIR(st.st_mode)) {
                //Recursive call
                print_tree(fullpath, depth + 1);
            }
        }
        //Free memory!
        free(directory_contents[i]);
    }

}

int main(int argc, char *argv[]) {
    //Determine where the filenames actually start to account for flags
    int filename_start = argc;

    //Check for flags
    for (int i = 1; i < argc; i++) {
        if (argv[i][0] == '-') {

            if (argv[i][1] == 'a') flag_a = 1;
            if (argv[i][1] == 's') flag_s = 1;

        } else {
            //First file found after flags
            filename_start = i;
            break;
        }
    }

    //Default: Current Direcotry
    if (filename_start == argc) {
        print_tree(".", 0);
        return 0;
    } 
    
    //Print each directory provided
    for(int i = filename_start; i < argc; i++) {
        print_tree(argv[i], 0);

    }
    
    return 0;


}
