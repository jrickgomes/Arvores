# Exercícios de Percursos em Árvores Binárias

Este repositório contém a resolução dos exercícios propostos sobre percursos em árvores binárias (Pré-Ordem, Em-Ordem e Pós-Ordem).

## Estrutura da Árvore

A árvore binária utilizada nos exercícios é a seguinte:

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

## Arquivos

- `TreeTraversals.java`: Implementação da estrutura de dados da árvore e das funções de percurso em Java. O código também calcula e imprime as respostas dos exercícios.
- `RESPOSTAS.md`: Documento com a resolução detalhada de cada exercício, incluindo o passo a passo dos percursos.

## Como Executar

Para executar o código e verificar os resultados, você precisa ter o Java Development Kit (JDK) instalado.

1. Clone o repositório:
   \`\`\`bash
   git clone [URL_DO_SEU_REPOSITORIO]
   cd exercicios_arvores
   \`\`\`

2. Compile e execute o código Java:
   \`\`\`bash
   javac TreeTraversals.java
   java TreeTraversals
   \`\`\`

O script irá imprimir os percursos completos e as respostas para as questões.
