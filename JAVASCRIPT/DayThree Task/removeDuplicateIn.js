function removeDuplicate(numbers) {
  let filteredNumbers = [];

  for (let recentIndex = 0; recentIndex < numbers.length; recentIndex++) {
    let isDuplicate = false;

    for (let checkIndex = 0; checkIndex < filteredNumbers.length; checkIndex++) {
      if (numbers[recentIndex] === filteredNumbers[checkIndex]) {
        isDuplicate = true;
        break;
      }
    }

    if (!isDuplicate) {
      filteredNumbers.push(numbers[recentIndex]);
    }
  }

  return filteredNumbers;
}

console.log(removeDuplicate([1, 9, 9, 7, 5]));
