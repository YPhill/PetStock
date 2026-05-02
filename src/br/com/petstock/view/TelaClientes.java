/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package br.com.petstock.view;

import java.awt.Image;
import javax.swing.ImageIcon;

public class TelaClientes extends javax.swing.JFrame {

    public TelaClientes() {
        initComponents();
        atualizarTabela(); // Isso faz a tabela carregar assim que a tela abre!
        ajustarImagemLogo();
        // Este comando centraliza a tela na tela do monitor do usuário
        this.setLocationRelativeTo(null);
    }
    
        private void ajustarImagemLogo() {
        ImageIcon icon = new ImageIcon(
                getClass().getResource("/br/com/casaracao/imagens/Cachorro_Logo.png")
        );

        Image imgOriginal = icon.getImage();

        int larguraDesejada = 180;
        int larguraOriginal = imgOriginal.getWidth(null);
        int alturaOriginal = imgOriginal.getHeight(null);

        int alturaCalculada = (alturaOriginal * larguraDesejada) / larguraOriginal;

        Image img = imgOriginal.getScaledInstance(
                larguraDesejada,
                alturaCalculada,
                Image.SCALE_SMOOTH
        );

        lblLogo.setIcon(new ImageIcon(img));
    }

    public void atualizarTabela() {
        br.com.petstock.dao.ClienteDAO dao = new br.com.petstock.dao.ClienteDAO();
        java.util.List<br.com.petstock.model.Cliente> lista = dao.listarTodos();

        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblEstoque.getModel();
        modelo.setNumRows(0); // Limpa a tabela

        for (br.com.petstock.model.Cliente c : lista) {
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

        Painel_de_baixo = new javax.swing.JPanel();
        lblBuscar = new javax.swing.JLabel();
        txtPesquisar = new javax.swing.JTextField();
        Scroll_tabela = new javax.swing.JScrollPane();
        tblEstoque = new javax.swing.JTable();
        Ações = new javax.swing.JPanel();
        btnCadastrar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir1 = new javax.swing.JButton();
        Cabeçalho = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        btnMenuPrincipal = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnFornecedor = new javax.swing.JButton();
        btnProdutos = new javax.swing.JButton();
        btnEstoque = new javax.swing.JButton();
        btnVendas = new javax.swing.JButton();
        btnRelatorioVenda = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1540, 820));

        Painel_de_baixo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Painel_de_baixo.setPreferredSize(new java.awt.Dimension(770, 449));

        lblBuscar.setText("Buscar:");

        txtPesquisar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPesquisarKeyReleased(evt);
            }
        });

        tblEstoque.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nome", "Rua", "Cidade", "Estado", "CEP", "Telefone", "Celular", "E-mail"
            }
        ));
        tblEstoque.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        Scroll_tabela.setViewportView(tblEstoque);
        if (tblEstoque.getColumnModel().getColumnCount() > 0) {
            tblEstoque.getColumnModel().getColumn(8).setMinWidth(250);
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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(AçõesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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
                .addGap(18, 18, 18)
                .addComponent(btnExcluir1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(84, Short.MAX_VALUE))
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
                        .addGap(120, 120, 120)
                        .addComponent(lblBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtPesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, 417, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(11, Short.MAX_VALUE))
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
                    .addComponent(Scroll_tabela, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        Cabeçalho.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Cabeçalho.setPreferredSize(new java.awt.Dimension(1520, 170));
        Cabeçalho.setVerifyInputWhenFocusTarget(false);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel1.setText("PETSTOCK");

        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/petstock/imagens/Cachorro_Logo.png"))); // NOI18N
        lblLogo.setFocusable(false);
        lblLogo.setPreferredSize(new java.awt.Dimension(200, 200));

        btnMenuPrincipal.setText("Início");
        btnMenuPrincipal.setFocusPainted(false);
        btnMenuPrincipal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuPrincipalActionPerformed(evt);
            }
        });

        btnClientes.setText("Clientes");
        btnClientes.setEnabled(false);
        btnClientes.setFocusPainted(false);
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });

        btnFornecedor.setText("Fornecedor");
        btnFornecedor.setFocusPainted(false);
        btnFornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFornecedorActionPerformed(evt);
            }
        });

        btnProdutos.setText("Produtos");
        btnProdutos.setFocusPainted(false);
        btnProdutos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProdutosActionPerformed(evt);
            }
        });

        btnEstoque.setText("Estoque");
        btnEstoque.setFocusPainted(false);
        btnEstoque.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEstoqueActionPerformed(evt);
            }
        });

        btnVendas.setText("Vendas");
        btnVendas.setFocusPainted(false);
        btnVendas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVendasActionPerformed(evt);
            }
        });

        btnRelatorioVenda.setText("Relatórios");
        btnRelatorioVenda.setFocusPainted(false);
        btnRelatorioVenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRelatorioVendaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout CabeçalhoLayout = new javax.swing.GroupLayout(Cabeçalho);
        Cabeçalho.setLayout(CabeçalhoLayout);
        CabeçalhoLayout.setHorizontalGroup(
            CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CabeçalhoLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CabeçalhoLayout.createSequentialGroup()
                        .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(CabeçalhoLayout.createSequentialGroup()
                        .addComponent(btnMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnProdutos, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnVendas, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnRelatorioVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        CabeçalhoLayout.setVerticalGroup(
            CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CabeçalhoLayout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addGroup(CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(CabeçalhoLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(jLabel1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(CabeçalhoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMenuPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnProdutos, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVendas, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRelatorioVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(Cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(375, 375, 375)
                        .addComponent(Painel_de_baixo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59)
                .addComponent(Painel_de_baixo, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(64, Short.MAX_VALUE))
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
        int linha = tblEstoque.getSelectedRow();
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um cliente!");
            return;
        }

        // 1. Pegamos o ID da coluna 0 (ID do Cliente) diretamente da tabela
        int idClienteSelecionado = Integer.parseInt(tblEstoque.getValueAt(linha, 0).toString());

        // 2. Buscamos esse cliente específico no banco (ou na lista, mas usando o ID)
        br.com.petstock.dao.ClienteDAO dao = new br.com.petstock.dao.ClienteDAO();
        br.com.petstock.model.Cliente clienteCompleto = dao.buscarPorId(idClienteSelecionado);

        // 3. Abre o formulário
        FormularioCliente form = new FormularioCliente();
        form.prepararEdicao(clienteCompleto);
        form.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnExcluir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluir1ActionPerformed
        int linha = tblEstoque.getSelectedRow();
    
    if (linha == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela para excluir!");
        return;
    }

    // 1. Pega ID e Nome para a confirmação
    int idClienteParaExcluir = Integer.parseInt(tblEstoque.getValueAt(linha, 0).toString());
    String nome = tblEstoque.getValueAt(linha, 1).toString();

    // 2. Confirmação
    int resposta = javax.swing.JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir o cliente: " + nome + "?", 
            "Confirmação", javax.swing.JOptionPane.YES_NO_OPTION);

    if (resposta == javax.swing.JOptionPane.YES_OPTION) {
        // 3. Busca o cliente completo pelo ID
            br.com.petstock.dao.ClienteDAO dao = new br.com.petstock.dao.ClienteDAO();
            br.com.petstock.model.Cliente clienteParaExcluir = dao.buscarPorId(idClienteParaExcluir);

        // 4. Executa a exclusão passando o objeto
        if (dao.excluirCompleto(clienteParaExcluir)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Cliente excluído com sucesso!");
            txtPesquisar.setText("");
            atualizarTabela(); // Recarrega a lista
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao excluir cliente.");
        }
    }
        
    }//GEN-LAST:event_btnExcluir1ActionPerformed

    private void txtPesquisarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPesquisarKeyReleased
        // 1. Pega o que o usuário está digitando
        String nomeDigitado = txtPesquisar.getText();

        // 2. Chama o DAO para buscar a lista filtrada
        br.com.petstock.dao.ClienteDAO dao = new br.com.petstock.dao.ClienteDAO();
        java.util.List<br.com.petstock.model.Cliente> listaFiltrada = dao.buscarPorNome(nomeDigitado);

        // 3. Limpa a tabela e preenche com os novos resultados
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tblEstoque.getModel();
        modelo.setNumRows(0);

        for (br.com.petstock.model.Cliente c : listaFiltrada) {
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

    private void btnMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuPrincipalActionPerformed
        new MenuPrincipal().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnMenuPrincipalActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        new TelaClientes().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnFornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFornecedorActionPerformed
        new TelaFornecedor().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnFornecedorActionPerformed

    private void btnProdutosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProdutosActionPerformed
        new TelaProdutos().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnProdutosActionPerformed

    private void btnEstoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstoqueActionPerformed
        new TelaEstoque().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnEstoqueActionPerformed

    private void btnVendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVendasActionPerformed
        new TelaVenda().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnVendasActionPerformed

    private void btnRelatorioVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRelatorioVendaActionPerformed
        new TelaRelatorioVenda().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnRelatorioVendaActionPerformed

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
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEstoque;
    private javax.swing.JButton btnExcluir1;
    private javax.swing.JButton btnFornecedor;
    private javax.swing.JButton btnMenuPrincipal;
    private javax.swing.JButton btnProdutos;
    private javax.swing.JButton btnRelatorioVenda;
    private javax.swing.JButton btnVendas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblBuscar;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JTable tblEstoque;
    private javax.swing.JTextField txtPesquisar;
    // End of variables declaration//GEN-END:variables
}
