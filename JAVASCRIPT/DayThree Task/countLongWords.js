
const countLongWords() {

    let sentence = prompt("Enter a sentence:");

    let words = sentence.split(" ");

    let count = 0;

    for (let index = 0; index < words.length; index++) {

        if (words[index].length > 5) {
            count++;
        }
    }

    console.log(countLongWords(count));
}
