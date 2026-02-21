#include <stdio.h>
#include <stdlib.h>

struct Node{
    int data;
    struct Node *next;
};

struct Node *head=NULL;

void addFirst(int value){
    struct Node *newNode = malloc(sizeof(struct Node));  

    newNode->data = value;
    newNode->next = head;
    head = newNode;
}

void addlast(int value){
    struct Node *newNode = malloc(sizeof(struct Node));
//assining the values to the newNode
    newNode->data = value;
    newNode->next = NULL;

    //if the ll is empty
    if(head == NULL){
        head = newNode;
        return;
    }

    struct Node *temp = head;

    while(temp->next != NULL){
        temp = temp->next;
    }

    temp->next = newNode;   
}

adPos(int value,int pos){
    int count=0;
    for(int )
}



void print(){
    struct Node *temp = head;

    while(temp != NULL){
        printf("%d -> ",temp->data);
        temp = temp->next;
    }
    printf("NULL\n");
}

int main(){
    addFirst(10);
    addFirst(20);
    addFirst(30);
    addlast(5);
    addlast(3);

    print();

    return  0;
}
