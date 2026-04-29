using System;
using System.Collections.Generic;
using System.Text;

namespace MenuPolimorfismos
{
    public class Empleado
    {
        public virtual string CalcularPago(double baseS) => $"Pago: {baseS}";
    }
}

