package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import mohinh.ChiTietHoaDon;
import rangbuoc.iDSChiTiet;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;
import tienich.QuanLyDanhSach;

public final class DanhSachChiTietHoaDon implements iDSChiTiet {
    private ChiTietHoaDon[] DS_ChiTietHoaDon;
    private int soLuong;

    public DanhSachChiTietHoaDon() {
        soLuong = 0;
        DS_ChiTietHoaDon = new ChiTietHoaDon[soLuong];
    }
    public DanhSachChiTietHoaDon(DanhSachChiTietHoaDon ds_CTHD) {
        soLuong = ds_CTHD.soLuong;
        DS_ChiTietHoaDon = new ChiTietHoaDon[soLuong];
        for (int i = 0; i < soLuong; i++)
            DS_ChiTietHoaDon[i] = ds_CTHD.DS_ChiTietHoaDon[i].saoChep();
    }
    @Override 
    public DanhSachChiTietHoaDon saoChep() { return new DanhSachChiTietHoaDon(this); }
    @Override
    public int getSoLuong() { return soLuong; }
    @Override
    public void xuat() {
        String[] tieuDeCot = new String[] {"Ma HD", "Ma SP", "Don Gia Ban", "Thanh Tien", "So Luong"};
        String[][] bangDuLieu = new String[soLuong + 1][];
        bangDuLieu[0] = tieuDeCot;
        for(int i = 0; i < soLuong; i++) bangDuLieu[i+1] = DS_ChiTietHoaDon[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("Chi Tiet Hoa Don",bangDuLieu);
        System.out.println("So luong: " + soLuong);
        NhapChuan.docChuoi("Enter de thoat");
    }
    @Override
    public void luuFile() throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSCTDH));
        dos.writeInt(soLuong);
        for (int i = 0; i < soLuong; i++) 
            DS_ChiTietHoaDon[i].ghiFile(dos);
        dos.close();
    }
    @Override
    public void docFile() throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSCTDH));
        soLuong = dis.readInt();
        if (DS_ChiTietHoaDon.length < soLuong) DS_ChiTietHoaDon = new ChiTietHoaDon[soLuong];
        for (int i = 0; i < soLuong; i++) {
            DS_ChiTietHoaDon[i]= new ChiTietHoaDon();
            DS_ChiTietHoaDon[i].docFile(dis);
        }
        dis.close();
    }
    public void xoaHoaDon(String maHD){
        int doLech = 0;
        for(int i = 0; i < soLuong;i++){
            while(i + doLech < soLuong && DS_ChiTietHoaDon[i + doLech].getMaHoaDon().equals(maHD)) doLech++;
            DS_ChiTietHoaDon[i] =  (i+doLech<soLuong)?DS_ChiTietHoaDon[i + doLech]:null;
        }
        soLuong-=doLech;
    }
    // --- Cac phuong thuc giao tiep ra ben ngoai ---
    @Override
    public void nhapTimKiem() {
        System.out.println("**** Tim kiem chi tiet hoa don (Nhap it nhat 1 ma de tim) ****");
        DanhSachChiTietHoaDon dsKq = timKiemNhieuMa(NhapChuan.docChuoi("Ma hoa don"), NhapChuan.docChuoi("Ma san pham"));
        if(dsKq == null) System.out.println(">> khong tim thay");
        else dsKq.xuat();
    }
    @Override
    public double nhapChiTiet(String maHD) {
        if(!QuanLyDanhSach.DS_HOADON.kiemTraMa(maHD)) return -1;
        double tongTien = 0;
        int soLuongThem = NhapChuan.docSoNguyenKhongAm("Nhap so luong chi tiet hoa don muon them");
        if(DS_ChiTietHoaDon.length < soLuong + soLuongThem) DS_ChiTietHoaDon = Arrays.copyOf(DS_ChiTietHoaDon, soLuong + soLuongThem);
        for(int i = 0; i < soLuongThem; i++) {
            DS_ChiTietHoaDon[i] = null;
            do {
                String maSP;
                while (QuanLyDanhSach.DS_SANPHAM.viTriSanPham(maSP = NhapChuan.docChuoiKhongRong("Nhap ma san pham")) == -1) 
                    System.out.println("Ma san pham nay da ton tai");
                if(viTriCTHD(maHD, maSP) == -1) System.out.println("chi tiet hoa don nay da ton tai roi");
                else {
                    int soLuongSP;
                    do {
                        soLuongSP = NhapChuan.docSoNguyenKhongAm("Nhap so luong");
                        if(QuanLyDanhSach.DS_SANPHAM.capNhatSoLuong(maSP, -soLuongSP))
                        {System.out.println("So luong san pham vuot qua so luong hien tai");break;}
                    } while(true);
                    double giaBan = QuanLyDanhSach.DS_SANPHAM.truyVanViTri(QuanLyDanhSach.DS_SANPHAM.viTriSanPham(maSP)).getGia();
                    double thanhTien = soLuongSP * giaBan;
                    DS_ChiTietHoaDon[soLuong] = new ChiTietHoaDon(maHD, maSP, giaBan, thanhTien, soLuongSP);
                }
            } while (DS_ChiTietHoaDon == null);
        }
        return tongTien;
    }

    public ChiTietHoaDon truyVanViTri(int index) {return DS_ChiTietHoaDon[index].saoChep();}

    public int viTriCTHD(String maHD, String maSP) {
        for(int i = 0; i < soLuong; i++)
            if(DS_ChiTietHoaDon[i].getMaHoaDon().equals(maHD) && DS_ChiTietHoaDon[i].getMaSanPham().equals(maSP)) return i;
        return -1;
    }

    public ChiTietHoaDon timKiemMaHD(String maHD) {return timKiemNhieuMa(maHD, "").truyVanViTri(0);}
    public DanhSachChiTietHoaDon timKiemMaSP(String maSP) {return timKiemNhieuMa("", maSP);}
    public DanhSachChiTietHoaDon timKiemNhieuMa(String maHD, String maSP) {
        if(maHD.isEmpty() && maSP.isEmpty()) return null;
        DanhSachChiTietHoaDon dsTam = new DanhSachChiTietHoaDon();
        if(maHD == null || maHD.isEmpty())
            for (int i = 0; i < soLuong; i++) {
                if(!DS_ChiTietHoaDon[i].getMaSanPham().equals(maSP)) continue;
                if(dsTam.soLuong == dsTam.DS_ChiTietHoaDon.length)
                    dsTam.DS_ChiTietHoaDon = Arrays.copyOf(dsTam.DS_ChiTietHoaDon, dsTam.soLuong + ((DS_ChiTietHoaDon.length <= 8)?1:DS_ChiTietHoaDon.length/8));
                dsTam.DS_ChiTietHoaDon[dsTam.soLuong++] = DS_ChiTietHoaDon[i].saoChep();
            }
        
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
}
