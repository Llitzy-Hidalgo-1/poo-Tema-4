using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace MenuPolimorfismos
{
    public partial class IntrumentosMusicales : Form
    {
        public IntrumentosMusicales()
        {
            InitializeComponent();
        }

        private void btnTocar_Click(object sender, EventArgs e)
        {
            Instrumento miInst = new Guitarra();
            ListViewItem item = new ListViewItem(miInst.Tocar());
            lstOrquesta.Items.Add(item);
        }
    }
}
