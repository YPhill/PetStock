package br.com.casaracao.view;

public class FormularioFornecedores extends javax.swing.JFrame {

    private br.com.casaracao.model.Fornecedor fornecedorEdicao = null;

    public FormularioFornecedores() {
        initComponents();
        carregarEstados();

        // Este comando centraliza a tela na tela do monitor do usuário
        this.setLocationRelativeTo(null);
    }

    private void carregarEstados() {
        String[] estados = {"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS",
            "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC",
            "SP", "SE", "TO"};
        cbEstado.removeAllItems();
        for (String uf : estados) {
            cbEstado.addItem(uf);
        }
    }

    public void prepararEdicao(br.com.casaracao.model.Fornecedor f) {
        this.fornecedorEdicao = f;

        // Preenche os campos da tela com os dados do objeto f
        txtNomeFantasia.setText(f.getNomeFantasia());
        txtCNPJ.setText(f.getCnpj());
        txtContratoSocial.setText(f.getContratoSocial());
        txtRua.setText(f.getEndereco().getRua());
        txtCidade.setText(f.getEndereco().getCidade());
        cbEstado.setSelectedItem(f.getEndereco().getEstado());
        txtCEP.setText(f.getEndereco().getCep());
        txtTelefone.setText(f.getContato().getTelefone());
        txtCelular.setText(f.getContato().getCelular());
        txtEmail.setText(f.getContato().getEmail());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PainelGeral = new javax.swing.JPanel();
        lblNome = new javax.swing.JLabel();
        txtNomeFantasia = new javax.swing.JTextField();
        lblCNPJ = new javax.swing.JLabel();
        txtCNPJ = new javax.swing.JTextField();
        lblContrato = new javax.swing.JLabel();
        txtContratoSocial = new javax.swing.JTextField();
        lblRua = new javax.swing.JLabel();
        txtRua = new javax.swing.JTextField();
        lblCidade = new javax.swing.JLabel();
        txtCidade = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cbEstado = new javax.swing.JComboBox<>();
        lblCEP = new javax.swing.JLabel();
        txtCEP = new javax.swing.JTextField();
        LblTelefoneFornecedor = new javax.swing.JLabel();
        txtTelefone = new javax.swing.JTextField();
        LblCelularFornecedor = new javax.swing.JLabel();
        txtCelular = new javax.swing.JTextField();
        LblEmailFornecedor = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        btnSalvarCadastro = new javax.swing.JButton();
        btnVoltarCadastro = new javax.swing.JButton();
        lblRestricaocelular1 = new javax.swing.JLabel();
        lblRestricaoTelefone1 = new javax.swing.JLabel();
        lblRestricaoCEP1 = new javax.swing.JLabel();
        lblRestricaoCEP2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PainelGeral.setPreferredSize(new java.awt.Dimension(434, 548));

        lblNome.setText("Nome Fantasia:");

        lblCNPJ.setText("CNPJ:");

        lblContrato.setText("Contrato Social:");

        lblRua.setText("Nome Rua:");

        lblCidade.setText("Cidade:");

        lblEstado.setText("Estado:");

        cbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblCEP.setText("CEP:");

        LblTelefoneFornecedor.setText("Telefone:");

        LblCelularFornecedor.setText("Celular:");

        LblEmailFornecedor.setText("Email:");

        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });

        btnSalvarCadastro.setText("Salvar");
        btnSalvarCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarCadastroActionPerformed(evt);
            }
        });

        btnVoltarCadastro.setText("Voltar");
        btnVoltarCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarCadastroActionPerformed(evt);
            }
        });

        lblRestricaocelular1.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblRestricaocelular1.setForeground(new java.awt.Color(102, 102, 102));
        lblRestricaocelular1.setText("Deve conter entre 10 e 11 números");

        lblRestricaoTelefone1.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblRestricaoTelefone1.setForeground(new java.awt.Color(102, 102, 102));
        lblRestricaoTelefone1.setText("Mínimo de 10 dígitos.");

        lblRestricaoCEP1.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblRestricaoCEP1.setForeground(new java.awt.Color(102, 102, 102));
        lblRestricaoCEP1.setText("Deve conter 8 números");

        lblRestricaoCEP2.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblRestricaoCEP2.setForeground(new java.awt.Color(102, 102, 102));
        lblRestricaoCEP2.setText("Deve conter 14 dígitos.");

        javax.swing.GroupLayout PainelGeralLayout = new javax.swing.GroupLayout(PainelGeral);
        PainelGeral.setLayout(PainelGeralLayout);
        PainelGeralLayout.setHorizontalGroup(
            PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelGeralLayout.createSequentialGroup()
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PainelGeralLayout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PainelGeralLayout.createSequentialGroup()
                                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PainelGeralLayout.createSequentialGroup()
                                        .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(LblTelefoneFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(LblCelularFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(51, 51, 51)
                                        .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblRestricaocelular1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txtTelefone, javax.swing.GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
                                                .addComponent(txtCelular))
                                            .addComponent(lblRestricaoTelefone1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblRestricaoCEP1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(PainelGeralLayout.createSequentialGroup()
                                        .addComponent(LblEmailFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(51, 51, 51)
                                        .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(PainelGeralLayout.createSequentialGroup()
                                        .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblCidade)
                                            .addComponent(lblRua)
                                            .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblCEP))
                                        .addGap(44, 44, 44)
                                        .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtRua)
                                            .addComponent(txtCidade)
                                            .addComponent(cbEstado, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(txtCEP, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(PainelGeralLayout.createSequentialGroup()
                                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNome)
                                    .addComponent(lblCNPJ))
                                .addGap(18, 18, 18)
                                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PainelGeralLayout.createSequentialGroup()
                                        .addComponent(lblRestricaoCEP2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(txtCNPJ)
                                    .addComponent(txtNomeFantasia)))
                            .addGroup(PainelGeralLayout.createSequentialGroup()
                                .addComponent(lblContrato)
                                .addGap(18, 18, 18)
                                .addComponent(txtContratoSocial))))
                    .addGroup(PainelGeralLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnVoltarCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(178, 178, 178)
                        .addComponent(btnSalvarCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(28, 28, 28))
        );
        PainelGeralLayout.setVerticalGroup(
            PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PainelGeralLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNome)
                    .addComponent(txtNomeFantasia, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCNPJ, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCNPJ))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblRestricaoCEP2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblContrato)
                    .addComponent(txtContratoSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRua, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRua))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCidade)
                    .addComponent(txtCidade, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEstado))
                .addGap(18, 18, 18)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCEP)
                    .addComponent(txtCEP, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblRestricaoCEP1)
                .addGap(4, 4, 4)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblTelefoneFornecedor)
                    .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addComponent(lblRestricaoTelefone1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblCelularFornecedor)
                    .addComponent(txtCelular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblRestricaocelular1)
                .addGap(18, 18, 18)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblEmailFornecedor)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(PainelGeralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvarCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltarCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PainelGeral, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(PainelGeral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalvarCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarCadastroActionPerformed
        // 1. Captura e LIMPEZA dos campos
        String cnpj = txtCNPJ.getText().replaceAll("[^0-9]", "");
        String cep = txtCEP.getText().replaceAll("[^0-9]", "");
        String tel = txtTelefone.getText().replaceAll("[^0-9]", "");
        String cel = txtCelular.getText().replaceAll("[^0-9]", "");

        // 2. VALIDAÇÃO (Restrições)
        if (cnpj.length() != 14) {
            javax.swing.JOptionPane.showMessageDialog(this, "CNPJ deve conter 14 dígitos.");
            return;
        }
        if (cep.length() != 8) {
            javax.swing.JOptionPane.showMessageDialog(this, "CEP deve conter 8 dígitos.");
            return;
        }

        // Nova restrição para Telefone:
        // Permitimos vazio (caso o fornecedor não tenha fixo), mas se preenchido, deve ter 10 dígitos
        if (tel.length() > 0 && tel.length() != 10) {
            javax.swing.JOptionPane.showMessageDialog(this, "Telefone fixo deve conter 10 dígitos (DDD + número).");
            return;
        }

        if (cel.length() < 10 || cel.length() > 11) {
            javax.swing.JOptionPane.showMessageDialog(this, "Celular deve ter 10 ou 11 dígitos.");
            return;
        }

        // 3. Preenchimento do Objeto
        br.com.casaracao.model.Fornecedor f = (fornecedorEdicao == null) ? new br.com.casaracao.model.Fornecedor() : fornecedorEdicao;

        f.setNomeFantasia(txtNomeFantasia.getText());
        f.setCnpj(cnpj);
        f.setContratoSocial(txtContratoSocial.getText());
        f.getEndereco().setRua(txtRua.getText());
        f.getEndereco().setCidade(txtCidade.getText());
        f.getEndereco().setEstado(cbEstado.getSelectedItem().toString());
        f.getEndereco().setCep(cep);
        f.getContato().setTelefone(tel);
        f.getContato().setCelular(cel);
        f.getContato().setEmail(txtEmail.getText());

        // 4. Persistência
        br.com.casaracao.dao.FornecedorDAO dao = new br.com.casaracao.dao.FornecedorDAO();
        boolean sucesso = (fornecedorEdicao == null) ? dao.salvarCompleto(f) : dao.editarCompleto(f);
        String mensagem = (fornecedorEdicao == null) ? "Fornecedor salvo com sucesso!" : "Fornecedor editado com sucesso!";

        // 5. Finalização
        if (sucesso) {
            javax.swing.JOptionPane.showMessageDialog(this, mensagem);
            this.dispose();
            new TelaFornecedor().setVisible(true);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao processar no banco de dados.");
        }
    }//GEN-LAST:event_btnSalvarCadastroActionPerformed

    private void btnVoltarCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarCadastroActionPerformed
        TelaFornecedor form = new TelaFornecedor();
        form.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_btnVoltarCadastroActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed

    }//GEN-LAST:event_txtEmailActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormularioCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormularioCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormularioCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormularioCliente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormularioFornecedores().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LblCEPClientes;
    private javax.swing.JLabel LblCelularClientes;
    private javax.swing.JLabel LblCelularFornecedor;
    private javax.swing.JLabel LblCidadeClientes;
    private javax.swing.JLabel LblEmailClientes;
    private javax.swing.JLabel LblEmailFornecedor;
    private javax.swing.JLabel LblEstadoClientes;
    private javax.swing.JLabel LblNomeClientes;
    private javax.swing.JLabel LblRuaClientes;
    private javax.swing.JLabel LblTelefoneClientes;
    private javax.swing.JLabel LblTelefoneFornecedor;
    private javax.swing.JPanel PainelGeral;
    private javax.swing.JTextField TxtCelularClientes;
    private javax.swing.JTextField TxtCepClientes;
    private javax.swing.JTextField TxtCidadeClientes;
    private javax.swing.JTextField TxtEmailClientes;
    private javax.swing.JTextField TxtNomeClientes;
    private javax.swing.JTextField TxtRuaClientes;
    private javax.swing.JTextField TxtTelefoneClientes;
    private javax.swing.JButton btnSalvarCadastro;
    private javax.swing.JButton btnSalvarCadastro1;
    private javax.swing.JButton btnVoltarCadastro;
    private javax.swing.JButton btnVoltarCadastro1;
    private javax.swing.JComboBox<String> cbEstado;
    private javax.swing.JComboBox<String> cbEstado1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCEP;
    private javax.swing.JLabel lblCNPJ;
    private javax.swing.JLabel lblCidade;
    private javax.swing.JLabel lblContrato;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblRestricaoCEP;
    private javax.swing.JLabel lblRestricaoCEP1;
    private javax.swing.JLabel lblRestricaoCEP2;
    private javax.swing.JLabel lblRestricaoTelefone;
    private javax.swing.JLabel lblRestricaoTelefone1;
    private javax.swing.JLabel lblRestricaocelular;
    private javax.swing.JLabel lblRestricaocelular1;
    private javax.swing.JLabel lblRua;
    private javax.swing.JTextField txtCEP;
    private javax.swing.JTextField txtCNPJ;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtCidade;
    private javax.swing.JTextField txtContratoSocial;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNomeFantasia;
    private javax.swing.JTextField txtRua;
    private javax.swing.JTextField txtTelefone;
    // End of variables declaration//GEN-END:variables
}
