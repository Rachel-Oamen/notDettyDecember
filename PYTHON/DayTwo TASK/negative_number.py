def countNegative(numbers):

    counter = 0

    for count in range(len(numbers)):

        if numbers[count] < 0:

            counter += 1

    return counter


numbers = [-9, -5, -7, -8, 12, 13]

print("how many negative Numbers:", countNegative(numbers))
