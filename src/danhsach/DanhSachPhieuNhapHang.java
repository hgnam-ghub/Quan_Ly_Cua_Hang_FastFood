package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
//Them localdate:
import java.time.LocalDate;

import mohinh.PhieuNhapHang;
import rangbuoc.IDSMoHinh;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;
import tienich.QuanLyDanhSach;

public class DanhSachPhieuNhapHang implements IDSMoHinh{
    private PhieuNhapHang[] DS_PhieuNhapHang;
    private int soLuong;

    public DanhSachPhieuNhapHang() {
        soLuong = 0;
        DS_PhieuNhapHang = new PhieuNhapHang[0];
    }
    public DanhSachPhieuNhapHang(DanhSachPhieuNhapHang ds_pnh) {
        soLuong = ds_pnh.soLuong;
        DS_PhieuNhapHang = new PhieuNhapHang[soLuong];
        for(int i = 0; i < soLuong; i++)
            DS_PhieuNhapHang[i] = ds_pnh.DS_PhieuNhapHang[i].saoChep();
    }

    @Override
    public DanhSachPhieuNhapHang saoChep() {return new DanhSachPhieuNhapHang(this);}
    @Override
    public int getSoLuong() {return soLuong;}
    @Override
    public void xuat() {
        String[] tieuDeCot= new String[] {"Ma PNH", "Ma NV", "Ma NCC", "Ngay Tao Phieu", "Trang Thai", "Phuong Thuc Thanh Toan", "Tong Tien"};
        String[][] bangDuLieu = new String[soLuong + 1][];
        bangDuLieu[0] = tieuDeCot;
        for(int i = 0; i < soLuong; i++)
            bangDuLieu[i+1] = DS_PhieuNhapHang[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("Phieu Nhap Hang",bangDuLieu);
        System.out.println("So luong: " + soLuong);
        NhapChuan.docChuoi("Enter de quay lai");
    }

    @Override
    public void luuFile() throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSPNH));
            dos.writeInt(soLuong);
            for(int i = 0; i < soLuong; i++) DS_PhieuNhapHang[i].ghiFile(dos);
        dos.close();
    }

    @Override
    public void docFile() throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSPNH));
            soLuong = dis.readInt();
            if(soLuong > DS_PhieuNhapHang.length) DS_PhieuNhapHang = new PhieuNhapHang[soLuong];
            for(int i = 0; i < soLuong; i++) {DS_PhieuNhapHang[i] = new PhieuNhapHang(); DS_PhieuNhapHang[i].docFile(dis);}
        dis.close();
    }

    public boolean kiemTraMa(String maPNH) {
        for(int i = 0; i < soLuong; i++)
            if(DS_PhieuNhapHang[i].getMaPNH().equals(maPNH)) return true;
        return false;
    }

    private boolean them(PhieuNhapHang pnh) {
        if(kiemTraMa(pnh.getMaPNH())) return false;
        if(soLuong == DS_PhieuNhapHang.length) DS_PhieuNhapHang = Arrays.copyOf(DS_PhieuNhapHang, ++soLuong);
        else ++soLuong;
        DS_PhieuNhapHang[soLuong - 1] = pnh.saoChep();
        return true;
    }

    private int timViTriPhieuNhapHang(String maPNH) {
        for(int i =0; i < soLuong; i++)
            if(DS_PhieuNhapHang[i].getMaPNH().equals(maPNH)) return i;
        return -1;
    }

    @Override 
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem phieu nhap hang ****");
            System.out.println("1. Tim theo ma phieu");
            System.out.println("2. Tim theo ma nhan vien");
            System.out.println("3. Tim theo ma nha cung cap");
            System.out.println("4. Tim theo khoang ngay tao phieu");
            System.out.println("5. Tim theo trang thai");
            System.out.println("6. Tim theo phuong thuc thanh toan");
            System.out.println("7. Tim theo khoang tong tien");
            System.out.println("0. Thoat");
            int luaChon = NhapChuan.nhapLuaChonMenu();
            if(luaChon == 0) return;
            if(luaChon < 1 || luaChon > 7) {
                System.out.println(">> Lua chon khong hop le");
                continue;
            }
            DanhSachPhieuNhapHang ketQua = null;
            switch(luaChon) {
                case 1 -> ketQua = timKiemTheoMaPNH(NhapChuan.docChuoiKhongRong("Ma phieu nhap can tim"));
                case 2 -> ketQua = timKiemTheoMaNV(NhapChuan.docChuoiKhongRong("Ma nhan vien can tim"));
                case 3 -> ketQua = timKiemTheoMaNCC(NhapChuan.docChuoiKhongRong("Ma nha cung cap can tim"));
                case 4 -> {
                    LocalDate ngayDau = NhapChuan.docNgay("Tu ngay");
                    LocalDate ngayCuoi;
                    while(ngayDau.isAfter(ngayCuoi = NhapChuan.docNgay("Den ngay")))
                        System.out.println(">> Ngay ket thuc khong duoc dung truoc ngay bat dau");
                    ketQua = timKiemTheoNgay(ngayDau, ngayCuoi);
                }
                case 5 -> ketQua = timKiemTheoTrangThai(NhapChuan.docChuoiKhongRong("Trang thai can tim"));
                case 6 -> ketQua = timKiemTheoPhuongThuc(NhapChuan.docChuoiKhongRong("Phuong thuc thanh toan can tim"));
                case 7 -> {
                    double tienTu = NhapChuan.docSoThucKhongAm("Tong tien tu");
                    double tienDen;
                    while((tienDen = NhapChuan.docSoThucKhongAm("Tong tien den")) < tienTu)
                        System.out.println(">> Tien den phai lon hon hoac bang tien tu");
                    ketQua = timKiemTheoTongTien(tienTu, tienDen);
                }
            }
            if(ketQua == null) {
                System.out.println(">> Khong tim thay phieu nhap hang nao");
                NhapChuan.docChuoi("Enter de quay lai");
            } else ketQua.xuat();
        }
    }
    

//    @Override 
//    public void nhapTimKiem() {
//        System.out.println("**** Tim kiem phieu nhap hang ****");
//        String maPNH = NhapChuan.docChuoi("Ma phieu can tim");
//        int viTriPhieu = timViTriPhieuNhapHang(maPNH); 
//        if(viTriPhieu == -1)
//            System.out.println("Khong tim thay phieu nhap hang nay");
//        else {
//            DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
//            dsTam.them((DS_PhieuNhapHang[viTriPhieu]));
//            dsTam.xuat();
//        }
//    }
    public PhieuNhapHang docPhanTu(int i) {return DS_PhieuNhapHang[i];}

    @Override 
    public void them() {
        System.out.println("==============================");
        int soLuongThem = NhapChuan.docSoNguyenKhongAm("So luong phieu nhap muon them");
        if(DS_PhieuNhapHang.length < soLuong + soLuongThem) DS_PhieuNhapHang = Arrays.copyOf(DS_PhieuNhapHang, soLuong + soLuongThem);
        for(int i = 0; i < soLuongThem; i++) {
            PhieuNhapHang pnhMoi = new PhieuNhapHang();
            while (kiemTraMa(pnhMoi.setMaPNH(NhapChuan.docChuoiKhongRong("Ma Phieu Nhap Hang")).getMaPNH()))
                System.out.println("Phieu Nhap Hang nay da ton tai");
            while (!QuanLyDanhSach.DS_NHANVIEN.kiemTraMa(pnhMoi.setMaNV(NhapChuan.docChuoiKhongRong("Ma Nhan vien")).getMaNV()))
                System.out.println("Khong tim thay nhan vien nay!!!");
            while (!QuanLyDanhSach.DS_NHACUNGCAP.kiemTraMa(pnhMoi.setMaNCC(NhapChuan.docChuoiKhongRong("Ma Nha Cung Cap")).getMaNCC()))
                System.out.println("khong tim thay nha cung cap nay!!!");
            DS_PhieuNhapHang[soLuong++] = pnhMoi;
            pnhMoi.nhap();
            pnhMoi.setTongTien(QuanLyDanhSach.DS_CHITIETPHIEUNHAPHANG.nhapChiTiet(pnhMoi.getMaPNH()));
            NhapChuan.docChuoi("Enter de quay lai");
        }
    }
    
    @Override 
    public void sua() {
        do {
            int viTri = timViTriPhieuNhapHang(NhapChuan.docChuoiKhongRong("Nhap Ma Phieu Nhap Hang muon sua"));
            if(viTri == -1) {System.out.println("khong ton tai ma phieu nhap hang nay!!!"); continue;}
            DS_PhieuNhapHang[viTri].nhap();
        } while (NhapChuan.docYesNo("Co muon nhap tiep hay khong", false));
    }

    @Override
    public void xoa() {
        do {
            int viTri = timViTriPhieuNhapHang(NhapChuan.docChuoiKhongRong("Nhap Ma Phieu Nhap Hang muon xoa"));
            if(viTri == -1) {System.out.println("khong ton tai ma phieu nhap hang nay!!!"); continue;}
            QuanLyDanhSach.DS_CHITIETPHIEUNHAPHANG.xoaPhieu(DS_PhieuNhapHang[viTri].getMaPNH());
            for(int i = viTri; i < soLuong - 1; i++)
                DS_PhieuNhapHang[viTri + 1] = DS_PhieuNhapHang[viTri];
            soLuong--;
        } while (NhapChuan.docYesNo("Co muon xoa tiep hay khong", false));
    }
    
    // ======================================================
    // tim kiem theo tung truong cua phieu nhap hang (cung kieu voi DanhSachHoaDon)
    // tra ve ban sao cua phieu theo ma, khong thay thi tra ve null
    public PhieuNhapHang timKiemMa(String maPNH) {
        int viTri = timViTriPhieuNhapHang(maPNH);
        return (viTri == -1) ? null : DS_PhieuNhapHang[viTri].saoChep();
    }
    // cac ham tim duoi day deu tra ve danh sach moi, khong co ket qua thi tra ve null
    public DanhSachPhieuNhapHang timKiemTheoMaPNH(String maPNH) {
        DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
        for(int i = 0; i < soLuong; i++)
            if(DS_PhieuNhapHang[i] != null && DS_PhieuNhapHang[i].getMaPNH().equalsIgnoreCase(maPNH))
                dsTam.them(DS_PhieuNhapHang[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachPhieuNhapHang timKiemTheoMaNV(String maNV) {
        DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
        for(int i = 0; i < soLuong; i++)
            if(DS_PhieuNhapHang[i] != null && DS_PhieuNhapHang[i].getMaNV().equalsIgnoreCase(maNV))
                dsTam.them(DS_PhieuNhapHang[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachPhieuNhapHang timKiemTheoMaNCC(String maNCC) {
        DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
        for(int i = 0; i < soLuong; i++)
            if(DS_PhieuNhapHang[i] != null && DS_PhieuNhapHang[i].getMaNCC().equalsIgnoreCase(maNCC))
                dsTam.them(DS_PhieuNhapHang[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    // tim theo khoang ngay tao phieu (tinh ca ngay dau va ngay cuoi)
    public DanhSachPhieuNhapHang timKiemTheoNgay(LocalDate ngayDau, LocalDate ngayCuoi) {
        DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
        for(int i = 0; i < soLuong; i++) {
            if(DS_PhieuNhapHang[i] == null) continue;
            LocalDate ngay = DS_PhieuNhapHang[i].getNgayTaoPhieu();
            if(ngay.isBefore(ngayDau) || ngay.isAfter(ngayCuoi)) continue;
            dsTam.them(DS_PhieuNhapHang[i]);
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachPhieuNhapHang timKiemTheoTrangThai(String trangThai) {
        DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
        for(int i = 0; i < soLuong; i++)
            if(DS_PhieuNhapHang[i] != null && DS_PhieuNhapHang[i].getTrangThai().equalsIgnoreCase(trangThai))
                dsTam.them(DS_PhieuNhapHang[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachPhieuNhapHang timKiemTheoPhuongThuc(String phuongThuc) {
        DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
        for(int i = 0; i < soLuong; i++)
            if(DS_PhieuNhapHang[i] != null && DS_PhieuNhapHang[i].getPhuongThucThanhToan().equalsIgnoreCase(phuongThuc))
                dsTam.them(DS_PhieuNhapHang[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    // tim theo khoang tong tien
    public DanhSachPhieuNhapHang timKiemTheoTongTien(double tienTu, double tienDen) {
        DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
        for(int i = 0; i < soLuong; i++) {
            if(DS_PhieuNhapHang[i] == null) continue;
            double tien = DS_PhieuNhapHang[i].getTongTien();
            if(tien < tienTu || tien > tienDen) continue;
            dsTam.them(DS_PhieuNhapHang[i]);
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
}
