def bubbleSort(array):
    n = len(array)
    for i in range(n):
        for j in range(0, n - i - 1):
            if array[j] > array[j + 1]:
                array[j], array[j + 1] = array[j + 1], array[j]

data = [ 3, 4, 6, 1, 5 ]
bubbleSort(data)
print("Hasil bubble sort array:", data)