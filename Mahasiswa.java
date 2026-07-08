import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Mahasiswa extends JFrame implements ActionListener {

    JTextField txtNim, txtNama, txtTelepon;
    JTextArea txtAlamat;

    JRadioButton rbLaki, rbPerempuan;
    ButtonGroup bgJK;

    JComboBox<String> cbAgama;

    JCheckBox cbBaca, cbNonton, cbBerenang;

    JButton btnSimpan;

    public Mahasiswa() {

        setTitle("Form Mahasiswa");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(9, 2));

        txtNim = new JTextField();
        txtNama = new JTextField();
        txtTelepon = new JTextField();
        txtAlamat = new JTextArea();

        rbLaki = new JRadioButton("Laki-laki");
        rbPerempuan = new JRadioButton("Perempuan");

        bgJK = new ButtonGroup();
        bgJK.add(rbLaki);
        bgJK.add(rbPerempuan);

        cbAgama = new JComboBox<>();
        cbAgama.addItem("Islam");
        cbAgama.addItem("Kristen");
        cbAgama.addItem("Katolik");
        cbAgama.addItem("Hindu");
        cbAgama.addItem("Buddha");
        cbAgama.addItem("Konghucu");

        cbBaca = new JCheckBox("Membaca");
        cbNonton = new JCheckBox("Nonton TV");
        cbBerenang = new JCheckBox("Berenang");

        btnSimpan = new JButton("Simpan");
        btnSimpan.addActionListener(this);

        add(new JLabel("NIM"));
        add(txtNim);

        add(new JLabel("Nama"));
        add(txtNama);

        add(new JLabel("Alamat"));
        add(new JScrollPane(txtAlamat));

        add(new JLabel("Telepon"));
        add(txtTelepon);

        add(new JLabel("Jenis Kelamin"));

        JPanel jk = new JPanel();
        jk.add(rbLaki);
        jk.add(rbPerempuan);
        add(jk);

        add(new JLabel("Agama"));
        add(cbAgama);

        add(new JLabel("Hobi"));

        JPanel hobi = new JPanel();
        hobi.add(cbBaca);
        hobi.add(cbNonton);
        hobi.add(cbBerenang);
        add(hobi);

        add(new JLabel(""));
        add(btnSimpan);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSimpan) {
            simpan();
        }
    }

    private void simpan() {

        String jk = "";

        if (rbLaki.isSelected()) {
            jk = "Laki-laki";
        } else if (rbPerempuan.isSelected()) {
            jk = "Perempuan";
        }

        String hobby1 = cbBaca.isSelected() ? "Membaca" : "";
        String hobby2 = cbNonton.isSelected() ? "Nonton TV" : "";
        String hobby3 = cbBerenang.isSelected() ? "Berenang" : "";

        try {

            String sql = "INSERT INTO Mahasiswa VALUES (?,?,?,?,?,?,?,?,?)";

            java.sql.Connection conn = Koneksi.getConnection();

            java.sql.PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, txtNim.getText());
            pst.setString(2, txtNama.getText());
            pst.setString(3, txtAlamat.getText());
            pst.setString(4, txtTelepon.getText());
            pst.setString(5, jk);
            pst.setString(6, cbAgama.getSelectedItem().toString());
            pst.setString(7, hobby1);
            pst.setString(8, hobby2);
            pst.setString(9, hobby3);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");

            txtNim.setText("");
            txtNama.setText("");
            txtAlamat.setText("");
            txtTelepon.setText("");
            bgJK.clearSelection();
            cbAgama.setSelectedIndex(0);
            cbBaca.setSelected(false);
            cbNonton.setSelected(false);
            cbBerenang.setSelected(false);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}