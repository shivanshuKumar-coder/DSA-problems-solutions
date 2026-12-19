// Title: Reverse Linked List II
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/reverse-linked-list-ii/

            counter++;
            if (counter == left - 1)
                beforeStart = curr;

            if (counter == left) {
                start = curr;
                break;
            }

