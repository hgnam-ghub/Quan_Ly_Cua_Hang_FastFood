package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;

import mohinh.KhachHang;
import rangbuoc.IDSMoHinh;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;
public class DanhSachKhachHang implements IDSMoHinh {
    private KhachHang[] DS_KhachHang;
    private int soLuong;
    public DanhSachKhachHang() {
        soLuong = 0;
        DS_KhachHang = new KhachHang[soLuong];
    }
    public DanhSachKhachHang(DanhSachKhachHang DS_KH) {
        soLuong = DS_KH.soLuong;
        DS_KhachHang = new KhachHang[soLuong];
        for (int i = 0; i < soLuong; i++)
            DS_KhachHang[i] = DS_KH.DS_KhachHang[i].saoChep();
    }
    @Override 
    public DanhSachKhachHang saoChep() { return new DanhSachKhachHang(this); }
    @Override 
    public int getSoLuong() { return soLuong; }
    public KhachHang docPhanTu(int index) { return DS_KhachHang[index].saoChep(); }
    @Override
    public void xuat() {
        String[] tieuDeCot= new String[] {"Ma KH", "Ho", "Ten", "So dien thoai", "Ngay sinh", "Tong tien da mua"};
        String[][] bangDuLieu = new String[soLuong + 1][];
        bangDuLieu[0] = tieuDeCot;
        for(int i = 0; i < soLuong; i++)
            bangDuLieu[i+1] = DS_KhachHang[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("Danh sach khach hang",bangDuLieu);
        System.out.println("So luong: " + soLuong);
        NhapChuan.docChuoi("Enter de quay lai");
    }
    @Override
    public void luuFile() throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream(LuuTru.FILEDSKH));
        dos.writeInt(soLuong);
        for (int i = 0; i < soLuong; i++) 
            DS_KhachHang[i].ghiFile(dos);
        dos.close();
    }
    @Override
    public void docFile() throws IOException {
        int i = 0;
        DataInputStream dis = new DataInputStream(new FileInputStream(LuuTru.FILEDSKH));
        soLuong = dis.readInt();
        if (DS_KhachHang.length < soLuong) DS_KhachHang = new KhachHang[soLuong];
        for (i = 0; i < soLuong; i++) {
            DS_KhachHang[i] = new KhachHang();
            DS_KhachHang[i].docFile(dis);
        }
        dis.close();
    }
    // phuong thuc noi bo, dung de tao chuoi xu ly cho gon
    private int timKiemViTriKhachHang(String ma) {
        if (ma == null) return -1;
        for (int i = 0; i < soLuong; i++)
            if (DS_KhachHang[i].getMa().equals(ma)) return i;
        return -1;
    }
    private boolean them(KhachHang kh) {
        if (kh==null || kiemTraMa(kh.getMa())) return false;
        if (soLuong == DS_KhachHang.length) DS_KhachHang = Arrays.copyOf(DS_KhachHang, soLuong+1);
        DS_KhachHang[soLuong++] = kh.saoChep();
        return true;
    }
    // cac phuong thuc giao tiep ra ben ngoai
    public boolean kiemTraMa(String ma) { return timKiemViTriKhachHang(ma) != -1; }
    @Override 
    // them, sua, xoa
    public void them() {
        System.out.println("****bat dau nhap danh sach khach hang****");
        int nhapThem = NhapChuan.docSoNguyenKhongAm("So luong khach hang muon them");
        if(DS_KhachHang.length < soLuong + nhapThem)    DS_KhachHang = Arrays.copyOf(DS_KhachHang, soLuong + nhapThem);
        for (int i = 0; i < nhapThem; i++) {
            System.out.println("---------------------");
            System.out.printf("Nhap thong tin khach hang thu %d:\n", soLuong + 1);
            KhachHang khMoi = new KhachHang();
            while (kiemTraMa(khMoi.setMa(NhapChuan.docChuoiKhongRong("Ma Khach hang")).getMa()))
                System.out.println("Khach hang nay da ton tai");
            khMoi.nhap();
            them(khMoi);
        }
        System.out.println("****Ket thuc nhap danh sach khach hang****");
        NhapChuan.docChuoi("Enter de quay lai");
    }
    @Override 
    public void sua() {
        do {
            int viTri = timKiemViTriKhachHang(NhapChuan.docChuoiKhongRong("Nhap ma KH muon sua"));
            if(viTri == -1) {System.out.println("khong ton tai ma kh nay!!!"); continue;}
            DS_KhachHang[viTri].nhap();
        } while (NhapChuan.docYesNo("Co muon nhap tiep hay khong", false));
    }
    @Override 
    public void xoa() {
        do {
            int viTri = timKiemViTriKhachHang(NhapChuan.docChuoiKhongRong("Nhap ma KH muon xoa"));
            if(viTri == -1) {System.out.println("khong ton tai ma kh nay!!!"); continue;}
            for(int i = viTri; i < soLuong - 1; i++)
                DS_KhachHang[i] = DS_KhachHang[i + 1];
            DS_KhachHang[--soLuong] = null;
        } while (NhapChuan.docYesNo("Co muon xoa tiep hay khong", false));
    }
    //tim kiem theo cac truong
    public DanhSachKhachHang timKiemTheoMa(){
        System.out.println("**** Tim kiem khach hang **** ");
        String maKH=NhapChuan.docChuoiKhongRong("Ma khach hang can tim: ").trim();
        DanhSachKhachHang dsTam=new DanhSachKhachHang();
        for(int i=0;i<soLuong;i++)
            if(DS_KhachHang[i]!=null && DS_KhachHang[i].getMa()!=null && DS_KhachHang[i].getMa().equalsIgnoreCase(maKH))
                dsTam.them(DS_KhachHang[i]);
        return (dsTam.soLuong == 0) ? null:dsTam;
    }
    public DanhSachKhachHang timKiemTheoTen(){
        System.out.println("**** Tim kiem khach hang **** ");
        String tenKH=NhapChuan.docChuoiKhongRong("Ten khach hang can tim: ").trim().toLowerCase();
        DanhSachKhachHang dsTam=new DanhSachKhachHang();
        for(int i=0;i<soLuong;i++)
            if(DS_KhachHang[i]!=null && DS_KhachHang[i].getTen()!=null && DS_KhachHang[i].getTen().trim().equalsIgnoreCase(tenKH))
                dsTam.them(DS_KhachHang[i]);
        return (dsTam.soLuong == 0) ? null:dsTam;
    }
    public DanhSachKhachHang timKiemTheoHo(){
        System.out.println("**** Tim kiem khach hang **** ");
        String hoKH=NhapChuan.docChuoiKhongRong("Ho khach hang can tim: ").trim().toLowerCase();
        DanhSachKhachHang dsTam=new DanhSachKhachHang();
        for(int i=0;i<soLuong;i++)
            if(DS_KhachHang[i]!=null && DS_KhachHang[i].getHo()!=null && DS_KhachHang[i].getHo().trim().equalsIgnoreCase(hoKH))
                dsTam.them(DS_KhachHang[i]);
        return (dsTam.soLuong == 0) ? null:dsTam;
    }
    public DanhSachKhachHang timKiemTheoSoDienThoai() {
        System.out.println("**** Tim kiem khach hang****");
        String sdt = NhapChuan.docChuoiKhongRong("So dien thoai can tim").trim();
        DanhSachKhachHang dsTam = new DanhSachKhachHang();
        for (int i = 0; i < soLuong; i++) 
            if (DS_KhachHang[i] != null && DS_KhachHang[i].getSoDienThoai() != null && DS_KhachHang[i].getSoDienThoai().equalsIgnoreCase(sdt)) 
                dsTam.them(DS_KhachHang[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachKhachHang timKiemTheoNgaySinh() {
        System.out.println("**** Tim kiem khach hang ****");
        LocalDate ngaySinh = NhapChuan.docNgay("Ngay sinh can tim");
        DanhSachKhachHang dsTam = new DanhSachKhachHang();
        for (int i = 0; i < soLuong; i++)
            if (DS_KhachHang[i] != null && ngaySinh.equals(DS_KhachHang[i].getNgaySinh()))
                dsTam.them(DS_KhachHang[i]);
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    public DanhSachKhachHang timKiemTheoTongTien() {
        System.out.println("**** Tim kiem khach hang theo khoang tong tien da mua ****");
        double minTien = NhapChuan.docSoThucKhongAm("Tong tien toi thieu");
        double maxTien = NhapChuan.docSoThucKhongAm("Tong tien toi da");
        if (maxTien < minTien) {
            System.out.println(">> Tong tien toi da phai lon hon hoac bang tong tien toi thieu!");
            return null;
        }
        DanhSachKhachHang dsTam = new DanhSachKhachHang();
        for (int i = 0; i < soLuong; i++) {
            if (DS_KhachHang[i] != null) {
                double tien = DS_KhachHang[i].getTongSoTienMua();
                if (tien >= minTien && tien <= maxTien) 
                    dsTam.them(DS_KhachHang[i]);
            }
        }
        return (dsTam.soLuong == 0) ? null : dsTam;
    }
    @Override
    public void nhapTimKiem() {
        while(true) {
            System.out.println("**** Tim kiem khach hang ****");
            System.out.println("1. Theo ma khach hang");
            System.out.println("2. Theo ho");
            System.out.println("3. Theo ten");
            System.out.println("4. Theo so dien thoai");
            System.out.println("5. Theo ngay sinh");
            System.out.println("6. Theo khoang tong tien da mua");
            System.out.println("0. Thoat");
            int chon = NhapChuan.nhapLuaChonMenu();
            if(chon == 0) return;
            DanhSachKhachHang dsKq;
            switch(chon) {
                case 1 -> dsKq = timKiemTheoMa();
                case 2 -> dsKq = timKiemTheoHo();
                case 3 -> dsKq = timKiemTheoTen();
                case 4 -> dsKq = timKiemTheoSoDienThoai();
                case 5 -> dsKq = timKiemTheoNgaySinh();
                case 6 -> dsKq = timKiemTheoTongTien();
                default -> {
                    System.out.println(">> Lua chon khong hop le!");
                    continue;
                }
            }
            if(dsKq == null) {
                System.out.println(">> Khong tim thay khach hang phu hop!");
                NhapChuan.docChuoi("Enter de quay lai");
            } else dsKq.xuat();
        }
    }
}

