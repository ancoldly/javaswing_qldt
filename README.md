# Clothing Store Sales Manager

A Java Swing desktop app that helps a small clothing store manage products, customers, sales and revenue. The interface is in Vietnamese.

## Features

- **Dashboard:** total revenue, customers and products
- **Products:** add, edit, delete, search and filter by category, size or status
- **Customers:** add, edit and delete customer records
- **Sales:** build an order, calculate the total and change due, and update stock

## Tech stack

Java 18, Swing, JDBC, Microsoft SQL Server

## Getting started

You need JDK 18, SQL Server and the [Microsoft JDBC Driver](https://learn.microsoft.com/sql/connect/jdbc/download-microsoft-jdbc-driver-for-sql-server) (the project uses 11.2.1).

1. Clone the repository, open it in IntelliJ IDEA and add the JDBC driver JAR as a library.

2. Create a database named `QLDOANHTHU`. The repository has no SQL script, but the code uses these tables:

   | Table | Columns |
   | --- | --- |
   | `SanPham` (products) | `masp`, `tensp`, `giasp`, `sizesp`, `loaisp`, `soluongsp`, `motasp`, `tinhtrangsp` |
   | `KhachHang` (customers) | `makh`, `tenkh`, `gioitinh`, `sdt` |
   | `SanPhamBan` (sales) | `tenkh`, `ghichu`, `masp`, `tensp`, `giasp`, `sizesp`, `loaisp`, `soluongsp`, `ngayban` |

   Use `NVARCHAR` for text columns so Vietnamese is stored correctly.

3. Copy `.env.example` to `.env` in the project root and set your SQL Server login. The app connects to `localhost:1433`.

4. Run `View.FakeMain`.

## Project structure

```text
src/
├── Connection/   # SQL Server connection and query helpers
├── Controller/   # Event handling and business logic
├── Model/        # Product and customer
└── View/         # Swing windows
```

## Limitations

This is a learning project. SQL statements are built by joining strings, so replace them with prepared statements before using it with real data.
