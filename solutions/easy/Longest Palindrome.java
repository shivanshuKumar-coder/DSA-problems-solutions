// Title: Longest Palindrome
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/longest-palindrome/

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        HashMap<Character, Integer> map = new HashMap<>();

        }
        
        int i = 0;
        int len = 0;
        while (i < s.length()) {
            int freq = map.getOrDefault(s.charAt(i),0);

            // if(freq == 0) {
            //     i++ ; 
            //     continue ; 
            // }
            if (freq % 2 == 0){
                len += freq;
                map.remove(s.charAt(i));
            }
            if (freq % 2 == 1) {
                len += freq - 1;
                map.remove(s.charAt(i));

            }
            i++ ; 
        }

        if(len < s.length()){
            len++ ; 
        }

