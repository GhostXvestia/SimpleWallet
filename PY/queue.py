queue = ["Ghost", "Price", "Soap"]

def enqueue(data):
    queue.append(data)
    print("Enqueue:", data)
    print("Queue setelah enqueue:", queue)

def dequeue():
    if len(queue) > 0:
        data = queue.pop(0)
        print("Dequeue:", data)
    else:
        print("Queue Kosong")

def peek():
    if len(queue) > 0:
        print("Peek (Depan):", queue[0])

def size():
    print("Size:", len(queue))

print("Queue awal:", queue)
enqueue("Alejandro")
peek()
dequeue()
size()