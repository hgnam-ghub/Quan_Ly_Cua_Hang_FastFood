package mohinh;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import rangbuoc.IMoHinh;
import tienich.NhapChuan;
public class ChiTietHoaDon implements IMoHinh {
    private String maHD;
    private String maSP;
    private double donGiaBan;
    private double thanhTien;
    private int soLuong;

    public ChiTietHoaDon() {this("", "", 0, 0, 0);}
    public ChiTietHoaDon (String maHD, String maSP, double donGiaBan, double thanhTien, int soLuong) {
        this.maHD = maHD;
        this.maSP = maSP;
        this.donGiaBan = donGiaBan;
        this.thanhTien = thanhTien;
        this.soLuong = soLuong;
    }
    public ChiTietHoaDon (ChiTietHoaDon cthd) {this(cthd.maHD, cthd.maSP, cthd.donGiaBan, cthd.thanhTien, cthd.soLuong);}
    public ChiTietHoaDon saoChep() {return new ChiTietHoaDon(this){};}
    @Override 
    public void nhap() {setSoLuong(NhapChuan.docSoNguyenKhongAm("So luong"));}
    @Override 
    public void xuat() {
        System.out.println("ma hoa don: " + maHD);
        System.out.println("ma san pham: " + maSP);
        System.out.println("don gia ban: " + donGiaBan);
        System.out.println("thanh tien: " + thanhTien);
        System.out.println("so luong: " + soLuong);
    }
    @Override 
    public String[] xuatMangDuLieu() {
        return new String[] {maHD,maSP,String.valueOf(donGiaBan), String.format("%.1f", thanhTien), String.valueOf(soLuong)};
    }
    @Override 
    public void ghiFile(DataOutputStream dos) throws IOException {
        dos.writeUTF(maHD);
        dos.writeUTF(maSP);
        dos.writeDouble(donGiaBan);
        dos.writeDouble(thanhTien);
        dos.writeInt(soLuong);
    }
    @Override 
    public void docFile(DataInputStream dis) throws IOException {
        maHD = dis.readUTF();
        maSP = dis.readUTF();
        donGiaBan = dis.readDouble();
        thanhTien = dis.readDouble();
        soLuong = dis.readInt();
    }

    public String getMaHoaDon() {return maHD;}
    public String getMaSanPham() {return maSP;}
    public double getDonGiaBan() {return donGiaBan;}
    public double getThanhTien() {return thanhTien;}
    public int getSoLuong() {return soLuong;}

    public ChiTietHoaDon setMaHoaDon(String maHDMoi) {
        if(maHDMoi.isEmpty()) return null;
        maHD = maHDMoi;
        return this;
    }
    public ChiTietHoaDon setMaSanPham(String maSPMoi){
        if(maSPMoi.isEmpty()) return null;
        maSP = maSPMoi;
        return this;
    }
    public ChiTietHoaDon setDonGiaBan(double donGiaBanMoi) {
        if(donGiaBanMoi < 0) return null;
        donGiaBan = donGiaBanMoi;
        thanhTien = donGiaBan * soLuong;
        return this;
    }
    public ChiTietHoaDon setThanhTien(double thanhTienMoi) {
        if(thanhTienMoi < 0) return null;
        thanhTien = thanhTienMoi;
        return this;
    }
    public ChiTietHoaDon setSoLuong(int soLuongMoi) {
        if(soLuongMoi <= 0) return null;
        soLuong = soLuongMoi;
        thanhTien = donGiaBan * soLuong;
        return this;
    }
}
