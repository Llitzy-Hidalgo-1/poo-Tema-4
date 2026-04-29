using System;
using System.Collections.Generic;
using System.Text;

namespace MenuPolimorfismos
{
    public class Avion : Transporte
    {
        public override double Costo(double dist) => (dist * 10) + 1000;
   
    }
}
