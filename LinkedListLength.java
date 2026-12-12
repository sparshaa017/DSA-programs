/*Find the Length of the Linked List
You are given a singly linked list.
Your task is to find the number of nodes present in the linked list.

The linked list nodes are provided in the form of integer values.*/
/*
struct Node {
    int data;
    struct Node* next;
};
*/

int getLength(struct Node* head) {
    struct Node* temp = head;
    int count = 0;

    // Traverse through the linked list until we reach the end (NULL)
    while (temp != NULL) {
        count++;             // Increment count for each node visited
        temp = temp->next;   // Move to the next node
    }

    return count; // Return the total number of nodes
}