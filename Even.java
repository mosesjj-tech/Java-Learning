public class Even{
public getEvenPositions(arr) {
  let result = [];
  for (let index = 0; index < arr.length; index += 2) {
    result.push(arr[index]);
  }
  return result;
}
}