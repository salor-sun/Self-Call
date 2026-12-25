package I1;

import G1.AbstractC0879a;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class l extends InputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f7402q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n f7403r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f7407v;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f7405t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f7406u = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final byte[] f7404s = new byte[1];

    public l(f fVar, n nVar) {
        this.f7402q = fVar;
        this.f7403r = nVar;
    }

    private void a() {
        if (this.f7405t) {
            return;
        }
        this.f7402q.g(this.f7403r);
        this.f7405t = true;
    }

    public void b() {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f7406u) {
            return;
        }
        this.f7402q.close();
        this.f7406u = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f7404s) == -1) {
            return -1;
        }
        return this.f7404s[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        AbstractC0879a.g(!this.f7406u);
        a();
        int i12 = this.f7402q.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f7407v += (long) i12;
        return i12;
    }
}
