from collections import deque

def bfs(graph, start):
    visited = set()
    queue = deque([start])
    traversal_order = []

    
    
    while queue:
        node = queue.popleft()
        if node not in visited:
            print(node, end=' ')
            visited.add(node)
            queue.extend(graph[node])

# Representasi graf berdasarkan gambar
graph = {
    'K': ['H', 'I', 'M'],
    'H': ['D', 'I', 'M', 'K'],
    'I': ['E', 'J', 'M', 'H'],
    'M': ['K', 'H'],
    'D': ['A', 'E', 'H'],
    'E': ['B', 'F', 'D', 'I'],
    'J': ['G', 'I'],
    'A': ['B', 'D'],
    'B': ['A', 'C', 'E'],
    'F': ['C', 'G', 'E'],
    'C': ['B', 'F', 'L'],
    'G': ['F', 'J', 'L'],
    'L': ['C', 'G']
}


# Menjalankan BFS dan DFS
print("BFS Traversal:")
bfs(graph, 'K')

  