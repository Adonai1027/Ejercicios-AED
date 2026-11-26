// =============================================================================
// EJERCICIO 4.1 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Diseñar un algoritmo para acceder, eliminar o insertar el k-ésimo elemento 
// de una lista (siendo k una posición dada). Si la lista está vacía o si el valor 
// de k está fuera del rango del índice de la lista, invocar al procedimiento de ERROR. 
// En cualquier otro caso, efectuar el procedimiento solicitado.
// =============================================================================

Accion Ejercicio_4_1 Es
Ambiente
   NODO = Registro
      dato: ENTERO
      .
      .
      .
      prox: PUNTERO A NODO
   FR
   prim: PUNTERO A NODO
   
   k, opcion, valor_nuevo: ENTERO

   Procedimiento Error() Es
      Escribir('ERROR: Lista vacia o posicion k fuera de rango')
   FP

   // -----------------------------------------------------------------------
   // 1. ACCEDER AL K-ÉSIMO ELEMENTO (k >= 1)
   // -----------------------------------------------------------------------
   Procedimiento Acceder(prim: PUNTERO A NODO; k: ENTERO) Es
      Ambiente
         p: PUNTERO A NODO
         i: ENTERO
      Proceso
         Si (prim = NIL) O (k < 1) Entonces
            Error()
         Sino
            p := prim
            i := 1
            // Avanzamos hasta la posición k o hasta que se termine la lista
            Mientras (p <> NIL) Y (i < k) Hacer
               p := *p.prox
               i := i + 1 //3
            FM

            Si p = NIL Entonces
               // Significa que k superó la cantidad de nodos
               Error()
            Sino
               Escribir('Elemento en posicion ', k, ': ', *p.dato)
            FS
         FS
   FP

   // -----------------------------------------------------------------------
   // 2. ELIMINAR EL K-ÉSIMO ELEMENTO (k >= 1)
   // -----------------------------------------------------------------------
   Procedimiento Eliminar(prim: PUNTERO A NODO; k: ENTERO) Es
      Ambiente
         p, ant: PUNTERO A NODO
         i: ENTERO
      Proceso
         Si (prim = NIL) O (k < 1) Entonces
            Error()
         Sino
            p := prim
            ant := NIL
            i := 1

            Mientras (p <> NIL) Y (i < k) Hacer
               ant := p
               p := *p.prox
               i := i + 1
            FM

            Si p = NIL Entonces
               // Posición k fuera de rango
               Error()
            Sino
               // Si k = 1, eliminamos la cabeza
               Si p = prim Entonces
                  prim := *p.prox
               Sino
                  // Si k > 1, puenteamos el nodo anterior con el siguiente
                  *ant.prox := *p.prox
               FS
               Escribir('Elemento eliminado: ', *p.dato)
               Disponer(p)
            FS
         FS
   FP

   // -----------------------------------------------------------------------
   // 3. INSERTAR EN LA K-ÉSIMA POSICIÓN
   // Regla de rango de inserción:
   // - Si la lista tiene N elementos, las posiciones válidas para insertar
   //   son desde 1 hasta N + 1 (donde N + 1 es insertar al final).
   // - Si la lista está vacía (N = 0) y k = 1, se permite insertar.
   // - Si k < 1 o k > N + 1, es fuera de rango -> Error().
   // -----------------------------------------------------------------------
   Procedimiento Insertar(prim: PUNTERO A NODO; k: ENTERO; valor: ENTERO) Es
      Ambiente
         p, ant, q: PUNTERO A NODO
         i: ENTERO
      Proceso
         Si (k < 1) Entonces
            Error()
         Sino
            Si (prim = NIL) Entonces
               // Si está vacía solo se puede insertar en la posición 1
               Si (k = 1) Entonces
                  Nuevo(q)
                  *q.dato := valor
                  *q.prox := NIL
                  prim := q
                  Escribir('Elemento insertado en la primera posicion')
               Sino
                  Error()
               FS
            Sino
               // Lista con elementos: buscamos la posición k
               p := prim
               ant := NIL
               i := 1

               Mientras (p <> NIL) Y (i < k) Hacer
                  ant := p
                  p := *p.prox
                  i := i + 1
               FM

               // Si i = k podemos insertar (ya sea al inicio, en el medio, o justo al final en p = NIL)
               Si (i = k) Entonces
                  Nuevo(q)
                  *q.dato := valor
                  Si (p = prim) Entonces
                     // Caso k = 1 (nuevo primer elemento)
                     *q.prox := prim
                     prim := q
                  Sino
                     // Caso medio o final
                     *q.prox := p
                     *ant.prox := q
                  FS
                  Escribir('Elemento insertado con exito en posicion ', k)
               Sino
                  // k superó el rango (k > N + 1)
                  Error()
               FS
            FS
         FS
   FP

Proceso
   // Algoritmo principal: menú o selección de operación
   // Se asume que 'prim' ya puede venir cargada o inicializada
   Escribir('Seleccione la operacion deseada: 1: Acceder | 2: Eliminar | 3: Insertar')
   Leer(opcion)

   Escribir('Ingrese la posicion k:')
   Leer(k)

   Segun opcion Hacer
      1: Acceder(prim, k)
      2: Eliminar(prim, k)
      3: 
         Escribir('Ingrese el valor a insertar:')
         Leer(valor_nuevo)
         Insertar(prim, k, valor_nuevo)
      De Otro Modo:
         Escribir('Opcion invalida')
   FS
FinAccion

// =============================================================================
// EJERCICIO 4.2 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Se dispone de una lista simplemente encadenada de números enteros, diseñar 
// un algoritmo que a partir de ella genere otra lista conteniendo los nodos 
// cuyos datos terminan en cero; dichos elementos deberán ser eliminados de la 
// lista original. Se asume que la lista está cargada, y que el algoritmo recibe 
// como parámetro de entrada la dirección del primer elemento.
// =============================================================================
Accion Ejercicio_4_2(prim_orig: PUNTERO A NODO; prim_nue: PUNTERO A NODO) Es
Ambiente
   NODO = Registro
      dato: ENTERO
      prox: PUNTERO A NODO
   FR

   p, ant, aux, ult_nue: PUNTERO A NODO

Proceso
   prim_nue := NIL
   ult_nue := NIL
   p := prim_orig
   ant := NIL

   Mientras (p <> NIL) Hacer
      // Un número termina en 0 si (dato MOD 10 = 0)
      Si (*p.dato MOD 10 = 0) Entonces
         aux := p // Guardamos el nodo a desacoplar de la original

         // 1. Lo desenlazamos de la lista original
         Si (p = prim_orig) Entonces
            prim_orig := *p.prox
            p := prim_orig
         Sino
            *ant.prox := *p.prox
            p := *p.prox
         FS

         // 2. Lo enganchamos en la nueva lista (carga encolada / al final)
         *aux.prox := NIL
         Si (prim_nue = NIL) Entonces
            prim_nue := aux
            ult_nue := aux
         Sino
            *ult_nue.prox := aux
            ult_nue := aux
         FS
      Sino
         // No termina en cero: solo avanzamos
         ant := p
         p := *p.prox
      FS
   FM
FinAccion


// =============================================================================
// EJERCICIO 4.3 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Dada una lista simplemente encadenada de números diseñar un algoritmo 
// que calcule en forma independiente: La suma de los números impares, 
// y la suma de los números pares.
// =============================================================================
Accion Ejercicio_4_3(prim: PUNTERO A NODO) Es
Ambiente
   NODO = Registro
      dato: ENTERO
      prox: PUNTERO A NODO
   FR

   p: PUNTERO A NODO
   suma_pares, suma_impares: ENTERO

Proceso
   suma_pares := 0
   suma_impares := 0
   p := prim

   Mientras (p <> NIL) Hacer
      Si (*p.dato MOD 2 = 0) Entonces
         suma_pares := suma_pares + *p.dato
      Sino
         suma_impares := suma_impares + *p.dato
      FS
      p := *p.prox
   FM

   Escribir('Suma de numeros pares: ', suma_pares)
   Escribir('Suma de numeros impares: ', suma_impares)
FinAccion


// =============================================================================
// EJERCICIO 4.4 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Se dispone de una lista simplemente encadenada cuyos registros están 
// ordenados en forma ascendente por una clave de tipo entero; diseñar un 
// algoritmo que invierta el orden de la lista.
// (Inversión in-place reorientando punteros)
// =============================================================================
Accion Ejercicio_4_4(prim: PUNTERO A NODO) Es
Ambiente
   NODO = Registro
      clave: ENTERO
      prox: PUNTERO A NODO
   FR

   p, ant, sig: PUNTERO A NODO

Proceso
   ant := NIL
   p := prim

   Mientras (p <> NIL) Hacer
      sig := *p.prox  // Guardamos el siguiente nodo original
      *p.prox := ant  // Reorientamos el puntero hacia atrás
      ant := p        // Avanzamos 'ant' a la posición actual
      p := sig        // Avanzamos 'p' al siguiente nodo original
   FM

   prim := ant // 'ant' queda apuntando al último elemento original, que es la nueva cabeza
FinAccion


// =============================================================================
// EJERCICIO 4.5 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Dada una lista simplemente encadenada que contiene datos de todas las 
// provincias de la República Argentina: nombre, capital, cantidad total de 
// habitantes y cantidad de analfabetos, y está ordenada en forma decreciente 
// por número de habitantes analfabetos, generar otras tres listas que 
// contengan el nombre, la capital y el porcentaje de analfabetos de las 
// Provincias que respondan a las siguientes restricciones:
// L1: <= 10 % analfabetos
// L2: 16 a 25 % analfabetos
// L3: >= 26 % analfabetos
// =============================================================================
Accion Ejercicio_4_5(prim_orig: PUNTERO A NODO_PROV) Es
Ambiente
   NODO_PROV = Registro
      nombre: AN(30)
      capital: AN(30)
      cant_hab: ENTERO
      cant_analf: ENTERO
      
      prox: PUNTERO A NODO_PROV
   FR

   NODO_SALIDA = Registro
      nombre: AN(30)
      capital: AN(30)
      porc_analf: REAL
      prox: PUNTERO A NODO_SALIDA
   FR

   p: PUNTERO A NODO_PROV
   q: PUNTERO A NODO_SALIDA
   prim1, ult1, prim2, ult2, prim3, ult3: PUNTERO A NODO_SALIDA
   porc: REAL

   // Procedimiento para encolar en una lista de salida
   Procedimiento Encolar(prim_l, ult_l: PUNTERO A NODO_SALIDA; nodo_nuevo: PUNTERO A NODO_SALIDA) Es
      *nodo_nuevo.prox := NIL
      Si (prim_l = NIL) Entonces
         prim_l := nodo_nuevo
         ult_l := nodo_nuevo
      Sino
         *ult_l.prox := nodo_nuevo
         ult_l := nodo_nuevo
      FS
   FP

Proceso
   prim1 := NIL; ult1 := NIL
   prim2 := NIL; ult2 := NIL
   prim3 := NIL; ult3 := NIL

   p := prim_orig

   Mientras (p <> NIL) Hacer
      porc := (*p.cant_analf * 100) / *p.cant_hab

      // Clasificación por porcentaje
      Si (porc <= 10.0) Entonces
         Nuevo(q)
         *q.nombre := *p.nombre
         *q.capital := *p.capital
         *q.porc_analf := porc
         Encolar(prim1, ult1, q)
      Sino
         Si (porc >= 16.0) Y (porc <= 25.0) Entonces
            Nuevo(q)
            *q.nombre := *p.nombre
            *q.capital := *p.capital
            *q.porc_analf := porc
            Encolar(prim2, ult2, q)
         Sino
            Si (porc >= 26.0) Entonces
               Nuevo(q)
               *q.nombre := *p.nombre
               *q.capital := *p.capital
               *q.porc_analf := porc
               Encolar(prim3, ult3, q)
            FS
         FS
      FS

      p := *p.prox
   FM
FinAccion


// =============================================================================
// EJERCICIO 4.6 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Restaurante ÑOQUIS - Sistema de atención a clientes con lista simple ordenada
// por Nombre del Cliente.
// Funciones:
// 1. Añadir cliente al ser atendido (inserción ordenada por Nombre).
// 2. Registrar su consumo (acumular monto al total consumido).
// 3. Realizar el cobro (emitir ticket con Nombre, Fecha, Número de Mesa y Total).
// 4. Eliminar del listado de atención tras el cobro.
// =============================================================================
Accion Ejercicio_4_6 Es
Ambiente
   FECHA = Registro
      dia: 1..31
      mes: 1..12
      anio: ENTERO
   FR

   NODO = Registro
      nombre: AN(30)
      mesa: ENTERO
      fecha: FECHA
      total_consumido: REAL
      prox: PUNTERO A NODO
   FR

   prim: PUNTERO A NODO
   opcion, num_mesa: ENTERO
   nom_buscado: AN(30)
   monto: REAL
   fec_hoy: FECHA

   // 1. Añadir cliente ordenado alfabéticamente por Nombre
   Procedimiento AgregarCliente(prim: PUNTERO A NODO; nom: AN(30); num_m: ENTERO; f: FECHA) Es
      Ambiente
         p, ant, q: PUNTERO A NODO
      Proceso
         Nuevo(q)
         *q.nombre := nom
         *q.mesa := num_m
         *q.fecha := f
         *q.total_consumido := 0
         *q.prox := NIL

         Si (prim = NIL) Entonces
            prim := q
         Sino
            p := prim
            ant := NIL
            Mientras (p <> NIL) Y (*p.nombre < nom) Hacer
               ant := p
               p := *p.prox
            FM

            Si (p = prim) Entonces
               *q.prox := prim
               prim := q
            Sino
               *q.prox := p
               *ant.prox := q
            FS
         FS
         Escribir('Cliente registrado con exito')
   FP

   // 2. Registrar consumo (buscar por nombre y acumular)
   Procedimiento RegistrarConsumo(prim: PUNTERO A NODO; nom: AN(30); importe: REAL) Es
      Ambiente
         p: PUNTERO A NODO
      Proceso
         p := prim
         Mientras (p <> NIL) Y (*p.nombre < nom) Hacer
            p := *p.prox
         FM

         Si (p <> NIL) Y (*p.nombre = nom) Entonces
            *p.total_consumido := *p.total_consumido + importe
            Escribir('Consumo registrado. Total acumulado: $', *p.total_consumido)
         Sino
            Escribir('Cliente no encontrado en la lista')
         FS
   FP

   // 3 y 4. Cobrar y Eliminar de la lista de atención
   Procedimiento CobrarYEliminar(prim: PUNTERO A NODO; nom: AN(30)) Es
      Ambiente
         p, ant: PUNTERO A NODO
      Proceso
         p := prim
         ant := NIL

         Mientras (p <> NIL) Y (*p.nombre < nom) Hacer
            ant := p
            p := *p.prox
         FM

         Si (p <> NIL) Y (*p.nombre = nom) Entonces
            // Emitir Ticket
            Escribir('========== TICKET DE COBRO ==========')
            Escribir('Cliente: ', *p.nombre)
            Escribir('Mesa: ', *p.mesa)
            Escribir('Fecha: ', *p.fecha.dia, '/', *p.fecha.mes, '/', *p.fecha.anio)
            Escribir('Total a Pagar: $', *p.total_consumido)
            Escribir('=====================================')

            // Eliminar de la lista
            Si (p = prim) Entonces
               prim := *p.prox
            Sino
               *ant.prox := *p.prox
            FS
            Disponer(p)
            Escribir('Mesa liberada y cliente eliminado del listado.')
         Sino
            Escribir('Error: Cliente no encontrado para cobro.')
         FS
   FP

Proceso
   prim := NIL
   opcion := 0

   Mientras (opcion <> 4) Hacer
      Escribir('MENU RESTAURANTE NOQUIS:')
      Escribir('1. Agregar cliente')
      Escribir('2. Registrar consumo')
      Escribir('3. Cobrar y liberar cliente')
      Escribir('4. Salir')
      Leer(opcion)

      Segun opcion Hacer
         1:
            Escribir('Ingrese nombre del cliente:')
            Leer(nom_buscado)
            Escribir('Ingrese numero de mesa:')
            Leer(num_mesa)
            Escribir('Ingrese fecha (dia, mes, anio):')
            Leer(fec_hoy.dia, fec_hoy.mes, fec_hoy.anio)
            AgregarCliente(prim, nom_buscado, num_mesa, fec_hoy)
         2:
            Escribir('Ingrese nombre del cliente:')
            Leer(nom_buscado)
            Escribir('Ingrese importe a sumar:')
            Leer(monto)
            RegistrarConsumo(prim, nom_buscado, monto)
         3:
            Escribir('Ingrese nombre del cliente a cobrar:')
            Leer(nom_buscado)
            CobrarYEliminar(prim, nom_buscado)
         4:
            Escribir('Fin del programa.')
         De Otro Modo:
            Escribir('Opcion invalida')
      FS
   FM
FinAccion


// =============================================================================
// EJERCICIO 4.7 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Genere un algoritmo que recorra una secuencia texto y genere una lista 
// simplemente encadenada con la frecuencia de utilización de cada letra. 
// La lista debe mantenerse ordenada alfabéticamente y al final informar 
// cuál fue la frecuencia de cada letra y cuáles fueron la de mayor y menor 
// frecuencia.
// =============================================================================
Accion Ejercicio_4_7 Es
Ambiente
   sec: SECUENCIA DE CARACTER
   v: CARACTER

   NODO = Registro
      letra: CARACTER
      frec: ENTERO
      prox: PUNTERO A NODO
   FR

   prim, p, ant, q: PUNTERO A NODO
   may_frec, men_frec: ENTERO
   may_letra, men_letra: CARACTER

   Procedimiento RegistrarLetra(prim: PUNTERO A NODO; l: CARACTER) Es
      Ambiente
         p, ant, q: PUNTERO A NODO
      Proceso
         p := prim
         ant := NIL

         // Búsqueda en lista ordenada
         Mientras (p <> NIL) Y (*p.letra < l) Hacer
            ant := p
            p := *p.prox
         FM

         // Si ya existe la letra, sumamos 1
         Si (p <> NIL) Y (*p.letra = l) Entonces
            *p.frec := *p.frec + 1
         Sino
            // Si no existe, creamos el nodo e insertamos ordenado
            Nuevo(q)
            *q.letra := l
            *q.frec := 1
            *q.prox := p

            Si (p = prim) Entonces
               prim := q
            Sino
               *ant.prox := q
            FS
         FS
   FP

Proceso
   ARR(sec)
   AVZ(sec, v)
   prim := NIL

   Mientras NFDS(sec) Hacer
      // Verificamos si es letra (mayúscula o minúscula)
      Si ((v >= 'A') Y (v <= 'Z')) O ((v >= 'a') Y (v <= 'z')) Entonces
         RegistrarLetra(prim, v)
      FS
      AVZ(sec, v)
   FM
   CERRAR(sec)

   // Recorrido final: mostrar frecuencias y calcular mayor y menor
   Si (prim = NIL) Entonces
      Escribir('No se encontraron letras en el texto.')
   Sino
      p := prim
      may_frec := *p.frec
      may_letra := *p.letra
      men_frec := *p.frec
      men_letra := *p.letra

      Escribir('LISTADO DE FRECUENCIAS POR LETRA:')
      Mientras (p <> NIL) Hacer
         Escribir('Letra: ', *p.letra, ' - Frecuencia: ', *p.frec)

         Si (*p.frec > may_frec) Entonces
            may_frec := *p.frec
            may_letra := *p.letra
         FS
         Si (*p.frec < men_frec) Entonces
            men_frec := *p.frec
            men_letra := *p.letra
         FS

         p := *p.prox
      FM

      Escribir('Letra de MAYOR frecuencia: ', may_letra, ' (', may_frec, ')')
      Escribir('Letra de MENOR frecuencia: ', men_letra, ' (', men_frec, ')')
   FS
FinAccion


// =============================================================================
// EJERCICIO 4.8 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Escribir un algoritmo que permita buscar, insertar o borrar un elemento 
// identificado con una clave determinada en una lista circular simplemente encadenada.
// =============================================================================
Accion Ejercicio_4_8 Es
Ambiente
   NODO = Registro
      clave: ENTERO
      dato: AN(30)
      prox: PUNTERO A NODO
   FR

   prim: PUNTERO A NODO
   opcion, c_buscada: ENTERO
   d_nuevo: AN(30)

   // 1. BUSCAR EN LISTA CIRCULAR SIMPLE
   Procedimiento Buscar(prim: PUNTERO A NODO; c: ENTERO) Es
      Ambiente
         p: PUNTERO A NODO
      Proceso
         Si (prim = NIL) Entonces
            Escribir('Lista vacia.')
         Sino
            p := prim
            Mientras (*p.prox <> prim) Y (*p.clave <> c) Hacer
               p := *p.prox
            FM

            Si (*p.clave = c) Entonces
               Escribir('Encontrado! Clave: ', *p.clave, ' - Dato: ', *p.dato)
            Sino
               Escribir('No se encontro la clave ', c)
            FS
         FS
   FP

   // 2. INSERTAR ORDENADO POR CLAVE EN LISTA CIRCULAR SIMPLE
   Procedimiento Insertar(prim: PUNTERO A NODO; c: ENTERO; d: AN(30)) Es
      Ambiente
         p, ant, ult, q: PUNTERO A NODO
      Proceso
         Nuevo(q)
         *q.clave := c
         *q.dato := d

         Si (prim = NIL) Entonces
            // Único nodo, se apunta a sí mismo
            *q.prox := q
            prim := q
         Sino
            // Caso especial: el nuevo elemento es menor al primero (cambia cabeza)
            Si (c < *prim.clave) Entonces
               // Buscamos el último elemento para actualizar su prox al nuevo prim
               ult := prim
               Mientras (*ult.prox <> prim) Hacer
                  ult := *ult.prox
               FM
               *q.prox := prim
               *ult.prox := q
               prim := q
            Sino
               // Caso medio o final
               p := prim
               ant := NIL
               Mientras (*p.prox <> prim) Y (*p.clave < c) Hacer
                  ant := p
                  p := *p.prox
               FM

               Si (*p.clave >= c) Entonces
                  // Inserción en el medio
                  *q.prox := p
                  *ant.prox := q
               Sino
                  // Inserción al final (p es el último nodo actual)
                  *p.prox := q
                  *q.prox := prim
               FS
            FS
         FS
         Escribir('Elemento insertado con exito.')
   FP

   // 3. BORRAR POR CLAVE EN LISTA CIRCULAR SIMPLE
   Procedimiento Borrar(prim: PUNTERO A NODO; c: ENTERO) Es
      Ambiente
         p, ant, ult: PUNTERO A NODO
      Proceso
         Si (prim = NIL) Entonces
            Escribir('Lista vacia, no se puede borrar.')
         Sino
            p := prim
            ant := NIL

            Mientras (*p.prox <> prim) Y (*p.clave <> c) Hacer
               ant := p
               p := *p.prox
            FM

            Si (*p.clave <> c) Entonces
               Escribir('Elemento a borrar no encontrado.')
            Sino
               // Caso A: Único elemento en la lista
               Si (p = *p.prox) Entonces
                  prim := NIL
               Sino
                  // Caso B: El elemento a eliminar es la cabeza (prim)
                  Si (p = prim) Entonces
                     // Buscamos el último para reorientar su prox
                     ult := prim
                     Mientras (*ult.prox <> prim) Hacer
                        ult := *ult.prox
                     FM
                     prim := *p.prox
                     *ult.prox := prim
                  Sino
                     // Caso C: Nodo del medio o último nodo
                     *ant.prox := *p.prox
                  FS
               FS
               Disponer(p)
               Escribir('Elemento eliminado con exito.')
            FS
         FS
   FP

Proceso
   prim := NIL
   opcion := 0

   Mientras (opcion <> 4) Hacer
      Escribir('MENU LISTA CIRCULAR SIMPLE:')
      Escribir('1. Buscar elemento')
      Escribir('2. Insertar elemento ordenado')
      Escribir('3. Borrar elemento')
      Escribir('4. Salir')
      Leer(opcion)

      Segun opcion Hacer
         1:
            Escribir('Ingrese clave a buscar:')
            Leer(c_buscada)
            Buscar(prim, c_buscada)
         2:
            Escribir('Ingrese clave a insertar:')
            Leer(c_buscada)
            Escribir('Ingrese dato:')
            Leer(d_nuevo)
            Insertar(prim, c_buscada, d_nuevo)
         3:
            Escribir('Ingrese clave a borrar:')
            Leer(c_buscada)
            Borrar(prim, c_buscada)
         4:
            Escribir('Fin.')
         De Otro Modo:
            Escribir('Opcion invalida.')
      FS
   FM
FinAccion


// =============================================================================
// EJERCICIO 4.9 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Dada una lista circular de 8 elementos que contienen un valor numérico entero 
// para encriptación (multiplicador), encriptar un texto ingresado por teclado 
// (arreglo de caracteres de 255 elementos como maximo). 
// El texto encriptado debe almacenarse en una lista de salida simplemente 
// encadenada y por último mostrarse por pantalla.
// Pautas:
// 1. Recorrer circularmente los 8 multiplicadores conforme se procesa el texto.
// 2. Multiplicar ASCII(c) * multiplicador.
// 3. Descomponer el resultado en sus dígitos, sumarlos y guardarlo en lista simple.
// =============================================================================
Accion Ejercicio_4_9(prim_circ: PUNTERO A NODO_CIRC) Es
Ambiente
   // Lista circular de multiplicadores
   NODO_CIRC = Registro
      multiplicador: ENTERO
      prox: PUNTERO A NODO_CIRC
   FR

   // Lista de salida simple enlazada
   NODO_SAL = Registro
      valor_cifrado: ENTERO
      prox: PUNTERO A NODO_SAL
   FR

   texto: Arreglo [1..255] de CARACTER
   longitud_texto, i, ascii_val, producto, suma_dig, aux_num: ENTERO
   p_circ: PUNTERO A NODO_CIRC
   prim_sal, ult_sal, q: PUNTERO A NODO_SAL

   // Función que suma los dígitos de un número entero positivo
   Funcion SumaDigitos(num: ENTERO): ENTERO Es
      Ambiente
         s, dig, n: ENTERO
      Proceso
         s := 0
         n := num
         Mientras (n > 0) Hacer
            dig := n MOD 10
            s := s + dig
            n := n DIV 10
         FM
         SumaDigitos := s
   FF

Proceso
   prim_sal := NIL
   ult_sal := NIL

   Escribir('Ingrese la cantidad de caracteres del texto (max 255):')
   Leer(longitud_texto)

   Escribir('Ingrese los caracteres uno a uno:')
   Para i := 1 Hasta longitud_texto Hacer
      Leer(texto[i])
   FPara

   // El puntero circular arranca en la cabeza de los 8 multiplicadores
   p_circ := prim_circ

   Para i := 1 Hasta longitud_texto Hacer
      // 1. Obtener valor ASCII del carácter
      ascii_val := ASCII(texto[i])

      // 2. Multiplicar por el multiplicador circular actual
      producto := ascii_val * (*p_circ.multiplicador)

      // 3. Sumar sus dígitos
      suma_dig := SumaDigitos(producto)

      // 4. Crear nuevo nodo y encolar en lista de salida
      Nuevo(q)
      *q.valor_cifrado := suma_dig
      *q.prox := NIL

      Si (prim_sal = NIL) Entonces
         prim_sal := q
         ult_sal := q
      Sino
         *ult_sal.prox := q
         ult_sal := q
      FS

      // 5. Avanzar circularmente al siguiente multiplicador
      p_circ := *p_circ.prox
   FPara

   // 6. Mostrar el texto cifrado resultante
   Escribir('TEXTO ENCRIPTADO (LISTA DE SALIDA):')
   q := prim_sal
   Mientras (q <> NIL) Hacer
      Escribir(*q.valor_cifrado)
      q := *q.prox
   FM
FinAccion
// =============================================================================
// EJERCICIO 4.10 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Se dispone de una lista circular con un conjunto de números naturales. 
// Este conjunto está dividido en 6 grupos. En cada grupo el primer elemento 
// indica la cantidad de números subsiguientes a él que integran dicho grupo. 
// Se desea generar una nueva lista doblemente encadenada en la cual cada nodo 
// contendrá el promedio de cada grupo. Dicha lista debe quedar ordenada en 
// forma ascendente y, al final se debe informar cuál fue el máximo y el mínimo 
// promedio de todo el conjunto de números.
// =============================================================================

Accion Ejercicio_4_10(primc: PUNTERO A NODO_C) Es
Ambiente
   // Nodo para la Lista Circular de entrada
   NODO_C = Registro
      valor: ENTERO
      prox: PUNTERO A NODO_C
   FR
   pc: PUNTERO A NODO_C

   // Nodo para la Lista Doble de salida (ordenada por promedio)
   NODO_D = Registro
      promedio: REAL
      ant, prox: PUNTERO A NODO_D
   FR
   primd, ultd, qd, pd: PUNTERO A NODO_D

   // Variables auxiliares para los cálculos
   g, i, cant_elementos: ENTERO
   suma: ENTERO
   prom: REAL

   // -----------------------------------------------------------------------
   // PROCEDIMIENTO PARA INSERTAR ORDENADO (ASCENDENTE) EN LA LISTA DOBLE
   // -----------------------------------------------------------------------
   Procedimiento InsertarOrdenadoDoble(valor_prom: REAL) Es
   Proceso
      NUEVO(qd)
      *qd.promedio := valor_prom
      *qd.ant := NIL
      *qd.prox := NIL

      // Caso 1: Lista doble vacía
      Si primd = NIL Entonces
         primd := qd
         ultd := qd
      Sino
         pd := primd
         // Buscamos la posición donde insertar (orden ascendente)
         Mientras (pd <> NIL) Y (*pd.promedio < valor_prom) Hacer
            pd := *pd.prox
         FM

         // Caso 2: Se inserta al principio (antes de primd)
         Si pd = primd Entonces
            *qd.prox := primd
            *primd.ant := qd
            primd := qd
         Sino
            // Caso 3: Se inserta al final (después de ultd)
            Si pd = NIL Entonces
               *ultd.prox := qd
               *qd.ant := ultd
               ultd := qd
            // Caso 4: Se inserta al medio (entre *pd.ant y pd)
            Sino
               *qd.prox := pd
               *qd.ant := *pd.ant
               *(*pd.ant).prox := qd
               *pd.ant := qd
            FS
         FS
      FS
   FP

Proceso
   // Inicialización de la lista doble
   primd := NIL
   ultd := NIL

   // Verificamos que la lista circular dispuesta no esté vacía
   Si primc <> NIL Entonces
      pc := primc

      // Procesamos exactamente los 6 grupos
      Para g := 1 Hasta 6 Hacer
         // El primer elemento del grupo indica la cantidad de números subsiguientes
         cant_elementos := *pc.valor
         pc := *pc.prox  // Avanzamos al primer número a promediar

         suma := 0

         // Sumamos los 'cant_elementos' números de este grupo
         Para i := 1 Hasta cant_elementos Hacer
            suma := suma + *pc.valor
            pc := *pc.prox  // Avanzamos en la lista circular
         FM

         // Calculamos el promedio del grupo (evitando división por cero si cant_elementos fuese 0)
         Si cant_elementos > 0 Entonces
            prom := suma / cant_elementos
         Sino
            prom := 0.0
         FS

         // Insertamos el promedio ordenado en la lista doblemente encadenada
         InsertarOrdenadoDoble(prom)
      FPara

      // Como la lista doble quedó ordenada ascendentemente:
      // - El primer nodo tiene el mínimo promedio.
      // - El último nodo tiene el máximo promedio.
      Escribir('================ RESULTADOS ================')
      Escribir('El MINIMO promedio del conjunto fue: ', *primd.promedio)
      Escribir('El MAXIMO promedio del conjunto fue: ', *ultd.promedio)
   Sino
      Escribir('ERROR: La lista circular se encuentra vacia.')
   FS

Fin_Accion
// =============================================================================
// EJERCICIO 4.11 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// En una empresa de servicios motorizados que NO posee una cantidad fija de 
// integrantes, pero siempre es mayor que 1 (uno). Los datos de las personas 
// están almacenados en un archivo (DNI, Nombre, Antigüedad) ordenado por DNI. 
// Realizar un algoritmo que permita generar una lista de asignación (usando 
// una estructura de lista doblemente encadenada), ordenada al principio por 
// antigüedad, y un proceso que realice dicha asignación, en cada solicitud, 
// por turno según orden en la lista. Una vez asignado dicha persona se va al 
// final de la lista para esperar su nueva asignación. Al final del día informar 
// cuántas asignaciones tuvo cada integrante.
// =============================================================================
Accion Ejercicio_4_11(//pasar como parametro prim y ult si y solo si aclara que está previamente cargada) Es
Ambiente
   // Registro del archivo secuencial de entrada
   Reg_Personal = Registro
      DNI: N(8)
      Nombre: AN(50)
      Antiguedad: N(2)
   FR
   Arch_Personal: Archivo de Reg_Personal
   regP: Reg_Personal

   // Nodo de la lista doblemente encadenada
   NODO_DOBLE = Registro
      DNI: N(8)
      Nombre: AN(50)
      Antiguedad: N(2)
      Asignaciones: N(5)
      ant: PUNTERO A NODO_DOBLE
      prox: PUNTERO A NODO_DOBLE
   FR

   prim, ult, p, q: PUNTERO A NODO_DOBLE
   opcion: CARACTER

   // Procedimiento de inserción ordenada por Antigüedad en lista doble
   Procedimiento CargaOrdenada(nuevoNodo: PUNTERO A NODO_DOBLE) Es
   Ambiente
      act: PUNTERO A NODO_DOBLE
   Proceso
      Si prim = NIL Entonces
         prim := nuevoNodo
         ult := nuevoNodo
         *nuevoNodo.prox := NIL
         *nuevoNodo.ant := NIL
      Sino
         act := prim
         // Orden ascendente por Antigüedad
         Mientras (act <> NIL) Y (*act.Antiguedad < *nuevoNodo.Antiguedad) Hacer
            act := *act.prox
         FM

         Si act = prim Entonces
            // Insertar al inicio
            *nuevoNodo.prox := prim
            *nuevoNodo.ant := NIL
            *prim.ant := nuevoNodo
            prim := nuevoNodo
         Sino
            Si act = NIL Entonces
               // Insertar al final
               *nuevoNodo.prox := NIL
               *nuevoNodo.ant := ult
               *ult.prox := nuevoNodo
               ult := nuevoNodo
            Sino
               // Insertar al medio
               *nuevoNodo.prox := act
               *nuevoNodo.ant := *act.ant
               *(*act.ant).prox := nuevoNodo
               *act.ant := nuevoNodo
            FS
         FS
      FS
   FP

   // Procedimiento para asignar turno: toma el primero y lo pasa al final
   Procedimiento AsignarTurno() Es
      Ambiente
         asignado: PUNTERO A NODO_DOBLE
      Proceso
         Si prim = NIL Entonces
            Escribir('No hay personal disponible.')
         Sino
            asignado := prim
            *asignado.Asignaciones := *asignado.Asignaciones + 1

            Escribir('--> Personal asignado: ', *asignado.Nombre, ' | DNI: ', *asignado.DNI)

            // Como la consigna garantiza que son más de 1 integrante (prim <> ult)
            Si prim <> ult Entonces
               // Desencolar de la cabeza
               prim := *prim.prox
               *prim.ant := NIL

               // Encolar al final
               *ult.prox := asignado
               *asignado.ant := ult
               *asignado.prox := NIL
               ult := asignado
            FS
         FS
      FP

Proceso
   prim := NIL
   ult := NIL

   // 1. Cargar archivo y generar lista doble ordenada por Antigüedad
   Abrir E/(Arch_Personal)
   Leer(Arch_Personal, regP)

   Mientras NFDA(Arch_Personal) Hacer
      Nuevo(q)
      *q.DNI := regP.DNI
      *q.Nombre := regP.Nombre
      *q.Antiguedad := regP.Antiguedad
      *q.Asignaciones := 0
      *q.ant := NIL
      *q.prox := NIL

      CargaOrdenada(q)

      Leer(Arch_Personal, regP)
   FM
   

   // 2. Proceso de asignación por turnos durante el día
   Escribir('¿Desea atender una solicitud de servicio? (S/N):')
   Leer(opcion)

   Mientras (opcion = 'S') Hacer
      AsignarTurno()
      Escribir('¿Desea atender otra solicitud? (S/N):')
      Leer(opcion)
   FM

   // 3. Final del día: Informar cuántas asignaciones tuvo cada integrante
   Escribir('==============================================')
   Escribir('   REPORTE DE ASIGNACIONES AL CIERRE DEL DIA  ')
   Escribir('==============================================')

   p := prim
   Mientras (p <> NIL) Hacer
      Escribir('DNI: ', *p.DNI, ' | Nombre: ', *p.Nombre, ' | Asignaciones: ', *p.Asignaciones)
      p := *p.prox
   FM
   Cerrar(Arch_Personal)
FinAccion


// =============================================================================
// EJERCICIO 4.12 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// En el nuevo DELIVERY VAMOS-RAPIDO se está diseñando una solución informática 
// para la atención de clientes. Se ha pensado en una LISTA por su dinamismo en 
// cuanto a la cantidad de elementos. Diseñe un algoritmo que realice las siguientes 
// funciones:
// 1. Registrar su pedido en una lista Doble (se agrega en Estado P (Pendiente), 
//    y se mantiene ordenado por Nombre del Cliente).
// 2. Realizar el envío (cambia estado del pedido de P (pendiente) a E (Enviado)).
// 3. Eliminar del listado de atención una vez recibido el cobro (al atender el 
//    cobro del cadete que hizo el trabajo).
// Datos a almacenar por pedido: Nombre, Dirección, Teléfono y Total.
// La información almacenada debe mantenerse ordenada por Nombre del cliente.
// =============================================================================
Accion Ejercicio_4_12 Es
Ambiente
   NODO_PEDIDO = Registro
      Nombre: AN(50)
      Direccion: AN(50)
      Telefono: AN(15)
      Total: Real
      Estado: CARACTER // 'P': Pendiente, 'E': Enviado
      ant: PUNTERO A NODO_PEDIDO
      prox: PUNTERO A NODO_PEDIDO
   FR

   prim, ult: PUNTERO A NODO_PEDIDO
   opc: ENTERO
   nomBuscado: AN(50)

   // -------------------------------------------------------------
   // 1. REGISTRAR PEDIDO (Inserta ordenado por Nombre con Estado 'P')
   // -------------------------------------------------------------
   Procedimiento RegistrarPedido() Es
   Ambiente
      nuevoP, act: PUNTERO A NODO_PEDIDO
   Proceso
      Nuevo(nuevoP)
      Escribir('Ingrese Nombre del Cliente:')
      Leer(*nuevoP.Nombre)
      Escribir('Ingrese Direccion:')
      Leer(*nuevoP.Direccion)
      Escribir('Ingrese Telefono:')
      Leer(*nuevoP.Telefono)
      Escribir('Ingrese Total:')
      Leer(*nuevoP.Total)
      *nuevoP.Estado := 'P'
      *nuevoP.ant := NIL
      *nuevoP.prox := NIL

      // Inserción ordenada alfabéticamente por Nombre
      Si prim = NIL Entonces
         prim := nuevoP
         ult := nuevoP
      Sino
         act := prim
         Mientras (act <> NIL) Y (*act.Nombre < *nuevoP.Nombre) Hacer
            act := *act.prox
         FM

         Si act = prim Entonces
            // Insertar al comienzo
            *nuevoP.prox := prim
            *prim.ant := nuevoP
            prim := nuevoP
         Sino
            Si act = NIL Entonces
               // Insertar al final
               *nuevoP.ant := ult
               *ult.prox := nuevoP
               ult := nuevoP
            Sino
               // Insertar al medio
               *nuevoP.prox := act
               *nuevoP.ant := *act.ant
               *(*act.ant).prox := nuevoP
               *act.ant := nuevoP
            FS
         FS
      FS
      Escribir('Pedido registrado exitosamente con Estado: P (Pendiente).')
   FP

   // -------------------------------------------------------------
   // 2. REALIZAR ENVIO (Cambia Estado de 'P' a 'E')
   // -------------------------------------------------------------
   Procedimiento RealizarEnvio(nombreCli: AN(50)) Es
   Ambiente
      p: PUNTERO A NODO_PEDIDO
   Proceso
      Si prim = NIL Entonces
         Escribir('Error: No hay pedidos registrados.')
      Sino
         p := prim
         // Búsqueda ordenada por Nombre
         Mientras (p <> NIL) Y (*p.Nombre < nombreCli) Hacer
            p := *p.prox
         FM

         Si (p <> NIL) Y (*p.Nombre = nombreCli) Entonces
            Si *p.Estado = 'P' Entonces
               *p.Estado := 'E'
               Escribir('El pedido de ', nombreCli, ' cambio a estado E (Enviado).')
            Sino
               Escribir('El pedido ya se encontraba en estado: ', *p.Estado)
            FS
         Sino
            Escribir('No se encontro ningun pedido a nombre de: ', nombreCli)
         FS
      FS
   FP

   // -------------------------------------------------------------
   // 3. ELIMINAR DEL LISTADO AL RECIBIR EL COBRO
   // -------------------------------------------------------------
   Procedimiento AtenderCobroYEliminar(nombreCli: AN(50)) Es
   Ambiente
      p: PUNTERO A NODO_PEDIDO
   Proceso
      Si prim = NIL Entonces
         Escribir('Error: No hay pedidos en la lista.')
      Sino
         p := prim
         Mientras (p <> NIL) Y (*p.Nombre < nombreCli) Hacer
            p := *p.prox
         FM

         Si (p <> NIL) Y (*p.Nombre = nombreCli) Entonces
            // Desenlace en lista doble según la posición
            Si prim = ult Entonces
               // Único elemento
               prim := NIL
               ult := NIL
            Sino
               Si p = prim Entonces
                  // Primer elemento
                  prim := *p.prox
                  *prim.ant := NIL
               Sino
                  Si p = ult Entonces
                     // Último elemento
                     ult := *p.ant
                     *ult.prox := NIL
                  Sino
                     // Elemento intermedio
                     *(*p.ant).prox := *p.prox
                     *(*p.prox).ant := *p.ant
                  FS
               FS
            FS

            Escribir('Cobro registrado por $', *p.Total, '. Pedido de ', *p.Nombre, ' eliminado del sistema.')
            Disponer(p)
         Sino
            Escribir('No se encontro el pedido del cliente: ', nombreCli)
         FS
      FS
   FP

   // Procedimiento auxiliar para consultar pedidos
   Procedimiento ListarPedidos() Es
   Ambiente
      act: PUNTERO A NODO_PEDIDO
   Proceso
      Si prim = NIL Entonces
         Escribir('No hay pedidos activos.')
      Sino
         act := prim
         Escribir('--- LISTADO DE ATENCION DE CLIENTES ---')
         Mientras (act <> NIL) Hacer
            Escribir('Cliente: ', *act.Nombre, ' | Dir: ', *act.Direccion, ' | Tel: ', *act.Telefono, ' | Total: $', *act.Total, ' | Estado: [', *act.Estado, ']')
            act := *act.prox
         FM
      FS
   FP

Proceso
   prim := NIL
   ult := NIL
   opc := 0

   Mientras (opc <> 5) Hacer
      Escribir('=======================================')
      Escribir('  DELIVERY VAMOS-RAPIDO - MENU PRINCIPAL ')
      Escribir('=======================================')
      Escribir('1. Registrar Pedido (Estado P)')
      Escribir('2. Realizar Envio (P -> E)')
      Escribir('3. Recibir Cobro y Eliminar Pedido')
      Escribir('4. Ver Listado de Pedidos')
      Escribir('5. Salir')
      Escribir('Seleccione una opcion:')
      Leer(opc)

      Segun opc Hacer
         1:
            RegistrarPedido()
         2:
            Escribir('Ingrese el nombre del cliente para realizar el envio:')
            Leer(nomBuscado)
            RealizarEnvio(nomBuscado)
         3:
            Escribir('Ingrese el nombre del cliente para cobrar y dar de baja:')
            Leer(nomBuscado)
            AtenderCobroYEliminar(nomBuscado)
         4:
            ListarPedidos()
         5:
            Escribir('Cerrando sistema de delivery...')
         De Otro Modo:
            Escribir('Opcion no valida.')
      FS
   FM
FinAccion

// =============================================================================
// EJERCICIO 4.16 - GUÍA DE LISTAS
// =============================================================================
// Consigna:
// Supóngase que, utilizando una lista encadenada, se implementa una pila P 
// (estructura 'LIFO', es decir, 'último en entrar, primero en salir'). 
// Diseñar un algoritmo que permita insertar o extraer un elemento, comprobando 
// siempre si la pila está vacía o no.
// =============================================================================

Accion Ejercicio_4_16 Es
Ambiente
   NODO = Registro
      dato: ENTERO
      prox: PUNTERO A NODO
   FR
   
   tope: PUNTERO A NODO
   opcion, elem_in, elem_out: ENTERO

   // -----------------------------------------------------------------------
   // PROCEDIMIENTO PARA INSERTAR UN ELEMENTO (APILAR / PUSH)
   // Se inserta siempre por el tope (al principio de la lista).
   // -----------------------------------------------------------------------
   Procedimiento Insertar(p: PUNTERO A NODO; x: ENTERO) Es
   Ambiente
      q: PUNTERO A NODO
   Proceso
      NUEVO(q)
      *q.dato := x
      
      // Comprobación de si está vacía para el enlace inicial
      Si (p = NIL) Entonces
         *q.prox := NIL
         p := q
      Sino
         *q.prox := p
         p := q
      FS
      Escribir('Elemento insertado exitosamente en el tope de la pila.')
   FP

   // -----------------------------------------------------------------------
   // PROCEDIMIENTO PARA EXTRAER UN ELEMENTO (DESAPILAR / POP)
   // Se extrae siempre del tope (primer nodo). Se verifica si está vacía.
   // -----------------------------------------------------------------------
   Procedimiento Extraer(Ref p: PUNTERO A NODO; Sal x: ENTERO) Es
   Ambiente
      aux: PUNTERO A NODO
   Proceso
      Si (p = NIL) Entonces
         Escribir('ERROR: La pila esta vacia, no se puede extraer.')
      Sino
         aux := p
         x := *p.dato
         p := *p.prox
         DISPONER(aux)
         Escribir('Elemento extraido del tope: ', x)
      FS
   FP

Proceso
   // Inicialización de la pila vacía
   tope := NIL

   Repetir
      Escribir('-----------------------------')
      Escribir('1. Insertar elemento (Apilar)')
      Escribir('2. Extraer elemento (Desapilar)')
      Escribir('3. Consultar si esta vacia')
      Escribir('0. Salir')
      Escribir('Elija una opcion:')
      Leer(opcion)

      Segun opcion Hacer
         = 1:
            Escribir('Ingrese el valor a apilar:')
            Leer(elem_in)
            Insertar(tope, elem_in)

         = 2:
            Extraer(tope, elem_out)

         = 3:
            Si tope=nil Entonces
               Escribir('La pila ESTA vacia.')
            Sino
               Escribir('La pila NO esta vacia. Tope actual: ', *tope.dato)
            FS

         = 0:
            Escribir('Fin del programa.')

         Otros:
            Escribir('Opcion no valida.')
      FS
   HastaQue (opcion = 0)

Fin_Accion