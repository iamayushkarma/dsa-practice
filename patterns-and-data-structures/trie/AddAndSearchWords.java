package patterns.trie;

public class AddAndSearchWords {
    /*
     * Problem : Design Add and Search Words Data Structure
     * LeetCode : #211
     * Link:
     * https://leetcode.com/problems/design-add-and-search-words-data-structure/
     * Pattern : Trie + DFS (Backtracking for Wildcard)
     * Difficulty : Medium
     * Date Solved: 02-Jan-2027
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used the same loop as a normal trie search and skipped
     * '.' with continue.
     * It failed: '.' must still move one level down, to any
     * child.
     *
     * Optimal Approach:
     * addWord is a normal trie insert. search is a DFS.
     * - Word used up: return node.isWord().
     * - '.': try every child; return true if any succeeds.
     * - Letter: follow that child, or return false.
     *
     * Why It Works:
     * DFS tries every path the wildcards allow and backs up
     * from dead ends.
     *
     * Example: words bat, dad, mad; search ".ad"
     *
     * b -> a -> no d, back up
     * d -> a -> d* (* = word end)
     *
     * Result: true
     *
     * Pattern Insight:
     * "Wildcard matches any letter" means several paths, so
     * use recursion instead of a single pointer.
     *
     * Mistake I Made:
     * - Forgot markWordEnd in addWord
     * - Skipped '.' without moving down
     * - Returned false when the word started with '.'
     * - Returned temp != null instead of isWord()
     *
     * Time Complexity: O(L) without dots. Worst case with dots
     * is bounded by the number of trie nodes, up to 26^d paths
     * for d dots
     * Space Complexity: O(total characters) for the trie,
     * O(L) recursion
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

    static class WordDictionary {
        TrieNode trieNode;

        public WordDictionary() {
            trieNode = new TrieNode();
        }

        public void addWord(String word) {
            TrieNode temp = trieNode;

            for (char ch : word.toCharArray()) {
                if (!temp.containsChar(ch))
                    temp.add(ch);
                temp = temp.getChar(ch);
            }
            temp.markWordEnd();
        }

        public boolean search(String word) {
            return dfs(trieNode, word, 0);
        }

        private boolean dfs(TrieNode node, String word, int i) {
            // used up the whole word: is a word ending here?
            if (i == word.length())
                return node.isWord();

            char ch = word.charAt(i);

            if (ch == '.') {
                // try every existing child
                for (TrieNode child : node.trieNode) {
                    if (child != null && dfs(child, word, i + 1))
                        return true;
                }
                return false; // no child worked
            }

            // normal letter
            if (!node.containsChar(ch))
                return false;

            return dfs(node.getChar(ch), word, i + 1);
        }
    }

    public static void main(String[] args) {
        WordDictionary obj = new WordDictionary();
        obj.addWord("bad");
        obj.addWord("dad");
        obj.addWord("mad");

        System.out.println(obj.search("pad")); // Expected: false
        System.out.println(obj.search("bad")); // Expected: true
        System.out.println(obj.search(".ad")); // Expected: true
        System.out.println(obj.search("b..")); // Expected: true
        System.out.println(obj.search("ba")); // Expected: false
    }
}