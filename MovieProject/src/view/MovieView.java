package view;
import controller.MovieController;
import model.Movie;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class MovieView extends JFrame {
    MovieController controller = new MovieController();
    JTable table;
    JTextField tfJudul, tfAlur, tfPenokohan, tfAkting;
    JButton btnTambah, btnUpdate, btnDelete, btnClear;
    DefaultTableModel model;
    int selectedId = -1;

    public MovieView() {
        setTitle("Movie App");
        setSize(860, 480);                    // lebih compact seperti referensi
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // TABLE
        String[] column = {"ID", "Judul", "Alur", "Penokohan", "Akting", "Nilai"};
        model = new DefaultTableModel(column, 0);
        table = new JTable(model);
        table.setRowHeight(22);

        // Sembunyikan kolom ID
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setWidth(0);

        // Atur lebar kolom agar pas seperti referensi
        table.getColumnModel().getColumn(1).setPreferredWidth(130); // Judul
        table.getColumnModel().getColumn(2).setPreferredWidth(70);  // Alur
        table.getColumnModel().getColumn(3).setPreferredWidth(90);  // Penokohan
        table.getColumnModel().getColumn(4).setPreferredWidth(70);  // Akting
        table.getColumnModel().getColumn(5).setPreferredWidth(90);  // Nilai

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(15, 15, 520, 410);
        add(scrollPane);

        // LABEL + TEXTFIELD — posisi lebih rapat
        JLabel lJudul = new JLabel("Judul");
        lJudul.setBounds(560, 20, 100, 20);
        add(lJudul);
        tfJudul = new JTextField();
        tfJudul.setBounds(560, 40, 260, 25);
        add(tfJudul);

        JLabel lAlur = new JLabel("Alur");
        lAlur.setBounds(560, 80, 100, 20);
        add(lAlur);
        tfAlur = new JTextField();
        tfAlur.setBounds(560, 100, 260, 25);
        add(tfAlur);

        JLabel lPenokohan = new JLabel("Penokohan");
        lPenokohan.setBounds(560, 140, 100, 20);
        add(lPenokohan);
        tfPenokohan = new JTextField();
        tfPenokohan.setBounds(560, 160, 260, 25);
        add(tfPenokohan);

        JLabel lAkting = new JLabel("Akting");
        lAkting.setBounds(560, 200, 100, 20);
        add(lAkting);
        tfAkting = new JTextField();
        tfAkting.setBounds(560, 220, 260, 25);
        add(tfAkting);

        // BUTTON — rapat dan muat dalam window
        btnTambah = new JButton("Tambah");
        btnTambah.setBounds(560, 295, 260, 35);
        add(btnTambah);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(560, 338, 260, 35);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(560, 381, 260, 35);
        add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.setBounds(560, 424, 260, 35);  // muat dalam tinggi 480
        add(btnClear);

        // LOAD DATA
        loadTable();

        // EVENTS
        btnTambah.addActionListener(e -> tambahMovie());
        btnUpdate.addActionListener(e -> updateMovie());
        btnDelete.addActionListener(e -> deleteMovie());
        btnClear.addActionListener(e -> clearForm());

        // CLICK TABLE
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) return;
                selectedId = Integer.parseInt(model.getValueAt(row, 0).toString());
                tfJudul.setText(model.getValueAt(row, 1).toString());
                tfAlur.setText(model.getValueAt(row, 2).toString());
                tfPenokohan.setText(model.getValueAt(row, 3).toString());
                tfAkting.setText(model.getValueAt(row, 4).toString());
            }
        });

        setVisible(true);
    }

    public void loadTable() {
        model.setRowCount(0);
        List<Movie> movies = controller.tampilMovie();
        for (Movie movie : movies) {
            Object[] row = {
                movie.getId(),
                movie.getJudul(),
                movie.getAlur(),
                movie.getPenokohan(),
                movie.getAkting(),
                movie.getRating()
            };
            model.addRow(row);
        }
    }

    public void tambahMovie() {
        try {
            String judul = tfJudul.getText().trim();
            if (judul.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Judul tidak boleh kosong");
                return;
            }
            float alur = Float.parseFloat(tfAlur.getText());
            float penokohan = Float.parseFloat(tfPenokohan.getText());
            float akting = Float.parseFloat(tfAkting.getText());
            controller.tambahMovie(judul, alur, penokohan, akting);
            JOptionPane.showMessageDialog(this, "Data Movie Berhasil Ditambahkan");
            loadTable();
            clearForm();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Input salah! Alur, Penokohan, dan Akting harus berupa angka.");
        }
    }

    public void updateMovie() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");
            return;
        }
        try {
            String judul = tfJudul.getText().trim();
            float alur = Float.parseFloat(tfAlur.getText());
            float penokohan = Float.parseFloat(tfPenokohan.getText());
            float akting = Float.parseFloat(tfAkting.getText());
            controller.updateMovie(selectedId, judul, alur, penokohan, akting);
            JOptionPane.showMessageDialog(this, "Data Movie Berhasil Diupdate");
            loadTable();
            clearForm();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Input salah! Alur, Penokohan, dan Akting harus berupa angka.");
        }
    }

    public void deleteMovie() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
            "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            controller.deleteMovie(selectedId);
            JOptionPane.showMessageDialog(this, "Data Movie Berhasil Dihapus");
            loadTable();
            clearForm();
        }
    }

    public void clearForm() {
        tfJudul.setText("");
        tfAlur.setText("");
        tfPenokohan.setText("");
        tfAkting.setText("");
        selectedId = -1;
        table.clearSelection();
    }
}