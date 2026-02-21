#include <stdio.h>
#include <string.h>
#define MAX 100

int stack[MAX];
int top = -1;

void push(int data){
    if(top == MAX-1){
        printf("stack overflow\n");
        return;
    }

    stack[++top] = data;
}

int pop(){
    if(top == -1){
        printf("Stack underflow\n");
        return -1;
    }
    
    return stack[top--];
}

int isEmpty(){
    return (top == -1);
}

void pushAtBottom(int value){
    if(isEmpty()){
        push(value);
        return;
    }

    int temp = pop();
    pushAtBottom(value);
    push(temp);
}

void display(){
    if(top == -1){
        printf("Stacks is empty\n");
        return;
    }
    printf("stack elements\n");
    for(int i=top ; i >= 0 ;i--){
        printf("%d ",stack[i]);
    }
    printf("\n");
}

void reverseStringWithoutReursion(char str[],int len){
    //pushing all the elements into the stack
    for(int i = 0; i < len; i++){
        push(str[i]);
    }

    //poping the elements in the same order
    for(int i=0;i<len;i++){
        str[i] = pop();
    }

    printf("%s",str);
}

void reverseStringWithrecursion(char str[],int len){
    
}

int main(){
    char str[50];
    scanf("%s",str);

    int len = strlen(str);

    reverseStringWithoutRecursion(str);



    
}