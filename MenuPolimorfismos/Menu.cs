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
    public partial class Menu : Form
    {
        public Menu()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            Form1 form1 = new Form1();
            form1.ShowDialog();
        }

        private void button2_Click(object sender, EventArgs e)
        {
            FigurasGeometricas figurasgeometricas = new FigurasGeometricas();
            figurasgeometricas.ShowDialog();
        }

        private void button3_Click(object sender, EventArgs e)
        {
            SonidosDeAnimales sonidosdeanimales = new SonidosDeAnimales();
            sonidosdeanimales.ShowDialog();
        }

        private void button4_Click(object sender, EventArgs e)
        {
            CostoDeEnvio costodeenvio = new CostoDeEnvio();
            costodeenvio.ShowDialog();
        }

        private void button5_Click(object sender, EventArgs e)
        {
          IntrumentosMusicales intrumentosMusicales = new IntrumentosMusicales();
            intrumentosMusicales.ShowDialog();
        }
    }
}
