public class Total{
public static runningTotal(arr) {
  let totals = [];
  let sum = 0;
  for (let index = 0; index < arr.length; index++) {
    sum += arr[index];
    totals.push(sum);
  }
  return totals;
}
}