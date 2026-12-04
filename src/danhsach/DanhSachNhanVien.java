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
        if(chuoiGoc == null || tuKhoa == null) return false;
        return chuoiGoc.toLowerCase().contains(tuKhoa.trim().toLowerCase());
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

    // ===== tim kiem theo tung truong, khong co ket qua thi tra ve null =====
    // ma: khop chinh xac (khong phan biet hoa thuong)
    public DanhSachNhanVien timKiemTheoMa(String ma) {
        DanhSachNhanVien ketQua = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null || DS_NhanVien[i].getMa() == null || ma == null) continue;
            if(DS_NhanVien[i].getMa().equalsIgnoreCase(ma.trim()))
                ketQua.them(DS_NhanVien[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    // cac truong chuoi: chi can chua tu khoa (khong phan biet hoa thuong)
    public DanhSachNhanVien timKiemTheoHo(String ho) {
        DanhSachNhanVien ketQua = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null || DS_NhanVien[i].getHo() == null || ho == null) continue;
            if(chuaTuKhoa(DS_NhanVien[i].getHo(), ho))
                ketQua.them(DS_NhanVien[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhanVien timKiemTheoTen(String ten) {
        DanhSachNhanVien ketQua = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null || DS_NhanVien[i].getTen() == null || ten == null) continue;
            if(chuaTuKhoa(DS_NhanVien[i].getTen(), ten))
                ketQua.them(DS_NhanVien[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhanVien timKiemTheoChucVu(String chucVu) {
        DanhSachNhanVien ketQua = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null || DS_NhanVien[i].getChucVu() == null || chucVu == null) continue;
            if(chuaTuKhoa(DS_NhanVien[i].getChucVu(), chucVu))
                ketQua.them(DS_NhanVien[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhanVien timKiemTheoSoDienThoai(String soDienThoai) {
        DanhSachNhanVien ketQua = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null || DS_NhanVien[i].getSoDienThoai() == null || soDienThoai == null) continue;
            if(chuaTuKhoa(DS_NhanVien[i].getSoDienThoai(), soDienThoai))
                ketQua.them(DS_NhanVien[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhanVien timKiemTheoGioiTinh(String gioiTinh) {
        DanhSachNhanVien ketQua = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null || DS_NhanVien[i].getGioiTinh() == null || gioiTinh == null) continue;
            if(DS_NhanVien[i].getGioiTinh().equalsIgnoreCase(gioiTinh.trim()))
                ketQua.them(DS_NhanVien[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    // cac truong so: tim theo khoang
    public DanhSachNhanVien timKiemTheoLuongCoBan(double tu, double den) {
        DanhSachNhanVien ketQua = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null) continue;
            if(DS_NhanVien[i].getLuongCoBan() >= tu && DS_NhanVien[i].getLuongCoBan() <= den)
                ketQua.them(DS_NhanVien[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }
    public DanhSachNhanVien timKiemTheoTongTienDaBan(double tu, double den) {
        DanhSachNhanVien ketQua = new DanhSachNhanVien();
        for(int i = 0; i < soLuong; i++) {
            if(DS_NhanVien[i] == null) continue;
            if(DS_NhanVien[i].getTongTienDaBan() >= tu && DS_NhanVien[i].getTongTienDaBan() <= den)
                ketQua.them(DS_NhanVien[i].saoChep());
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    // ------------------------------------
    // cac phuong thuc giao dien
    // menu tim kiem theo tung truong
    @Override
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem nhan vien ****");
            System.out.println("1. Theo ma nhan vien");
            System.out.println("2. Theo ho");
            System.out.println("3. Theo ten");
            System.out.println("4. Theo chuc vu");
            System.out.println("5. Theo so dien thoai");
            System.out.println("6. Theo gioi tinh");
            System.out.println("7. Theo khoang luong co ban");
            System.out.println("8. Theo khoang tong tien da ban");
            System.out.println("0. Thoat");

            DanhSachNhanVien ketQua;
            switch(NhapChuan.nhapLuaChonMenu()) {
                case 0 -> {return;}
                case 1 -> ketQua = timKiemTheoMa(NhapChuan.docChuoiKhongRong("Ma nhan vien can tim"));
                case 2 -> ketQua = timKiemTheoHo(NhapChuan.docChuoiKhongRong("Ho can tim"));
                case 3 -> ketQua = timKiemTheoTen(NhapChuan.docChuoiKhongRong("Ten can tim"));
                case 4 -> ketQua = timKiemTheoChucVu(NhapChuan.docChuoiKhongRong("Chuc vu can tim"));
                case 5 -> ketQua = timKiemTheoSoDienThoai(NhapChuan.docChuoiKhongRong("So dien thoai can tim"));
                case 6 -> ketQua = timKiemTheoGioiTinh(NhapChuan.docChuoiKhongRong("Gioi tinh can tim"));
                case 7 -> {
                    double tu = NhapChuan.docSoThucKhongAm("Luong co ban tu");
                    double den;
                    while((den = NhapChuan.docSoThucKhongAm("Luong co ban den")) < tu)
                        System.out.println(">> Gia tri den phai lon hon hoac bang gia tri tu");
                    ketQua = timKiemTheoLuongCoBan(tu, den);
                }
                case 8 -> {
                    double tu = NhapChuan.docSoThucKhongAm("Tong tien da ban tu");
                    double den;
                    while((den = NhapChuan.docSoThucKhongAm("Tong tien da ban den")) < tu)
                        System.out.println(">> Gia tri den phai lon hon hoac bang gia tri tu");
                    ketQua = timKiemTheoTongTienDaBan(tu, den);
                }
                default -> {
                    System.out.println(">> Lua chon khong hop le");
                    continue;
                }
            }

            if(ketQua == null) {
                System.out.println(">> Khong tim thay nhan vien phu hop");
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