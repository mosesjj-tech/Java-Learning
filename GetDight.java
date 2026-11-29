public class GetDight{
public static getDigits(num) {
  let str = num.toString();
  let digits = [];
  for (let index = 0; index < str.length; index++) {
    digits.push(Number(str[index]);
  }
  return digits;
}
}