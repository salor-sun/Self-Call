package p075f3;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: f3.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C2408o extends InputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InputStream f35467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f35468r = 1073741824;

    public C2408o(InputStream inputStream) {
        this.f35467q = inputStream;
    }

    private final int a(int i10) {
        if (i10 == -1) {
            this.f35468r = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f35468r;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f35467q.close();
    }

    @Override // java.io.InputStream
    public int read() {
        return a(this.f35467q.read());
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        return this.f35467q.skip(j10);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return a(this.f35467q.read(bArr));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        return a(this.f35467q.read(bArr, i10, i11));
    }
}
