class Node:
    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None

def preorder(root):
    if root is None:
        return []

    return [root.value] + preorder(root.left) + preorder(root.right)

def inorder(root):
    if root is None:
        return []

    return inorder(root.left) + [root.value] + inorder(root.right)

def postorder(root):
    if root is None:
        return []

    return postorder(root.left) + postorder(root.right) + [root.value]

def get_numbers():
    while True:
        print()

        try:
            numbers = input("Enter numbers separated by spaces: ")
            numbers = numbers.split()

            if len(numbers) == 0:
                print("Please enter at least one number.")
                continue

            numbers = [int(num) for num in numbers]
            return numbers

        except ValueError:
            print("Invalid input! Enter integers only.")

def get_search_value():
    while True:
        try:
            return int(input("Enter number to search: "))
        except ValueError:
            print("Invalid input! Enter an integer.")

def insert(root, value):
    if root is None:
        return Node(value)

    if value < root.value:
        root.left = insert(root.left, value)

    elif value > root.value:
        root.right = insert(root.right, value)

    return root

def build_bst(numbers):
    root = None

    for num in numbers:
        root = insert(root, num)

    return root

def program1():
    numbers = get_numbers()
    nodes = []

    for num in numbers:
        nodes.append(Node(num))

    for i in range(len(nodes)):
        left = 2 * i + 1
        right = 2 * i + 2

        if left < len(nodes):
            nodes[i].left = nodes[left]

        if right < len(nodes):
            nodes[i].right = nodes[right]

    root = nodes[0]

    print("\nPreorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))

def program2():
    numbers = get_numbers()
    root = build_bst(numbers)

    print("\nInsertion list:", numbers)
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))

def count_nodes(root):
    if root is None:
        return 0

    return 1 + count_nodes(root.left) + count_nodes(root.right)

def count_leaves(root):
    if root is None:
        return 0

    if root.left is None and root.right is None:
        return 1

    return count_leaves(root.left) + count_leaves(root.right)

def height(root):
    if root is None:
        return 0

    left_height = height(root.left)
    right_height = height(root.right)

    return 1 + max(left_height, right_height)

def program3():
    numbers = get_numbers()
    root = build_bst(numbers)

    print("\nPreorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))

    print("Unique nodes:", count_nodes(root))
    print("Leaf nodes:", count_leaves(root))
    print("Height:", height(root))

def search(root, key):
    if root is None:
        return None

    if root.value == key:
        return root

    if key < root.value:
        return search(root.left, key)

    else:
        return search(root.right, key)

def sum_nodes(root):
    if root is None:
        return 0

    return root.value + sum_nodes(root.left) + sum_nodes(root.right)

def program4():
    numbers = get_numbers()
    root = build_bst(numbers)

    print("\nFull tree")
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))

    key = get_search_value()
    result = search(root, key)

    if result is None:
        print("Value not found!")

    else:
        print("\nSubtree rooted at", key)
        print("Preorder:", preorder(result))
        print("Inorder:", inorder(result))
        print("Postorder:", postorder(result))

        print("Subtree node count:", count_nodes(result))
        print("Subtree sum:", sum_nodes(result))

def mirror_copy(root):
    if root is None:
        return None

    new_node = Node(root.value)

    new_node.left = mirror_copy(root.right)
    new_node.right = mirror_copy(root.left)

    return new_node


def program5():
    numbers = get_numbers()
    root = build_bst(numbers)

    original_preorder = preorder(root)
    original_inorder = inorder(root)
    original_postorder = postorder(root)

    print("\nOriginal tree")
    print("Preorder:", original_preorder)
    print("Inorder:", original_inorder)
    print("Postorder:", original_postorder)

    mirrored = mirror_copy(root)

    print("\nMirrored tree")
    print("Preorder:", preorder(mirrored))
    print("Inorder:", inorder(mirrored))
    print("Postorder:", postorder(mirrored))

    print("\nInorder reversed:",
          inorder(mirrored) == original_inorder[::-1])

    print("Original unchanged:",
          preorder(root) == original_preorder and
          inorder(root) == original_inorder and
          postorder(root) == original_postorder)

while True:
    print("     BINARY TREE ACTIVITIES")
    act = ["Traverse a Given Binary Tree", "Build and Traverse a BST", "Analyze a Search Tree", 
            "Search and Traverse a Subtree", "Mirror a Tree and Compare"]
    
    for i in range(len(act)):
        print(f"{i+1}. {act[i]}")  

    print("0. Exit")

    choice = input("Choose a program (0-5): ")

    switcher = {
        "1": program1,
        "2": program2,
        "3": program3,
        "4": program4,
        "5": program5
    }

    if choice in switcher:
        switcher[choice]()
        print()

    elif choice == "0":
        print("\nThank you, Good bye and See you next time!")
        break

    else:
        print("\nInvalid choice! Please only select from 0 to 5.")