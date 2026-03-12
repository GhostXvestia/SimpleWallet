stack = ["Laptop", "Monitor", "Keyboard", "Mouse"]

def push(data):
    stack.append(data)
    print("Push:", data)
    print("Stack setelah push:", stack)

def peek():
    if len(stack) > 0:
        print("Peek (Teratas):", stack[-1])
    else:
        print("Stack Kosong")

def pop():
    if len(stack) > 0:
        data = stack.pop()
        print("Pop:", data)
    else:
        print("Stack Kosong")

def size():
    print("Size:", len(stack))

# Testing
print("Stack awal:", stack)
push("Headset")
peek()
pop()
size()