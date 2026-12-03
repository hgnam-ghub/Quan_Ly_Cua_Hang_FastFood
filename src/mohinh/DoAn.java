package mohinh;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

import tienich.NhapChuan;
public class DoAn extends SanPham {
    private int mucCay;
    public DoAn() {mucCay = 0;}

    public DoAn(String ma, String ten, String donVi, String phuongThucThanhToan, double giaBan, int soLuong, int mucCay) {
        super(ma, ten, donVi, phuongThucThanhToan, giaBan, soLuong);
        this.mucCay = mucCay;
    }
    public DoAn(DoAn doAn) {super(doAn);mucCay = doAn.mucCay;}

    @Override 
    public DoAn saoChep() {return new DoAn(this);}

    @Override 
    public void nhap() {
        super.nhap();
        setMucCay(NhapChuan.docSoNguyen("Muc do cay"));
    }

    @Override 
    public void xuat() {
        super.xuat();
        System.out.println("Muc Cay: " + mucCay);
    }

    @Override 
    public String[] xuatMangDuLieu() {
        String[] duLieuGoc = super.xuatMangDuLieu();
        int doDaiGoc = duLieuGoc.length;
        String[] mangDuLieu = Arrays.copyOf(duLieuGoc, doDaiGoc + 1);
        mangDuLieu[doDaiGoc] = String.valueOf(mucCay);
        return mangDuLieu;
    }

    @Override
    public void ghiFile(DataOutputStream dos) throws IOException {
        super.ghiFile(dos);
        dos.writeInt(mucCay);
    }

    @Override 
    public void docFile(DataInputStream dis) throws IOException {
        super.docFile(dis);
        mucCay = dis.readInt();
    }
    public int getMucCay(){return mucCay;}
    public void setMucCay(int mucCayMoi) {mucCay = mucCayMoi;}
}
