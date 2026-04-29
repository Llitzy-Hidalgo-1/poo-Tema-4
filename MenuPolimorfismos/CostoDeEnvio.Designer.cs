namespace MenuPolimorfismos
{
    partial class CostoDeEnvio
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            txtDistancia = new TextBox();
            lblCosto = new Label();
            btnEnviar = new Button();
            SuspendLayout();
            // 
            // txtDistancia
            // 
            txtDistancia.Location = new Point(269, 94);
            txtDistancia.Name = "txtDistancia";
            txtDistancia.Size = new Size(125, 27);
            txtDistancia.TabIndex = 0;
            // 
            // lblCosto
            // 
            lblCosto.AutoSize = true;
            lblCosto.Location = new Point(129, 94);
            lblCosto.Name = "lblCosto";
            lblCosto.Size = new Size(50, 20);
            lblCosto.TabIndex = 1;
            lblCosto.Text = "label1";
            // 
            // btnEnviar
            // 
            btnEnviar.Location = new Point(314, 220);
            btnEnviar.Name = "btnEnviar";
            btnEnviar.Size = new Size(94, 29);
            btnEnviar.TabIndex = 2;
            btnEnviar.Text = "Enviar";
            btnEnviar.UseVisualStyleBackColor = true;
            btnEnviar.Click += btnEnviar_Click;
            // 
            // CostoDeEnvio
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(btnEnviar);
            Controls.Add(lblCosto);
            Controls.Add(txtDistancia);
            Name = "CostoDeEnvio";
            Text = "CostoDeEnvio";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private TextBox txtDistancia;
        private Label lblCosto;
        private Button btnEnviar;
    }
}