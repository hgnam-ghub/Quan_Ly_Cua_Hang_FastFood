package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;

import mohinh.HoaDon;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;
import tienich.QuanLyDanhSach;
import rangbuoc.IDSMoHinh;

public class DanhSachHoaDon implements IDSMoHinh {
    private HoaDon[] DS_HoaDon;
    private int soLuong;

    public DanhSachHoaDon () {
        soLuong = 0;
        DS_HoaDon = new HoaDon[soLuong];
    }
    public DanhSachHoaDon(DanhSachHoaDon ds_HD) {
        soLuong = ds_HD.soLuong;
        DS_HoaDon = new HoaDon[soLuong];
        for(int i = 0; i < soLuong; i++)
            DS_HoaDon[i] = ds_HD.DS_HoaDon[i].saoChep();  
    }
    @Override 
    public DanhSachHoaDon saoChep() {return new DanhSachHoaDon(this);}
    @Override 
    public int getSoLuong() { return soLuong; }
    public HoaDon docPhanTu(int index) {return DS_HoaDon[index].saoChep();}
    @Override
    public void xuat() {
        String[] tieuDeCot= new String[] {"Ma HD", "Ma NV", "Ma KH", "Ngay lap", "Phuong Thuc Thanh Toan", "Trang Thai", "Tong Tien"};
        String[][] bangDuLieu = new String[soLuong + 1][];
        bangDuLieu[0] = tieuDeCot;
        for(int i = 0; i < soLuong; i++)
            bangDuLieu[i+1] = DS_HoaDon[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("Danh sach hoa don",bangDuLieu);
        System.out.println("So luong: " + soLuong);
        NhapChuan.docChuoi("Enter de quay lai");
    }
    @Override
    public void luuFile() throws IOException{
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSHD));
            dos.writeInt(soLuong);
            for(int i = 0; i < soLuong; i++) DS_HoaDon[i].ghiFile(dos);
        dos.close();
    }
    @Override
    public void docFile() throws IOException{
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSHD));
            soLuong = dis.readInt();
            if(soLuong > DS_HoaDon.length) DS_HoaDon = new HoaDon[soLuong];
            for(int i = 0; i < soLuong; i++) { DS_HoaDon[i] = new HoaDon(); DS_HoaDon[i].docFile(dis);}
        dis.close();
    }
    private int timKiemViTriHoaDon(String maHD) {
        if(maHD == null) return -1;
        for(int i = 0; i < soLuong; i++)
            if(DS_HoaDon[i].getMaHD().equals(maHD)) return i;
        return -1;
    }
    private boolean them(HoaDon hd) {
        if(hd==null || kiemTraMa(hd.getMaHD())) return false;
        if(soLuong == DS_HoaDon.length) DS_HoaDon = Arrays.copyOf(DS_HoaDon, soLuong+1);
        DS_HoaDon[soLuong++] = hd.saoChep();
        return true;
    }
    public HoaDon timKiemMa(String maHD) {
        int viTri = timKiemViTriHoaDon(maHD);
        return viTri == -1?null:DS_HoaDon[viTri].saoChep();
    }
    public boolean kiemTraMa(String maHD) {
        for(int i = 0; i < soLuong; i++)
            if(DS_HoaDon[i].getMaHD().equals(maHD)) return true;
        return false;
    }
    @Override
    public void them() {
        System.out.println("==============================");
        int soLuongThem = NhapChuan.docSoNguyenKhongAm("So luong hoa don muon them");
        if(DS_HoaDon.length < soLuong + soLuongThem) DS_HoaDon = Arrays.copyOf(DS_HoaDon, soLuong + soLuongThem);
        for(int i = 0; i < soLuongThem; i++) {
            HoaDon hdMoi = new HoaDon();
            while (kiemTraMa(hdMoi.setMaHD(NhapChuan.docChuoiKhongRong("Ma Hoa Don")).getMaHD()))
                System.out.println("Hoa don nay da ton tai");
            while (!QuanLyDanhSach.DS_NHANVIEN.kiemTraMa(hdMoi.setMaNV(NhapChuan.docChuoiKhongRong("Ma Nhan vien")).getMaNV()))
                System.out.println("Khong tim thay nhan vien nay!!!");
            while (!QuanLyDanhSach.DS_KHACHHANG.kiemTraMa(hdMoi.setMaKH(NhapChuan.docChuoiKhongRong("Ma Khach hang")).getMaKH()))
                System.out.println("khong tim thay khach hang nay!!!");
            DS_HoaDon[soLuong++] = hdMoi;
            hdMoi.nhap();
            hdMoi.setTongTien(QuanLyDanhSach.DS_CHITIETHOADON.nhapChiTiet(hdMoi.getMaHD()));
            NhapChuan.docChuoi("Enter de quay lai");
        }
    }
     @Override
    public void sua() {
        do {
            int viTri = timKiemViTriHoaDon(NhapChuan.docChuoiKhongRong("Nhap Ma hoa don muon sua"));
            if(viTri == -1) {System.out.println("khong ton tai ma hoa don nay!!!"); continue;}
            DS_HoaDon[viTri].nhap();
        } while (NhapChuan.docYesNo("Co muon nhap tiep hay khong", false));
    }
    @Override
    public void xoa() {
        do {
            int viTri = timKiemViTriHoaDon(NhapChuan.docChuoiKhongRong("Nhap Ma hoa don muon xoa"));
            if(viTri == -1) {System.out.println("khong ton tai ma hoa don nay!!!"); continue;}
            QuanLyDanhSach.DS_CHITIETHOADON.xoaHoaDon(DS_HoaDon[viTri].getMaHD());
            for(int i = viTri; i < soLuong - 1; i++)
                DS_HoaDon[i] = DS_HoaDon[i+1];
            DS_HoaDon[--soLuong]=null;
        } while (NhapChuan.docYesNo("Co muon xoa tiep hay khong", false));
    }
    //tim kiem theo cac truong
    public DanhSachHoaDon timKiemTheoMaHD() {
        System.out.println("**** Tim kiem hoa don ****");
        String maHD=NhapChuan.docChuoiKhongRong("Ma hoa don can tim: ").trim();
        DanhSachHoaDon dsTam = new DanhSachHoaDon();
        for (int i = 0; i < soLuong; i++)
            if (DS_HoaDon[i] != null && DS_HoaDon[i].getMaHD()!=null && DS_HoaDon[i].getMaHD().equalsIgnoreCase(maHD)) 
                dsTam.them(DS_HoaDon[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachHoaDon timKiemTheoMaNV() {
        System.out.println("**** Tim kiem hoa don ****");
        String maNV=NhapChuan.docChuoiKhongRong("Ma nhan vien can tim: ").trim();
        DanhSachHoaDon dsTam = new DanhSachHoaDon();
        for (int i = 0; i < soLuong; i++)
            if (DS_HoaDon[i] != null && DS_HoaDon[i].getMaNV()!=null && DS_HoaDon[i].getMaNV().equalsIgnoreCase(maNV)) 
                dsTam.them(DS_HoaDon[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachHoaDon timKiemTheoMaKH() {
        System.out.println("**** Tim kiem hoa don ****");
        String maKH=NhapChuan.docChuoiKhongRong("Ma khach hang can tim: ").trim();
        DanhSachHoaDon dsTam = new DanhSachHoaDon();
        for (int i = 0; i < soLuong; i++)
            if (DS_HoaDon[i] != null && DS_HoaDon[i].getMaKH()!= null && DS_HoaDon[i].getMaKH().equalsIgnoreCase(maKH)) 
                dsTam.them(DS_HoaDon[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachHoaDon timKiemTheoNgayTaoDon() {
        System.out.println("**** Tim kiem hoa don ****");
        LocalDate ngay = NhapChuan.docNgay("Ngay tao don can tim");
        DanhSachHoaDon dsTam = new DanhSachHoaDon();
        for (int i = 0; i < soLuong; i++)
            if (DS_HoaDon[i] != null && ngay.equals(DS_HoaDon[i].getNgayTaoDon()))
                dsTam.them(DS_HoaDon[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachHoaDon timKiemTheoTrangThai() {
        System.out.println("**** Tim kiem hoa don ****");
        String trangThai = NhapChuan.docChuoiKhongRong("Trang thai can tim: ").trim();
        DanhSachHoaDon dsTam = new DanhSachHoaDon();
        for (int i = 0; i < soLuong; i++) 
            if (DS_HoaDon[i] != null && DS_HoaDon[i].getTrangThai() != null && DS_HoaDon[i].getTrangThai().equalsIgnoreCase(trangThai)) 
                dsTam.them(DS_HoaDon[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachHoaDon timKiemTheoPhuongThucThanhToan() {
        System.out.println("**** Tim kiem hoa don ****");
        String pttt = NhapChuan.docChuoiKhongRong("Phuong thuc thanh toan can tim: ").trim().toLowerCase();
        DanhSachHoaDon dsTam = new DanhSachHoaDon();
        for (int i = 0; i < soLuong; i++)
            if (DS_HoaDon[i] != null && DS_HoaDon[i].getPhuongThucThanhToan() != null && DS_HoaDon[i].getPhuongThucThanhToan().equalsIgnoreCase(pttt)) 
                dsTam.them(DS_HoaDon[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachHoaDon timKiemTheoTongTien() {
        System.out.println("**** Tim kiem hoa don ****");
        double minTien = NhapChuan.docSoThucKhongAm("Tong tien toi thieu");
        double maxTien = NhapChuan.docSoThucKhongAm("Tong tien toi da");
        if (maxTien < minTien) {
            System.out.println(">> Tong tien toi da phai lon hon hoac bang tong tien toi thieu!");
            return null;
        }
        DanhSachHoaDon dsTam = new DanhSachHoaDon();
        for (int i = 0; i < soLuong; i++)
            if (DS_HoaDon[i] != null) {
                double tien = DS_HoaDon[i].getTongTien();
                if (tien >= minTien && tien <= maxTien)
                    dsTam.them(DS_HoaDon[i]);
            }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    @Override
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem hoa don ****");
            System.out.println("1. Theo ma hoa don");
            System.out.println("2. Theo ma nhan vien");
            System.out.println("3. Theo ma khach hang");
            System.out.println("4. Theo ngay tao don");
            System.out.println("5. Theo trang thai");
            System.out.println("6. Theo phuong thuc thanh toan");
            System.out.println("7. Theo khoang tong tien");
            System.out.println("0. Thoat");
            int chon = NhapChuan.nhapLuaChonMenu();
            if(chon == 0) return;
            DanhSachHoaDon dsKq;
            switch(chon) {
                case 1 -> dsKq = timKiemTheoMaHD();
                case 2 -> dsKq = timKiemTheoMaNV();
                case 3 -> dsKq = timKiemTheoMaKH();
                case 4 -> dsKq = timKiemTheoNgayTaoDon();
                case 5 -> dsKq = timKiemTheoTrangThai();
                case 6 -> dsKq = timKiemTheoPhuongThucThanhToan();
                case 7 -> dsKq = timKiemTheoTongTien();
                default -> {
                    System.out.println(">> Lua chon khong hop le!");
                    continue;
                }
            }
            if(dsKq == null) {
                System.out.println(">> Khong tim thay hoa don phu hop!");
                NhapChuan.docChuoi("Enter de quay lai");
            } else dsKq.xuat();
        }
    }
}
