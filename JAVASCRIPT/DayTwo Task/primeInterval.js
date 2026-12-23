//prime interval

let number = parseInt(prompt("Enter A Number: "));

for (let count = 2; count <= number; count++) {

    let counter = 0;

    for (let index = 1; index <= count; index++) {

        if (count % index === 0) {

            counter++;

        }

    }

    if (counter === 2) {

        console.log(count);

    }

}
