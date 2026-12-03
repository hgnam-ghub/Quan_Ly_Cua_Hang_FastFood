package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import mohinh.DoAn;
import mohinh.DoUong;
import mohinh.SanPham;
import rangbuoc.IDSMoHinh;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;

public class DanhSachSanPham implements IDSMoHinh {
    private SanPham[] DS_SanPham;
    private int soLuong;

    public DanhSachSanPham() {soLuong = 0;DS_SanPham = new SanPham[soLuong];}
    public DanhSachSanPham(DanhSachSanPham DS_SP) {
        soLuong = DS_SP.soLuong; DS_SanPham = new SanPham[soLuong];
        for(int i = 0; i < soLuong; i++)
            DS_SanPham[i] = DS_SP.DS_SanPham[i].saoChep();
    }

    @Override
    public DanhSachSanPham saoChep() {return new DanhSachSanPham(this);}
    @Override 
    public int getSoLuong() {return soLuong;}
    // ======================================================
    // ghi du lieu danh sach xuong file
    @Override
    public void luuFile() throws IOException  {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSSP));
        dos.writeInt(soLuong);
        for(int i = 0; i < soLuong; i++){
            if(DS_SanPham[i] instanceof DoAn) dos.writeInt(1);
            else if(DS_SanPham[i] instanceof DoUong) dos.writeInt(2);
            DS_SanPham[i].ghiFile(dos);
        }
        dos.close();
    }
    // doc du lieu danh sach vao chuong trinh
    @Override 
    public void docFile() throws IOException{
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSSP));
        soLuong = dis.readInt(); if(DS_SanPham.length < soLuong) DS_SanPham = new SanPham[soLuong];
        for(int i = 0; i < soLuong; i++) {
            switch(dis.readInt()) {
                case 1 -> DS_SanPham[i] = new DoAn(); case 2 -> DS_SanPham[i] = new DoUong();
                default -> throw new IOException();
            }
            DS_SanPham[i].setMa(dis.readUTF()); DS_SanPham[i].docFile(dis);
        }
        dis.close();
    }

    //------------------------------------
    // cac phuong thuc giao dien
    @Override
    public void xuat() {
        String[][] bangSanPham = new String[soLuong + 1][];
        bangSanPham[0] = new String[] {"Ma", "Ten", "Don Vi", "Phuong thuc che bien", "Gia ban", "So luong", "Muc cay", "The tich", "Gas"};
        for(int i = 0; i < soLuong; i++) {
            bangSanPham[i+1] = Arrays.copyOf(DS_SanPham[i].xuatMangDuLieu(), bangSanPham[0].length);
            if(DS_SanPham[i] instanceof DoUong){
                bangSanPham[i+1][8] = bangSanPham[i+1][7];
                bangSanPham[i+1][7] = bangSanPham[i+1][6];
                bangSanPham[i+1][6] = null;
            }
        }
        FormatBang.inBangDuLieu("DANH SACH SAN PHAM",bangSanPham);
        System.out.println("So luong San Pham: " + soLuong);
        NhapChuan.docChuoi("Enter de quay lai");
    }
    //them, sua, xoa
    @Override
    public void them() {
        System.out.println("****bat dau nhap danh sach****");
        int nhapThem = NhapChuan.docSoNguyenKhongAm("So luong san pham muon them");
        DS_SanPham = Arrays.copyOf(DS_SanPham, soLuong + nhapThem);
        for(int i = 0; i < nhapThem; i++) {
            System.out.println("---------------------");
            System.out.printf("Chon loai san pham muon them:\n1: do an\n2: do uong\n");
            DS_SanPham[soLuong] = null;
            do {
                switch (NhapChuan.docSoNguyen("Nhap Lua Chon")) {
                    case 1 -> DS_SanPham[soLuong] = new DoAn();
                    case 2 -> DS_SanPham[soLuong] = new DoUong();
                    default -> System.out.println(">> Lua chon khong hop le");
                }
            } while (DS_SanPham[soLuong] == null);
            String maSPMoi;
            while (viTriSanPham(maSPMoi = NhapChuan.docChuoiKhongRong("Nhap ma cho san pham")) == -1) 
                System.out.println(">> Ma san pham nay da ton tai");
            DS_SanPham[soLuong].setMa(maSPMoi);
            DS_SanPham[soLuong].nhap();
        }
        System.out.println("****Ket thuc nhap danh sach****");
        NhapChuan.docChuoi("Enter de thoat");
    }
    @Override
    public void sua() {
        SanPham sp = DS_SanPham[viTriSanPham(NhapChuan.docChuoiKhongRong("Nhap ma san pham muon sua"))];
        if(sp == null) System.out.println("San pham nay khong ton tai");
        else sp.nhap();
        System.out.println("Enter de thoat");
    }
    @Override
    public void xoa() {
        int i = viTriSanPham(NhapChuan.docChuoiKhongRong("Nhap ma san pham muon xoa"));
        if(i == -1) System.out.println("San pham nay khong ton tai");
        else {
            for(; i < soLuong - 1; i++) DS_SanPham[i] = DS_SanPham[i+1];
            DS_SanPham[--soLuong] = null;
        }
        System.out.println("Enter de thoat");
    }

    public int viTriSanPham(String maSP) { for(int i = 0; i < soLuong; i++) if(DS_SanPham[i].getMa().equals(maSP)) return i; return -1;}
    public SanPham truyVanViTri(int index) {return DS_SanPham[index].saoChep();}
    
    public boolean capNhatSoLuong(String maSP, int soLuong){
        int i = viTriSanPham(maSP);
        return i != -1 && DS_SanPham[i].capNhatSoLuong(soLuong);
    }

    @Override
    public void nhapTimKiem() {
        
    }
}
