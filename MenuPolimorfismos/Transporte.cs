using System;
using System.Collections.Generic;
using System.Text;

namespace MenuPolimorfismos
{
    public class Transporte
    {
        public virtual double Costo(double dist) => dist * 10;
    
    }
}
