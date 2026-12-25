package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final OutputStream f28425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte[] f28426r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private G3.b f28427s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f28428t;

    public c(OutputStream outputStream, G3.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i10 = this.f28428t;
        if (i10 > 0) {
            this.f28425q.write(this.f28426r, 0, i10);
            this.f28428t = 0;
        }
    }

    private void b() throws IOException {
        if (this.f28428t == this.f28426r.length) {
            a();
        }
    }

    private void e() {
        byte[] bArr = this.f28426r;
        if (bArr != null) {
            this.f28427s.put(bArr);
            this.f28426r = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f28425q.close();
            e();
        } catch (Throwable th) {
            this.f28425q.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f28425q.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f28426r;
        int i11 = this.f28428t;
        this.f28428t = i11 + 1;
        bArr[i11] = (byte) i10;
        b();
    }

    c(OutputStream outputStream, G3.b bVar, int i10) {
        this.f28425q = outputStream;
        this.f28427s = bVar;
        this.f28426r = (byte[]) bVar.c(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f28428t;
            if (i15 == 0 && i13 >= this.f28426r.length) {
                this.f28425q.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f28426r.length - i15);
            System.arraycopy(bArr, i14, this.f28426r, this.f28428t, iMin);
            this.f28428t += iMin;
            i12 += iMin;
            b();
        } while (i12 < i11);
    }
}
