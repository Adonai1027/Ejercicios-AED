Accion Ej2_2025B(primd, ultd: PUNTERO A NODO_D) Es
   Ambiente
      // Nodo de la lista doblemente encadenada original
      NODO_D = Registro
         valor: ENTERO
         ant, prox: PUNTERO A NODO_D
      FR
      pd, aux: PUNTERO A NODO_D

      // Nodo de la nueva lista simplemente encadenada de salida
      NODO_S = Registro
         valor: ENTERO
         prox: PUNTERO A NODO_S
      FR
      prims, ps, qs: PUNTERO A NODO_S

      Funcion TieneGemelos(n: ENTERO):BOOLEANO Es
         Ambiente
            ult_dig, anteult_dig: ENTERO
         Proceso
            // Si el número tiene menos de 2 dígitos, no puede tener gemelos consecutivos
            Si n < 10 Entonces
               TieneGemelos := FALSO
            Sino
               ult_dig := n MOD 10
               anteult_dig := (n DIV 10) MOD 10

               // Caso base de éxito: encontramos dígitos consecutivos iguales
               Si ult_dig = anteult_dig Entonces
                  TieneGemelos := VERDADERO
               Sino
                  // Paso recursivo: descartamos el último dígito y seguimos evaluando
                  TieneGemelos := TieneGemelos(n DIV 10)
               FS
            FS
      FF

      Procedimiento CargarSimple() Es
      Proceso
         Si prims = NIL Entonces
            prims := qs
            ps := prims
            *qs.prox := NIL
         Sino
            *ps.prox := qs
            *qs.prox := NIL
            ps := qs
         FS
      FP

      Procedimiento EliminarDoble() Es
      Proceso
         aux := pd
         Si primd = ultd Entonces
            // Caso único elemento
            primd := NIL
            ultd := NIL
         Sino
            Si pd = primd Entonces
               // Caso primer elemento
               primd := *pd.prox
               *primd.ant := NIL
            Sino
               Si pd = ultd Entonces
                  // Caso último elemento
                  ultd := *pd.ant
                  *ultd.prox := NIL
               Sino
                  // Caso elemento intermedio
                  *(*pd.prox).ant := *pd.ant
                  *(*pd.ant).prox := *pd.prox
               FS
            FS
         FS
         pd := *pd.prox
         DISPONER(aux)
      FP

   Proceso
      prims := NIL

      pd := primd
      Mientras pd <> NIL Hacer
         // Si NO contiene dígitos gemelos consecutivos, se elimina de la lista
         // original y se pasa a la nueva lista simple.
         Si NO TieneGemelos(*pd.valor) Entonces
            NUEVO(qs)
            *qs.valor := *pd.valor
            CargarSimple()
            EliminarDoble()
         Sino
            // Si tiene gemelos consecutivos, se conserva en la lista doble
            pd := *pd.prox
         FS
      FM
FIN_ACCIÓN

