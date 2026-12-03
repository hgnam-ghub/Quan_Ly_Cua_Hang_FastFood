package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import mohinh.ChiTietPhieuNhapHang;
import mohinh.NguyenLieu;
import rangbuoc.iDSChiTiet;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;
import tienich.QuanLyDanhSach;

public final class DanhSachChiTietPhieuNhapHang implements iDSChiTiet {
    private ChiTietPhieuNhapHang[] DS_ChiTietPhieuNhapHang;
    private int soLuong;

    public DanhSachChiTietPhieuNhapHang() {
        soLuong = 0;
        DS_ChiTietPhieuNhapHang = new ChiTietPhieuNhapHang[soLuong];
    }
    public DanhSachChiTietPhieuNhapHang(DanhSachChiTietPhieuNhapHang ds_CTPNH) {
        soLuong = ds_CTPNH.soLuong;
        DS_ChiTietPhieuNhapHang = new ChiTietPhieuNhapHang[soLuong];
        for (int i = 0; i < soLuong; i++)
            DS_ChiTietPhieuNhapHang[i] = ds_CTPNH.DS_ChiTietPhieuNhapHang[i].saoChep();
    }
    @Override
    public DanhSachChiTietPhieuNhapHang saoChep() { return new DanhSachChiTietPhieuNhapHang(this); }
    @Override
    public int getSoLuong() { return soLuong; }
    @Override
    public void xuat() {
        String[] tieuDeCot = new String[] {"Ma PNH", "Ma NL", "Don Gia Nhap", "Thanh Tien", "So Luong"};
        String[][] bangDuLieu = new String[soLuong + 1][];
        bangDuLieu[0] = tieuDeCot;
        for(int i = 0; i < soLuong; i++) bangDuLieu[i+1] = DS_ChiTietPhieuNhapHang[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("Chi Tiet Phieu Nhap Hang",bangDuLieu);
        System.out.println("So luong: " + soLuong);
        NhapChuan.docChuoi("Enter de thoat");
    }
    @Override
    public void luuFile() throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSCTPNH));
        dos.writeInt(soLuong);
        for (int i = 0; i < soLuong; i++)
            DS_ChiTietPhieuNhapHang[i].ghiFile(dos);
        dos.close();
    }
    @Override
    public void docFile() throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSCTPNH));
        soLuong = dis.readInt();
        if (DS_ChiTietPhieuNhapHang.length < soLuong) DS_ChiTietPhieuNhapHang = new ChiTietPhieuNhapHang[soLuong];
        for (int i = 0; i < soLuong; i++) {
            DS_ChiTietPhieuNhapHang[i]= new ChiTietPhieuNhapHang();
            DS_ChiTietPhieuNhapHang[i].docFile(dis);
        }
        dis.close();
    }
    public void xoaPhieu(String maPNH){
        int doLech = 0;
        for(int i = 0; i < soLuong;i++){
            while(i + doLech < soLuong && DS_ChiTietPhieuNhapHang[i + doLech].getMaPNH().equals(maPNH)) doLech++;
            DS_ChiTietPhieuNhapHang[i] =  (i+doLech<soLuong)?DS_ChiTietPhieuNhapHang[i + doLech]:null;
        }
        soLuong-=doLech;
    }
    // --- Cac phuong thuc giao tiep ra ben ngoai ---
    @Override
    public void nhapTimKiem() {
        System.out.println("**** Tim kiem chi tiet phieu nhap hang (Nhap it nhat 1 ma de tim) ****");
        DanhSachChiTietPhieuNhapHang dsKq = timKiemNhieuMa(NhapChuan.docChuoi("Ma phieu nhap hang"), NhapChuan.docChuoi("Ma nguyen lieu"));
        if(dsKq == null) System.out.println(">> khong tim thay");
        else dsKq.xuat();
    }
    @Override
    public double nhapChiTiet(String maPNH) {
        if(!QuanLyDanhSach.DS_PHIEUNHAPHANG.kiemTraMa(maPNH)) return -1;
        double tongTien = 0;
        int soLuongThem = NhapChuan.docSoNguyenKhongAm("Nhap so luong chi tiet phieu nhap hang muon them");
        if(DS_ChiTietPhieuNhapHang.length < soLuong + soLuongThem) DS_ChiTietPhieuNhapHang = Arrays.copyOf(DS_ChiTietPhieuNhapHang, soLuong + soLuongThem);
        for(int i = 0; i < soLuongThem; i++) {
            String maNL;
            while (true) {
                while (!QuanLyDanhSach.DS_NGUYENLIEU.kiemTraMa(maNL = NhapChuan.docChuoiKhongRong("Nhap ma nguyen lieu")))
                    System.out.println("Ma nguyen lieu nay khong ton tai");
                if(viTriCTPNH(maPNH, maNL) == -1) break;
                System.out.println("Chi tiet phieu nhap hang nay da ton tai roi");
            }
            int soLuongNhap;
            while ((soLuongNhap = NhapChuan.docSoNguyenKhongAm("Nhap so luong")) == 0)
                System.out.println("So luong phai lon hon 0");
            NguyenLieu nl = QuanLyDanhSach.DS_NGUYENLIEU.timKiemMa(maNL);
            double thanhTien = soLuongNhap * nl.getDonGia();
            DS_ChiTietPhieuNhapHang[soLuong++] = new ChiTietPhieuNhapHang(maPNH, maNL, nl.getDonGia(), thanhTien, soLuongNhap);
            QuanLyDanhSach.DS_NGUYENLIEU.capNhatSoLuong(maNL, nl.getSoLuong() + soLuongNhap);
            tongTien += thanhTien;
        }
        return tongTien;
    }

    public ChiTietPhieuNhapHang truyVanViTri(int index) {return DS_ChiTietPhieuNhapHang[index].saoChep();}

    public int viTriCTPNH(String maPNH, String maNL) {
        for(int i = 0; i < soLuong; i++)
            if(DS_ChiTietPhieuNhapHang[i].getMaPNH().equals(maPNH) && DS_ChiTietPhieuNhapHang[i].getMaNL().equals(maNL)) return i;
        return -1;
    }

    public DanhSachChiTietPhieuNhapHang timKiemMaPNH(String maPNH) {return timKiemNhieuMa(maPNH, "");}
    public DanhSachChiTietPhieuNhapHang timKiemMaNL(String maNL) {return timKiemNhieuMa("", maNL);}
    public DanhSachChiTietPhieuNhapHang timKiemNhieuMa(String maPNH, String maNL) {
        if(maPNH.isEmpty() && maNL.isEmpty()) return null;
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for (int i = 0; i < soLuong; i++) {
            if(!maPNH.isEmpty() && !DS_ChiTietPhieuNhapHang[i].getMaPNH().equals(maPNH)) continue;
            if(!maNL.isEmpty() && !DS_ChiTietPhieuNhapHang[i].getMaNL().equals(maNL)) continue;
            if(dsTam.soLuong == dsTam.DS_ChiTietPhieuNhapHang.length)
                dsTam.DS_ChiTietPhieuNhapHang = Arrays.copyOf(dsTam.DS_ChiTietPhieuNhapHang, dsTam.soLuong + ((DS_ChiTietPhieuNhapHang.length <= 8)?1:DS_ChiTietPhieuNhapHang.length/8));
            dsTam.DS_ChiTietPhieuNhapHang[dsTam.soLuong++] = DS_ChiTietPhieuNhapHang[i].saoChep();
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
}
