def selectionSort(array):
    size = len(array)
    for s in range(size):
        min_idx = s
        for i in range(s + 1, size):
            if array[i] < array[min_idx]:
                min_idx = i
        
        array[s], array[min_idx] = array[min_idx], array[s]

data = [ 3, 4, 6, 1, 5 ]
selectionSort(data)
print("Hasil selection sort:", data)