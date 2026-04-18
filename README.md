# Projeto Gerenciamento de Funcionários

Um sistema Java para gerenciar funcionários de uma indústria com operações completas de análise salarial e administrativa.

## Estrutura do Projeto

```
Projeot/
├── src/
│   ├── Pessoa.java          # Classe base com nome e data de nascimento
│   ├── Funcionario.java     # Classe que estende Pessoa com salário e função
│   └── Principal.java       # Classe principal com todas as operações
└── README.md
```

## Compilação e Execução

### Windows (PowerShell ou CMD)

1. **Abra um terminal na pasta do projeto:**
```bash
cd c:\Users\William\Desktop\Projeot
```

2. **Compile os arquivos Java:**
```bash
javac src/*.java
```

3. **Execute a aplicação:**
```bash
java -cp src Principal
```

### Linux/Mac

1. **Navegue até a pasta do projeto:**
```bash
cd ~/Desktop/Projeot
```

2. **Compile:**
```bash
javac src/*.java
```

3. **Execute:**
```bash
java -cp src Principal
```

## Funcionalidades Implementadas

✅ 3.1 - Inserção de todos os funcionários  
✅ 3.2 - Remoção do funcionário "João"  
✅ 3.3 - Impressão com formatação (data dd/mm/aaaa, valor com separador de milhar)  
✅ 3.4 - Aumento de 10% de salário  
✅ 3.5 - Agrupamento por função em MAP  
✅ 3.6 - Impressão agrupada por função  
✅ 3.8 - Impressão de aniversariantes (outubro e dezembro)  
✅ 3.9 - Funcionário com maior idade  
✅ 3.10 - Lista em ordem alfabética  
✅ 3.11 - Total de salários  
✅ 3.12 - Salários em relação ao salário mínimo (R$ 1.212,00)  

## Dados de Exemplo

O projeto utiliza 10 funcionários (reduzido para 9 após remover João) com as seguintes funções:
- Operador de máquina
- Diretor
- Recepcionista
- Contador
- Gerente
- Eletricista

## Observações

- As datas são formatadas em `dd/MM/yyyy`
- Os valores numéricos usam separador de milhar (`.`) e separador decimal (`,`)
- O cálculo de idade é feito dinamicamente a partir da data atual
- O salário mínimo considerado é de R$ 1.212,00
