namespace MenuPolimorfismos
{
    partial class SonidosDeAnimales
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
            lblAnimal = new Label();
            txtAnimal = new TextBox();
            btnHablar = new Button();
            SuspendLayout();
            // 
            // lblAnimal
            // 
            lblAnimal.AutoSize = true;
            lblAnimal.Location = new Point(182, 85);
            lblAnimal.Name = "lblAnimal";
            lblAnimal.Size = new Size(50, 20);
            lblAnimal.TabIndex = 0;
            lblAnimal.Text = "label1";
            // 
            // txtAnimal
            // 
            txtAnimal.Location = new Point(290, 82);
            txtAnimal.Name = "txtAnimal";
            txtAnimal.Size = new Size(125, 27);
            txtAnimal.TabIndex = 1;
            // 
            // btnHablar
            // 
            btnHablar.Location = new Point(290, 142);
            btnHablar.Name = "btnHablar";
            btnHablar.Size = new Size(94, 29);
            btnHablar.TabIndex = 2;
            btnHablar.Text = "Hablar";
            btnHablar.UseVisualStyleBackColor = true;
            btnHablar.Click += btnHablar_Click;
            // 
            // SonidosDeAnimales
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(btnHablar);
            Controls.Add(txtAnimal);
            Controls.Add(lblAnimal);
            Name = "SonidosDeAnimales";
            Text = "SonidosDeAnimales";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private Label lblAnimal;
        private TextBox txtAnimal;
        private Button btnHablar;
    }
}