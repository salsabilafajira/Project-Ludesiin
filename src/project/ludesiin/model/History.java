
package project.ludesiin.model;

// Class History digunakan untuk merepresentasikan satu aktivitas pengguna.
public class History {

    // Atribut private menerapkan encapsulation agar data tidak diakses langsung dari luar class.
    private int id;

    // ID pengguna yang melakukan aktivitas.
    private int userId;

    // Keterangan aktivitas yang dilakukan pengguna.
    private String activity;

    // Waktu aktivitas disimpan sebagai String untuk implementasi Stack sederhana.
    private String activityDate;

    // Constructor dijalankan ketika object History dibuat.
    public History(int id, int userId, String activity, String activityDate) {
        this.id = id;
        this.userId = userId;
        this.activity = activity;
        this.activityDate = activityDate;
    }

    // Getter digunakan untuk mengambil nilai atribut private.
    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getActivity() {
        return activity;
    }

    public String getActivityDate() {
        return activityDate;
    }

    // Setter digunakan untuk mengubah nilai atribut private.
    public void setId(int id) {
        this.id = id;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public void setActivityDate(String activityDate) {
        this.activityDate = activityDate;
    }

    // Method untuk menampilkan informasi satu aktivitas.
    public void tampilkanInfo() {
        System.out.println("ID Aktivitas     : " + id);
        System.out.println("ID Pengguna      : " + userId);
        System.out.println("Aktivitas        : " + activity);
        System.out.println("Waktu Aktivitas  : " + activityDate);
        System.out.println("--------------------------------");
    }
}
