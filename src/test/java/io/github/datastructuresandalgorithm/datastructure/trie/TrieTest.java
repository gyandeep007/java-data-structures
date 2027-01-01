
package io.github.datastructuresandalgorithm.datastructure.trie;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class TrieTest {

    private Trie trie;

    @BeforeEach
    void setUp() {
        trie = new Trie();
    }

    private TrieNode getRoot() throws Exception {
        Field rootField = Trie.class.getDeclaredField("root");
        rootField.setAccessible(true);
        return (TrieNode) rootField.get(trie);
    }

    private TrieNode traverse(String word) throws Exception {
        TrieNode node = getRoot();

        for (char c : word.toCharArray()) {
            int index = c - 'a';

            if (node.children[index] == null) {
                return null;
            }

            node = node.children[index];
        }

        return node;
    }

    private int countNodes(TrieNode node) {
        if (node == null) {
            return 0;
        }

        int count = 1;

        for (TrieNode child : node.children) {
            count += countNodes(child);
        }

        return count;
    }

    // 1. Insert a single character

    @Test
    void insert_singleCharacter_shouldCreateNodeAndMarkEndOfWord()
            throws Exception {

        trie.insert("a");

        TrieNode node = traverse("a");

        assertNotNull(node);
        assertTrue(node.isEndOfWord);
    }

    // 2. Insert a normal word

    @Test
    void insert_normalWord_shouldCreateCompletePath()
            throws Exception {

        trie.insert("cat");

        assertNotNull(traverse("c"));
        assertNotNull(traverse("ca"));
        assertNotNull(traverse("cat"));

        assertTrue(traverse("cat").isEndOfWord);
    }

    // 3. Insert multiple words with a common prefix

    @Test
    void insert_multipleWordsWithCommonPrefix_shouldReuseNodes()
            throws Exception {

        trie.insert("cat");
        trie.insert("car");
        trie.insert("care");

        TrieNode root = getRoot();

        assertNotNull(root.children['c' - 'a']);

        assertNotNull(traverse("cat"));
        assertNotNull(traverse("car"));
        assertNotNull(traverse("care"));

        assertTrue(traverse("cat").isEndOfWord);
        assertTrue(traverse("car").isEndOfWord);
        assertTrue(traverse("care").isEndOfWord);

        // The shared prefix must have been reused.
        assertEquals(6, countNodes(root));
    }

    // 4. Insert duplicate word

    @Test
    void insert_duplicateWord_shouldNotCreateDuplicateNodes()
            throws Exception {

        trie.insert("cat");

        int nodesBefore = countNodes(getRoot());

        trie.insert("cat");

        int nodesAfter = countNodes(getRoot());

        assertEquals(nodesBefore, nodesAfter);
        assertTrue(traverse("cat").isEndOfWord);
    }

    // 5. Insert a word whose prefix already exists

    @Test
    void insert_wordWithExistingPrefix_shouldExtendExistingPath()
            throws Exception {

        trie.insert("car");

        TrieNode carNode = traverse("car");

        trie.insert("care");

        assertSame(carNode, traverse("car"));
        assertNotNull(traverse("care"));
        assertTrue(traverse("car").isEndOfWord);
        assertTrue(traverse("care").isEndOfWord);
    }

    // 6. Insert a word whose path partially exists

    @Test
    void insert_wordWithPartiallyExistingPath_shouldCreateOnlyMissingNodes()
            throws Exception {

        trie.insert("car");

        int nodesBefore = countNodes(getRoot());

        trie.insert("careful");

        int nodesAfter = countNodes(getRoot());

        // Only e, f, u, l should be newly created.
        assertEquals(nodesBefore + 4, nodesAfter);

        assertTrue(traverse("car").isEndOfWord);
        assertTrue(traverse("careful").isEndOfWord);
    }

    // 7. Insert a word where an existing word becomes a prefix

    @Test
    void insert_longerWordAfterShorterWord_shouldPreserveShorterWord()
            throws Exception {

        trie.insert("car");

        trie.insert("care");

        assertTrue(traverse("car").isEndOfWord);
        assertTrue(traverse("care").isEndOfWord);
    }

    // 8. Insert a shorter word after a longer word

    @Test
    void insert_shorterWordAfterLongerWord_shouldMarkExistingPrefix()
            throws Exception {

        trie.insert("care");

        TrieNode carNode = traverse("car");
        TrieNode careNode = traverse("care");

        assertFalse(carNode.isEndOfWord);
        assertTrue(careNode.isEndOfWord);

        trie.insert("car");

        assertSame(carNode, traverse("car"));
        assertSame(careNode, traverse("care"));

        assertTrue(traverse("car").isEndOfWord);
        assertTrue(traverse("care").isEndOfWord);
    }

    // 9. Insert a word with all lowercase boundary characters

    @Test
    void insert_wordWithFirstAndLastAlphabetCharacters_shouldSucceed()
            throws Exception {

        trie.insert("az");

        assertTrue(traverse("az").isEndOfWord);
    }

    // 10. Insert multiple independent words

    @Test
    void insert_independentWords_shouldCreateSeparatePaths()
            throws Exception {

        trie.insert("cat");
        trie.insert("dog");

        assertTrue(traverse("cat").isEndOfWord);
        assertTrue(traverse("dog").isEndOfWord);
    }

    // 11. Null input

    @Test
    void insert_nullWord_shouldThrowIllegalArgumentException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.insert(null)
        );
    }

    // 12. Empty input

    @Test
    void insert_emptyWord_shouldThrowIllegalArgumentException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.insert("")
        );
    }

    // 13. Uppercase input

    @Test
    void insert_uppercaseWord_shouldThrowIllegalArgumentException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.insert("Cat")
        );
    }

    // 14. Special characters

    @Test
    void insert_wordWithSpecialCharacter_shouldThrowIllegalArgumentException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.insert("cat!")
        );
    }

    // 15. Numeric characters

    @Test
    void insert_wordWithNumericCharacter_shouldThrowIllegalArgumentException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.insert("cat123")
        );
    }

    // 16. Whitespace

    @Test
    void insert_wordWithWhitespace_shouldThrowIllegalArgumentException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.insert("cat dog")
        );
    }

    // 17. Invalid input should not modify Trie

    @Test
    void insert_invalidWord_shouldNotModifyTrie()
            throws Exception {

        int nodesBefore = countNodes(getRoot());

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.insert("caT")
        );

        int nodesAfter = countNodes(getRoot());

        assertEquals(nodesBefore, nodesAfter);
    }

    // 18. Invalid input after valid insertion should preserve existing data

    @Test
    void insert_invalidWordAfterValidInsertion_shouldPreserveExistingNodes()
            throws Exception {

        trie.insert("cat");

        int nodesBefore = countNodes(getRoot());

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.insert("car!")
        );

        assertEquals(nodesBefore, countNodes(getRoot()));
        assertTrue(traverse("cat").isEndOfWord);
    }

    // 19. Search an existing single-character word

    @Test
    void search_existingSingleCharacterWord_shouldReturnTrue() {
        trie.insert("a");

        assertTrue(trie.search("a"));
    }

    // 20. Search an existing multi-character word

    @Test
    void search_existingWord_shouldReturnTrue() {
        trie.insert("care");

        assertTrue(trie.search("care"));
    }

    // 21. Search a missing word

    @Test
    void search_missingWord_shouldReturnFalse() {
        trie.insert("cat");

        assertFalse(trie.search("dog"));
    }

    // 22. Search a prefix that is not a complete word

    @Test
    void search_existingPrefixThatIsNotWord_shouldReturnFalse() {
        trie.insert("care");

        assertFalse(trie.search("car"));
    }

    // 23. Search multiple words with shared prefixes

    @Test
    void search_multipleWordsWithCommonPrefix_shouldReturnCorrectResults() {
        trie.insert("cat");
        trie.insert("car");
        trie.insert("care");

        assertTrue(trie.search("cat"));
        assertTrue(trie.search("car"));
        assertTrue(trie.search("care"));

        assertFalse(trie.search("ca"));
        assertFalse(trie.search("cap"));
    }

    // 24. Search after duplicate insertion

    @Test
    void search_wordAfterDuplicateInsertion_shouldReturnTrue() {
        trie.insert("cat");
        trie.insert("cat");

        assertTrue(trie.search("cat"));
    }

    // 25. Search shorter word after inserting longer word

    @Test
    void search_shorterWordAfterLongerWordInsertion_shouldReturnCorrectResults() {
        trie.insert("care");

        assertFalse(trie.search("car"));

        trie.insert("car");

        assertTrue(trie.search("car"));
        assertTrue(trie.search("care"));
    }

    // 26. Search longer word after inserting shorter word

    @Test
    void search_longerWordAfterShorterWordInsertion_shouldReturnCorrectResults() {
        trie.insert("car");

        assertTrue(trie.search("car"));
        assertFalse(trie.search("care"));

        trie.insert("care");

        assertTrue(trie.search("car"));
        assertTrue(trie.search("care"));
    }

    // 27. Search in an empty Trie

    @Test
    void search_emptyTrie_shouldReturnFalse() {
        assertFalse(trie.search("cat"));
    }

    // 28. Search null input

    @Test
    void search_nullWord_shouldThrowIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> trie.search(null)
        );
    }

    // 29. Search empty input

    @Test
    void search_emptyWord_shouldThrowIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> trie.search("")
        );
    }

    // 30. Search uppercase input

    @Test
    void search_uppercaseWord_shouldThrowIllegalArgumentException() {
        trie.insert("cat");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.search("Cat")
        );
    }

    // 31. Search special characters

    @Test
    void search_wordWithSpecialCharacter_shouldThrowIllegalArgumentException() {
        trie.insert("cat");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.search("cat!")
        );
    }

    // 32. Search numeric characters

    @Test
    void search_wordWithNumericCharacter_shouldThrowIllegalArgumentException() {
        trie.insert("cat");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.search("cat123")
        );
    }

    // 33. Search whitespace

    @Test
    void search_wordWithWhitespace_shouldThrowIllegalArgumentException() {
        trie.insert("cat");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.search("cat dog")
        );
    }

    // 34. Existing complete word as prefix

    @Test
    void startsWith_existingCompleteWord_shouldReturnTrue() {
        trie.insert("care");

        assertTrue(trie.startsWith("care"));
    }

    // 35. Existing partial prefix

    @Test
    void startsWith_existingPartialPrefix_shouldReturnTrue() {
        trie.insert("careful");

        assertTrue(trie.startsWith("care"));
        assertTrue(trie.startsWith("car"));
        assertTrue(trie.startsWith("ca"));
    }

    // 36. Missing prefix

    @Test
    void startsWith_missingPrefix_shouldReturnFalse() {
        trie.insert("care");

        assertFalse(trie.startsWith("dog"));
    }

    // 37. Prefix shared by multiple words

    @Test
    void startsWith_commonPrefixOfMultipleWords_shouldReturnTrue() {
        trie.insert("cat");
        trie.insert("car");
        trie.insert("care");

        assertTrue(trie.startsWith("ca"));
        assertTrue(trie.startsWith("car"));
    }

    // 38. Prefix equal to an existing word

    @Test
    void startsWith_prefixEqualToExistingWord_shouldReturnTrue() {
        trie.insert("car");
        trie.insert("care");

        assertTrue(trie.startsWith("car"));
    }

    // 39. Prefix longer than any existing path

    @Test
    void startsWith_prefixLongerThanExistingPath_shouldReturnFalse() {
        trie.insert("car");

        assertFalse(trie.startsWith("careful"));
    }

    // 40. Single-character prefix

    @Test
    void startsWith_singleCharacterPrefix_shouldReturnTrue() {
        trie.insert("cat");

        assertTrue(trie.startsWith("c"));
    }

    // 41. First and last alphabet characters

    @Test
    void startsWith_firstAndLastAlphabetCharacters_shouldReturnTrue() {
        trie.insert("az");

        assertTrue(trie.startsWith("a"));
        assertTrue(trie.startsWith("az"));
    }

    // 42. Empty Trie

    @Test
    void startsWith_emptyTrie_shouldReturnFalse() {
        assertFalse(trie.startsWith("cat"));
    }

    // 43. Null prefix

    @Test
    void startsWith_nullPrefix_shouldThrowIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> trie.startsWith(null)
        );
    }

    // 44. Empty prefix

    @Test
    void startsWith_emptyPrefix_shouldThrowIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> trie.startsWith("")
        );
    }

    // 45. Uppercase prefix

    @Test
    void startsWith_uppercasePrefix_shouldThrowIllegalArgumentException() {
        trie.insert("care");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.startsWith("Ca")
        );
    }

    // 46. Special characters

    @Test
    void startsWith_prefixWithSpecialCharacter_shouldThrowIllegalArgumentException() {
        trie.insert("care");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.startsWith("car!")
        );
    }

    // 47. Numeric characters

    @Test
    void startsWith_prefixWithNumericCharacter_shouldThrowIllegalArgumentException() {
        trie.insert("care");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.startsWith("car123")
        );
    }

    // 48. Whitespace

    @Test
    void startsWith_prefixWithWhitespace_shouldThrowIllegalArgumentException() {
        trie.insert("care");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.startsWith("car e")
        );
    }

    // 49. Delete a word with no shared path

    @Test
    void delete_existingWord_shouldRemoveWordAndUnusedNodes()
            throws Exception {

        trie.insert("cat");

        assertTrue(trie.delete("cat"));
        assertFalse(trie.search("cat"));
        assertEquals(1, countNodes(getRoot()));
    }

    // 50. Delete a missing word

    @Test
    void delete_missingWord_shouldReturnFalse() {
        trie.insert("cat");

        assertFalse(trie.delete("dog"));
        assertTrue(trie.search("cat"));
    }

    // 51. Delete a prefix that is not a complete word

    @Test
    void delete_existingPrefixNotWord_shouldReturnFalse() {
        trie.insert("care");

        assertFalse(trie.delete("car"));
        assertTrue(trie.search("care"));
    }

    // 52. Delete a shorter word while preserving longer word

    @Test
    void delete_shorterWord_shouldPreserveLongerWord() {
        trie.insert("car");
        trie.insert("care");

        assertTrue(trie.delete("car"));

        assertFalse(trie.search("car"));
        assertTrue(trie.search("care"));
    }

    // 53. Delete a longer word while preserving shorter word

    @Test
    void delete_longerWord_shouldPreserveShorterWord() {
        trie.insert("car");
        trie.insert("care");

        assertTrue(trie.delete("care"));

        assertTrue(trie.search("car"));
        assertFalse(trie.search("care"));
    }

    // 54. Delete one word with a shared prefix

    @Test
    void delete_oneWordWithSharedPrefix_shouldPreserveOtherWord() {
        trie.insert("car");
        trie.insert("cat");

        assertTrue(trie.delete("car"));

        assertFalse(trie.search("car"));
        assertTrue(trie.search("cat"));
    }

    // 55. Delete a word with a deep shared prefix

    @Test
    void delete_wordWithDeepSharedPrefix_shouldPreserveOtherWords() {
        trie.insert("car");
        trie.insert("care");
        trie.insert("careful");

        assertTrue(trie.delete("care"));

        assertTrue(trie.search("car"));
        assertFalse(trie.search("care"));
        assertTrue(trie.search("careful"));
    }

    // 56. Delete one word among multiple shared-prefix words

    @Test
    void delete_oneOfMultipleWords_shouldPreserveRemainingWords() {
        trie.insert("car");
        trie.insert("care");
        trie.insert("careful");
        trie.insert("cat");

        assertTrue(trie.delete("car"));

        assertFalse(trie.search("car"));
        assertTrue(trie.search("care"));
        assertTrue(trie.search("careful"));
        assertTrue(trie.search("cat"));
    }

    // 57. Delete the same word twice

    @Test
    void delete_sameWordTwice_shouldReturnFalseSecondTime() {
        trie.insert("cat");

        assertTrue(trie.delete("cat"));
        assertFalse(trie.delete("cat"));
    }

    // 58. Delete all words one by one

    @Test
    void delete_allWords_shouldLeaveEmptyTrie() throws Exception {
        trie.insert("car");
        trie.insert("care");
        trie.insert("cat");

        assertTrue(trie.delete("car"));
        assertTrue(trie.delete("care"));
        assertTrue(trie.delete("cat"));

        assertFalse(trie.search("car"));
        assertFalse(trie.search("care"));
        assertFalse(trie.search("cat"));

        assertEquals(1, countNodes(getRoot()));
    }

    // 59. Delete null input

    @Test
    void delete_nullWord_shouldThrowIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> trie.delete(null)
        );
    }

    // 60. Delete empty input

    @Test
    void delete_emptyWord_shouldThrowIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> trie.delete("")
        );
    }

    // 61. Delete uppercase input

    @Test
    void delete_uppercaseWord_shouldThrowIllegalArgumentException() {
        trie.insert("cat");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.delete("Cat")
        );

        assertTrue(trie.search("cat"));
    }

    // 62. Delete special characters

    @Test
    void delete_wordWithSpecialCharacter_shouldThrowIllegalArgumentException() {
        trie.insert("cat");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.delete("cat!")
        );

        assertTrue(trie.search("cat"));
    }

    // 63. Delete numeric characters

    @Test
    void delete_wordWithNumericCharacter_shouldThrowIllegalArgumentException() {
        trie.insert("cat");

        assertThrows(
                IllegalArgumentException.class,
                () -> trie.delete("cat123")
        );

        assertTrue(trie.search("cat"));
    }



}
