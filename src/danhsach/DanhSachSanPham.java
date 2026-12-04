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
            while (viTriSanPham(maSPMoi = NhapChuan.docChuoiKhongRong("Nhap ma cho san pham")) != -1) 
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

    private boolean them(SanPham sanPham) {
        if(sanPham == null) return false;
        DS_SanPham = Arrays.copyOf(DS_SanPham, soLuong + 1);
        DS_SanPham[soLuong++] = sanPham.saoChep();
        return true;
    }

    public DanhSachSanPham timKiemTheoMa(String ma) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null || DS_SanPham[i].getMa() == null || ma == null) continue;
            if(DS_SanPham[i].getMa().equalsIgnoreCase(ma))
                ketQua.them(DS_SanPham[i]);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoTen(String ten) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null || DS_SanPham[i].getTen() == null || ten == null) continue;
            if(DS_SanPham[i].getTen().toLowerCase().contains(ten.toLowerCase()))
                ketQua.them(DS_SanPham[i]);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoDonVi(String donVi) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null || DS_SanPham[i].getDonVi() == null || donVi == null) continue;
            if(DS_SanPham[i].getDonVi().toLowerCase().contains(donVi.toLowerCase()))
                ketQua.them(DS_SanPham[i]);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoPhuongThucCheBien(String phuongThuc) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null || DS_SanPham[i].getPhuongThucCheBien() == null || phuongThuc == null) continue;
            if(DS_SanPham[i].getPhuongThucCheBien().toLowerCase().contains(phuongThuc.toLowerCase()))
                ketQua.them(DS_SanPham[i]);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoGia(double giaTu, double giaDen) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null) continue;
            if(DS_SanPham[i].getGia() >= giaTu && DS_SanPham[i].getGia() <= giaDen)
                ketQua.them(DS_SanPham[i]);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoSoLuong(int soLuongTu, int soLuongDen) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null) continue;
            if(DS_SanPham[i].getSoLuong() >= soLuongTu && DS_SanPham[i].getSoLuong() <= soLuongDen)
                ketQua.them(DS_SanPham[i]);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoLoai(int loai) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null) continue;
            if(loai == 1 && DS_SanPham[i] instanceof DoAn)
                ketQua.them(DS_SanPham[i]);
            else if(loai == 2 && DS_SanPham[i] instanceof DoUong)
                ketQua.them(DS_SanPham[i]);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoMucCay(int mucCay) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null || !(DS_SanPham[i] instanceof DoAn)) continue;
            DoAn doAn = (DoAn) DS_SanPham[i];
            if(doAn.getMucCay() == mucCay)
                ketQua.them(doAn);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoTheTich(double theTichTu, double theTichDen) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null || !(DS_SanPham[i] instanceof DoUong)) continue;
            DoUong doUong = (DoUong) DS_SanPham[i];
            if(doUong.getTheTich() >= theTichTu && doUong.getTheTich() <= theTichDen)
                ketQua.them(doUong);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    public DanhSachSanPham timKiemTheoGas(boolean coGas) {
        DanhSachSanPham ketQua = new DanhSachSanPham();
        for(int i = 0; i < soLuong; i++) {
            if(DS_SanPham[i] == null || !(DS_SanPham[i] instanceof DoUong)) continue;
            DoUong doUong = (DoUong) DS_SanPham[i];
            if(doUong.getGas() == coGas)
                ketQua.them(doUong);
        }
        return ketQua.soLuong == 0 ? null : ketQua;
    }

    @Override
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem san pham ****");
            System.out.println("1. Theo ma san pham");
            System.out.println("2. Theo ten san pham");
            System.out.println("3. Theo don vi");
            System.out.println("4. Theo phuong thuc che bien");
            System.out.println("5. Theo khoang gia ban");
            System.out.println("6. Theo khoang so luong");
            System.out.println("7. Theo loai san pham");
            System.out.println("8. Theo muc cay (do an)");
            System.out.println("9. Theo khoang the tich (do uong)");
            System.out.println("10. Theo gas (do uong)");
            System.out.println("0. Thoat");

            DanhSachSanPham ketQua;
            switch(NhapChuan.nhapLuaChonMenu()) {
                case 0 -> {return;}
                case 1 -> ketQua = timKiemTheoMa(NhapChuan.docChuoiKhongRong("Ma san pham can tim"));
                case 2 -> ketQua = timKiemTheoTen(NhapChuan.docChuoiKhongRong("Ten san pham can tim"));
                case 3 -> ketQua = timKiemTheoDonVi(NhapChuan.docChuoiKhongRong("Don vi can tim"));
                case 4 -> ketQua = timKiemTheoPhuongThucCheBien(NhapChuan.docChuoiKhongRong("Phuong thuc che bien can tim"));
                case 5 -> {
                    double giaTu = NhapChuan.docSoThucKhongAm("Gia ban tu");
                    double giaDen;
                    while((giaDen = NhapChuan.docSoThucKhongAm("Gia ban den")) < giaTu)
                        System.out.println(">> Gia den phai lon hon hoac bang gia tu");
                    ketQua = timKiemTheoGia(giaTu, giaDen);
                }
                case 6 -> {
                    int soLuongTu = NhapChuan.docSoNguyenKhongAm("So luong tu");
                    int soLuongDen;
                    while((soLuongDen = NhapChuan.docSoNguyenKhongAm("So luong den")) < soLuongTu)
                        System.out.println(">> So luong den phai lon hon hoac bang so luong tu");
                    ketQua = timKiemTheoSoLuong(soLuongTu, soLuongDen);
                }
                case 7 -> {
                    int loai;
                    do {
                        System.out.println("1. Do an");
                        System.out.println("2. Do uong");
                        loai = NhapChuan.nhapLuaChonMenu();
                        if(loai != 1 && loai != 2) System.out.println(">> Lua chon khong hop le");
                    } while(loai != 1 && loai != 2);
                    ketQua = timKiemTheoLoai(loai);
                }
                case 8 -> ketQua = timKiemTheoMucCay(NhapChuan.docSoNguyenKhongAm("Muc cay can tim"));
                case 9 -> {
                    double theTichTu = NhapChuan.docSoThucKhongAm("The tich tu");
                    double theTichDen;
                    while((theTichDen = NhapChuan.docSoThucKhongAm("The tich den")) < theTichTu)
                        System.out.println(">> The tich den phai lon hon hoac bang the tich tu");
                    ketQua = timKiemTheoTheTich(theTichTu, theTichDen);
                }
                case 10 -> ketQua = timKiemTheoGas(NhapChuan.docYesNo("San pham co gas", false));
                default -> {
                    System.out.println(">> Lua chon khong hop le");
                    continue;
                }
            }

            if(ketQua == null) {
                System.out.println(">> Khong tim thay san pham phu hop");
                NhapChuan.docChuoi("Enter de quay lai");
            } else ketQua.xuat();
        }
    }
}
