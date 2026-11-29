public Element
public containsElement(arr, target) {
  for (let index = 0; index < arr.length; index++) {
    if (arr[index] == target) {
      return true;
    }
  }
  return false;
}
