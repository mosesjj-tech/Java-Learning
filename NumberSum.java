public class Palindrome {
public static isPalindrome(str) {
  let chars = str.split(""); // Convert string to an array of characters
  for (let index = 0; index < chars.length / 2; index++) {
    if (chars[index] !== chars[chars.length - 1 - index]) {
      return false;
    }
  }
  return true;
}
