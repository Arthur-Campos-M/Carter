/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package telas;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.util.List;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
/**
 *
 * @author Arthur
 */
public class produtos extends javax.swing.JFrame {

    
    dadosUsuarios usuario = paginaInicial.getUsuarioLogado();
    private dadosProdutos produtoSelecionado;
    /**
     * Creates new form produtos
     */
    public produtos() {
        initComponents();
        exibirProdutos();
        
ImageIcon icone = new ImageIcon("C:\\Users\\Arthur\\Downloads\\🔎.png");
Image img = icone.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
ImageIcon iconeRedimensionado = new ImageIcon(img);

btnBuscar.setIcon(iconeRedimensionado);

ImageIcon logo = new ImageIcon("C:\\Users\\Arthur\\Downloads\\image 7.png");
Image loge = logo.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
ImageIcon logoCarter = new ImageIcon(loge);

btnLogo.setIcon(logoCarter);

ImageIcon cesta = new ImageIcon("C:\\Users\\Arthur\\Downloads\\🛒.png");
Image save = cesta.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
ImageIcon carrinho = new ImageIcon(save);

btnCarrinho.setIcon(carrinho);

ImageIcon mc = new ImageIcon("C:\\Users\\Arthur\\Downloads\\image 9 (1).png");
Image conta = mc.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
ImageIcon minhaConta = new ImageIcon(conta);

btnMinhaConta.setIcon(minhaConta);
    }
    
    public produtos(String termoBusca) {
    initComponents();
    exibirProdutosFiltrados(termoBusca);
ImageIcon icone = new ImageIcon("C:\\Users\\Arthur\\Downloads\\🔎.png");
Image img = icone.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
ImageIcon iconeRedimensionado = new ImageIcon(img);

btnBuscar.setIcon(iconeRedimensionado);

ImageIcon logo = new ImageIcon("C:\\Users\\Arthur\\Downloads\\image 7.png");
Image loge = logo.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
ImageIcon logoCarter = new ImageIcon(loge);

btnLogo.setIcon(logoCarter);

ImageIcon cesta = new ImageIcon("C:\\Users\\Arthur\\Downloads\\🛒.png");
Image save = cesta.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
ImageIcon carrinho = new ImageIcon(save);

btnCarrinho.setIcon(carrinho);

ImageIcon mc = new ImageIcon("C:\\Users\\Arthur\\Downloads\\image 9 (1).png");
Image conta = mc.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
ImageIcon minhaConta = new ImageIcon(conta);

btnMinhaConta.setIcon(minhaConta);
}
    
    
    private String categoriaSelecionada = "todas";

    private void exibirProdutos() {
        jPanel2.removeAll(); 
        jPanel2.setLayout(new GridLayout(0, 3, 15, 15)); 

        carterDAO dao = new carterDAO();
        List<dadosProdutos> listaDeProdutos = dao.listarProdutos();
        
        for (dadosProdutos p : listaDeProdutos) {
            if (categoriaSelecionada.equalsIgnoreCase("todas") ||
                p.getCategoria().equalsIgnoreCase(categoriaSelecionada)) {

                JPanel card = new JPanel();
                card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
                card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
                card.setBackground(Color.WHITE);

                JLabel nome = new JLabel(p.getNomeProduto());
                JLabel preco = new JLabel("R$ " + p.getPreco());
                JButton btnDetalhes = new JButton("Ver detalhes");

                btnDetalhes.addActionListener(e -> {
                    exibindoProduto testando = new exibindoProduto();
                    testando.setTesteProduto(p);;
                    testando.setVisible(true);
                   
                });

                
                nome.setAlignmentX(Component.CENTER_ALIGNMENT);
                preco.setAlignmentX(Component.CENTER_ALIGNMENT);
                btnDetalhes.setAlignmentX(Component.CENTER_ALIGNMENT);

                
                card.add(Box.createVerticalStrut(10));
                card.add(nome);
                card.add(preco);
                card.add(Box.createVerticalStrut(5));
                card.add(btnDetalhes);
                card.add(Box.createVerticalStrut(10));

                jPanel2.add(card);
            }
        }

        jPanel2.revalidate();
        jPanel2.repaint();
    }
    
    public void filtrarPorCategoria(String categoria) {
        this.categoriaSelecionada = categoria;
        exibirProdutos();
    }
    
    private void exibirProdutosFiltrados(String termoBusca) {
        jPanel2.removeAll(); 
        jPanel2.setLayout(new GridLayout(0, 3, 15, 15)); 

        carterDAO dao = new carterDAO();
        List<dadosProdutos> listaDeProdutos = dao.listarProdutos();;
        String termo = termoBusca.toLowerCase();
        
        for (dadosProdutos p : listaDeProdutos) {
            boolean respostaDoFiltro = p.getNomeProduto().toLowerCase().contains(termo) ||
            p.getCategoria().toLowerCase().contains(termo);
            
            if (respostaDoFiltro) {

                JPanel card = new JPanel();
                card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
                card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
                card.setBackground(Color.WHITE);

                JLabel nome = new JLabel(p.getNomeProduto());
                JLabel preco = new JLabel("R$ " + p.getPreco());
                JButton btnDetalhes = new JButton("Ver detalhes");

                btnDetalhes.addActionListener(e -> {
                    
                    exibindoProduto testando = new exibindoProduto();
                    testando.setTesteProduto(p);
                    testando.setVisible(true);
                    
                    
                    
                });

                
                nome.setAlignmentX(Component.CENTER_ALIGNMENT);
                preco.setAlignmentX(Component.CENTER_ALIGNMENT);
                btnDetalhes.setAlignmentX(Component.CENTER_ALIGNMENT);

                
                card.add(Box.createVerticalStrut(10));
                card.add(nome);
                card.add(preco);
                card.add(Box.createVerticalStrut(5));
                card.add(btnDetalhes);
                card.add(Box.createVerticalStrut(10));

                jPanel2.add(card);
            }
        }

        jPanel2.revalidate();
        jPanel2.repaint();
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtBarraDeBusca = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnLogo = new javax.swing.JButton();
        btnMinhaConta = new javax.swing.JButton();
        btnCarrinho = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnSuporte = new javax.swing.JButton();
        btnProdutos = new javax.swing.JButton();
        btnTrocasDevolucoes = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(800, 90));

        txtBarraDeBusca.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        btnBuscar.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnLogo.setBackground(new java.awt.Color(0, 0, 0));
        btnLogo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoActionPerformed(evt);
            }
        });

        btnMinhaConta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMinhaContaActionPerformed(evt);
            }
        });

        btnCarrinho.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCarrinhoActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Carrinho");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Minha Conta");

        btnSuporte.setBackground(new java.awt.Color(0, 0, 0));
        btnSuporte.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSuporte.setForeground(new java.awt.Color(255, 255, 255));
        btnSuporte.setText("Suporte");
        btnSuporte.setBorder(null);
        btnSuporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuporteActionPerformed(evt);
            }
        });

        btnProdutos.setBackground(new java.awt.Color(0, 0, 0));
        btnProdutos.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnProdutos.setForeground(new java.awt.Color(255, 255, 255));
        btnProdutos.setText("Produtos");
        btnProdutos.setBorder(null);
        btnProdutos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProdutosActionPerformed(evt);
            }
        });

        btnTrocasDevolucoes.setBackground(new java.awt.Color(0, 0, 0));
        btnTrocasDevolucoes.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnTrocasDevolucoes.setForeground(new java.awt.Color(255, 255, 255));
        btnTrocasDevolucoes.setText("Trocas e Devoluções");
        btnTrocasDevolucoes.setBorder(null);
        btnTrocasDevolucoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTrocasDevolucoesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBarraDeBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(btnSuporte)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnProdutos)
                        .addGap(55, 55, 55)
                        .addComponent(btnTrocasDevolucoes)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                        .addComponent(btnMinhaConta)
                        .addGap(33, 33, 33)
                        .addComponent(btnCarrinho))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnCarrinho, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnMinhaConta, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1))
                        .addContainerGap(40, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtBarraDeBusca, javax.swing.GroupLayout.DEFAULT_SIZE, 68, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnTrocasDevolucoes)
                            .addComponent(btnProdutos)
                            .addComponent(btnSuporte))
                        .addGap(14, 14, 14))))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 160));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 798, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 358, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(jPanel2);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 160, 800, 360));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        try{
        String digitado = txtBarraDeBusca.getText();
        produtos tela = new produtos(digitado);
        tela.setVisible(true);
        this.dispose();
        } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Erro ao buscar produtos:\n" + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnMinhaContaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMinhaContaActionPerformed
        try{
        if(usuario != null){
            meusDados exibirDados = new meusDados();
            exibirDados.exibirMeusDados(usuario);
            exibirDados.setVisible(true);
            this.dispose();
        }
        else{
            JOptionPane.showMessageDialog(this, "Nenhum usuário logado!");
        } } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Erro ao abrir seus dados:\n" + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnMinhaContaActionPerformed

    private void btnProdutosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProdutosActionPerformed
        try{
        opcoesDeProduto odp = new opcoesDeProduto();
        odp.setVisible(true);
        this.dispose();
         } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Erro ao abrir a tela de produtos:\n" + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnProdutosActionPerformed

    private void btnLogoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoActionPerformed
        try{
        paginaInicial p = new paginaInicial();
        p.setVisible(true);
        this.dispose();
        } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Erro ao voltar para a página inicial:\n" + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnLogoActionPerformed

    private void btnSuporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuporteActionPerformed
        try{
        contato suporte = new contato();
        suporte.setVisible(true);
        this.dispose();
        } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Erro ao abrir o suporte:\n" + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnSuporteActionPerformed

    private void btnTrocasDevolucoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrocasDevolucoesActionPerformed
        try{
        trocasOuDevolucoes troca = new trocasOuDevolucoes();
        troca.setVisible(true);
        this.dispose();
        } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Erro ao abrir a tela de trocas e devoluções:\n" + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnTrocasDevolucoesActionPerformed

    private void btnCarrinhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCarrinhoActionPerformed
        try{
        carrinho verCarrinho = new carrinho();
        verCarrinho.setVisible(true);
        this.dispose();
        } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Erro ao abrir o carrinho:\n" + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnCarrinhoActionPerformed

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
            java.util.logging.Logger.getLogger(produtos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(produtos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(produtos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(produtos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new produtos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCarrinho;
    private javax.swing.JButton btnLogo;
    private javax.swing.JButton btnMinhaConta;
    private javax.swing.JButton btnProdutos;
    private javax.swing.JButton btnSuporte;
    private javax.swing.JButton btnTrocasDevolucoes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtBarraDeBusca;
    // End of variables declaration//GEN-END:variables
}
