package mohinh;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import rangbuoc.IMoHinh;
import tienich.NhapChuan;

public class NguyenLieu implements IMoHinh {
    private String ma;
    private String ten;
    private String donVi;
    private double donGia;
    private int soLuong;

    public NguyenLieu() {this("", "khong co", "N/A", 0, 0);}
    public NguyenLieu(String ma, String ten, String donVi, double donGia, int soLuong) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }
    public NguyenLieu(NguyenLieu nguyenLieu) {this(nguyenLieu.ma, nguyenLieu.ten, nguyenLieu.donVi, nguyenLieu.donGia, nguyenLieu.soLuong);}

    @Override
    public NguyenLieu saoChep() {return new NguyenLieu(this);}

    @Override
    public void nhap() {
        System.out.println("Nhap thong tin cho nguyen lieu co ma: " + ma);
        setTen(NhapChuan.docChuoiKhongRong("Ten"));
        setDonVi(NhapChuan.docChuoiKhongRong("Don vi"));
        setDonGia(NhapChuan.docSoThucKhongAm("Don gia"));
        setSoLuong(NhapChuan.docSoNguyenKhongAm("So luong"));
    }
    @Override
    public void xuat() {
        System.out.println("Ma: " + ma);
        System.out.println("Ten: " + ten);
        System.out.println("Don Vi: " + donVi);
        System.out.println("Don Gia: " + donGia);
        System.out.println("So Luong: " + soLuong);
    }

    @Override
    public String[] xuatMangDuLieu() {
        return new String[]{ma, ten, donVi, String.format("%.1f", donGia), String.valueOf(soLuong)};
    }

    @Override
    public void ghiFile(DataOutputStream dos) throws IOException {
        dos.writeUTF(ma);
        dos.writeUTF(ten);
        dos.writeUTF(donVi);
        dos.writeDouble(donGia);
        dos.writeInt(soLuong);
    }
    @Override
    public void docFile(DataInputStream dis) throws IOException {
        ma = dis.readUTF();
        ten = dis.readUTF();
        donVi = dis.readUTF();
        donGia = dis.readDouble();
        soLuong = dis.readInt();
    }

    public final String getMa() {return ma;}
    public final String getTen() {return ten;}
    public final String getDonVi() {return donVi;}
    public final double getDonGia() {return donGia;}
    public final int getSoLuong() {return soLuong;}

    public final boolean setMa(String maMoi) {
        if(maMoi == null || maMoi.trim().isEmpty()) return false;
        ma = maMoi;
        return true;
    }
    public final boolean setTen(String tenMoi) {
        if(tenMoi == null || tenMoi.trim().isEmpty()) return false;
        ten = tenMoi;
        return true;
    }
    public final boolean setDonVi(String donViMoi) {
        if(donViMoi == null || donViMoi.trim().isEmpty()) return false;
        donVi = donViMoi;
        return true;
    }
    public final boolean setDonGia(double donGiaMoi) {
        if(donGiaMoi < 0) return false;
        donGia = donGiaMoi;
        return true;
    }
    public final boolean setSoLuong(int soLuongMoi) {
        if(soLuongMoi < 0) return false;
        soLuong = soLuongMoi;
        return true;
    }
    public final boolean them(int luongThem) {return setSoLuong(soLuong + luongThem);}
    public final boolean giam(int luongGiam) {return setSoLuong(soLuong - luongGiam);}
}