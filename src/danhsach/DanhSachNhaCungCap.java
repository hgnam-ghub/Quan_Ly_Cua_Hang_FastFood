package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import mohinh.NhaCungCap;
import rangbuoc.IDSMoHinh;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;

public class DanhSachNhaCungCap implements IDSMoHinh {
    private NhaCungCap[] DS_NhaCungCap;
    private int soLuong;

    public DanhSachNhaCungCap() {soLuong = 0; DS_NhaCungCap = new NhaCungCap[soLuong];}
    public DanhSachNhaCungCap(DanhSachNhaCungCap DS_NCC) {
        soLuong = DS_NCC.soLuong; DS_NhaCungCap = new NhaCungCap[soLuong];
        for(int i = 0; i < soLuong; i++)
            DS_NhaCungCap[i] = DS_NCC.DS_NhaCungCap[i].saoChep();
    }

    @Override
    public DanhSachNhaCungCap saoChep() {return new DanhSachNhaCungCap(this);}
    @Override
    public int getSoLuong() {return soLuong;}

    // ======================================================
    // ghi du lieu danh sach xuong file
    @Override
    public void luuFile() throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSNCC));
        dos.writeInt(soLuong);
        for(int i = 0; i < soLuong; i++)
            DS_NhaCungCap[i].ghiFile(dos);
        dos.close();
    }
    // doc du lieu danh sach vao chuong trinh
    @Override
    public void docFile() throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSNCC));
        soLuong = dis.readInt(); if(DS_NhaCungCap.length < soLuong) DS_NhaCungCap = new NhaCungCap[soLuong];
        for(int i = 0; i < soLuong; i++) {
            DS_NhaCungCap[i] = new NhaCungCap();
            DS_NhaCungCap[i].docFile(dis);
        }
        dis.close();
    }

    // ======================================================
    // phuong thuc noi bo
    private boolean them(NhaCungCap ncc) {
        if(kiemTraMa(ncc.getMa())) return false;
        if(soLuong == DS_NhaCungCap.length) DS_NhaCungCap = Arrays.copyOf(DS_NhaCungCap, soLuong + 1);
        DS_NhaCungCap[soLuong++] = ncc;
        return true;
    }
    // kiem tra chuoi goc co chua tu khoa hay khong (khong phan biet hoa thuong)
    private static boolean chuaTuKhoa(String chuoiGoc, String tuKhoa) {
        return chuoiGoc.toLowerCase().contains(tuKhoa.toLowerCase());
    }

    // ======================================================
    // cac phuong thuc giao tiep ra ben ngoai
    public int viTriNhaCungCap(String ma) {
        for(int i = 0; i < soLuong; i++)
            if(DS_NhaCungCap[i] != null && DS_NhaCungCap[i].getMa().equals(ma)) return i;
        return -1;
    }
    // kiem tra ma nay da ton tai trong danh sach chua
    public boolean kiemTraMa(String ma) {
        if(ma == null || ma.isEmpty()) return false;
        return viTriNhaCungCap(ma) != -1;
    }
    // tra ra ban sao cua nha cung cap theo ma
    public NhaCungCap timKiemMa(String ma) {
        if(ma == null || ma.isEmpty()) return null;
        int i = viTriNhaCungCap(ma);
        return i == -1 ? null : DS_NhaCungCap[i].saoChep();
    }
    // them ban sao cua nha cung cap ben ngoai vao danh sach
    public boolean themVaoDanhSach(NhaCungCap ncc) {
        if(ncc == null || ncc.getMa().isEmpty()) return false;
        return them(ncc.saoChep());
    }
    public NhaCungCap docPhanTu(int index) {return DS_NhaCungCap[index].saoChep();}

    // tim theo ma (khop chinh xac, khong phan biet hoa thuong), khong co ket qua thi tra ve null
    public DanhSachNhaCungCap timKiemTheoMa(String ma) {
        DanhSachNhaCungCap dsTam = new DanhSachNhaCungCap();
        for(int i = 0; i < soLuong; i++)
            if(DS_NhaCungCap[i] != null && DS_NhaCungCap[i].getMa().equalsIgnoreCase(ma))
                dsTam.them(DS_NhaCungCap[i].saoChep());
        return dsTam.soLuong == 0 ? null : dsTam;
    }
    // tim theo ten (chi can chua tu khoa, khong phan biet hoa thuong), khong co ket qua thi tra ve null
    public DanhSachNhaCungCap timKiemTheoTen(String ten) {
        DanhSachNhaCungCap dsTam = new DanhSachNhaCungCap();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhaCungCap[i] == null) continue;
            NhaCungCap x = DS_NhaCungCap[i];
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
            System.out.println("**** Tim kiem nha cung cap ****");
            System.out.println("1. Tim theo ma");
            System.out.println("2. Tim theo ten");
            System.out.println("0. Thoat");
            int luaChon = NhapChuan.nhapLuaChonMenu();
            if(luaChon == 0) return;
            if(luaChon != 1 && luaChon != 2) {
                System.out.println(">> Lua chon khong hop le");
                continue;
            }
            DanhSachNhaCungCap ketQua = (luaChon == 1)
                ? timKiemTheoMa(NhapChuan.docChuoiKhongRong("Ma nha cung cap can tim"))
                : timKiemTheoTen(NhapChuan.docChuoiKhongRong("Ten nha cung cap can tim"));
            if(ketQua == null) {
                System.out.println(">> Khong tim thay nha cung cap nao");
                NhapChuan.docChuoi("Enter de quay lai");
            } else ketQua.xuat();
        }
    }

    // them, sua, xoa
    @Override
    public void them() {
        System.out.println("****bat dau nhap danh sach****");
        int nhapThem = NhapChuan.docSoNguyenKhongAm("So luong nha cung cap muon them");
        DS_NhaCungCap = Arrays.copyOf(DS_NhaCungCap, soLuong + nhapThem);
        for(int i = 0; i < nhapThem; i++) {
            System.out.println("---------------------");
            String maMoi;
            while(kiemTraMa(maMoi = NhapChuan.docChuoiKhongRong("Nhap ma nha cung cap")))
                System.out.println(">> Ma nha cung cap nay da ton tai, vui long nhap ma khac !!!");
            NhaCungCap nccMoi = new NhaCungCap();
            nccMoi.setMa(maMoi);
            nccMoi.nhap();
            them(nccMoi);
        }
        System.out.println("****Ket thuc nhap danh sach****");
        NhapChuan.docChuoi("Enter de quay lai");
    }
    @Override
    public void sua() {
        do {
            int i = viTriNhaCungCap(NhapChuan.docChuoiKhongRong("Nhap ma nha cung cap muon sua"));
            if(i == -1) System.out.println(">> Nha cung cap nay khong ton tai trong danh sach");
            else {DS_NhaCungCap[i].nhap(); System.out.println(">> Sua thanh cong");}
        } while(NhapChuan.docYesNo("Co muon sua tiep hay khong", false));
    }
    @Override
    public void xoa() {
        do {
            int i = viTriNhaCungCap(NhapChuan.docChuoiKhongRong("Nhap ma nha cung cap muon xoa"));
            if(i == -1) System.out.println(">> Khong tim thay nha cung cap can xoa");
            else {
                for(; i < soLuong - 1; i++) DS_NhaCungCap[i] = DS_NhaCungCap[i + 1];
                DS_NhaCungCap[--soLuong] = null;
                System.out.println(">> Xoa thanh cong");
            }
        } while(NhapChuan.docYesNo("Co muon xoa tiep hay khong", false));
    }

    // xuat danh sach voi cac dong du lieu duoc format bang
    @Override
    public void xuat() {
        String[][] bang = new String[soLuong + 1][];
        bang[0] = new String[] {"Ma", "Ho", "Ten", "Dia chi", "So dien thoai", "Email"};
        for(int i = 0; i < soLuong; i++)
            bang[i + 1] = DS_NhaCungCap[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("DANH SACH NHA CUNG CAP", bang);
        System.out.println("So luong: " + soLuong);
        NhapChuan.docChuoi("Enter de quay lai");
    }
}