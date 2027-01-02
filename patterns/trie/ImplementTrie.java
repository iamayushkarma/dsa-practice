package patterns.trie;

public class ImplementTrie {
    /*
     * Problem : Implement Trie (Prefix Tree)
     * LeetCode : #208
     * Link:
     * https://leetcode.com/problems/implement-trie-prefix-tree/
     * Pattern : Trie (26-way Children Array)
     * Difficulty : Medium
     * Date Solved: 02-Jan-2027
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Each node has an array of 26 children and a wordEnd flag.
     * - insert: walk the word, create missing children, mark
     * the last node.
     * - search: walk the word, then check wordEnd.
     * - startsWith: walk the prefix; reaching the end is enough.
     *
     * Why It Works:
     * Words with a common prefix share the same path, so a
     * lookup depends only on the length of the word.
     *
     * Example: insert "apple"
     *
     * root -a- -p- -p- -l- -e* (* = wordEnd)
     *
     * search("apple") -> true
     * search("app") -> false (p is not a word end)
     * startsWith("app") -> true
     *
     * Pattern Insight:
     * "Prefix" queries over many words are the trigger for a
     * trie.
     *
     * Mistake I Made:
     * - Returned a TrieNode from containsChar instead of
     * checking != null
     *
     * Possible Cleanup:
     * One helper that walks a string and returns the last node
     * would serve both search and startsWith.
     *
     * Time Complexity: O(L) // per operation, L = word length
     * Space Complexity: O(26 * total characters inserted)
     */

    static class TrieNode {
        TrieNode trieNode[];
        boolean wordEnd;

        TrieNode() {
            trieNode = new TrieNode[26];
            wordEnd = false;
        }

        boolean containsChar(char ch) {
            return trieNode[ch - 'a'] != null;
        }

        void add(char ch) {
            trieNode[ch - 'a'] = new TrieNode();
        }

        TrieNode getChar(char ch) {
            return trieNode[ch - 'a'];
        }

        void markWordEnd() {
            wordEnd = true;
        }

        boolean isWord() {
            return wordEnd;
        }
    }

    static class Trie {
        TrieNode trieNode;

        public Trie() {
            trieNode = new TrieNode();
        }

        public void insert(String word) {
            TrieNode temp = trieNode;

            for (char ch : word.toCharArray()) {
                if (!temp.containsChar(ch))
                    temp.add(ch);
                temp = temp.getChar(ch);
            }
            temp.markWordEnd();
        }

        public boolean search(String word) {
            TrieNode temp = trieNode;

            for (char ch : word.toCharArray()) {
                if (!temp.containsChar(ch))
                    return false;
                temp = temp.getChar(ch);
            }
            return temp.isWord();
        }

        public boolean startsWith(String prefix) {
            TrieNode temp = trieNode;

            for (char ch : prefix.toCharArray()) {
                if (!temp.containsChar(ch))
                    return false;
                temp = temp.getChar(ch);
            }
            return temp != null;
        }
    }

    public static void main(String[] args) {
        Trie obj = new Trie();
        obj.insert("apple");
        System.out.println(obj.search("apple")); // Expected: true
        System.out.println(obj.search("app")); // Expected: false
        System.out.println(obj.startsWith("app")); // Expected: true
        obj.insert("app");
        System.out.println(obj.search("app")); // Expected: true
    }
}