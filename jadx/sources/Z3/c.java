package Z3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f19512q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f19513r;

    private c(InputStream inputStream, long j10) {
        super(inputStream);
        this.f19512q = j10;
    }

    private int a(int i10) throws IOException {
        if (i10 >= 0) {
            this.f19513r += i10;
            return i10;
        }
        if (this.f19512q - ((long) this.f19513r) <= 0) {
            return i10;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f19512q + ", but read: " + this.f19513r);
    }

    public static InputStream b(InputStream inputStream, long j10) {
        return new c(inputStream, j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f19512q - ((long) this.f19513r), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i10;
        i10 = super.read();
        a(i10 >= 0 ? 1 : -1);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        return a(super.read(bArr, i10, i11));
    }
}
