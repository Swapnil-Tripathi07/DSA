class Solution {
    public List<Integer> findAnagrams(String txt, String pat) {
        int n = txt.length();
        int k = pat.length(); // Window Size

        List<Integer> ans = new ArrayList<>();

        int[] freq = new int[26];

        // count frequency of each character in pat string
        for (int i = 0; i < pat.length(); i++) {
            char ch = pat.charAt(i);
            freq[ch - 'a']++;
        }

        int i = 0;
        int j = 0;

        while (j < n) {
            char ch = txt.charAt(j);
            freq[ch - 'a']--;

            if (j - i + 1 == k) {
                if (allZero(freq)) {
                    ans.add(i);
                }

                // jab i ko bhi increase karenge to hame pehle uss index ke character ki
                // frequency bhi increase karni padegi.
                char increaseFrequency = txt.charAt(i); // increase the frequency of the character
                // That is at index i.

                freq[increaseFrequency - 'a']++;

                i++;
            }
            j++;
        }
        return ans;
    }

    public static boolean allZero(int[] arr) {
        int sum = 0;
        for (int i : arr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna