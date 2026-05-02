package br.com.petstock.view;

import br.com.petstock.dao.FornecedorDAO;
import br.com.petstock.model.Fornecedor;
import java.awt.Image;
import java.util.List;
import javax.swing.ImageIcon;

public class TelaFornecedor extends javax.swing.JFrame {

    public TelaFornecedor() {
        initComponents();
        this.setLocationRelativeTo(null);
        preencherTabela(); // Chama o método para listar ao abrir
        ajustarImagemLogo();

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

        br.com.petstock.dao.FornecedorDAO dao = new br.com.petstock.dao.FornecedorDAO();
        java.util.List<br.com.petstock.model.Fornecedor> lista = dao.listarTodos(); // Você precisa criar esse método no DAO

        for (br.com.petstock.model.Fornecedor f : lista) {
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
        jLabel1 = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        btnMenuPrincipal = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnFornecedor = new javax.swing.JButton();
        btnProdutos = new javax.swing.JButton();
        btnEstoque = new javax.swing.JButton();
        btnVendas = new javax.swing.JButton();
        btnRelatorioVenda = new javax.swing.JButton();
        Painel_de_baixo = new javax.swing.JPanel();
        lblBuscar = new javax.swing.JLabel();
        txtPesquisarFornecedor = new javax.swing.JTextField();
        Scroll_tabelaFornecedor = new javax.swing.JScrollPane();
        tblFornecedores = new javax.swing.JTable();
        Ações = new javax.swing.JPanel();
        btnCadastrar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1540, 820));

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
        btnClientes.setFocusPainted(false);
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });

        btnFornecedor.setText("Fornecedor");
        btnFornecedor.setEnabled(false);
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

        Painel_de_baixo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Painel_de_baixo.setPreferredSize(new java.awt.Dimension(770, 449));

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
                    .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );
        AçõesLayout.setVerticalGroup(
            AçõesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AçõesLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout Painel_de_baixoLayout = new javax.swing.GroupLayout(Painel_de_baixo);
        Painel_de_baixo.setLayout(Painel_de_baixoLayout);
        Painel_de_baixoLayout.setHorizontalGroup(
            Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                        .addComponent(lblBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtPesquisarFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Scroll_tabelaFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 486, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(45, 45, 45)
                .addComponent(Ações, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );
        Painel_de_baixoLayout.setVerticalGroup(
            Painel_de_baixoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Painel_de_baixoLayout.createSequentialGroup()
                .addContainerGap()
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
                        .addContainerGap(60, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Painel_de_baixo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(380, 380, 380))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Cabeçalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(54, 54, 54)
                .addComponent(Painel_de_baixo, javax.swing.GroupLayout.PREFERRED_SIZE, 416, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(60, Short.MAX_VALUE))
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
            br.com.petstock.dao.FornecedorDAO dao = new br.com.petstock.dao.FornecedorDAO();
            br.com.petstock.model.Fornecedor f = dao.buscarPorId(id); // Você precisará deste método no DAO

            // Abre o formulário e prepara a edição
            FormularioFornecedores form = new FormularioFornecedores();
            form.prepararEdicao(f);
            form.setVisible(true);
            this.dispose();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma linha!");
        }

    }//GEN-LAST:event_btnEditarActionPerformed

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
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEstoque;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnFornecedor;
    private javax.swing.JButton btnMenuPrincipal;
    private javax.swing.JButton btnProdutos;
    private javax.swing.JButton btnRelatorioVenda;
    private javax.swing.JButton btnVendas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblBuscar;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JTable tblFornecedores;
    private javax.swing.JTextField txtPesquisarFornecedor;
    // End of variables declaration//GEN-END:variables
}
