# Sistema de Nómina - CIPA ANONIMUS Universidad de Cartagena

## [cite_start]Metodología de Desarrollo 
Se utilizó la metodología **Ágil (Scrum)** para el desarrollo de este sistema, dividiendo el trabajo en:
1. [cite_start]**Análisis:** Definición de tipos de empleados y reglas de negocio[cite: 11, 12].
2. [cite_start]**Diseño:** Aplicación de principios **SOLID** y POO[cite: 7, 10].
3. [cite_start]**Desarrollo:** Implementación en Java con comentarios de código y buenas prácticas.
4. [cite_start]**Pruebas:** Validación mediante JUnit para asegurar cálculos correctos.

## [cite_start]Reglas de Negocio Implementadas [cite: 11]
- [cite_start]**Asalariados:** Bono del 10% (>5 años) y Bono Alimentación ($1.000.000)[cite: 16, 42].
- [cite_start]**Por Horas:** Recargo de 1.5x en horas extra (>40 horas)[cite: 19].
- [cite_start]**Comisión:** Bono del 3% si ventas > $20M y Bono Alimentación[cite: 28, 42].
- [cite_start]**Deducciones:** 4% obligatorio para Salud y Pensión[cite: 35].
- [cite_start]**Validación:** No se permiten salarios netos negativos ni datos de entrada inválidos[cite: 47, 48, 50].