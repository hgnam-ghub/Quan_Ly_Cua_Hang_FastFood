package rangbuoc;

import java.io.IOException;

public interface IDanhSach {
    IDanhSach saoChep();
    int getSoLuong();
    void nhapTimKiem();
    void xuat();
    void luuFile() throws IOException;
    void docFile() throws IOException;
}
