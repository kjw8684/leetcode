<h2><a href="https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters">3545. Minimum Deletions for At Most K Distinct Characters</a></h2><h3>Easy</h3><hr><p>You are given a string <code>s</code> consisting of lowercase English letters, and an integer <code>k</code>.</p>
<p>Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most <code>k</code>.</p>
<p>Return the minimum number of deletions required to achieve this.</p>
<p>Example 1:<br>
Input: s = "abc", k = 2<br>
Output: 1<br>
Explanation:<br>
s has three distinct characters: 'a', 'b' and 'c', each with a frequency of 1.<br>
Since we can have at most k = 2 distinct characters, remove all occurrences of any one character from the string.<br>
For example, removing all occurrences of 'c' results in at most k distinct characters. Thus, the answer is 1.</p>
<p>Example 2:<br>
Input: s = "aabb", k = 2<br>
Output: 0<br>
Explanation:<br>
s has two distinct characters ('a' and 'b') with frequencies of 2 and 2, respectively.<br>
Since we can have at most k = 2 distinct characters, no deletions are required. Thus, the answer is 0.</p>
<p>Example 3:<br>
Input: s = "yyyzz", k = 1<br>
Output: 2<br>
Explanation:<br>
s has two distinct characters ('y' and 'z') with frequencies of 3 and 2, respectively.<br>
Since we can have at most k = 1 distinct character, remove all occurrences of any one character from the string.<br>
Removing all 'z' results in at most k distinct characters. Thus, the answer is 2.</p>
<p>Constraints:</p>
<ul>
<li>1 &lt;= s.length &lt;= 16</li>
<li>1 &lt;= k &lt;= 16</li>
<li>s consists only of lowercase English letters.</li>
</ul>
