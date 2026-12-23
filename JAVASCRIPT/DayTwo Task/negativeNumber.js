function countNegative(numbers) {

    let counter = 0;

    for (let count = 0; count < numbers.length; count++) {

        if (numbers[count] < 0) {

            counter++;

        }

    }

    return counter;

}



let numbers = [-13, -5, -15, 12, 15, 6];

console.log("how many negative number: " + countNegative(numbers));
