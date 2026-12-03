package project.ludesiin.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import project.ludesiin.database.DatabaseConnection;
import project.ludesiin.model.User;

public class ProfileService {

    public static final int BERHASIL = 0;
    public static final int NAMA_SUDAH_DIPAKAI = 1;
    public static final int GAGAL = 2;

    // Mengambil nama resto dan alamat. Hasil: {restaurant_name, address}.
    public String[] ambilDetailResto(int userId) {

        String sql = "SELECT restaurant_name, address FROM users WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                return new String[]{"", ""};
            }

            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        String resto = rs.getString("restaurant_name");
                        String alamat = rs.getString("address");
                        return new String[]{
                            resto == null ? "" : resto,
                            alamat == null ? "" : alamat
                        };
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal memuat profil: " + e.getMessage());
        }
        return new String[]{"", ""};
    }

    // Role dan password tidak disentuh.
    public int ubahProfil(User pengguna, String nama, String hp,
            String namaResto, String alamat) {

        String sql = "UPDATE users SET name = ?, phone = ?, "
                + "restaurant_name = ?, address = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection == null) {
                return GAGAL;
            }

            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, nama);
                ps.setString(2, hp);
                ps.setString(3, namaResto);
                ps.setString(4, alamat);
                ps.setInt(5, pengguna.getId());

                if (ps.executeUpdate() > 0) {
                    pengguna.setName(nama);
                    pengguna.setPhone(hp);
                    return BERHASIL;
                }
                return GAGAL;
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // duplikat unique_user_name
                return NAMA_SUDAH_DIPAKAI;
            }
            System.out.println("Gagal mengubah profil: " + e.getMessage());
            return GAGAL;
        }
    }
}