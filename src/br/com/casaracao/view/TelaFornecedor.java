package br.com.casaracao.view;

import br.com.casaracao.dao.FornecedorDAO;
import br.com.casaracao.model.Fornecedor;
import java.util.List;

public class TelaFornecedor extends javax.swing.JFrame {

    public TelaFornecedor() {
        initComponents();
        this.setLocationRelativeTo(null);
        preencherTabela(); // Chama o método para listar ao abrir

    }

    public void atualizarTabela() {
        // 1. Instancia o DAO
        FornecedorDAO dao = new FornecedorDAO();
        java.util.List<Fornecedor> lista = dao.listarTodos();

        // 2. Prepara o modelo
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblFornecedores.getModel();
        modelo.setNumRows(0);

        // 3. Preenche
        for (Fornecedor f : lista) {
            modelo.addRow(new Object[]{
                f.getIdFornecedor(), f.getNomeFantasia(), f.getCnpj(), f.getContratoSocial(),
                f.getEndereco().getRua(), f.getEndereco().getCidade(), f.getEndereco().getEstado(),
                f.getEndereco().getCep(), f.getContato().getTelefone(), f.getContato().getCelular(),
                f.getContato().getEmail()
            });
        }
    }

    public void preencherTabela() {
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblFornecedores.getModel();
        modelo.setRowCount(0); // Limpa a tabela antes de preencher

        br.com.casaracao.dao.FornecedorDAO dao = new br.com.casaracao.dao.FornecedorDAO();
        java.util.List<br.com.casaracao.model.Fornecedor> lista = dao.listarTodos(); // Você precisa criar esse método no DAO

        for (br.com.casaracao.model.Fornecedor f : lista) {
            modelo.addRow(new Object[]{
                f.getIdFornecedor(),
                f.getNomeFantasia(),
                f.getCnpj(),
                f.getContratoSocial(),
                f.getEndereco().getRua(),
                f.getEndereco().getCidade(),
                f.getEndereco().getEstado(),
                f.getEndereco().getCep(),
                f.getContato().getTelefone(),
                f.getContato().getCelular(),
                f.getContato().getEmail()
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Cabeçalho = new javax.swing.JPanel();
        lblFornecedores = new javax.swing.JLabel();
        Painel_de_baixo = new javax.swing.JPanel();
        lblBuscar = new javax.swing.JLabel();
        txtPesquisarFornecedor = new javax.swing.JTextField();
        Scroll_tabelaFornecedor = new javax.swing.JScrollPane();
        tblFornecedores = new javax.swing.JTable();
        Ações = new javax.swing.JPanel();
        btnCadastrar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1055, 674));

        lblFornecedores.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        lblFornecedores.setText("Fornecedores");

        javax.swing.GroupLayout CabeçalhoLayout = new javax.swing.GroupLayout(Cabeçalho);
        Cabeçalho.setLayout(CabeçalhoLayout);
        CabeçalhoLayout.setHorizontalGroup(
            CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CabeçalhoLayout.createSequentialGroup()
                .addGap(121, 121, 121)
                .addComponent(lblFornecedores)
                .addContainerGap(125, Short.MAX_VALUE))
        );
        CabeçalhoLayout.setVerticalGroup(
            CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CabeçalhoLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblFornecedores, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        lblBuscar.setText("Buscar:");

        txtPesquisarFornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPesquisarFornecedorActionPerformed(evt);
            }
        });
        txtPesquisarFornecedor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPesquisarFornecedorKeyReleased(evt);
            }
        });

        tblFornecedores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome Fantasia", "CNPJ", "Contrato Social", "Rua", "Cidade", "Estado", "CEP", "Telefone", "Celular", "E-mail"
            }
        ));
        tblFornecedores.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        Scroll_tabelaFornecedor.setViewportView(tblFornecedores);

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

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout AçõesLayout = new javax.swing.GroupLayout(Ações);
        Ações.setLayout(AçõesLayout);
        AçõesLayout.setHorizontalGroup(
            AçõesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, AçõesLayout.createSequentialGroup()
                .addContainerGap(32, Short.MAX_VALUE)
                .addGroup(AçõesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );
        AçõesLayout.setVerticalGroup(
            AçõesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AçõesLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74))
        );

        javax.swing.GroupLayout Painel_de_baixoLayout = new javax.swing.GroupLayout(Painel_de_baixo);
        Painel_de_baixo.setLayout(Painel_de_baixoLayout);
        Painel_de_baixoLayout.setHorizontalGroup(
            Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                .addGap(84, 84, 84)
                .addGroup(Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                        .addComponent(lblBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtPesquisarFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Scroll_tabelaFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 486, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(45, 45, 45)
                .addComponent(Ações, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(128, Short.MAX_VALUE))
        );
        Painel_de_baixoLayout.setVerticalGroup(
            Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPesquisarFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBuscar))
                .addGap(47, 47, 47)
                .addGroup(Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                        .addComponent(Scroll_tabelaFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGap(39, 39, 39))
                    .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                        .addComponent(Ações, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(64, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(76, Short.MAX_VALUE)
                .addComponent(Painel_de_baixo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
            .addGroup(layout.createSequentialGroup()
                .addGap(229, 229, 229)
                .addComponent(Cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addComponent(Cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Painel_de_baixo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtPesquisarFornecedorKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPesquisarFornecedorKeyReleased
        String nomeBusca = txtPesquisarFornecedor.getText();

        // Chama um método de busca no DAO
        FornecedorDAO dao = new FornecedorDAO();
        java.util.List<Fornecedor> lista = dao.buscarPorNome(nomeBusca);

        // Atualiza a tabela com o resultado
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblFornecedores.getModel();
        modelo.setRowCount(0);
        for (Fornecedor f : lista) {
            modelo.addRow(new Object[]{
                f.getIdFornecedor(), f.getNomeFantasia(), f.getCnpj(), f.getContratoSocial(),
                f.getEndereco().getRua(), f.getEndereco().getCidade(), f.getEndereco().getEstado(),
                f.getEndereco().getCep(), f.getContato().getTelefone(), f.getContato().getCelular(),
                f.getContato().getEmail()
            });
        }

    }//GEN-LAST:event_txtPesquisarFornecedorKeyReleased

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        FormularioFornecedores form = new FormularioFornecedores();
        form.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        int linha = tblFornecedores.getSelectedRow();
        if (linha != -1) {
            // Pega o ID da coluna 0
            int id = Integer.parseInt(tblFornecedores.getValueAt(linha, 0).toString());

            // Busca o fornecedor completo no banco
            br.com.casaracao.dao.FornecedorDAO dao = new br.com.casaracao.dao.FornecedorDAO();
            br.com.casaracao.model.Fornecedor f = dao.buscarPorId(id); // Você precisará deste método no DAO

            // Abre o formulário e prepara a edição
            FormularioFornecedores form = new FormularioFornecedores();
            form.prepararEdicao(f);
            form.setVisible(true);
            this.dispose();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma linha!");
        }

    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed

        int linha = tblFornecedores.getSelectedRow();
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um fornecedor!");
            return;
        }

        int id = Integer.parseInt(tblFornecedores.getValueAt(linha, 0).toString());
        // Pegamos o nome da coluna 1
        String nome = tblFornecedores.getValueAt(linha, 1).toString();

        // Confirmação mostrando o Nome
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja excluir o fornecedor: " + nome + "?",
                "Confirmação", javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            FornecedorDAO dao = new FornecedorDAO();
            if (dao.excluirCompleto(id)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Excluído com sucesso!");
                preencherTabela();
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void txtPesquisarFornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPesquisarFornecedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPesquisarFornecedorActionPerformed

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
                new TelaFornecedor().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Ações;
    private javax.swing.JPanel Cabeçalho;
    private javax.swing.JPanel Painel_de_baixo;
    private javax.swing.JScrollPane Scroll_tabelaFornecedor;
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblBuscar;
    private javax.swing.JLabel lblFornecedores;
    private javax.swing.JTable tblFornecedores;
    private javax.swing.JTextField txtPesquisarFornecedor;
    // End of variables declaration//GEN-END:variables
}
