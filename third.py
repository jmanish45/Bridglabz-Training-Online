marks = [
    [80, 70, 90],
    [60, 80, 70],
    [100, 90, 80]
]

n = len(marks)
m = len(marks[0])

for i in range(n):
    sum = 0
    for j in range(m):
        sum += marks[i][j]
    average = sum / m

    print(f"Student {i} Avg: {average}")


for j in range(m):
    sum = 0

    for i in range(n):
        sum += marks[i][j]
    average = sum / n
    print(f"Subject {j+1} Avg: {average}")
    