package p174m4;

import java.io.IOException;
import java.io.InputStream;
import p132j4.k;
import p146k4.a;
import p188n4.h;

/* JADX INFO: loaded from: classes.dex */
public class g extends InputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InputStream f39312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final byte[] f39313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final h f39314s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f39315t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f39316u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f39317v = false;

    public g(InputStream inputStream, byte[] bArr, h hVar) {
        this.f39312q = (InputStream) k.g(inputStream);
        this.f39313r = (byte[]) k.g(bArr);
        this.f39314s = (h) k.g(hVar);
    }

    private boolean a() throws IOException {
        if (this.f39316u < this.f39315t) {
            return true;
        }
        int i10 = this.f39312q.read(this.f39313r);
        if (i10 <= 0) {
            return false;
        }
        this.f39315t = i10;
        this.f39316u = 0;
        return true;
    }

    private void b() throws IOException {
        if (this.f39317v) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        k.i(this.f39316u <= this.f39315t);
        b();
        return (this.f39315t - this.f39316u) + this.f39312q.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f39317v) {
            return;
        }
        this.f39317v = true;
        this.f39314s.a(this.f39313r);
        super.close();
    }

    protected void finalize() throws Throwable {
        if (!this.f39317v) {
            a.m("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        k.i(this.f39316u <= this.f39315t);
        b();
        if (!a()) {
            return -1;
        }
        byte[] bArr = this.f39313r;
        int i10 = this.f39316u;
        this.f39316u = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        k.i(this.f39316u <= this.f39315t);
        b();
        int i10 = this.f39315t;
        int i11 = this.f39316u;
        long j11 = i10 - i11;
        if (j11 >= j10) {
            this.f39316u = (int) (((long) i11) + j10);
            return j10;
        }
        this.f39316u = i10;
        return j11 + this.f39312q.skip(j10 - j11);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        k.i(this.f39316u <= this.f39315t);
        b();
        if (!a()) {
            return -1;
        }
        int iMin = Math.min(this.f39315t - this.f39316u, i11);
        System.arraycopy(this.f39313r, this.f39316u, bArr, i10, iMin);
        this.f39316u += iMin;
        return iMin;
    }
}
