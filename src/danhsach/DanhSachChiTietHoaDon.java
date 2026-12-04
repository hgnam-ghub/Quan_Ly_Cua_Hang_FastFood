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
        while(true) {
            System.out.println("**** Tim kiem chi tiet hoa don ****");
            System.out.println("1. Theo ma hoa don");
            System.out.println("2. Theo ma san pham");
            System.out.println("3. Theo ca ma hoa don va ma san pham");
            System.out.println("0. Thoat");
            int luaChon = NhapChuan.nhapLuaChonMenu();
            if(luaChon == 0) return;
            DanhSachChiTietHoaDon dsKq;
            switch(luaChon) {
                case 1 -> dsKq = timKiemTheoMaHD(
                    NhapChuan.docChuoiKhongRong("Ma hoa don can tim"));
                case 2 -> dsKq = timKiemMaSP(
                    NhapChuan.docChuoiKhongRong("Ma san pham can tim"));
                case 3 -> dsKq = timKiemNhieuMa(
                    NhapChuan.docChuoiKhongRong("Ma hoa don can tim"),
                    NhapChuan.docChuoiKhongRong("Ma san pham can tim"));
                default -> {
                    System.out.println(">> Lua chon khong hop le");
                    continue;
                }
            }
            if(dsKq == null) {
                System.out.println(">> Khong tim thay chi tiet hoa don");
                NhapChuan.docChuoi("Enter de quay lai");
            } else dsKq.xuat();
        }
    }
    @Override
    public double nhapChiTiet(String maHD) {
        if(!QuanLyDanhSach.DS_HOADON.kiemTraMa(maHD)) return -1;
        double tongTien = 0;
        int soLuongThem = NhapChuan.docSoNguyenKhongAm("Nhap so luong chi tiet hoa don muon them");
        if(DS_ChiTietHoaDon.length < soLuong + soLuongThem) DS_ChiTietHoaDon = Arrays.copyOf(DS_ChiTietHoaDon, soLuong + soLuongThem);
        for(int i = 0; i < soLuongThem; i++) {
            DS_ChiTietHoaDon[soLuong] = null;
            do {
                String maSP;
                while (QuanLyDanhSach.DS_SANPHAM.viTriSanPham(maSP = NhapChuan.docChuoiKhongRong("Nhap ma san pham")) == -1) 
                    System.out.println("Ma san pham nay khong ton tai");
                if(viTriCTHD(maHD, maSP) != -1) System.out.println("chi tiet hoa don nay da ton tai roi");
                else {
                    int soLuongSP;
                    do {
                        soLuongSP = NhapChuan.docSoNguyenKhongAm("Nhap so luong");
                        if(QuanLyDanhSach.DS_SANPHAM.capNhatSoLuong(maSP, -soLuongSP))
                            break;
                        System.out.println("So luong san pham vuot qua so luong hien tai");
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

    public ChiTietHoaDon timKiemMaHD(String maHD) {
        for(int i = 0; i < soLuong; i++) {
            if(DS_ChiTietHoaDon[i] == null || DS_ChiTietHoaDon[i].getMaHoaDon() == null) continue;
            if(DS_ChiTietHoaDon[i].getMaHoaDon().equalsIgnoreCase(maHD))
                return DS_ChiTietHoaDon[i].saoChep();
        }
        return null;
    } 

    private static void themVaoKetQua(DanhSachChiTietHoaDon dsKq, ChiTietHoaDon chiTiet) {
        if(dsKq.soLuong == dsKq.DS_ChiTietHoaDon.length)
            dsKq.DS_ChiTietHoaDon = Arrays.copyOf(dsKq.DS_ChiTietHoaDon, dsKq.soLuong + 1);
        dsKq.DS_ChiTietHoaDon[dsKq.soLuong++] = chiTiet.saoChep();
    }

    public DanhSachChiTietHoaDon timKiemTheoMaHD(String maHD) {
        DanhSachChiTietHoaDon dsKq = new DanhSachChiTietHoaDon();
        for(int i = 0; i < soLuong; i++) {
            if(DS_ChiTietHoaDon[i] == null || DS_ChiTietHoaDon[i].getMaHoaDon() == null || maHD == null) continue;
            if(DS_ChiTietHoaDon[i].getMaHoaDon().equalsIgnoreCase(maHD))
                themVaoKetQua(dsKq, DS_ChiTietHoaDon[i]);
        }
        return dsKq.soLuong == 0 ? null : dsKq;
    }

    public DanhSachChiTietHoaDon timKiemMaSP(String maSP) {
        DanhSachChiTietHoaDon dsKq = new DanhSachChiTietHoaDon();
        for(int i = 0; i < soLuong; i++) {
            if(DS_ChiTietHoaDon[i] == null || DS_ChiTietHoaDon[i].getMaSanPham() == null || maSP == null) continue;
            if(DS_ChiTietHoaDon[i].getMaSanPham().equalsIgnoreCase(maSP))
                themVaoKetQua(dsKq, DS_ChiTietHoaDon[i]);
        }
        return dsKq.soLuong == 0 ? null : dsKq;
    }

    public DanhSachChiTietHoaDon timKiemNhieuMa(String maHD, String maSP) {
        if((maHD == null || maHD.isEmpty()) && (maSP == null || maSP.isEmpty())) return null;
        DanhSachChiTietHoaDon dsTam = new DanhSachChiTietHoaDon();
        for(int i = 0; i < soLuong; i++) {
            ChiTietHoaDon chiTiet = DS_ChiTietHoaDon[i];
            if(chiTiet == null) continue;
            if(maHD != null && !maHD.isEmpty()
                && (chiTiet.getMaHoaDon() == null || !chiTiet.getMaHoaDon().equalsIgnoreCase(maHD))) continue;
            if(maSP != null && !maSP.isEmpty()
                && (chiTiet.getMaSanPham() == null || !chiTiet.getMaSanPham().equalsIgnoreCase(maSP))) continue;
            themVaoKetQua(dsTam, chiTiet);
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
}
