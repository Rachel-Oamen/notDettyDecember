for day in range(1, 13):

    match day:
        case 1:
            dayIndex = "first"
        case 2:
            dayIndex = "second"
        case 3:
            dayIndex = "third"
        case 4:
            dayIndex = "fourth"
        case 5:
            dayIndex = "fifth"
        case 6:
            dayIndex = "sixth"
        case 7:
            dayIndex = "seventh"
        case 8:
            dayIndex = "eighth"
        case 9:
            dayIndex = "ninth"
        case 10:
            dayIndex = "tenth"
        case 11:
            dayIndex = "eleventh"
        case 12:
            dayIndex = "twelfth"

    print(f"On the {dayIndex} day of Christmas, my true love sent to me:")

    for gift_day in range(day, 0, -1):
        match gift_day:
            case 12:
                gift = "twelve drummers drumming"
            case 11:
                gift = "eleven pipers piping"
            case 10:
                gift = "ten lords a-leaping"
            case 9:
                gift = "nine ladies dancing"
            case 8:
                gift = "eight maids a-milking"
            case 7:
                gift = "seven swans a-swimming"
            case 6:
                gift = "six geese a-laying"
            case 5:
                gift = "five gold rings"
            case 4:
                gift = "four calling birds"
            case 3:
                gift = "Three French hens,"
            case 2:
                gift = "Two turtle doves,"
            case 1:
                gift = "A partridge in a pear tree"

        print(gift)

    print()
