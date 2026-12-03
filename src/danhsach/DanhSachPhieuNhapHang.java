package danhsach;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

import mohinh.PhieuNhapHang;
import rangbuoc.IDSMoHinh;
import tienich.FormatBang;
import tienich.LuuTru;
import tienich.NhapChuan;
import tienich.QuanLyDanhSach;

public class DanhSachPhieuNhapHang implements IDSMoHinh {
    private PhieuNhapHang[] DS_PhieuNhapHang;
    private int soLuong;

    public DanhSachPhieuNhapHang() {
        soLuong = 0;
        DS_PhieuNhapHang = new PhieuNhapHang[soLuong];
    }
    public DanhSachPhieuNhapHang(DanhSachPhieuNhapHang ds_PNH) {
        soLuong = ds_PNH.soLuong;
        DS_PhieuNhapHang = new PhieuNhapHang[soLuong];
        for(int i = 0; i < soLuong; i++)
            DS_PhieuNhapHang[i] = ds_PNH.DS_PhieuNhapHang[i].saoChep();
    }
    @Override
    public DanhSachPhieuNhapHang saoChep() {return new DanhSachPhieuNhapHang(this);}
    @Override
    public int getSoLuong() {return soLuong;}
    public PhieuNhapHang docPhanTu(int index) {return DS_PhieuNhapHang[index].saoChep();}
    @Override
    public void xuat() {
        String[] tieuDeCot= new String[] {"Ma PNH", "Ma NV", "Ma NCC", "Ngay Tao Phieu", "Trang Thai", "Phuong Thuc Thanh Toan", "Tong Tien"};
        String[][] bangDuLieu = new String[soLuong + 1][];
        bangDuLieu[0] = tieuDeCot;
        for(int i = 0; i < soLuong; i++)
            bangDuLieu[i+1] = DS_PhieuNhapHang[i].xuatMangDuLieu();
        FormatBang.inBangDuLieu("Danh sach phieu nhap hang",bangDuLieu);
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
            for(int i = 0; i < soLuong; i++) { DS_PhieuNhapHang[i] = new PhieuNhapHang(); DS_PhieuNhapHang[i].docFile(dis);}
        dis.close();
    }
    private int timKiemViTriPhieuNhapHang(String maPNH) {
        for(int i = 0; i < soLuong; i++)
            if(DS_PhieuNhapHang[i].getMaPNH().equals(maPNH)) return i;
        return -1;
    }
    private boolean them(PhieuNhapHang pnh) {
        if(kiemTraMa(pnh.getMaPNH())) return false;
        if(soLuong == DS_PhieuNhapHang.length) DS_PhieuNhapHang = Arrays.copyOf(DS_PhieuNhapHang, soLuong+1);
        DS_PhieuNhapHang[soLuong++] = pnh.saoChep();
        return true;
    }
    // cac phuong thuc giao tiep ra ben ngoai
    public boolean kiemTraMa(String maPNH) {return timKiemViTriPhieuNhapHang(maPNH) != -1;}
    @Override
    public void nhapTimKiem() {
        System.out.println("**** Tim kiem phieu nhap hang ****");
        String maPNH = NhapChuan.docChuoi("Ma phieu nhap hang can tim");
        int viTriPNH = timKiemViTriPhieuNhapHang(maPNH);
        if(viTriPNH == -1)
            System.out.println("Khong tim thay phieu nhap hang nay");
        else {
            DanhSachPhieuNhapHang dsTam = new DanhSachPhieuNhapHang();
            dsTam.them((DS_PhieuNhapHang[viTriPNH]));
            dsTam.xuat();
        }
    }
    @Override
    // them, sua, xoa
    public void them() {
        System.out.println("****bat dau nhap danh sach phieu nhap hang****");
        int nhapThem = NhapChuan.docSoNguyenKhongAm("So luong phieu nhap hang muon them");
        if(DS_PhieuNhapHang.length < soLuong + nhapThem) DS_PhieuNhapHang = Arrays.copyOf(DS_PhieuNhapHang, soLuong + nhapThem);
        for(int i = 0; i < nhapThem; i++) {
            System.out.println("---------------------");
            System.out.printf("Nhap thong tin phieu nhap hang thu %d:\n", soLuong + 1);
            PhieuNhapHang pnhMoi = new PhieuNhapHang();
            while (kiemTraMa(pnhMoi.setMaPNH(NhapChuan.docChuoiKhongRong("Ma Phieu Nhap Hang")).getMaPNH()))
                System.out.println("Phieu nhap hang nay da ton tai");
            while (!QuanLyDanhSach.DS_NHANVIEN.kiemTraMa(pnhMoi.setMaNV(NhapChuan.docChuoiKhongRong("Ma Nhan vien")).getMaNV()))
                System.out.println("Khong tim thay nhan vien nay!!!");
            while (!QuanLyDanhSach.DS_NHACUNGCAP.kiemTraMa(pnhMoi.setMaNCC(NhapChuan.docChuoiKhongRong("Ma Nha Cung Cap")).getMaNCC()))
                System.out.println("Khong tim thay nha cung cap nay!!!");
            DS_PhieuNhapHang[soLuong++] = pnhMoi;
            pnhMoi.nhap();
            pnhMoi.setTongTien(QuanLyDanhSach.DS_CHITIETPHIEUNHAPHANG.nhapChiTiet(pnhMoi.getMaPNH()));
        }
        System.out.println("****Ket thuc nhap danh sach phieu nhap hang****");
        NhapChuan.docChuoi("Enter de quay lai");
    }
    @Override
    public void sua() {
        do {
            int viTri = timKiemViTriPhieuNhapHang(NhapChuan.docChuoiKhongRong("Nhap Ma phieu nhap hang muon sua"));
            if(viTri == -1) {System.out.println("khong ton tai ma phieu nhap hang nay!!!"); continue;}
            DS_PhieuNhapHang[viTri].nhap();
        } while (NhapChuan.docYesNo("Co muon nhap tiep hay khong", false));
    }
    @Override
    public void xoa() {
        do {
            int viTri = timKiemViTriPhieuNhapHang(NhapChuan.docChuoiKhongRong("Nhap Ma phieu nhap hang muon xoa"));
            if(viTri == -1) {System.out.println("khong ton tai ma phieu nhap hang nay!!!"); continue;}
            QuanLyDanhSach.DS_CHITIETPHIEUNHAPHANG.xoaPhieu(DS_PhieuNhapHang[viTri].getMaPNH());
            for(int i = viTri; i < soLuong - 1; i++)
                DS_PhieuNhapHang[i] = DS_PhieuNhapHang[i+1];
            DS_PhieuNhapHang[--soLuong]=null;
        } while (NhapChuan.docYesNo("Co muon xoa tiep hay khong", false));
    }
}
