using System;
using System.Collections.Generic;
using System.Text;

namespace MenuPolimorfismos
{
    internal class Gerente : Empleado
    {
        public override string CalcularPago(double baseS) => $"Pago con Bono: {baseS + 500}";
    }
}

