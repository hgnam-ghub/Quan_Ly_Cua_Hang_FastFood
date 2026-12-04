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
        if(chuoiGoc == null || tuKhoa == null) return false;
        return chuoiGoc.toLowerCase().contains(tuKhoa.trim().toLowerCase());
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

    // ===== tim kiem theo tung truong, khong co ket qua thi tra ve null =====
    // ma: khop chinh xac (khong phan biet hoa thuong)
    public DanhSachNhaCungCap timKiemTheoMa(String ma) {
        DanhSachNhaCungCap ketQua = new DanhSachNhaCungCap();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhaCungCap[i] == null || DS_NhaCungCap[i].getMa() == null || ma == null) continue;
            if(DS_NhaCungCap[i].getMa().equalsIgnoreCase(ma.trim()))
                ketQua.them(DS_NhaCungCap[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    // cac truong chuoi: chi can chua tu khoa (khong phan biet hoa thuong)
    public DanhSachNhaCungCap timKiemTheoHo(String ho) {
        DanhSachNhaCungCap ketQua = new DanhSachNhaCungCap();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhaCungCap[i] == null || DS_NhaCungCap[i].getHo() == null || ho == null) continue;
            if(chuaTuKhoa(DS_NhaCungCap[i].getHo(), ho))
                ketQua.them(DS_NhaCungCap[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhaCungCap timKiemTheoTen(String ten) {
        DanhSachNhaCungCap ketQua = new DanhSachNhaCungCap();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhaCungCap[i] == null || DS_NhaCungCap[i].getTen() == null || ten == null) continue;
            if(chuaTuKhoa(DS_NhaCungCap[i].getTen(), ten))
                ketQua.them(DS_NhaCungCap[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhaCungCap timKiemTheoDiaChi(String diaChi) {
        DanhSachNhaCungCap ketQua = new DanhSachNhaCungCap();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhaCungCap[i] == null || DS_NhaCungCap[i].getDiaChi() == null || diaChi == null) continue;
            if(chuaTuKhoa(DS_NhaCungCap[i].getDiaChi(), diaChi))
                ketQua.them(DS_NhaCungCap[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhaCungCap timKiemTheoSoDienThoai(String soDienThoai) {
        DanhSachNhaCungCap ketQua = new DanhSachNhaCungCap();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhaCungCap[i] == null || DS_NhaCungCap[i].getSoDienThoai() == null || soDienThoai == null) continue;
            if(chuaTuKhoa(DS_NhaCungCap[i].getSoDienThoai(), soDienThoai))
                ketQua.them(DS_NhaCungCap[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhaCungCap timKiemTheoEmail(String email) {
        DanhSachNhaCungCap ketQua = new DanhSachNhaCungCap();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhaCungCap[i] == null || DS_NhaCungCap[i].getEmail() == null || email == null) continue;
            if(chuaTuKhoa(DS_NhaCungCap[i].getEmail(), email))
                ketQua.them(DS_NhaCungCap[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    // ------------------------------------
    // cac phuong thuc giao dien
    // menu tim kiem theo tung truong
    @Override
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem nha cung cap ****");
            System.out.println("1. Theo ma nha cung cap");
            System.out.println("2. Theo ho");
            System.out.println("3. Theo ten");
            System.out.println("4. Theo dia chi");
            System.out.println("5. Theo so dien thoai");
            System.out.println("6. Theo email");
            System.out.println("0. Thoat");

            DanhSachNhaCungCap ketQua;
            switch(NhapChuan.nhapLuaChonMenu()) {
                case 0 -> {return;}
                case 1 -> ketQua = timKiemTheoMa(NhapChuan.docChuoiKhongRong("Ma nha cung cap can tim"));
                case 2 -> ketQua = timKiemTheoHo(NhapChuan.docChuoiKhongRong("Ho can tim"));
                case 3 -> ketQua = timKiemTheoTen(NhapChuan.docChuoiKhongRong("Ten can tim"));
                case 4 -> ketQua = timKiemTheoDiaChi(NhapChuan.docChuoiKhongRong("Dia chi can tim"));
                case 5 -> ketQua = timKiemTheoSoDienThoai(NhapChuan.docChuoiKhongRong("So dien thoai can tim"));
                case 6 -> ketQua = timKiemTheoEmail(NhapChuan.docChuoiKhongRong("Email can tim"));
                default -> {
                    System.out.println(">> Lua chon khong hop le");
                    continue;
                }
            }

            if(ketQua == null) {
                System.out.println(">> Khong tim thay nha cung cap phu hop");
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