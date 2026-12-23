
def reverseArray(numbers):

    reversed = []

    for index in range(len(numbers) - 1, -1, -1):

        reversed.append(numbers[index])

    return reversed


numbers = [8, 9, 4, 2, 3]

print(reverseArray(numbers))
