package p174m4;

import java.io.InputStream;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class j extends InputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final h f39318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f39319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f39320s;

    public j(h hVar) {
        k.b(Boolean.valueOf(!hVar.isClosed()));
        this.f39318q = (h) k.g(hVar);
        this.f39319r = 0;
        this.f39320s = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f39318q.size() - this.f39319r;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f39320s = this.f39319r;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        h hVar = this.f39318q;
        int i10 = this.f39319r;
        this.f39319r = i10 + 1;
        return hVar.l(i10) & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f39319r = this.f39320s;
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        k.b(Boolean.valueOf(j10 >= 0));
        int iMin = Math.min((int) j10, available());
        this.f39319r += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0 && i10 + i11 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i11 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i11);
            this.f39318q.h(this.f39319r, bArr, i10, iMin);
            this.f39319r += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i10 + "; regionLength=" + i11);
    }
}
