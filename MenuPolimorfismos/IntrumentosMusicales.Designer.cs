namespace MenuPolimorfismos
{
    partial class IntrumentosMusicales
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
            lstOrquesta = new ListView();
            btnTocar = new Button();
            SuspendLayout();
            // 
            // lstOrquesta
            // 
            lstOrquesta.Location = new Point(419, 100);
            lstOrquesta.Name = "lstOrquesta";
            lstOrquesta.Size = new Size(151, 121);
            lstOrquesta.TabIndex = 0;
            lstOrquesta.UseCompatibleStateImageBehavior = false;
            // 
            // btnTocar
            // 
            btnTocar.Location = new Point(150, 83);
            btnTocar.Name = "btnTocar";
            btnTocar.Size = new Size(94, 29);
            btnTocar.TabIndex = 1;
            btnTocar.Text = "Tocar";
            btnTocar.UseVisualStyleBackColor = true;
            btnTocar.Click += btnTocar_Click;
            // 
            // IntrumentosMusicales
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(btnTocar);
            Controls.Add(lstOrquesta);
            Name = "IntrumentosMusicales";
            Text = "IntrumentosMusicales";
            ResumeLayout(false);
        }

        #endregion

        private ListView lstOrquesta;
        private Button btnTocar;
    }
}