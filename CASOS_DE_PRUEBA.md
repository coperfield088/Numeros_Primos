# Casos de Prueba - Programa de Teoría de Números

Este documento presenta dos casos de prueba para cada uno de los tres algoritmos implementados, demostrando el correcto funcionamiento del programa.

---

## Algoritmo 1: Verificación de Primalidad

### Caso de Prueba 1.1: Número Primo

**Entrada:** `N = 17`

**Proceso:**
- Se cuentan los divisores de 17
- Divisores encontrados: 1, 17
- Total de divisores: 2

**Resultado:** `"Es primo"` ✓

**Justificación:**
17 es un número primo porque solo tiene dos divisores (1 y él mismo). No es divisible por ningún número entre 2 y 16.

---

### Caso de Prueba 1.2: Número No Primo

**Entrada:** `N = 20`

**Proceso:**
- Se cuentan los divisores de 20
- Divisores encontrados: 1, 2, 4, 5, 10, 20
- Total de divisores: 6

**Resultado:** `"No es primo"` ✓

**Justificación:**
20 no es primo porque tiene más de dos divisores. Su factorización prima es: **20 = 2² × 5**

---

## Algoritmo 2: Verificación de Coprimalidad (Algoritmo de Euclides)

### Caso de Prueba 2.1: Números Coprimos

**Entrada:** `A = 14, B = 25`

**Proceso (Algoritmo de Euclides):**
```
MCD(14, 25) = MCD(25, 14)
MCD(25, 14) = MCD(14, 25 % 14) = MCD(14, 11)
MCD(14, 11) = MCD(11, 14 % 11) = MCD(11, 3)
MCD(11, 3)  = MCD(3, 11 % 3)   = MCD(3, 2)
MCD(3, 2)   = MCD(2, 3 % 2)    = MCD(2, 1)
MCD(2, 1)   = MCD(1, 2 % 1)    = MCD(1, 0)
MCD final: 1
```

**Resultado:** `"Son coprimos"` ✓

**Justificación:**
14 y 25 son coprimos porque su MCD es 1. No comparten factores primos:
- 14 = 2 × 7
- 25 = 5²

---

### Caso de Prueba 2.2: Números NO Coprimos

**Entrada:** `A = 12, B = 18`

**Proceso (Algoritmo de Euclides):**
```
MCD(12, 18) = MCD(18, 12)
MCD(18, 12) = MCD(12, 18 % 12) = MCD(12, 6)
MCD(12, 6)  = MCD(6, 12 % 6)   = MCD(6, 0)
MCD final: 6
```

**Resultado:** `"No son coprimos"` ✓

**Justificación:**
12 y 18 NO son coprimos porque su MCD es 6 (≠ 1). Comparten factores primos:
- 12 = 2² × 3
- 18 = 2 × 3²

Ambos son divisibles por 2 y por 3.

---

## Algoritmo 3: Posición de Número Primo (Criba de Eratóstenes)

### Caso de Prueba 3.1: Número Primo Válido

**Entrada:** `N = 23`

**Proceso:**
1. Se genera la criba de Eratóstenes hasta 100,000
2. Lista de primos generada: `[2, 3, 5, 7, 11, 13, 17, 19, 23, 29, ...]`
3. Se busca 23 en la lista
4. Se encuentra en el índice 8 (base 0)
5. Posición ordinal: 8 + 1 = 9

**Resultado:** `"La posición de 23 es: 9"` ✓

**Justificación:**
23 es el noveno número primo en la secuencia.

**Secuencia de los primeros 9 primos:**
```
2, 3, 5, 7, 11, 13, 17, 19, 23
```

---

### Caso de Prueba 3.2: Número NO Primo

**Entrada:** `N = 100`

**Proceso:**
1. Se genera la criba de Eratóstenes hasta 100,000
2. Lista de primos generada: `[2, 3, 5, 7, 11, ...]`
3. Se busca 100 en la lista
4. 100 NO está en la lista de primos

**Resultado:** `"100 NO es número primo"` ✓

**Justificación:**
100 no es primo porque es divisible por varios números. Su factorización prima es: **100 = 2² × 5²**

Por lo tanto, no aparece en la lista de primos generada.

---

## Resumen de Validación

### Resultados de las Pruebas

| Algoritmo | Casos Exitosos | Total | Estado |
|-----------|----------------|-------|--------|
| Verificación de Primalidad | 2/2 | 2 | ✓ |
| Verificación de Coprimalidad | 2/2 | 2 | ✓ |
| Posición de Número Primo | 2/2 | 2 | ✓ |
| **TOTAL** | **6/6** | **6** | **✓** |

### Funcionalidades Validadas

El programa demuestra un funcionamiento correcto en:

1. ✓ Identificación de números primos y compuestos
2. ✓ Cálculo del MCD mediante el Algoritmo de Euclides
3. ✓ Verificación de coprimalidad entre dos números
4. ✓ Generación eficiente de primos con la Criba de Eratóstenes
5. ✓ Determinación de la posición ordinal de números primos
6. ✓ Manejo correcto de casos donde el número NO es primo

---

## Ejecución de las Pruebas

Para ejecutar estos casos de prueba manualmente:

### Algoritmo 1
```bash
cd src
java NumeroPrimo
# Seleccionar opción 1
# Ingresar: 17 (debe mostrar "Es primo")
# Seleccionar opción 1
# Ingresar: 20 (debe mostrar "No es primo")
```

### Algoritmo 2
```bash
cd src
java NumeroPrimo
# Seleccionar opción 2
# Ingresar: 14, 25 (debe mostrar "Son coprimos")
# Seleccionar opción 2
# Ingresar: 12, 18 (debe mostrar "No son coprimos")
```

### Algoritmo 3
```bash
cd src
java NumeroPrimo
# Seleccionar opción 3
# Ingresar: 23 (debe mostrar "La posición de 23 es: 9")
# Seleccionar opción 3
# Ingresar: 100 (debe mostrar "100 NO es número primo")
```