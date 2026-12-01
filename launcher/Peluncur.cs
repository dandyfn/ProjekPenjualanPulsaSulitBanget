// =====================================================================
// Peluncur.cs - "starter" kecil untuk PenjualanPulsa.exe
//
// Tugasnya hanya satu: menjalankan Java bawaan aplikasi
//   runtime\bin\javaw.exe -cp "app\*" com.program.app
// javaw = Java versi TANPA jendela terminal, jadi yang muncul hanya
// jendela aplikasimu. Jika gagal, ditampilkan kotak pesan (tidak diam saja).
//
// File ini di-compile otomatis oleh build.ps1 memakai csc.exe
// (compiler C# yang sudah ada di setiap Windows), tidak perlu diubah.
// =====================================================================
using System;
using System.Diagnostics;
using System.IO;
using System.Windows.Forms;

class Peluncur
{
    [STAThread]
    static void Main()
    {
        string folder = AppDomain.CurrentDomain.BaseDirectory;
        string javaw = Path.Combine(folder, "runtime\\bin\\javaw.exe");
        string jar = Path.Combine(folder, "app\\*");
        string log = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.UserProfile),
                                  "PenjualanPulsa-log.txt");

        if (!File.Exists(javaw))
        {
            MessageBox.Show("Java bawaan aplikasi tidak ditemukan:\n" + javaw
                + "\n\nBuild ulang dengan build.ps1.", "Penjualan Pulsa",
                MessageBoxButtons.OK, MessageBoxIcon.Error);
            return;
        }

        try
        {
            ProcessStartInfo info = new ProcessStartInfo();
            info.FileName = javaw;
            info.Arguments = "-cp \"" + jar + "\" com.program.app";
            info.WorkingDirectory = folder;
            info.UseShellExecute = false;
            Process proses = Process.Start(info);

            // Jika Java langsung berhenti dengan error dalam 5 detik, beri tahu pengguna.
            if (proses.WaitForExit(5000) && proses.ExitCode != 0)
            {
                MessageBox.Show("Aplikasi berhenti dengan kode " + proses.ExitCode
                    + ".\n\nDetail error ada di:\n" + log, "Penjualan Pulsa",
                    MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }
        catch (Exception e)
        {
            MessageBox.Show("Gagal menjalankan Java:\n" + e.Message, "Penjualan Pulsa",
                MessageBoxButtons.OK, MessageBoxIcon.Error);
        }
    }
}
