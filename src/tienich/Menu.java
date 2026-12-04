package tienich;

import rangbuoc.iDSChiTiet;
import rangbuoc.IDSMoHinh;

public class Menu {
    private Menu(){}
    public static String[] THONGBAOMENU= new String[] {
        "[THONG BAO] Tinh nang chua update !!!\n",
        "[THONG BAO] Lua chon khong hop le !!!\n"
    };
    private static String thongBaoMenu = null;
    public  static void clearScreen() {System.out.print("\033[H\033[2J\033[3J");}

    // hien thi giao dien cac lua chon
    private static int menuLuaChon(String tieuDeMenu,String[] menuListNgang) {
        String[][] menuListDoc = new String[menuListNgang.length][];
        for(int i = 0; i < menuListDoc.length; i++) {(menuListDoc[i] = new String[1])[0] = menuListNgang[i];}
        FormatBang.inBangDuLieu(tieuDeMenu,menuListDoc, false);

        if(thongBaoMenu != null){System.out.print(thongBaoMenu);thongBaoMenu = null;}

        int luaChon = NhapChuan.nhapLuaChonMenu();
        clearScreen();
        return luaChon;
    }

    public static void run() {
        // chay man hinh ung dung
        clearScreen();
        QuanLyDanhSach.taiDuLieuDanhSach();
        while(true) {
            String [] menuList = new String[]{"1. San Pham","2. Nhan Vien","3. Khach Hang","4. Hoa Don","5. Nguyen Lieu","6. Nha Cung Cap", "7. Phieu Nhap Hang", "8. Thong Ke Danh Sach", "0. Thoat"};
            int luaChon = menuLuaChon("MENU", menuList);
            if(luaChon == 0) break;
            if(luaChon >= 1 && luaChon <= 7) {
                iDSChiTiet chiTiet = null;
                String tieuDe = "Danh Sach";
                if(luaChon == 4) {
                    tieuDe = "QUAN LY HOA DON";
                    chiTiet = QuanLyDanhSach.DS_CHITIETHOADON;
                } else if(luaChon == 7) {
                    tieuDe = "QUAN LY PHIEU NHAP HANG";
                    chiTiet = QuanLyDanhSach.DS_CHITIETPHIEUNHAPHANG;
                }
                menuDanhSach(QuanLyDanhSach.DANHSACH[luaChon-1], tieuDe, chiTiet);
            }
            else if(luaChon == 8) menuThongKe();
            else thongBaoMenu = THONGBAOMENU[1];
        }
        // dong man hinh ung dung
        QuanLyDanhSach.ghiDuLieuDanhSach();
    }
    public static void menuDanhSach(IDSMoHinh DSLamViec) {
        menuDanhSach(DSLamViec, "Danh Sach", null);
    }
    public static void menuDanhSach(IDSMoHinh DSLamViec, String tieuDe, iDSChiTiet chiTiet) {
        menuLoop:
        while(true) {
            String[] menuList = chiTiet == null
                ? new String[]{"1. Xem Danh Sach", "2. Them", "3. Sua", "4. Xoa", "5. Tim Kiem", "0. Thoat"}
                : new String[]{"1. Xem Danh Sach", "2. Them", "3. Sua", "4. Xoa", "5. Tim Kiem", "6. Chi Tiet", "0. Thoat"};
            switch (menuLuaChon(tieuDe, menuList)) {
                case 0 -> {break menuLoop;}
                case 1 -> DSLamViec.xuat();
                case 2 -> DSLamViec.them();
                case 3 -> DSLamViec.sua();
                case 4 -> DSLamViec.xoa();
                case 5 -> DSLamViec.nhapTimKiem();
                case 6 -> {
                    if(chiTiet != null) menuChiTiet(chiTiet);
                    else thongBaoMenu = THONGBAOMENU[1];
                }
                default -> {thongBaoMenu = THONGBAOMENU[1]; continue menuLoop;}
            };
            clearScreen();
        }
    }

    public static void menuChiTiet(iDSChiTiet ctds) {
        menuLoop:
        while(true) {
            String[] menuList = new String[]{"1. Xem Danh Sach", "2. tim kiem", "0. Thoat"};
            switch (menuLuaChon("Danh Sach", menuList)) {
                case 0 -> {break menuLoop;}
                case 1 -> ctds.xuat();
                case 2 -> ctds.nhapTimKiem();
                default -> {thongBaoMenu = THONGBAOMENU[1]; continue menuLoop;}
            };
            clearScreen();
        }
    }
    public static void menuThongKe() {
        menuLoop:
        while (true) {
            String[] menuList = new String[] {
                "1. Tong Tien Hoa Don (ngay/Thang)",
                "2. Tong Tien Hoa Don (Quy|Thang/Nam)",
                "3. Tong Tien Hoa Don Cua Nhan Vien (Quy|Nam)",
                "4. Tong Tien Hoa Don Cua Khach Hang (Quy|Nam)",
                "5. Tong Tien Hoa Don Theo San Pham (Quy|Nam)",
                "0. Thoat"
            };
            switch (menuLuaChon("Thong Ke", menuList)) {
                case 0 -> {break menuLoop;}
                case 1 -> QuanLyDanhSach.tongTienHoaDonTheoNgay();
                case 2 -> QuanLyDanhSach.thongKeTienHoaDonTheoQuy();
                case 3 -> QuanLyDanhSach.inBangThongKeTienHoaDonTheoNam(0);
                case 4 -> QuanLyDanhSach.inBangThongKeTienHoaDonTheoNam(1);
                case 5 -> QuanLyDanhSach.inBangThongKeTienHoaDonTheoNam(2);
                default -> {thongBaoMenu = THONGBAOMENU[0];}
            }
            clearScreen();
        }
    }
}

