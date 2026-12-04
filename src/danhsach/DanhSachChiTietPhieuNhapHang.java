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
import rangbuoc.IDanhSach;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;
import tienich.QuanLyDanhSach;

public class DanhSachChiTietPhieuNhapHang implements iDSChiTiet{
    private ChiTietPhieuNhapHang[] DS_ChiTietPhieuNhapHang;
    private int soLuong;

    public DanhSachChiTietPhieuNhapHang() {
        soLuong = 0; 
        DS_ChiTietPhieuNhapHang = new ChiTietPhieuNhapHang[0];
    }

    public DanhSachChiTietPhieuNhapHang(DanhSachChiTietPhieuNhapHang ds_ctpnh) {
        soLuong = ds_ctpnh.soLuong;
        if(soLuong > DS_ChiTietPhieuNhapHang.length) DS_ChiTietPhieuNhapHang = new ChiTietPhieuNhapHang[soLuong];
        for(int i = 0; i < soLuong; i++) 
            DS_ChiTietPhieuNhapHang[i] = ds_ctpnh.DS_ChiTietPhieuNhapHang[i];
    }

    @Override
    public IDanhSach saoChep() {return new DanhSachChiTietPhieuNhapHang(this);}

    @Override
    public int getSoLuong() {return soLuong;}

    @Override
    public double nhapChiTiet(String maPNH){
        if(!QuanLyDanhSach.DS_PHIEUNHAPHANG.kiemTraMa(maPNH)) return -1;
        double tongTien = 0;
        int soLuongThem = NhapChuan.docSoNguyenKhongAm("Nhap so luong chi tiet phieu muon them");
        if(DS_ChiTietPhieuNhapHang.length < soLuong + soLuongThem) DS_ChiTietPhieuNhapHang = Arrays.copyOf(DS_ChiTietPhieuNhapHang, soLuong + soLuongThem);
        for(int i = 0; i < soLuongThem; i++) {
            ChiTietPhieuNhapHang ctpnhMoi = new ChiTietPhieuNhapHang();
            ctpnhMoi.setMaPNH(maPNH);
            while(true) {
                while (!QuanLyDanhSach.DS_NGUYENLIEU.kiemTraMa(ctpnhMoi.setMaNL(NhapChuan.docChuoiKhongRong("Ma nguyen Lieu")).getMaNL()))
                    System.out.println("Ma Nguyen Lieu khong ton tai");
                if(kiemTraMa(ctpnhMoi.getMaPNH(), ctpnhMoi.getMaNL())) System.out.println("Da Ton Tai Chi Tiet Phieu Nhap Hang Nay!!!");
                else break;
            }
            DS_ChiTietPhieuNhapHang[soLuong++] = ctpnhMoi;
            NguyenLieu nl = QuanLyDanhSach.DS_NGUYENLIEU.timKiemMa(ctpnhMoi.getMaNL());
            ctpnhMoi.nhap();
            ctpnhMoi.setDonGiaNhap(nl.getDonGia());
            tongTien += ctpnhMoi.setThanhTien(ctpnhMoi.getDonGiaNhap() * ctpnhMoi.getSoLuong()).getThanhTien();
            QuanLyDanhSach.DS_NGUYENLIEU.capNhatSoLuong(maPNH, nl.getSoLuong() + ctpnhMoi.getSoLuong());
        }
        return tongTien;
    }
    
//    @Override
//    public void nhapTimKiem() {
//        System.out.println("**** Tim kiem chi tiet hoa don (Nhap it nhat 1 ma de tim) ****");
//        DanhSachChiTietPhieuNhapHang dsKq = timKiemNhieuMa(NhapChuan.docChuoi("Ma phieu nhap"), NhapChuan.docChuoi("Ma nguyen lieu"));
//        if(dsKq == null) System.out.println(">> khong tim thay");
//        else dsKq.xuat();
//    }
    @Override
    public void luuFile() throws IOException{
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSCTPNH));
        dos.writeInt(soLuong);
        for(int i = 0; i < soLuong; i++) DS_ChiTietPhieuNhapHang[i].ghiFile(dos);
        dos.close();
    }
    @Override
    public void docFile() throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSCTPNH));
        soLuong = dis.readInt();
        if(soLuong > DS_ChiTietPhieuNhapHang.length) DS_ChiTietPhieuNhapHang = new ChiTietPhieuNhapHang[soLuong];
        for(int i = 0; i < soLuong; i++) {DS_ChiTietPhieuNhapHang[i] = new ChiTietPhieuNhapHang(); DS_ChiTietPhieuNhapHang[i].docFile(dis);}
        dis.close();
    }

    public void xoaPhieu(String maPNH){
        int doLech = 0;
        for(int i = 0; i < soLuong - doLech;i++){
            while(i + doLech < soLuong && DS_ChiTietPhieuNhapHang[i + doLech].getMaPNH().equals(maPNH)) doLech++;
            DS_ChiTietPhieuNhapHang[i] =  (i+doLech<soLuong)?DS_ChiTietPhieuNhapHang[i + doLech]:null;
        }
        soLuong-=doLech;
    }

    public DanhSachChiTietPhieuNhapHang timKiemMaPNH(String maPNH) {
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for(int i = 0; i < soLuong; i++) {
            if(DS_ChiTietPhieuNhapHang[i] == null || DS_ChiTietPhieuNhapHang[i].getMaPNH() == null || maPNH == null) continue;
            if(DS_ChiTietPhieuNhapHang[i].getMaPNH().equals(maPNH))
                dsTam.them(DS_ChiTietPhieuNhapHang[i].saoChep());
        }
        return dsTam.soLuong == 0 ? null : dsTam;
    }

    public DanhSachChiTietPhieuNhapHang timKiemMaNL(String maNL) {
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for(int i = 0; i < soLuong; i++) {
            if(DS_ChiTietPhieuNhapHang[i] == null || DS_ChiTietPhieuNhapHang[i].getMaNL() == null || maNL == null) continue;
            if(DS_ChiTietPhieuNhapHang[i].getMaNL().equals(maNL))
                dsTam.them(DS_ChiTietPhieuNhapHang[i].saoChep());
        }
        return dsTam.soLuong == 0 ? null : dsTam;
    }
    public boolean kiemTraMa(String maPNH, String maNL) {
        for(int i = 0; i < soLuong; i++) 
            if(DS_ChiTietPhieuNhapHang[i].getMaPNH().equals(maPNH) && DS_ChiTietPhieuNhapHang[i].getMaNL().equals(maNL)) return true;
        return false;
    }

    private ChiTietPhieuNhapHang them(ChiTietPhieuNhapHang ctpnh) {
        if(kiemTraMa(ctpnh.getMaPNH(), ctpnh.getMaNL())) return null;
        if(soLuong == DS_ChiTietPhieuNhapHang.length) DS_ChiTietPhieuNhapHang = Arrays.copyOf(DS_ChiTietPhieuNhapHang, ++soLuong);
        else soLuong++;
        return DS_ChiTietPhieuNhapHang[soLuong-1] = ctpnh;
    }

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

    public DanhSachChiTietPhieuNhapHang timKiemNhieuMa(String maPNH, String maNCC) {
        boolean timTheoPhieu = maPNH != null && !maPNH.isEmpty();
        boolean timTheoNguyenLieu = maNCC != null && !maNCC.isEmpty();
        if(!timTheoPhieu && !timTheoNguyenLieu) return null;
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for(int i = 0; i < soLuong; i++) {
            ChiTietPhieuNhapHang cthd = DS_ChiTietPhieuNhapHang[i];
            if(cthd == null) continue;
            if(timTheoPhieu && (cthd.getMaPNH() == null || !cthd.getMaPNH().equals(maPNH))) continue;
            if(timTheoNguyenLieu && (cthd.getMaNL() == null || !cthd.getMaNL().equals(maNCC))) continue;
            dsTam.them(cthd.saoChep());
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    
    // ======================================================
    // PHAN THEM MOI (khong sua code cu)
    // ======================================================
    // menu tim kiem theo tung truong cua chi tiet phieu nhap hang (nhapTimKiem() o tren se goi ham nay)
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem chi tiet phieu nhap hang ****");
            System.out.println("1. Tim theo ma phieu nhap");
            System.out.println("2. Tim theo ma nguyen lieu");
            System.out.println("3. Tim theo khoang don gia nhap");
            System.out.println("4. Tim theo khoang thanh tien");
            System.out.println("5. Tim theo khoang so luong");
            System.out.println("0. Thoat");
            int luaChon = NhapChuan.nhapLuaChonMenu();
            if(luaChon == 0) return;
            if(luaChon < 1 || luaChon > 5) {
                System.out.println(">> Lua chon khong hop le");
                continue;
            }
            DanhSachChiTietPhieuNhapHang ketQua = null;
            switch(luaChon) {
                case 1 -> ketQua = timKiemTheoMaPNH(NhapChuan.docChuoiKhongRong("Ma phieu nhap can tim"));
                case 2 -> ketQua = timKiemTheoMaNL(NhapChuan.docChuoiKhongRong("Ma nguyen lieu can tim"));
                case 3 -> {
                    double giaTu = NhapChuan.docSoThucKhongAm("Don gia nhap tu");
                    double giaDen;
                    while((giaDen = NhapChuan.docSoThucKhongAm("Don gia nhap den")) < giaTu)
                        System.out.println(">> Gia den phai lon hon hoac bang gia tu");
                    ketQua = timKiemTheoDonGiaNhap(giaTu, giaDen);
                }
                case 4 -> {
                    double tienTu = NhapChuan.docSoThucKhongAm("Thanh tien tu");
                    double tienDen;
                    while((tienDen = NhapChuan.docSoThucKhongAm("Thanh tien den")) < tienTu)
                        System.out.println(">> Tien den phai lon hon hoac bang tien tu");
                    ketQua = timKiemTheoThanhTien(tienTu, tienDen);
                }
                case 5 -> {
                    int slTu = NhapChuan.docSoNguyenKhongAm("So luong tu");
                    int slDen;
                    while((slDen = NhapChuan.docSoNguyenKhongAm("So luong den")) < slTu)
                        System.out.println(">> So luong den phai lon hon hoac bang so luong tu");
                    ketQua = timKiemTheoSoLuong(slTu, slDen);
                }
            }
            if(ketQua == null) {
                System.out.println(">> Khong tim thay chi tiet phieu nhap hang nao");
                NhapChuan.docChuoi("Enter de quay lai");
            } else ketQua.xuat();
        }
    }

    // tra ve ban sao cua chi tiet o vi tri index (giong truyVanViTri cua DanhSachChiTietHoaDon)
    public ChiTietPhieuNhapHang truyVanViTri(int index) {return DS_ChiTietPhieuNhapHang[index].saoChep();}

    // tim vi tri chi tiet theo ma phieu + ma nguyen lieu, khong co thi tra ve -1 (giong viTriCTHD)
    public int viTriCTPNH(String maPNH, String maNL) {
        for(int i = 0; i < soLuong; i++)
            if(DS_ChiTietPhieuNhapHang[i].getMaPNH().equals(maPNH) && DS_ChiTietPhieuNhapHang[i].getMaNL().equals(maNL)) return i;
        return -1;
    }

    // tim theo ma phieu nhap (khong phan biet hoa thuong), khong co ket qua thi tra ve null
    public DanhSachChiTietPhieuNhapHang timKiemTheoMaPNH(String maPNH) {
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for(int i = 0; i < soLuong; i++)
            if(DS_ChiTietPhieuNhapHang[i] != null && DS_ChiTietPhieuNhapHang[i].getMaPNH().equalsIgnoreCase(maPNH))
                dsTam.them(DS_ChiTietPhieuNhapHang[i].saoChep());
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    // tim theo ma nguyen lieu (khong phan biet hoa thuong), khong co ket qua thi tra ve null
    public DanhSachChiTietPhieuNhapHang timKiemTheoMaNL(String maNL) {
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for(int i = 0; i < soLuong; i++)
            if(DS_ChiTietPhieuNhapHang[i] != null && DS_ChiTietPhieuNhapHang[i].getMaNL().equalsIgnoreCase(maNL))
                dsTam.them(DS_ChiTietPhieuNhapHang[i].saoChep());
        return (dsTam.soLuong == 0) ? null : dsTam;
    }

    // tim theo khoang don gia nhap, khong co ket qua thi tra ve null
    public DanhSachChiTietPhieuNhapHang timKiemTheoDonGiaNhap(double giaTu, double giaDen) {
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for(int i = 0; i < soLuong; i++) {
            if(DS_ChiTietPhieuNhapHang[i] == null) continue;
            double gia = DS_ChiTietPhieuNhapHang[i].getDonGiaNhap();
            if(gia < giaTu || gia > giaDen) continue;
            dsTam.them(DS_ChiTietPhieuNhapHang[i].saoChep());
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    // tim theo khoang thanh tien, khong co ket qua thi tra ve null
    public DanhSachChiTietPhieuNhapHang timKiemTheoThanhTien(double tienTu, double tienDen) {
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for(int i = 0; i < soLuong; i++) {
            if(DS_ChiTietPhieuNhapHang[i] == null) continue;
            double tien = DS_ChiTietPhieuNhapHang[i].getThanhTien();
            if(tien < tienTu || tien > tienDen) continue;
            dsTam.them(DS_ChiTietPhieuNhapHang[i].saoChep());
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    // tim theo khoang so luong, khong co ket qua thi tra ve null
    public DanhSachChiTietPhieuNhapHang timKiemTheoSoLuong(int slTu, int slDen) {
        DanhSachChiTietPhieuNhapHang dsTam = new DanhSachChiTietPhieuNhapHang();
        for(int i = 0; i < soLuong; i++) {
            if(DS_ChiTietPhieuNhapHang[i] == null) continue;
            int sl = DS_ChiTietPhieuNhapHang[i].getSoLuong();
            if(sl < slTu || sl > slDen) continue;
            dsTam.them(DS_ChiTietPhieuNhapHang[i].saoChep());
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
}
    
