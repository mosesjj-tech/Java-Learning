public class Ternate{
public static ternateCombine(arr1, arr2) {
  let result = [];
  let maxLength = Math.max(arr1.length, arr2.length);
  for (let index = 0; index < maxLength; index++) {
    if (index < arr1.length) result.push(arr1[index]);
    if (index < arr2.length) result.push(arr2[index]);
  }
  return result;
}
