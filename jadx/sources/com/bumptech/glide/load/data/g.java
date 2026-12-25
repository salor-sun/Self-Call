package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f28432s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f28433t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f28434u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte f28435q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f28436r;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f28432s = bArr;
        int length = bArr.length;
        f28433t = length;
        f28434u = length + 2;
    }

    public g(InputStream inputStream, int i10) {
        super(inputStream);
        if (i10 >= -1 && i10 <= 8) {
            this.f28435q = (byte) i10;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10;
        int i11;
        int i12 = this.f28436r;
        if (i12 < 2 || i12 > (i11 = f28434u)) {
            i10 = super.read();
        } else {
            i10 = i12 == i11 ? this.f28435q : f28432s[i12 - 2] & 255;
        }
        if (i10 != -1) {
            this.f28436r++;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        long jSkip = super.skip(j10);
        if (jSkip > 0) {
            this.f28436r = (int) (((long) this.f28436r) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.f28436r;
        int i14 = f28434u;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f28435q;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int iMin = Math.min(i14 - i13, i11);
            System.arraycopy(f28432s, this.f28436r - 2, bArr, i10, iMin);
            i12 = iMin;
        }
        if (i12 > 0) {
            this.f28436r += i12;
        }
        return i12;
    }
}
