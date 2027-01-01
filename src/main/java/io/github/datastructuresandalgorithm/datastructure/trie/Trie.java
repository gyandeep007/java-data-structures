package io.github.datastructuresandalgorithm.datastructure.trie;

public class Trie {
    private final TrieNode root;
    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        validateWord(word);
        TrieNode node = root;
        for(char c:word.toCharArray()) {
            if(node.children[c - 'a'] == null) {
                node.children[c - 'a'] = new TrieNode();
            }
            node = node.children[c - 'a'];
        }
        node.isEndOfWord = true;
    }
    public boolean search(String word) {
        validateWord(word);
        TrieNode node = root;
        for(char c:word.toCharArray()) {
            if(node.children[c - 'a'] == null) {
                return false;
            }
            node = node.children[c - 'a'];
        }
        return node.isEndOfWord;
    }
   public boolean startsWith(String prefix){
        validateWord(prefix);
        TrieNode node = root;
        for(char c:prefix.toCharArray()) {
            if(node.children[c - 'a'] == null) {
                return false;
            }
            node = node.children[c - 'a'];
        }
        return true;
   }
   //SOFT DELETE
   public boolean delete1(String word) {
        validateWord(word);
        TrieNode node = root;
        for(char c:word.toCharArray()) {
            if(node.children[c - 'a'] == null) {
                return false;
            }
            node = node.children[c - 'a'];
        }
        if(node.isEndOfWord) {
            node.isEndOfWord = false;
            return true;
        }
        return false;
   }
   //hard delete
    private boolean delete(TrieNode node,String word,int index) {
        if(index == word.length()) {
            if(!node.isEndOfWord) {
                return false;
            }
            node.isEndOfWord = false;
            return hasNoChildren(node);
        }
        if(node.children[word.charAt(index)-'a'] == null) {
            return false;
        }
        boolean shouldDelete = delete(node.children[word.charAt(index)-'a'], word, index+1);
        if(shouldDelete) {
            node.children[word.charAt(index)-'a'] = null;
        }
        return !node.isEndOfWord && hasNoChildren(node);

    }
   private boolean hasNoChildren(TrieNode node) {
        for(TrieNode child:node.children) {
            if(child != null){
                return false;
            }
        }
        return true;
   }
   public boolean delete(String word){
        validateWord(word);
       if (!search(word)) {
           return false;
       }

       delete(root, word, 0);

       return true;
   }


    private void validateWord(String word) {
        if (word == null || word.isEmpty()) {
            throw new IllegalArgumentException("Word cannot be null or empty");
        }

        for (char c : word.toCharArray()) {
            if (c < 'a' || c > 'z') {
                throw new IllegalArgumentException(
                        "Only lowercase English letters are allowed"
                );
            }
        }
    }
}
