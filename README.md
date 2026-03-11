# Dokumentasi API CRUD KTP

## POST /ktp

Untuk menambah data KTP baru.

```http
POST /ktp
Content-Type: application/json
```
```json
{
    "nomorKtp": "3201234567890010",
    "namaLengkap": "Dewi Kartika",
    "alamat": "Jl. Gatot Subroto No. 15, Semarang",
    "tanggalLahir": "1992-03-20",
    "jenisKelamin": "Perempuan"
}
```

**Response (201 Created):**
```json
{
    "success": true,
    "message": "Data KTP berhasil ditambahkan",
    "data": {
        "id": 4,
        "nomorKtp": "3201234567890010",
        "namaLengkap": "Dewi Kartika",
        "alamat": "Jl. Gatot Subroto No. 15, Semarang",
        "tanggalLahir": "1992-03-20",
        "jenisKelamin": "Perempuan"
    }
}
```

![POST /ktp - Menambah data KTP baru melalui form](screenshots/post_ktp.png)

![POST /ktp - Notifikasi data berhasil ditambahkan](screenshots/post_ktp_success.png)

---

## GET /ktp

Untuk mengambil seluruh data KTP.

```http
GET /ktp
```

**Response (200 OK):**
```json
{
    "success": true,
    "message": "Data KTP berhasil diambil",
    "data": [
        {
            "id": 1,
            "nomorKtp": "3201234567890003",
            "namaLengkap": "Ahmad Rizki",
            "alamat": "Jl. Pahlawan No. 5, Yogyakarta",
            "tanggalLahir": "1988-12-01",
            "jenisKelamin": "Laki-laki"
        },
        {
            "id": 2,
            "nomorKtp": "3201234567890001",
            "namaLengkap": "Budi Santoso",
            "alamat": "Jl. Merdeka No. 10, Jakarta Pusat",
            "tanggalLahir": "1990-05-15",
            "jenisKelamin": "Laki-laki"
        }
    ]
}
```

![GET /ktp - Menampilkan seluruh data KTP dalam tabel](screenshots/get_ktp.png)

---

## GET /ktp/{id}

Untuk mengambil data KTP berdasarkan id.

```http
GET /ktp/4
```

**Response (200 OK):**
```json
{
    "success": true,
    "message": "Data KTP berhasil diambil",
    "data": {
        "id": 4,
        "nomorKtp": "3201234567890010",
        "namaLengkap": "Dewi Kartika",
        "alamat": "Jl. Gatot Subroto No. 15, Semarang",
        "tanggalLahir": "1992-03-20",
        "jenisKelamin": "Perempuan"
    }
}
```

![GET /ktp/{id} - Data KTP diambil berdasarkan ID dan ditampilkan di form](screenshots/get_ktp_id.png)

---

## PUT /ktp/{id}

Untuk memperbarui data KTP berdasarkan id.

```http
PUT /ktp/4
Content-Type: application/json
```
```json
{
    "nomorKtp": "3201234567890010",
    "namaLengkap": "Dewi Kartika",
    "alamat": "Jl. Ahmad Yani No. 50, Malang",
    "tanggalLahir": "1992-03-20",
    "jenisKelamin": "Perempuan"
}
```

**Response (200 OK):**
```json
{
    "success": true,
    "message": "Data KTP berhasil diperbarui",
    "data": {
        "id": 4,
        "nomorKtp": "3201234567890010",
        "namaLengkap": "Dewi Kartika",
        "alamat": "Jl. Ahmad Yani No. 50, Malang",
        "tanggalLahir": "1992-03-20",
        "jenisKelamin": "Perempuan"
    }
}
```

![PUT /ktp/{id} - Data KTP berhasil diperbarui](screenshots/put_ktp.png)

---

## DELETE /ktp/{id}

Untuk menghapus data KTP berdasarkan id.

```http
DELETE /ktp/3
```

**Response (200 OK):**
```json
{
    "success": true,
    "message": "Data KTP berhasil dihapus"
}
```

![DELETE /ktp/{id} - Konfirmasi hapus data KTP](screenshots/delete_ktp.png)
