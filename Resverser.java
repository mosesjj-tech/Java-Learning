public Resverser 
public reverseArray(arr) {
  let reversed = [];
  for (let index = arr.length - 1; index>= 0; index--) {
    reversed.push(arr[index]);
  }
  return reversed;
}
