# Panduan Pengumpulan GitHub

## 1. Ganti identitas

Edit bagian **Identitas** pada `README.md` menggunakan nama, NIM, dan kelas Anda.

## 2. Ganti identitas author commit

Repositori contoh menggunakan author sementara. Jalankan perintah berikut dari terminal proyek:

```bash
git config user.name "NAMA LENGKAP ANDA"
git config user.email "EMAIL GITHUB ANDA"
git rebase --root --exec "git commit --amend --no-edit --reset-author"
```

Setelah selesai, cek:

```bash
git log --oneline --format="%h | %an | %ae | %s"
```

## 3. Commit perubahan identitas README

```bash
git add README.md
git commit -m "docs: add student identity"
```

## 4. Buat repositori GitHub

Gunakan format:

```text
[KELAS]_[NIM]_LemonadeApp
```

Atur repositori menjadi **Public** dan jangan centang pembuatan README baru karena proyek ini sudah mempunyai README.

## 5. Hubungkan remote dan push

```bash
git remote add origin https://github.com/USERNAME/KELAS_NIM_LemonadeApp.git
git push -u origin main
```

Apabila `origin` sudah ada:

```bash
git remote set-url origin https://github.com/USERNAME/KELAS_NIM_LemonadeApp.git
git push -u origin main
```

## 6. Pemeriksaan akhir

```bash
git status
git log --oneline
git remote -v
```

Pastikan URL repositori dapat dibuka dalam mode incognito tanpa login. Salin URL repositori tersebut ke kolom pengumpulan E-Learning.
