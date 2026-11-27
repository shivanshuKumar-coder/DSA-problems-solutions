// Title: First Unique Character in a String
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/first-unique-character-in-a-string/

        }

        // check eaach character in hashmap 
        for(int i = 0 ; i< s.length(); i++){
            char ch = s.charAt(i); 
            if(map.get(ch) == 1 ){
                return i ; 
            }
        }
        
        return -1 ; 
    }
}
