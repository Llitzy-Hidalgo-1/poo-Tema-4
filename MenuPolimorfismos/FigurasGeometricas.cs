using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace MenuPolimorfismos
{
    public partial class FigurasGeometricas : Form
    {
        public FigurasGeometricas()
        {
            InitializeComponent();
        }

        private void btnArea_Click(object sender, EventArgs e)
        {
            Figura fig = new Cuadrado();
            double res = fig.Area(double.Parse(txtMedida.Text));
            lstResultados.Items.Add(res.ToString());
        }
    }
}
