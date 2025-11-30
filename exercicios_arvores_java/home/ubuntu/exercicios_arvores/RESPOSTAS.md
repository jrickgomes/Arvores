# Resolução dos Exercícios de Percursos em Árvores Binárias

A árvore binária utilizada em todos os exercícios é a seguinte:

- **Raiz:** 2
- **Subárvore Esquerda (L):**
    - Raiz: 7
    - Filho Esquerdo de 7: 2
    - Filho Direito de 7: 6
        - Filho Esquerdo de 6: 5
        - Filho Direito de 6: 11
- **Subárvore Direita (R):**
    - Raiz: 5
    - Filho Esquerdo de 5: 9
        - Filho Esquerdo de 9: 4
        - Filho Direito de 9: (Nulo)
    - Filho Direito de 5: (Nulo)

---

## 1. Percursos na Árvore

### Percurso Pré-Ordem (Raiz, Esquerda, Direita)
1. Raiz: **2**
2. Esquerda (Subárvore de 7):
    1. Raiz: **7**
    2. Esquerda (Subárvore de 2): **2**
    3. Direita (Subárvore de 6):
        1. Raiz: **6**
        2. Esquerda (Subárvore de 5): **5**
        3. Direita (Subárvore de 11): **11**
3. Direita (Subárvore de 5):
    1. Raiz: **5**
    2. Esquerda (Subárvore de 9):
        1. Raiz: **9**
        2. Esquerda (Subárvore de 4): **4**
        3. Direita: (Nulo)
    3. Direita: (Nulo)

**Percurso Pré-Ordem Completo:** `2, 7, 2, 6, 5, 11, 5, 9, 4`

### Percurso Em-Ordem (Esquerda, Raiz, Direita)
1. Esquerda (Subárvore de 7):
    1. Esquerda (Subárvore de 2): **2**
    2. Raiz: **7**
    3. Direita (Subárvore de 6):
        1. Esquerda (Subárvore de 5): **5**
        2. Raiz: **6**
        3. Direita (Subárvore de 11): **11**
2. Raiz: **2**
3. Direita (Subárvore de 5):
    1. Esquerda (Subárvore de 9):
        1. Esquerda (Subárvore de 4): **4**
        2. Raiz: **9**
        3. Direita: (Nulo)
    2. Raiz: **5**
    3. Direita: (Nulo)

**Percurso Em-Ordem Completo:** `2, 7, 5, 6, 11, 2, 4, 9, 5`

### Percurso Pós-Ordem (Esquerda, Direita, Raiz)
1. Esquerda (Subárvore de 7):
    1. Esquerda (Subárvore de 2): **2**
    2. Direita (Subárvore de 6):
        1. Esquerda (Subárvore de 5): **5**
        2. Direita (Subárvore de 11): **11**
        3. Raiz: **6**
    3. Raiz: **7**
2. Direita (Subárvore de 5):
    1. Esquerda (Subárvore de 9):
        1. Esquerda (Subárvore de 4): **4**
        2. Direita: (Nulo)
        3. Raiz: **9**
    2. Direita: (Nulo)
    3. Raiz: **5**
3. Raiz: **2**

**Percurso Pós-Ordem Completo:** `2, 5, 11, 6, 7, 4, 9, 5, 2`

---

## 2. Respostas dos Exercícios

### Exercício 02 (Imagem 1): Qual o 1º elemento do percurso Pré-Ordem?
O percurso Pré-Ordem é: `2, 7, 2, 6, 5, 11, 5, 9, 4`.
**Resposta:** O 1º elemento é **2**.

### Exercício 04 (Imagem 1): Qual a soma do 6º e do 7º elemento do percurso Pré-Ordem?
O percurso Pré-Ordem é: `2, 7, 2, 6, 5, 11, 5, 9, 4`.
- 6º elemento: **11**
- 7º elemento: **5**
- Soma: $11 + 5 = 16$
**Resposta:** A soma é **16**.

### Exercício 01 (Imagem 2): Qual o 3º elemento do percurso Em-Ordem?
O percurso Em-Ordem é: `2, 7, 5, 6, 11, 2, 4, 9, 5`.
**Resposta:** O 3º elemento é **5**.

### Exercício 02 (Imagem 2): Qual o 5º elemento do percurso Pós-Ordem?
O percurso Pós-Ordem é: `2, 5, 11, 6, 7, 4, 9, 5, 2`.
**Resposta:** O 5º elemento é **7**.

---

## 3. Implementação em Python

O arquivo `tree_traversals.py` contém a implementação da árvore e das funções para calcular os percursos.

```python
class Node:
    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None

def pre_order_traversal(node, result):
    if node:
        result.append(node.value)
        pre_order_traversal(node.left, result)
        pre_order_traversal(node.right, result)

def in_order_traversal(node, result):
    if node:
        in_order_traversal(node.left, result)
        result.append(node.value)
        in_order_traversal(node.right, result)

def post_order_traversal(node, result):
    if node:
        post_order_traversal(node.left, result)
        post_order_traversal(node.right, result)
        result.append(node.value)

# Construção da Árvore
# Raiz: 2
root = Node(2)

# Subárvore Esquerda (7)
root.left = Node(7)
root.left.left = Node(2)
root.left.right = Node(6)
root.left.right.left = Node(5)
root.left.right.right = Node(11)

# Subárvore Direita (5)
root.right = Node(5)
root.right.left = Node(9)
root.right.left.left = Node(4)

# Cálculo dos Percursos
pre_order = []
pre_order_traversal(root, pre_order)

in_order = []
in_order_traversal(root, in_order)

post_order = []
post_order_traversal(root, post_order)

# Respostas dos Exercícios
# Ex 02 (Pré-Ordem): 1º elemento
ex_02_pre_order = pre_order[0]

# Ex 04 (Pré-Ordem): Soma do 6º e 7º elemento
ex_04_pre_order_sum = pre_order[5] + pre_order[6]

# Ex 01 (Em-Ordem): 3º elemento
ex_01_in_order = in_order[2]

# Ex 02 (Pós-Ordem): 5º elemento
ex_02_post_order = post_order[4]

# Impressão dos Resultados
print(f"Percurso Pré-Ordem: {pre_order}")
print(f"Percurso Em-Ordem: {in_order}")
print(f"Percurso Pós-Ordem: {post_order}")
print("-" * 30)
print(f"Exercício 02 (Pré-Ordem): 1º elemento = {ex_02_pre_order}")
print(f"Exercício 04 (Pré-Ordem): Soma do 6º ({pre_order[5]}) e 7º ({pre_order[6]}) elemento = {ex_04_pre_order_sum}")
print(f"Exercício 01 (Em-Ordem): 3º elemento = {ex_01_in_order}")
print(f"Exercício 02 (Pós-Ordem): 5º elemento = {ex_02_post_order}")
```
