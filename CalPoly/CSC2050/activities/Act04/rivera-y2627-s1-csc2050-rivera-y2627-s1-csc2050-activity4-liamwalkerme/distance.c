#include <stdio.h>
#include <stdlib.h>


int absolute_difference(int pos1, int pos2);
const char* describe_distance(int distance);


int absolute_difference(int pos1, int pos2) {
    return abs(pos1 - pos2);
}


const char* describe_distance(int distance) {
    if (distance == 0) {
        return "same position";
    } else if (distance >= 1 && distance <= 9) {
        return "nearby";
    } else {
        return "far apart";
    }
}

int main(void) {
   
    int pairs[][2] = {
        {5, 5},   
        {10, 14}, 
        {20, 5}   
    };

    int num_tests = sizeof(pairs) / sizeof(pairs[0]);

    for (int i = 0; i < num_tests; i++) {
        int val1 = pairs[i][0];
        int val2 = pairs[i][1];
        
        int distance = absolute_difference(val1, val2);
        const char *description = describe_distance(distance);

        printf("Positions: %d, %d -> Distance: %d (%s)\n", val1, val2, distance, description);
    }

    return 0;
}
