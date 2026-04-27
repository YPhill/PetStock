package br.com.casaracao.view;

public class FormularioCliente extends javax.swing.JFrame {

    public FormularioCliente() {
        initComponents();
        carregarEstados();

        // Este comando centraliza a tela na tela do monitor do usuário
        this.setLocationRelativeTo(null);
    }

    private void carregarEstados() {
        String[] estados = {
            "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS",
            "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC",
            "SP", "SE", "TO"
        };

        cbEstado.removeAllItems(); // Garante que a lista comece limpa
        for (String uf : estados) {
            cbEstado.addItem(uf);
        }
    }

    // Crie esta variável no topo da classe
    private br.com.casaracao.model.Cliente clienteExistente = null;

// Crie este método para preencher os campos quando for edição
    public void prepararEdicao(br.com.casaracao.model.Cliente cli) {
        this.clienteExistente = cli; // Guarda o cliente com os IDs originais

        // Preenche os campos de texto
        TxtNomeClientes.setText(cli.getNome());
        TxtRuaClientes.setText(cli.getEndereco().getRua());
        TxtCidadeClientes.setText(cli.getEndereco().getCidade());
        cbEstado.setSelectedItem(cli.getEndereco().getEstado());
        TxtCepClientes.setText(cli.getEndereco().getCep());
        TxtTelefoneClientes.setText(cli.getContato().getTelefone());
        TxtCelularClientes.setText(cli.getContato().getCelular());
        TxtEmailClientes.setText(cli.getContato().getEmail());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LblNomeClientes = new javax.swing.JLabel();
        TxtNomeClientes = new javax.swing.JTextField();
        LblRuaClientes = new javax.swing.JLabel();
        TxtRuaClientes = new javax.swing.JTextField();
        LblCidadeClientes = new javax.swing.JLabel();
        TxtCidadeClientes = new javax.swing.JTextField();
        LblEstadoClientes = new javax.swing.JLabel();
        cbEstado = new javax.swing.JComboBox<>();
        LblCEPClientes = new javax.swing.JLabel();
        TxtCepClientes = new javax.swing.JTextField();
        LblTelefoneClientes = new javax.swing.JLabel();
        TxtTelefoneClientes = new javax.swing.JTextField();
        LblCelularClientes = new javax.swing.JLabel();
        TxtCelularClientes = new javax.swing.JTextField();
        LblEmailClientes = new javax.swing.JLabel();
        TxtEmailClientes = new javax.swing.JTextField();
        btnVoltarCadastro = new javax.swing.JButton();
        btnSalvarCadastro = new javax.swing.JButton();
        lblRestricaocelular = new javax.swing.JLabel();
        lblRestricaoTelefone = new javax.swing.JLabel();
        lblRestricaoCEP = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(434, 548));

        jPanel1.setPreferredSize(new java.awt.Dimension(434, 548));

        LblNomeClientes.setText("Nome:");

        LblRuaClientes.setText("Rua:");

        LblCidadeClientes.setText("Cidade:");

        LblEstadoClientes.setText("Estado");

        LblCEPClientes.setText("CEP:");

        LblTelefoneClientes.setText("Telefone:");

        LblCelularClientes.setText("Celular:");

        LblEmailClientes.setText("Email:");

        btnVoltarCadastro.setText("Voltar");
        btnVoltarCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarCadastroActionPerformed(evt);
            }
        });

        btnSalvarCadastro.setText("Salvar");
        btnSalvarCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarCadastroActionPerformed(evt);
            }
        });

        lblRestricaocelular.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblRestricaocelular.setForeground(new java.awt.Color(102, 102, 102));
        lblRestricaocelular.setText("Deve conter entre 10 e 11 números");

        lblRestricaoTelefone.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblRestricaoTelefone.setForeground(new java.awt.Color(102, 102, 102));
        lblRestricaoTelefone.setText("Mínimo de 10 dígitos.");

        lblRestricaoCEP.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblRestricaoCEP.setForeground(new java.awt.Color(102, 102, 102));
        lblRestricaoCEP.setText("Deve conter 8 números");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblEstadoClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblCEPClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TxtCepClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lblRestricaoCEP, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LblCidadeClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TxtCidadeClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LblRuaClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TxtRuaClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LblNomeClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TxtNomeClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LblEmailClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TxtEmailClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LblTelefoneClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lblRestricaoTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(TxtTelefoneClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LblCelularClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lblRestricaocelular, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(TxtCelularClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(89, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(btnVoltarCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSalvarCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(60, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblNomeClientes)
                    .addComponent(TxtNomeClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblRuaClientes)
                    .addComponent(TxtRuaClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblCidadeClientes)
                    .addComponent(TxtCidadeClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblEstadoClientes)
                    .addComponent(cbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblCEPClientes)
                    .addComponent(TxtCepClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addComponent(lblRestricaoCEP)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblTelefoneClientes)
                    .addComponent(TxtTelefoneClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblRestricaoTelefone)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblCelularClientes)
                    .addComponent(TxtCelularClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addComponent(lblRestricaocelular)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblEmailClientes)
                    .addComponent(TxtEmailClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVoltarCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvarCadastro, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 425, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 481, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalvarCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarCadastroActionPerformed

        // 1. Coleta os dados de todos os campos da tela
        String nome = TxtNomeClientes.getText();
        String rua = TxtRuaClientes.getText();
        String cidade = TxtCidadeClientes.getText();
        String estado = cbEstado.getSelectedItem().toString();
        // 1. Coleta os dados... (seu código atual)
        String cep = TxtCepClientes.getText().replaceAll("[^0-9]", ""); // Limpa para contar apenas números
        String tel = TxtTelefoneClientes.getText().replaceAll("[^0-9]", "");
        String cel = TxtCelularClientes.getText().replaceAll("[^0-9]", "");
        String email = TxtEmailClientes.getText();

        // 2. Validação de Tamanho (Restrições)
        if (cep.length() != 8) {
            javax.swing.JOptionPane.showMessageDialog(this, "CEP inválido! O CEP deve conter 8 números.");
            return; // Para o processamento aqui
        }

        if (tel.length() > 0 && tel.length() < 10) { // Opcional: valida se preenchido
            javax.swing.JOptionPane.showMessageDialog(this, "Telefone inválido! Mínimo de 10 dígitos.");
            return;
        }

        if (cel.length() < 10 || cel.length() > 11) {
            javax.swing.JOptionPane.showMessageDialog(this, "Celular inválido! Deve conter entre 10 e 11 números.");
            return;
        }

        // Continua o código... (instancia controller e processa)
        // Instancia o Controller para processar as validações e o salvamento
        br.com.casaracao.controller.ClienteController controller = new br.com.casaracao.controller.ClienteController();

        // 2. Lógica de Decisão: NOVO CADASTRO ou EDIÇÃO?
        if (this.clienteExistente == null) {

            // --- CASO: NOVO CADASTRO ---
            // Chamamos o método do controller que já criamos anteriormente
            String resposta = controller.processarCadastro(nome, rua, cidade, estado, cep, tel, cel, email);

            if (resposta.equals("OK")) {
                javax.swing.JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!");

                // Fecha esta tela e abre a tabela atualizada
                new TelaClientes().setVisible(true);
                this.dispose();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + resposta);
            }

        } else {

            // --- CASO: EDIÇÃO DE CLIENTE EXISTENTE ---
            // 1. Atualizamos o objeto que recebemos da tabela com os novos textos dos campos
            clienteExistente.setNome(nome);
            clienteExistente.getEndereco().setRua(rua);
            clienteExistente.getEndereco().setCidade(cidade);
            clienteExistente.getEndereco().setEstado(estado);
            clienteExistente.getEndereco().setCep(cep);
            clienteExistente.getContato().setTelefone(tel);
            clienteExistente.getContato().setCelular(cel);
            clienteExistente.getContato().setEmail(email);

            // 2. Chamamos o DAO diretamente para o Update (ou via controller, se preferir)
            br.com.casaracao.dao.ClienteDAO dao = new br.com.casaracao.dao.ClienteDAO();

            if (dao.editarCompleto(clienteExistente)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Dados atualizados com sucesso!");

                // Fecha esta tela e abre a tabela atualizada
                new TelaClientes().setVisible(true);
                this.dispose();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao atualizar no banco de dados.");
            }
        }

    }//GEN-LAST:event_btnSalvarCadastroActionPerformed

    private void btnVoltarCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarCadastroActionPerformed
        // 1. Volta para a tabela
        new TelaClientes().setVisible(true);

        // 2. Fecha o formulário
        this.dispose();
    }//GEN-LAST:event_btnVoltarCadastroActionPerformed

    /**
     * @param args the command line arguments
     */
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
                new FormularioCliente().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LblCEPClientes;
    private javax.swing.JLabel LblCelularClientes;
    private javax.swing.JLabel LblCidadeClientes;
    private javax.swing.JLabel LblEmailClientes;
    private javax.swing.JLabel LblEstadoClientes;
    private javax.swing.JLabel LblNomeClientes;
    private javax.swing.JLabel LblRuaClientes;
    private javax.swing.JLabel LblTelefoneClientes;
    private javax.swing.JTextField TxtCelularClientes;
    private javax.swing.JTextField TxtCepClientes;
    private javax.swing.JTextField TxtCidadeClientes;
    private javax.swing.JTextField TxtEmailClientes;
    private javax.swing.JTextField TxtNomeClientes;
    private javax.swing.JTextField TxtRuaClientes;
    private javax.swing.JTextField TxtTelefoneClientes;
    private javax.swing.JButton btnSalvarCadastro;
    private javax.swing.JButton btnVoltarCadastro;
    private javax.swing.JComboBox<String> cbEstado;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblRestricaoCEP;
    private javax.swing.JLabel lblRestricaoTelefone;
    private javax.swing.JLabel lblRestricaocelular;
    // End of variables declaration//GEN-END:variables
}
