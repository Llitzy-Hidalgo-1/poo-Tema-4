using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace MenuPolimorfismos
{
    public partial class SonidosDeAnimales : Form
    {
        public SonidosDeAnimales()
        {
            InitializeComponent();
        }

        private void btnHablar_Click(object sender, EventArgs e)
        {
            Animal miMascota = new Perro();
            MessageBox.Show(miMascota.Hablar());
        }
    }
}
