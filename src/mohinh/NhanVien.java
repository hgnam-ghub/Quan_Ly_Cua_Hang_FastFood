package mohinh;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import rangbuoc.IMoHinh;
import tienich.NhapChuan;

public class NhanVien implements IMoHinh {
    private String ma;
    private String ho;
    private String ten;
    private String chucVu;
    private String soDienThoai;
    private String gioiTinh;
    private double luongCoBan;
    private double tongTienDaBan;

    public NhanVien() {this("", "khong co", "khong co", "khong co", "khong co", "nam", 0, 0);}
    public NhanVien(String ma, String ho, String ten, String chucVu, String soDienThoai, String gioiTinh, double luongCoBan, double tongTienDaBan) {
        this.ma = ma;
        this.ho = ho;
        this.ten = ten;
        this.chucVu = chucVu;
        this.soDienThoai = soDienThoai;
        this.gioiTinh = gioiTinh;
        this.luongCoBan = luongCoBan;
        this.tongTienDaBan = tongTienDaBan;
    }
    public NhanVien(NhanVien nv) {this(nv.ma, nv.ho, nv.ten, nv.chucVu, nv.soDienThoai, nv.gioiTinh, nv.luongCoBan, nv.tongTienDaBan);}

    @Override
    public NhanVien saoChep() {return new NhanVien(this);}

    @Override
    public void nhap() {
        System.out.println("Nhap thong tin cho nhan vien co ma: " + ma);
        setHo(NhapChuan.docChuoiKhongRong("Ho"));
        setTen(NhapChuan.docChuoiKhongRong("Ten"));
        setChucVu(NhapChuan.docChuoiKhongRong("Chuc vu"));
        setSoDienThoai(NhapChuan.docChuoiKhongRong("So dien thoai"));
        setGioiTinh(NhapChuan.docChuoiKhongRong("Gioi tinh"));
        setLuongCoBan(NhapChuan.docSoThucKhongAm("Luong co ban"));
        setTongTienDaBan(NhapChuan.docSoThucKhongAm("Tong tien da ban"));
    }
    @Override
    public void xuat() {
        System.out.println("Ma: " + ma);
        System.out.println("Ho: " + ho);
        System.out.println("Ten: " + ten);
        System.out.println("Chuc Vu: " + chucVu);
        System.out.println("So Dien Thoai: " + soDienThoai);
        System.out.println("Gioi Tinh: " + gioiTinh);
        System.out.println("Luong Co Ban: " + luongCoBan);
        System.out.println("Tong Tien Da Ban: " + tongTienDaBan);
    }

    @Override
    public String[] xuatMangDuLieu() {
        return new String[]{ma, ho, ten, chucVu, soDienThoai, gioiTinh, String.format("%,.1f", luongCoBan), String.format("%.1f", tongTienDaBan)};
    }

    @Override
    public void ghiFile(DataOutputStream dos) throws IOException {
        dos.writeUTF(ma);
        dos.writeUTF(ho);
        dos.writeUTF(ten);
        dos.writeUTF(chucVu);
        dos.writeUTF(soDienThoai);
        dos.writeUTF(gioiTinh);
        dos.writeDouble(luongCoBan);
        dos.writeDouble(tongTienDaBan);
    }
    @Override
    public void docFile(DataInputStream dis) throws IOException {
        ma = dis.readUTF();
        ho = dis.readUTF();
        ten = dis.readUTF();
        chucVu = dis.readUTF();
        soDienThoai = dis.readUTF();
        gioiTinh = dis.readUTF();
        luongCoBan = dis.readDouble();
        tongTienDaBan = dis.readDouble();
    }

    public final String getMa() {return ma;}
    public final String getHo() {return ho;}
    public final String getTen() {return ten;}
    public final String getChucVu() {return chucVu;}
    public final String getSoDienThoai() {return soDienThoai;}
    public final String getGioiTinh() {return gioiTinh;}
    public final double getLuongCoBan() {return luongCoBan;}
    public final double getTongTienDaBan() {return tongTienDaBan;}

    public final boolean setMa(String maMoi) {
        if(maMoi == null || maMoi.trim().isEmpty()) return false;
        ma = maMoi;
        return true;
    }
    public final boolean setHo(String hoMoi) {
        if(hoMoi == null || hoMoi.trim().isEmpty()) return false;
        ho = hoMoi;
        return true;
    }
    public final boolean setTen(String tenMoi) {
        if(tenMoi == null || tenMoi.trim().isEmpty()) return false;
        ten = tenMoi;
        return true;
    }
    public final boolean setChucVu(String chucVuMoi) {
        if(chucVuMoi == null || chucVuMoi.trim().isEmpty()) return false;
        chucVu = chucVuMoi;
        return true;
    }
    public final boolean setSoDienThoai(String soDienThoaiMoi) {
        if(soDienThoaiMoi == null || soDienThoaiMoi.trim().isEmpty()) return false;
        soDienThoai = soDienThoaiMoi;
        return true;
    }
    public final boolean setGioiTinh(String gioiTinhMoi) {
        if(gioiTinhMoi == null || gioiTinhMoi.trim().isEmpty()) return false;
        gioiTinh = gioiTinhMoi;
        return true;
    }
    public final boolean setLuongCoBan(double luongCoBanMoi) {
        if(luongCoBanMoi < 0) return false;
        luongCoBan = luongCoBanMoi;
        return true;
    }
    public final boolean setTongTienDaBan(double tongTienMoi) {
        if(tongTienMoi < 0) return false;
        tongTienDaBan = tongTienMoi;
        return true;
    }
}