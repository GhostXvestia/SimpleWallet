def insertionSort(array):
    size = len(array)
    for i in range(1, size):
        a = array[i]
        j = i - 1
        
        while j >= 0 and a < array[j]:
            array[j + 1] = array[j]
            j -= 1
        array[j + 1] = a

data = [ 3, 4, 6, 1, 5 ]
insertionSort(data)
print("Hasil insertion sort:", data)