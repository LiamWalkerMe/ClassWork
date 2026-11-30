#ifndef LINKED_H
#define LINKED_H

struct node {
    int value;
    struct node *next;
};

void push(struct node* head, int value);

struct node* pop(struct node * head);

void free_list(struct node *head);

#endif // LINKED_H
