/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package br.com.casaracao.view;

public class TelaClientes extends javax.swing.JFrame {

    public TelaClientes() {
        initComponents();
        atualizarTabela(); // Isso faz a tabela carregar assim que a tela abre!
    }

    public void atualizarTabela() {
        br.com.casaracao.dao.ClienteDAO dao = new br.com.casaracao.dao.ClienteDAO();
        java.util.List<br.com.casaracao.model.Cliente> lista = dao.listarTodos();

        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblClientes.getModel();
        modelo.setNumRows(0); // Limpa a tabela

        for (br.com.casaracao.model.Cliente c : lista) {
            // CUIDADO: A ordem aqui deve ser IGUAL à ordem das colunas no Design
            modelo.addRow(new Object[]{
                c.getIdCliente(), // 1
                c.getNome(), // 2
                c.getEndereco().getRua(), // 3
                c.getEndereco().getCidade(), // 4
                c.getEndereco().getEstado(), // 5
                c.getEndereco().getCep(), // 6
                c.getContato().getTelefone(),// 7
                c.getContato().getCelular(), // 8
                c.getContato().getEmail() // 9
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Cabeçalho = new javax.swing.JPanel();
        lblCadastro = new javax.swing.JLabel();
        Painel_de_baixo = new javax.swing.JPanel();
        lblBuscar = new javax.swing.JLabel();
        txtPesquisar = new javax.swing.JTextField();
        Scroll_tabela = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        Ações = new javax.swing.JPanel();
        btnCadastrar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        btnExcluir1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Cabeçalho.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblCadastro.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblCadastro.setText("CADASTRO DE CLIENTES");

        javax.swing.GroupLayout CabeçalhoLayout = new javax.swing.GroupLayout(Cabeçalho);
        Cabeçalho.setLayout(CabeçalhoLayout);
        CabeçalhoLayout.setHorizontalGroup(
            CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, CabeçalhoLayout.createSequentialGroup()
                .addContainerGap(34, Short.MAX_VALUE)
                .addComponent(lblCadastro)
                .addGap(31, 31, 31))
        );
        CabeçalhoLayout.setVerticalGroup(
            CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CabeçalhoLayout.createSequentialGroup()
                .addGap(80, 80, 80)
                .addComponent(lblCadastro)
                .addContainerGap(60, Short.MAX_VALUE))
        );

        Painel_de_baixo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblBuscar.setText("Buscar:");

        txtPesquisar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPesquisarKeyReleased(evt);
            }
        });

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome", "Rua", "Cidade", "Estado", "CEP", "Telefone", "Celular", "E-mail"
            }
        ));
        tblClientes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        Scroll_tabela.setViewportView(tblClientes);
        if (tblClientes.getColumnModel().getColumnCount() > 0) {
            tblClientes.getColumnModel().getColumn(8).setMinWidth(250);
        }

        btnCadastrar.setText("Cadastrar");
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
            }
        });

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        btnExcluir1.setText("Excluir");
        btnExcluir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluir1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout AçõesLayout = new javax.swing.GroupLayout(Ações);
        Ações.setLayout(AçõesLayout);
        AçõesLayout.setHorizontalGroup(
            AçõesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AçõesLayout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addGroup(AçõesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluir1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );
        AçõesLayout.setVerticalGroup(
            AçõesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AçõesLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnExcluir1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
        );

        javax.swing.GroupLayout Painel_de_baixoLayout = new javax.swing.GroupLayout(Painel_de_baixo);
        Painel_de_baixo.setLayout(Painel_de_baixoLayout);
        Painel_de_baixoLayout.setHorizontalGroup(
            Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                .addGroup(Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                        .addGap(148, 148, 148)
                        .addComponent(Scroll_tabela, javax.swing.GroupLayout.PREFERRED_SIZE, 468, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Ações, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(lblBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtPesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, 417, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        Painel_de_baixoLayout.setVerticalGroup(
            Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBuscar)
                    .addComponent(txtPesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Ações, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Scroll_tabela, javax.swing.GroupLayout.DEFAULT_SIZE, 293, Short.MAX_VALUE))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(304, 304, 304))
            .addGroup(layout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addComponent(Painel_de_baixo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(165, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                .addComponent(Painel_de_baixo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        // 1. Abre o formulário limpo
        FormularioCliente form = new FormularioCliente();
        form.setVisible(true);

        // 2. Fecha a tela de tabela atual (Prático: evita pilhas de janelas)
        this.dispose();
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        int linha = tblClientes.getSelectedRow();
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um cliente!");
            return;
        }

        // 1. Pega os dados do cliente selecionado
        br.com.casaracao.dao.ClienteDAO dao = new br.com.casaracao.dao.ClienteDAO();
        java.util.List<br.com.casaracao.model.Cliente> lista = dao.listarTodos();
        br.com.casaracao.model.Cliente selecionado = lista.get(linha);

        // 2. Abre o formulário passando os dados
        FormularioCliente form = new FormularioCliente();
        form.prepararEdicao(selecionado);
        form.setVisible(true);

        // 3. Fecha a tela de tabela atual
        this.dispose();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnExcluir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluir1ActionPerformed
        // 1. Verificar se tem alguém selecionado na tabela
        int linhaSelecionada = tblClientes.getSelectedRow();

        if (linhaSelecionada == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecione um cliente na tabela primeiro.");
            return;
        }

        // 2. Confirmar a exclusão (Boa prática de usabilidade!)
        int confirmacao = javax.swing.JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja excluir este cliente?", "Confirmar Exclusão",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
            // 3. Recuperar o ID e os dados básicos para o DAO saber quem apagar
            // Dica: Pegamos o ID da coluna 0 e o ID_Endereco que está guardado no seu objeto
            // Para simplificar, vamos buscar a lista novamente ou usar a que já temos
            br.com.casaracao.dao.ClienteDAO dao = new br.com.casaracao.dao.ClienteDAO();
            java.util.List<br.com.casaracao.model.Cliente> lista = dao.listarTodos();
            br.com.casaracao.model.Cliente clienteSelecionado = lista.get(linhaSelecionada);

            // 4. Chamar o Controller
            br.com.casaracao.controller.ClienteController controller = new br.com.casaracao.controller.ClienteController();
            String resposta = controller.excluirCliente(clienteSelecionado);

            if (resposta.equals("OK")) {
                javax.swing.JOptionPane.showMessageDialog(this, "Cliente removido com sucesso!");
                atualizarTabela(); // Recarrega a tabela na hora
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + resposta);
            }
        }
    }//GEN-LAST:event_btnExcluir1ActionPerformed

    private void txtPesquisarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPesquisarKeyReleased
        // 1. Pega o que o usuário está digitando
        String nomeDigitado = txtPesquisar.getText();

        // 2. Chama o DAO para buscar a lista filtrada
        br.com.casaracao.dao.ClienteDAO dao = new br.com.casaracao.dao.ClienteDAO();
        java.util.List<br.com.casaracao.model.Cliente> listaFiltrada = dao.buscarPorNome(nomeDigitado);

        // 3. Limpa a tabela e preenche com os novos resultados
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblClientes.getModel();
        modelo.setNumRows(0);

        for (br.com.casaracao.model.Cliente c : listaFiltrada) {
            modelo.addRow(new Object[]{
                c.getIdCliente(), // 1
                c.getNome(), // 2
                c.getEndereco().getRua(), // 3
                c.getEndereco().getCidade(), // 4
                c.getEndereco().getEstado(), // 5
                c.getEndereco().getCep(), // 6
                c.getContato().getTelefone(),// 7
                c.getContato().getCelular(), // 8
                c.getContato().getEmail() // 9
            });
        }
    }//GEN-LAST:event_txtPesquisarKeyReleased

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
            java.util.logging.Logger.getLogger(TelaClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaClientes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Ações;
    private javax.swing.JPanel Cabeçalho;
    private javax.swing.JPanel Painel_de_baixo;
    private javax.swing.JScrollPane Scroll_tabela;
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir1;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblBuscar;
    private javax.swing.JLabel lblCadastro;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtPesquisar;
    // End of variables declaration//GEN-END:variables
}
