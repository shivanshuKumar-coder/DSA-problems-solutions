// Title: Ransom Note
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/ransom-note/

        }

        for (int i = 0; i < ransomNote.length(); i++) {
            int idx = ('a' - ransomNote.charAt(i))*-1;
            if (!(arr[idx] > 0))
                return false;
            arr[idx]--;
        }


        return true ; 
    }
}
