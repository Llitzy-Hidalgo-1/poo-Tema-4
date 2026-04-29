namespace MenuPolimorfismos
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void btnCalcular_Click(object sender, EventArgs e)
        {
            Empleado miEmp = new Gerente();
            lblResultado.Text = miEmp.CalcularPago(double.Parse(txtBase.Text));
        }
    }
}
