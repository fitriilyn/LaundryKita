/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.laundrykita;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.sound.sampled.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

/**
 *
 * @author hp
 */
public class LaundryKita extends JFrame {
    private JTextField txtNama, txtBeratItem, txtCari;
    private JComboBox<String> cbLayanan;
    private JTable tabelData;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;
    private JLabel lblTotal, lblTanggal, lblRunningText; 
    private JButton btnSimpan, btnCari, btnBukaNota, btnReset; 

    // Icon
    private ImageIcon iconBaju, iconSetrika, iconBoneka, iconSepatu, iconSelimut;

    public LaundryKita() {
        // --- 1. MEMUAT ICON (Scaling 55x55) ---
        iconBaju = loadIcon("src/main/resource/iconBaju.png", 55, 55);
        iconSetrika = loadIcon("src/main/resource/iconSetrika.jpg", 55, 55);
        iconBoneka = loadIcon("src/main/resource/iconBoneka.jpg", 55, 55);
        iconSepatu = loadIcon("src/main/resource/iconSepatu.png", 55, 55);
        iconSelimut = loadIcon("src/main/resource/iconSelimut.png", 55, 55);

        // Pengaturan Window
        setTitle("LaundryKita");
        setSize(1000, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Laundry Kita
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon img = new ImageIcon("src/main/resource/background.jpeg");
                if (img.getIconWidth() > 0) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                    double panelWidth = getWidth();
                    double panelHeight = getHeight();
                    double imgWidth = img.getIconWidth();
                    double imgHeight = img.getIconHeight();
                    double scale = Math.max(panelWidth / imgWidth, panelHeight / imgHeight);
                    int newWidth = (int) (imgWidth * scale);
                    int newHeight = (int) (imgHeight * scale);
                    int x = (int) ((panelWidth - newWidth) / 2);
                    int y = (int) ((panelHeight - newHeight) / 2);
                    g.drawImage(img.getImage(), x, y, newWidth, newHeight, null);
                } else {
                    g.setColor(new Color(240, 240, 240));
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
                g.setColor(new Color(255, 255, 255, 160));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(1000, 140));
        headerPanel.setLayout(null); 

        JLabel title = new JLabel("LAUNDRY KITA DIGITAL");
        title.setFont(new Font("Comic Sans MS", Font.BOLD, 36));
        title.setForeground(new Color(9, 132, 227));
        title.setBounds(300, 35, 500, 50);
        headerPanel.add(title);

        // --- TAMBAHAN THREADS ---
        lblRunningText = new JLabel(" --- Selamat Datang di Aplikasi LaundryKita! Nikmati Layanan Terbaik Kami --- ", SwingConstants.CENTER);
        lblRunningText.setFont(new Font("Arial", Font.BOLD, 16)); 
        lblRunningText.setForeground(new Color(214, 48, 49));
        lblRunningText.setBounds(0, 95, 1000, 30); 
        headerPanel.add(lblRunningText);
        

        String tgl = new SimpleDateFormat("EEEE, dd MMMM yyyy").format(new Date());
        lblTanggal = new JLabel("Operasional: " + tgl + " ");
        lblTanggal.setFont(new Font("Arial", Font.ITALIC, 13));
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(headerPanel, BorderLayout.CENTER);
        northPanel.add(lblTanggal, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);

        // --- 4. FORM INPUT ---
        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBackground(new Color(250, 250, 250));
        panelInput.setBorder(BorderFactory.createTitledBorder("Detail Pesanan"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0; panelInput.add(new JLabel("Nama Pelanggan:"), gbc);
        gbc.gridx = 1; txtNama = new JTextField(15); panelInput.add(txtNama, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panelInput.add(new JLabel("Jenis Layanan:"), gbc);
        String[] menuLayanan = {
            "Cuci Kering (7rb/kg)", "Cuci Setrika (10rb/kg)",
            "Cuci Boneka (15rb/item)", "Cuci Sepatu (25rb/item)", "Cuci Selimut (35rb/item)"
        };
        cbLayanan = new JComboBox<>(menuLayanan);
        gbc.gridx = 1; panelInput.add(cbLayanan, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panelInput.add(new JLabel("Berat Item (Kg):"), gbc);
        gbc.gridx = 1; txtBeratItem = new JTextField(5); panelInput.add(txtBeratItem, gbc);
        btnSimpan = new JButton("SIMPAN & HITUNG");
        btnSimpan.setBackground(new Color(9, 132, 227));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFont(new Font("Arial", Font.BOLD, 14));
        btnSimpan.setOpaque(true);
        btnSimpan.setContentAreaFilled(true);
        btnSimpan.setBorderPainted(false);
        btnSimpan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panelInput.add(btnSimpan, gbc);
        lblTotal = new JLabel("Total: Rp 0", JLabel.CENTER);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 22));
        lblTotal.setForeground(new Color(214, 48, 49));
        gbc.gridy = 4; panelInput.add(lblTotal, gbc);
        add(panelInput, BorderLayout.WEST);

        // --- 5. TABEL DATA ---
        JPanel panelTabel = new JPanel(new BorderLayout());
        String[] headerTabel = {"Pelanggan", "Layanan", "Berat", "Total"};
        model = new DefaultTableModel(headerTabel, 0);
        tabelData = new JTable(model);
        tabelData.setRowHeight(65);
        sorter = new TableRowSorter<>(model);
        tabelData.setRowSorter(sorter);
        tabelData.getColumnModel().getColumn(1).setCellRenderer(new ServiceIconRenderer());
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("Cari Nama:"));
        txtCari = new JTextField(12);
        btnCari = new JButton("Cari");

        // --- TAMBAHAN: TOMBOL RESET BUAT BALIKIN SEMUA DATA ---
        btnReset = new JButton("Reset");
        btnReset.setCursor(new Cursor(Cursor.HAND_CURSOR));
        

        // --- TOMBOL BUKA NOTA UNTUK INPUT STREAM ---
        btnBukaNota = new JButton("Buka Nota");
        btnBukaNota.setBackground(new Color(0, 184, 148));
        btnBukaNota.setForeground(Color.WHITE);
        btnBukaNota.setOpaque(true);
        btnBukaNota.setContentAreaFilled(true);
        btnBukaNota.setBorderPainted(false);
        btnBukaNota.setCursor(new Cursor(Cursor.HAND_CURSOR));
        

        searchPanel.add(txtCari);
        searchPanel.add(btnCari);
        searchPanel.add(btnReset); 
        searchPanel.add(btnBukaNota);
        panelTabel.add(searchPanel, BorderLayout.NORTH);
        panelTabel.add(new JScrollPane(tabelData), BorderLayout.CENTER);
        add(panelTabel, BorderLayout.CENTER);

        loadDataDariDatabase();

        // --- 6. LOGIKA TOMBOL ---
        btnSimpan.addActionListener(e -> {
            try {
                String nama = txtNama.getText().trim();
                if (nama.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nama pelanggan tidak boleh kosong!");
                    return;
                }
                double berat = Double.parseDouble(txtBeratItem.getText());
                int harga = 0;
                switch(cbLayanan.getSelectedIndex()) {
                    case 0: harga = 7000; break;
                    case 1: harga = 10000; break;
                    case 2: harga = 15000; break;
                    case 3: harga = 25000; break;
                    case 4: harga = 35000; break;
                }
                int total = (int) (berat * harga);
                lblTotal.setText("Total: Rp " + total);
                String serviceName = (String) cbLayanan.getSelectedItem();
                int qtyInt = (int) Math.round(berat);
                DBTransaksi.insert(nama, serviceName, qtyInt, total);
                // --- PANGGIL METHOD OUTPUT STREAM: CETAK NOTA KE FILE.TXT ---
                String idTransaksi = String.valueOf(System.currentTimeMillis());
                cetakNota(idTransaksi, nama, serviceName, total);
                JOptionPane.showMessageDialog(this, "Data tersimpan & Nota dicetak: Nota_" + idTransaksi + ".txt");
                loadDataDariDatabase();
                txtNama.setText("");
                txtBeratItem.setText("");
                playSound("src/main/resource/simpan dan hitung.wav");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Masukkan angka berat yang benar!");
            }
        });

        btnCari.addActionListener(e -> {
            playSound("src/main/resource/simpan.wav"); 
            String text = txtCari.getText();
            if (text.trim().length() == 0) {
                sorter.setRowFilter(null);
            } else {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0));
            }
        });

        // --- TAMBAHAN BARU: ACTION TOMBOL RESET ---
        btnReset.addActionListener(e -> {
            playSound("src/main/resource/simpan.wav"); 
            txtCari.setText("");
            sorter.setRowFilter(null);
        });
        

        btnBukaNota.addActionListener(e -> {
            playSound("src/main/resource/simpan.wav"); 
            bacaNota(); 
        });

        // --- IMPLEMENTASI THREADS: TEKS BERJALAN ---
        // Fungsi: Menjalankan proses di background agar GUI tidak freeze
        new Thread(() -> {
            while (true) { 
                String teks = lblRunningText.getText();
                String teksBaru = teks.substring(1) + teks.charAt(0);
                // Update teks di dalam GUI
                lblRunningText.setText(teksBaru);
                try {
                    // Mengatur kecepatan jalan teks (300 milidetik)
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    System.out.println("Thread Error: " + e.getMessage());
                }
            }
        }).start(); 

        setVisible(true);
    }

    private void loadDataDariDatabase() {
        model.setRowCount(0);
        List<Object[]> listData = DBTransaksi.getAll();
        for (Object[] row : listData) {
            String nama = (String) row[1];
            String layanan = (String) row[2];
            int qty = (int) row[3];
            int total = (int) row[4];
            model.addRow(new Object[]{nama, layanan, qty + " kg", "Rp " + total});
        }
    }

    // --- METHOD OUTPUT STREAM: UNTUK CETAK NOTA KE FILE.TXT ---
    private void cetakNota(String idTransaksi, String namaPelanggan, String paket, double totalBayar) {
        String fileName = "Nota_" + idTransaksi + ".txt";
        try (FileWriter fw = new FileWriter(fileName);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("========================================\n");
            bw.write(" LAUNDRY KITA \n");
            bw.write("========================================\n");
            bw.write("ID Transaksi : " + idTransaksi + "\n");
            bw.write("Nama Pelanggan : " + namaPelanggan + "\n");
            bw.write("Paket Laundry : " + paket + "\n");
            bw.write("Total Bayar : Rp " + (int)totalBayar + "\n");
            bw.write("========================================\n");
            bw.write(" Terima Kasih Banyak! \n");
            System.out.println("Nota berhasil dicetak ke file: " + fileName);
        } catch (IOException e) {
            System.err.println("Gagal mencetak nota: " + e.getMessage());
        }
    }

    // --- METHOD INPUT STREAM: UNTUK BACA FILE NOTA.TXT ---
    private void bacaNota() {
        JFileChooser fc = new JFileChooser(".");
        fc.setDialogTitle("Pilih File Nota");
        int result = fc.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fc.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                StringBuilder isi = new StringBuilder();
                String baris;
                while ((baris = br.readLine())!= null) {
                    isi.append(baris).append("\n");
                }
                JTextArea textArea = new JTextArea(isi.toString());
                textArea.setEditable(false);
                textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(400, 300));
                JOptionPane.showMessageDialog(this, scrollPane, "Isi Nota: " + file.getName(), JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Gagal baca file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private ImageIcon getIconForService(String text) {
        if (text == null) return null;
        if (text.contains("Kering")) return iconBaju;
        if (text.contains("Setrika")) return iconSetrika;
        if (text.contains("Boneka")) return iconBoneka;
        if (text.contains("Sepatu")) return iconSepatu;
        if (text.contains("Selimut")) return iconSelimut;
        return null;
    }

    private ImageIcon loadIcon(String path, int w, int h) {
        try {
            File f = new File(path);
            if(f.exists()) {
                ImageIcon icon = new ImageIcon(f.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception e) {}
        return null;
    }

    public void playSound(String path) {
        try {
            File f = new File(path);
            if(f.exists()){
                AudioInputStream ais = AudioSystem.getAudioInputStream(f);
                Clip clip = AudioSystem.getClip();
                clip.open(ais);
                clip.start();
            }
        } catch (Exception e) {}
    }

    class ServiceIconRenderer extends JLabel implements TableCellRenderer {
        public ServiceIconRenderer() {
            setOpaque(true);
            setIconTextGap(15);
        }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            setBackground(isSelected? table.getSelectionBackground() : Color.WHITE);
            if (value!= null) {
                setText(value.toString());
                setIcon(getIconForService(value.toString()));
            }
            return this;
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        new LaundryKita();
    }
}