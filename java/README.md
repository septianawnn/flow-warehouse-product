# Petunjuk

## Getting started
1. membuat tabel yang dibutuhkan
- raw (untuk stok materials).
- finished (untuk stok barang jadi).
- bill_of_materials (tabel antara dari tabel raw dengan tabel finished, untuk menghitung kebutuhan material per produk, agar 1 produk bisa punya banyak bahan baku).
- wip (untuk stok barang per prosess).

2. Pengisian tabel
- tabel raw diisi manual terlebih dahulu, untuk bahan baku beserta stoknya.
- tabel finished diisi manual untuk barang jadi yang akan dibuat/ditambah stoknya.
- tabel bill_of_material diisi sesuai kebutuhan, ini digunakan untuk menghitung kebutuhan bahan baku yang dibutuhkan untuk membuat produk.

schema tabel ada di tabel.sql

## Request Postman
- GET warehouse by type
endpoint = localhost:8080/warehouse/wip

- POST start production
enpoint = localhost:8080/production/start
body =
  {
  "productId" : "MEJA-01",
  "prosess" : "finishing",
  "qty" : 1
  }

- POST finish production 
endpoint = localhost:8080/production/finish
body =
  {
  "productId" : "MEJA-01",
  "prosess" : "finishing",
  "qty" : 1
  }

- GET production time calculation
endpoint = localhost:8080/production/calc/{productId}?qty={qty}

- GET monitoring
endpoint = localhost:8080/monitoring

collection ada di BE-Septiana Wahyuningsih.postman_collection.json
