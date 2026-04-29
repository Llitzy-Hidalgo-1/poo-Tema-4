using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using static System.Windows.Forms.DataFormats;

namespace MenuPolimorfismos
{
    public partial class CostoDeEnvio : Form
    {
        public CostoDeEnvio()
        {
            InitializeComponent();
        }

        private void btnEnviar_Click(object sender, EventArgs e)
        {
            Transporte t = new Avion();
            lblCosto.Text = "$" + t.Costo(double.Parse(txtDistancia.Text)).ToString();
        }
    }
}
