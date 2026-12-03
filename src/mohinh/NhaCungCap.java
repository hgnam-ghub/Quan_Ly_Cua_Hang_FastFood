package mohinh;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import rangbuoc.IMoHinh;
import tienich.NhapChuan;

public class NhaCungCap implements IMoHinh {
    private String ma;
    private String ho;
    private String ten;
    private String diaChi;
    private String soDienThoai;
    private String email;

    public NhaCungCap() {this("", "khong co", "khong co", "khong co", "khong co", "khong co");}
    public NhaCungCap(String ma, String ho, String ten, String diaChi, String soDienThoai, String email) {
        this.ma = ma;
        this.ho = ho;
        this.ten = ten;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
        this.email = email;
    }
    public NhaCungCap(NhaCungCap nhaCungCap) {this(nhaCungCap.ma, nhaCungCap.ho, nhaCungCap.ten, nhaCungCap.diaChi, nhaCungCap.soDienThoai, nhaCungCap.email);}

    @Override
    public NhaCungCap saoChep() {return new NhaCungCap(this);}

    @Override
    public void nhap() {
        System.out.println("Nhap thong tin cho nha cung cap co ma: " + ma);
        setHo(NhapChuan.docChuoiKhongRong("Ho"));
        setTen(NhapChuan.docChuoiKhongRong("Ten"));
        setDiaChi(NhapChuan.docChuoiKhongRong("Dia chi"));
        setSoDienThoai(NhapChuan.docChuoiKhongRong("So dien thoai"));
        setEmail(NhapChuan.docChuoiKhongRong("Email"));
    }
    @Override
    public void xuat() {
        System.out.println("Ma: " + ma);
        System.out.println("Ho: " + ho);
        System.out.println("Ten: " + ten);
        System.out.println("Dia Chi: " + diaChi);
        System.out.println("So Dien Thoai: " + soDienThoai);
        System.out.println("Email: " + email);
    }

    @Override
    public String[] xuatMangDuLieu() {
        return new String[]{ma, ho, ten, diaChi, soDienThoai, email};
    }

    @Override
    public void ghiFile(DataOutputStream dos) throws IOException {
        dos.writeUTF(ma);
        dos.writeUTF(ho);
        dos.writeUTF(ten);
        dos.writeUTF(diaChi);
        dos.writeUTF(soDienThoai);
        dos.writeUTF(email);
    }
    @Override
    public void docFile(DataInputStream dis) throws IOException {
        ma = dis.readUTF();
        ho = dis.readUTF();
        ten = dis.readUTF();
        diaChi = dis.readUTF();
        soDienThoai = dis.readUTF();
        email = dis.readUTF();
    }

    public final String getMa() {return ma;}
    public final String getHo() {return ho;}
    public final String getTen() {return ten;}
    public final String getDiaChi() {return diaChi;}
    public final String getSoDienThoai() {return soDienThoai;}
    public final String getEmail() {return email;}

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
    public final boolean setDiaChi(String diaChiMoi) {
        if(diaChiMoi == null || diaChiMoi.trim().isEmpty()) return false;
        diaChi = diaChiMoi;
        return true;
    }
    public final boolean setSoDienThoai(String soDienThoaiMoi) {
        if(soDienThoaiMoi == null || soDienThoaiMoi.trim().isEmpty()) return false;
        soDienThoai = soDienThoaiMoi;
        return true;
    }
    public final boolean setEmail(String emailMoi) {
        if(emailMoi == null || emailMoi.trim().isEmpty()) return false;
        email = emailMoi;
        return true;
    }
}