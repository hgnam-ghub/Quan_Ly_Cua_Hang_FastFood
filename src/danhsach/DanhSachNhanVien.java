package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import mohinh.NhanVien;
import rangbuoc.IDSMoHinh;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;

public class DanhSachNhanVien implements IDSMoHinh {
    private NhanVien[] DS_NhanVien;
    private int soLuong;

    public DanhSachNhanVien() {soLuong = 0; DS_NhanVien = new NhanVien[soLuong];}
    public DanhSachNhanVien(DanhSachNhanVien DS_NV) {
        soLuong = DS_NV.soLuong; DS_NhanVien = new NhanVien[soLuong];
        for(int i = 0; i < soLuong; i++)
            DS_NhanVien[i] = DS_NV.DS_NhanVien[i].saoChep();
    }

    @Override
    public DanhSachNhanVien saoChep() {return new DanhSachNhanVien(this);}
    @Override
    public int getSoLuong() {return soLuong;}

    // ======================================================
    // ghi du lieu danh sach xuong file
    @Override
    public void luuFile() throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSNV));
        dos.writeInt(soLuong);
        for(int i = 0; i < soLuong; i++)
            DS_NhanVien[i].ghiFile(dos);
        dos.close();
    }
    // doc du lieu danh sach vao chuong trinh
    @Override
    public void docFile() throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSNV));
        soLuong = dis.readInt(); if(DS_NhanVien.length < soLuong) DS_NhanVien = new NhanVien[soLuong];
        for(int i = 0; i < soLuong; i++) {
            DS_NhanVien[i] = new NhanVien();
            DS_NhanVien[i].docFile(dis);
        }
        dis.close();
    }

    // ======================================================
    // phuong thuc noi bo
    private boolean them(NhanVien nv) {
        if(kiemTraMa(nv.getMa())) return false;
        if(soLuong == DS_NhanVien.length) DS_NhanVien = Arrays.copyOf(DS_NhanVien, soLuong + 1);
        DS_NhanVien[soLuong++] = nv;
        return true;
    }
    // kiem tra chuoi goc co chua tu khoa hay khong (khong phan biet hoa thuong)
    private static boolean chuaTuKhoa(String chuoiGoc, String tuKhoa) {
        return chuoiGoc.toLowerCase().contains(tuKhoa.toLowerCase());
    }

    // ======================================================
    // cac phuong thuc giao tiep ra ben ngoai
    public int viTriNhanVien(String ma) {
        for(int i = 0; i < soLuong; i++)
            if(DS_NhanVien[i] != null && DS_NhanVien[i].getMa().equals(ma)) return i;
        return -1;
    }
    // kiem tra ma nay da ton tai trong danh sach chua
    public boolean kiemTraMa(String ma) {
        if(ma == null || ma.isEmpty()) return false;
        return viTriNhanVien(ma) != -1;
    }
    // tra ra ban sao cua nhan vien theo ma
    public NhanVien timKiemMa(String ma) {
        if(ma == null || ma.isEmpty()) return null;
        int i = viTriNhanVien(ma);
        return i == -1 ? null : DS_NhanVien[i].saoChep();
    }
    // them ban sao cua nhan vien ben ngoai vao danh sach
    public boolean themVaoDanhSach(NhanVien nv) {
        if(nv == null || nv.getMa().isEmpty()) return false;
        return them(nv.saoChep());
    }
    public NhanVien docPhanTu(int index) {return DS_NhanVien[index].saoChep();}

    // tim theo ma (khop chinh xac, khong phan biet hoa thuong), khong co ket qua thi tra ve null
    public DanhSachNhanVien timKiemTheoMa(String ma) {
        DanhSachNhanVien dsTam = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++)
            if(DS_NhanVien[i] != null && DS_NhanVien[i].getMa().equalsIgnoreCase(ma))
                dsTam.them(DS_NhanVien[i].saoChep());
        return dsTam.soLuong == 0 ? null : dsTam;
    }
    // tim theo ten (chi can chua tu khoa, khong phan biet hoa thuong), khong co ket qua thi tra ve null
    public DanhSachNhanVien timKiemTheoTen(String ten) {
        DanhSachNhanVien dsTam = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null) continue;
            NhanVien x = DS_NhanVien[i];
            if(chuaTuKhoa(x.getHo() + " " + x.getTen(), ten))
                dsTam.them(x.saoChep());
        }
        return dsTam.soLuong == 0 ? null : dsTam;
    }

    // ------------------------------------
    // cac phuong thuc giao dien
    @Override
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem nhan vien ****");
            System.out.println("1. Tim theo ma");
            System.out.println("2. Tim theo ten");
            System.out.println("0. Thoat");
            int luaChon = NhapChuan.nhapLuaChonMenu();
            if(luaChon == 0) return;
            if(luaChon != 1 && luaChon != 2) {
                System.out.println(">> Lua chon khong hop le");
                continue;
            }
            DanhSachNhanVien ketQua = (luaChon == 1)
                ? timKiemTheoMa(NhapChuan.docChuoiKhongRong("Ma nhan vien can tim"))
                : timKiemTheoTen(NhapChuan.docChuoiKhongRong("Ten nhan vien can tim"));
            if(ketQua == null) {
                System.out.println(">> Khong tim thay nhan vien nao");
                NhapChuan.docChuoi("Enter de quay lai");
            } else ketQua.xuat();
        }
    }

    // them, sua, xoa
    @Override
    public void them() {
        System.out.println("****bat dau nhap danh sach****");
        int nhapThem = NhapChuan.docSoNguyenKhongAm("So luong nhan vien muon them");
        DS_NhanVien = Arrays.copyOf(DS_NhanVien, soLuong + nhapThem);
        for(int i = 0; i < nhapThem; i++) {
            System.out.println("---------------------");
            String maMoi;
            while(kiemTraMa(maMoi = NhapChuan.docChuoiKhongRong("Nhap ma nhan vien")))
                System.out.println(">> Ma nhan vien nay da ton tai, vui long nhap ma khac !!!");
            NhanVien nvMoi = new NhanVien();
            nvMoi.setMa(maMoi);
            nvMoi.nhap();
            them(nvMoi);
        }
        System.out.println("****Ket thuc nhap danh sach****");
        NhapChuan.docChuoi("Enter de quay lai");
    }
    @Override
    public void sua() {
        do {
            int i = viTriNhanVien(NhapChuan.docChuoiKhongRong("Nhap ma nhan vien muon sua"));
            if(i == -1) System.out.println(">> Nhan vien nay khong ton tai trong danh sach");
            else {DS_NhanVien[i].nhap(); System.out.println(">> Sua thanh cong");}
        } while(NhapChuan.docYesNo("Co muon sua tiep hay khong", false));
    }
    @Override
    public void xoa() {
        do {
            int i = viTriNhanVien(NhapChuan.docChuoiKhongRong("Nhap ma nhan vien muon xoa"));
            if(i == -1) System.out.println(">> Khong tim thay nhan vien can xoa");
            else {
                for(; i < soLuong - 1; i++) DS_NhanVien[i] = DS_NhanVien[i + 1];
                DS_NhanVien[--soLuong] = null;
                System.out.println(">> Xoa thanh cong");
            }
        } while(NhapChuan.docYesNo("Co muon xoa tiep hay khong", false));
    }

    // xuat danh sach voi cac dong du lieu duoc format bang
    @Override
    public void xuat() {
        String[][] bang = new String[soLuong + 1][];
        bang[0] = new String[] {"Ma", "Ho", "Ten", "Chuc vu", "So dien thoai", "Gioi tinh", "Luong CB", "Tong ban"};
        for(int i = 0; i < soLuong; i++)
            bang[i + 1] = DS_NhanVien[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("DANH SACH NHAN VIEN", bang);
        System.out.println("So luong: " + soLuong);
        NhapChuan.docChuoi("Enter de quay lai");
    }
}