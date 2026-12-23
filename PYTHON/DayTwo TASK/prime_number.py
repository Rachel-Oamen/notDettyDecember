
print("Enter A Number:")

number = int(input())

for count in range(2, number + 1):

    counter = 0

    for index in range(1, count + 1):

        if count % index == 0:

            counter += 1

    if counter == 2:

        print(count)
