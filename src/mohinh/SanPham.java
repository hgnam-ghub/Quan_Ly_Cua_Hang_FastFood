package mohinh;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import rangbuoc.IMoHinh;
import tienich.NhapChuan;

public abstract class SanPham implements IMoHinh {
    private String ma;
    private String ten;
    private String donVi;
    private String phuongThucCheBien;
    private double giaBan;
    private int soLuong;

    protected SanPham() {this("", "", "", "", 0, 1);}
    protected SanPham(String ma, String ten, String donVi, String phuongThucCheBien, double giaBan, int soLuong) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.phuongThucCheBien = phuongThucCheBien;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }
    protected SanPham(SanPham sanPham) {this(sanPham.ma, sanPham.ten, sanPham.donVi, sanPham.phuongThucCheBien, sanPham.giaBan, sanPham.soLuong);}
    @Override
    public abstract SanPham saoChep();

    @Override
    public void nhap() {
        setTen(NhapChuan.docChuoiKhongRong("Ten"));
        setDonVi(NhapChuan.docChuoiKhongRong("Don vi"));
        setPhuongThucCheBien(NhapChuan.docChuoiKhongRong("Phuong thuc che bien"));
        setGiaBan(NhapChuan.docSoNguyen("Gia ban"));
        setSoLuong(NhapChuan.docSoNguyenKhongAm("So luong"));
    }
    @Override
    public void xuat() {
        System.out.println("Ma: " + ma);
        System.out.println("Ten: " + ma);
        System.out.println("Don Vi: " + ma);
        System.out.println("Phuong Thuc Che Bien: " + ma);
        System.out.println("Gia Ban: " + ma);
        System.out.println("So Luong: " + ma);
    }

    @Override
    public String[] xuatMangDuLieu() {
        return new String[]{ma, ten, donVi, phuongThucCheBien, String.format("%.1f", giaBan), String.valueOf(soLuong)};
    }

    @Override
    public void ghiFile(DataOutputStream dos) throws IOException{
        dos.writeUTF(ma);
        dos.writeUTF(ten);
        dos.writeUTF(donVi);
        dos.writeUTF(phuongThucCheBien);
        dos.writeDouble(giaBan);
        dos.writeInt(soLuong);
    }
    @Override
    public void docFile(DataInputStream dis) throws IOException {
        ten = dis.readUTF();
        donVi = dis.readUTF();
        phuongThucCheBien = dis.readUTF();
        giaBan = dis.readDouble();
        soLuong = dis.readInt();
    }

    public final String getMa(){return ma;}
    public final String getTen(){return ten;}
    public final String getDonVi(){return donVi;}
    public final String getPhuongThucCheBien(){return phuongThucCheBien;}
    public final double getGia(){return giaBan;}
    public final int getSoLuong(){return soLuong;}

    public final void setMa(String maMoi) {ma = maMoi;}
    public final void setTen(String tenMoi) {ten = tenMoi;}
    public final void setDonVi(String donViMoi) {donVi = donViMoi;}
    public final void setPhuongThucCheBien(String phuongThucCheBienMoi){phuongThucCheBien = phuongThucCheBienMoi;}
    public final void setGiaBan(double giaBanMoi) {giaBan = giaBanMoi;}
    public final void setSoLuong(int soLuongMoi) {soLuong = soLuongMoi;}
    public final boolean capNhatSoLuong(int soLuongThayDoi) {
        int sauCapNhat = soLuong + soLuongThayDoi;
        if(sauCapNhat < 0) return false;
        soLuong = sauCapNhat;
        return true;
    }
}
