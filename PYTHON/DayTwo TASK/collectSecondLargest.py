
def collectSecondLargest(numbers, distinctOnly=True):

    largestNumber = None
    secondLargestNumber = None

    for number in numbers:

        if largestNumber is None or number > largestNumber:

            secondLargestNumber = largestNumber
            largestNumber = number

        elif (number < largestNumber if distinctOnly else number <= largestNumber) and (
            secondLargestNumber is None or number > secondLargestNumber
        ):

            secondLargestNumber = number

    return secondLargestNumber


def countNegativeNumbers(numbers):

    negativeCounter = 0

    for number in numbers:

        if number < 0:
            negativeCounter += 1

    return negativeCounter


numbers = [13, 19, 20, -7, 10, 3, -4, 5, -2]

secondLargest = collectSecondLargest(numbers)

if secondLargest is not None:
    print("Second Largest:", secondLargest)
else:
    print("No second largest value exists.")

print("Negative Numbers:", countNegativeNumbers(numbers))
