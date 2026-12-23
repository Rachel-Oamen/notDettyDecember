
sentence = input("Enter a sentence: ")

words = sentence.split()

count = 0

for index in range(len(words)):

    if len(words[index]) > 5:
        count += 1

print("Words longer than 5 letters:", count)
