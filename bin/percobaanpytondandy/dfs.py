def dfs(graph, start, visited=None):
    if visited is None:
        visited = set()
        
    print(start, end=' ')
    visited.add(start)
    
    for neighbor in graph[start]:
        if neighbor not in visited:
            dfs(graph, neighbor, visited)

# Representasi graf
graph = {
    'K': ['H', 'I', 'M'],
    'H': ['D', 'A'],
    'I': ['E', 'J'],
    'M': [],
    'D': ['A'],
    'E': ['B'],
    'J': ['F', 'G'],
    'A': [],
    'B': [],
    'F': ['C'],
    'C': [],
    'G': ['L'],
    'L': []
}

# Menjalankan DFS
print("\nDFS Traversal:")
dfs(graph, 'K')
