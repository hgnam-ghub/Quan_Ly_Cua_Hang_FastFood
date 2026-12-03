package rangbuoc;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public interface IMoHinh {
    IMoHinh saoChep();
    void nhap();
    void xuat();
    String[] xuatMangDuLieu();
    void ghiFile(DataOutputStream dos) throws IOException;
    void docFile(DataInputStream dis) throws IOException;
}
