#include <stdio.h>
#include <stdlib.h>
#include "linked.h"

void push(struct node *head, int value) {
    if (head == NULL) {
        return;
    }

   
    struct node *curr = head;
    while (curr->next != NULL) {
        curr = curr->next;
    }

    
    struct node *new_node = malloc(sizeof(struct node));
    
    new_node->value = value;
    new_node->next = NULL;
 
    curr->next = new_node;
}

struct node *pop(struct node *head) {
    if (head == NULL) return NULL;
    if (head->next == NULL) return head;
  
    while (head->next->next != NULL) {
       head = head->next;
    }
   
    struct node *tail = head->next; 
    head->next = NULL;

    return tail;
}

void free_list(struct node *head) {
    struct node *curr = head;
    while (curr != NULL) {
        struct node *temp = curr;
        curr = curr->next; 
        free(temp);
    }
}
