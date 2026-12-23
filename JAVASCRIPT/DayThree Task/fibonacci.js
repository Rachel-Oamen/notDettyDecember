
const fibonacci() {

    let first = 0;
    let second = 1;

    while (first <= 100) {

        console.log(first);

        let next = first + second;

        first = second;
        second = next;
    }
}

fibonacci();
