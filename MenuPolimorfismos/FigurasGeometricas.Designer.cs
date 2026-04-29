namespace MenuPolimorfismos
{
    partial class FigurasGeometricas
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
            txtMedida = new TextBox();
            lstResultados = new ListView();
            btnArea = new Button();
            SuspendLayout();
            // 
            // txtMedida
            // 
            txtMedida.Location = new Point(262, 87);
            txtMedida.Name = "txtMedida";
            txtMedida.Size = new Size(125, 27);
            txtMedida.TabIndex = 0;
            // 
            // lstResultados
            // 
            lstResultados.Location = new Point(430, 87);
            lstResultados.Name = "lstResultados";
            lstResultados.Size = new Size(151, 121);
            lstResultados.TabIndex = 1;
            lstResultados.UseCompatibleStateImageBehavior = false;
            // 
            // btnArea
            // 
            btnArea.Location = new Point(273, 192);
            btnArea.Name = "btnArea";
            btnArea.Size = new Size(94, 29);
            btnArea.TabIndex = 2;
            btnArea.Text = "Area";
            btnArea.UseVisualStyleBackColor = true;
            btnArea.Click += btnArea_Click;
            // 
            // FigurasGeometricas
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(btnArea);
            Controls.Add(lstResultados);
            Controls.Add(txtMedida);
            Name = "FigurasGeometricas";
            Text = "FigurasGeometricas";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private TextBox txtMedida;
        private ListView lstResultados;
        private Button btnArea;
    }
}