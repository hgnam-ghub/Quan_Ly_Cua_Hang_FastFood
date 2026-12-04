package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import mohinh.NguyenLieu;
import rangbuoc.IDSMoHinh;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;

public class DanhSachNguyenLieu implements IDSMoHinh {
    private NguyenLieu[] DS_NguyenLieu;
    private int soLuong;

    public DanhSachNguyenLieu() {soLuong = 0; DS_NguyenLieu = new NguyenLieu[soLuong];}
    public DanhSachNguyenLieu(DanhSachNguyenLieu DS_NL) {
        soLuong = DS_NL.soLuong; DS_NguyenLieu = new NguyenLieu[soLuong];
        for(int i = 0; i < soLuong; i++)
            DS_NguyenLieu[i] = DS_NL.DS_NguyenLieu[i].saoChep();
    }

    @Override
    public DanhSachNguyenLieu saoChep() {return new DanhSachNguyenLieu(this);}
    @Override
    public int getSoLuong() {return soLuong;}

    // ======================================================
    // ghi du lieu danh sach xuong file
    @Override
    public void luuFile() throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSNL));
        dos.writeInt(soLuong);
        for(int i = 0; i < soLuong; i++)
            DS_NguyenLieu[i].ghiFile(dos);
        dos.close();
    }
    // doc du lieu danh sach vao chuong trinh
    @Override
    public void docFile() throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSNL));
        soLuong = dis.readInt(); if(DS_NguyenLieu.length < soLuong) DS_NguyenLieu = new NguyenLieu[soLuong];
        for(int i = 0; i < soLuong; i++) {
            DS_NguyenLieu[i] = new NguyenLieu();
            DS_NguyenLieu[i].docFile(dis);
        }
        dis.close();
    }

    // ======================================================
    // phuong thuc noi bo
    private boolean them(NguyenLieu nl) {
        if(kiemTraMa(nl.getMa())) return false;
        if(soLuong == DS_NguyenLieu.length) DS_NguyenLieu = Arrays.copyOf(DS_NguyenLieu, soLuong + 1);
        DS_NguyenLieu[soLuong++] = nl;
        return true;
    }
    // kiem tra chuoi goc co chua tu khoa hay khong (khong phan biet hoa thuong)
    private static boolean chuaTuKhoa(String chuoiGoc, String tuKhoa) {
        return chuoiGoc.toLowerCase().contains(tuKhoa.toLowerCase());
    }

    // ======================================================
    // cac phuong thuc giao tiep ra ben ngoai
    public int viTriNguyenLieu(String ma) {
        for(int i = 0; i < soLuong; i++)
            if(DS_NguyenLieu[i] != null && DS_NguyenLieu[i].getMa().equals(ma)) return i;
        return -1;
    }
    // kiem tra ma nay da ton tai trong danh sach chua
    public boolean kiemTraMa(String ma) {
        if(ma == null || ma.isEmpty()) return false;
        return viTriNguyenLieu(ma) != -1;
    }
    // tra ra ban sao cua nguyen lieu theo ma
    public NguyenLieu timKiemMa(String ma) {
        if(ma == null || ma.isEmpty()) return null;
        int i = viTriNguyenLieu(ma);
        return i == -1 ? null : DS_NguyenLieu[i].saoChep();
    }
    // them ban sao cua nguyen lieu ben ngoai vao danh sach
    public boolean themVaoDanhSach(NguyenLieu nl) {
        if(nl == null || nl.getMa().isEmpty()) return false;
        return them(nl.saoChep());
    }
    public NguyenLieu docPhanTu(int index) {return DS_NguyenLieu[index].saoChep();}
    // cap nhat so luong nguyen lieu theo ma (dat thanh so luong moi)
    public boolean capNhatSoLuong(String ma, int soLuongMoi) {
        if(ma == null || ma.trim().isEmpty()) return false;
        int i = viTriNguyenLieu(ma);
        return i != -1 && DS_NguyenLieu[i].setSoLuong(soLuongMoi);
    }

    // tim theo ma (khop chinh xac, khong phan biet hoa thuong), khong co ket qua thi tra ve null
    public DanhSachNguyenLieu timKiemTheoMa(String ma) {
        DanhSachNguyenLieu dsTam = new DanhSachNguyenLieu();
        for(int i = 0; i < soLuong; i++)
            if(DS_NguyenLieu[i] != null && DS_NguyenLieu[i].getMa().equalsIgnoreCase(ma))
                dsTam.them(DS_NguyenLieu[i].saoChep());
        return dsTam.soLuong == 0 ? null : dsTam;
    }
    // tim theo ten (chi can chua tu khoa, khong phan biet hoa thuong), khong co ket qua thi tra ve null
    public DanhSachNguyenLieu timKiemTheoTen(String ten) {
        DanhSachNguyenLieu dsTam = new DanhSachNguyenLieu();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NguyenLieu[i] == null) continue;
            NguyenLieu x = DS_NguyenLieu[i];
            if(chuaTuKhoa(x.getTen(), ten))
                dsTam.them(x.saoChep());
        }
        return dsTam.soLuong == 0 ? null : dsTam;
    }

    // ------------------------------------
    // cac phuong thuc giao dien
    @Override
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem nguyen lieu ****");
            System.out.println("1. Tim theo ma");
            System.out.println("2. Tim theo ten");
            System.out.println("0. Thoat");
            int luaChon = NhapChuan.nhapLuaChonMenu();
            if(luaChon == 0) return;
            if(luaChon != 1 && luaChon != 2) {
                System.out.println(">> Lua chon khong hop le");
                continue;
            }
            DanhSachNguyenLieu ketQua = (luaChon == 1)
                ? timKiemTheoMa(NhapChuan.docChuoiKhongRong("Ma nguyen lieu can tim"))
                : timKiemTheoTen(NhapChuan.docChuoiKhongRong("Ten nguyen lieu can tim"));
            if(ketQua == null) {
                System.out.println(">> Khong tim thay nguyen lieu nao");
                NhapChuan.docChuoi("Enter de quay lai");
            } else ketQua.xuat();
        }
    }

    // them, sua, xoa
    @Override
    public void them() {
        System.out.println("****bat dau nhap danh sach****");
        int nhapThem = NhapChuan.docSoNguyenKhongAm("So luong nguyen lieu muon them");
        DS_NguyenLieu = Arrays.copyOf(DS_NguyenLieu, soLuong + nhapThem);
        for(int i = 0; i < nhapThem; i++) {
            System.out.println("---------------------");
            String maMoi;
            while(kiemTraMa(maMoi = NhapChuan.docChuoiKhongRong("Nhap ma nguyen lieu")))
                System.out.println(">> Ma nguyen lieu nay da ton tai, vui long nhap ma khac !!!");
            NguyenLieu nlMoi = new NguyenLieu();
            nlMoi.setMa(maMoi);
            nlMoi.nhap();
            them(nlMoi);
        }
        System.out.println("****Ket thuc nhap danh sach****");
        NhapChuan.docChuoi("Enter de quay lai");
    }
    @Override
    public void sua() {
        do {
            int i = viTriNguyenLieu(NhapChuan.docChuoiKhongRong("Nhap ma nguyen lieu muon sua"));
            if(i == -1) System.out.println(">> Nguyen lieu nay khong ton tai trong danh sach");
            else {DS_NguyenLieu[i].nhap(); System.out.println(">> Sua thanh cong");}
        } while(NhapChuan.docYesNo("Co muon sua tiep hay khong", false));
    }
    @Override
    public void xoa() {
        do {
            int i = viTriNguyenLieu(NhapChuan.docChuoiKhongRong("Nhap ma nguyen lieu muon xoa"));
            if(i == -1) System.out.println(">> Khong tim thay nguyen lieu can xoa");
            else {
                for(; i < soLuong - 1; i++) DS_NguyenLieu[i] = DS_NguyenLieu[i + 1];
                DS_NguyenLieu[--soLuong] = null;
                System.out.println(">> Xoa thanh cong");
            }
        } while(NhapChuan.docYesNo("Co muon xoa tiep hay khong", false));
    }

    // xuat danh sach voi cac dong du lieu duoc format bang
    @Override
    public void xuat() {
        String[][] bang = new String[soLuong + 1][];
        bang[0] = new String[] {"Ma", "Ten", "Don vi", "Don gia", "So luong"};
        for(int i = 0; i < soLuong; i++)
            bang[i + 1] = DS_NguyenLieu[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("DANH SACH NGUYEN LIEU", bang);
        System.out.println("So luong: " + soLuong);
        NhapChuan.docChuoi("Enter de quay lai");
    }
}