#include <stdio.h>
#include <stdlib.h>
#include "linked.h"

int main(void) {
    struct node head = {0, NULL};

    push(&head, 1);
    push(&head, 2);
    push(&head, 3);

    // Print Values
    struct node *current = &head;
    while (current != NULL) {
        printf("%d ", current->value);
        current = current->next;
    }
    printf("\n");

    // Cleanup; What's wrong?
    free_list(head.next);

    return 0;
}
