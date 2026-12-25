package p355z3;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
class c implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InputStream f46034q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Charset f46035r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f46036s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f46037t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f46038u;

    class a extends ByteArrayOutputStream {
        a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, c.this.f46035r.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void b() throws IOException {
        InputStream inputStream = this.f46034q;
        byte[] bArr = this.f46036s;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.f46037t = 0;
        this.f46038u = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f46034q) {
            try {
                if (this.f46036s != null) {
                    this.f46036s = null;
                    this.f46034q.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e() {
        return this.f46038u == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String j() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f46034q) {
            try {
                if (this.f46036s == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f46037t >= this.f46038u) {
                    b();
                }
                for (int i12 = this.f46037t; i12 != this.f46038u; i12++) {
                    byte[] bArr2 = this.f46036s;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f46037t;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f46035r.name());
                        this.f46037t = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f46038u - this.f46037t) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f46036s;
                    int i14 = this.f46037t;
                    aVar.write(bArr3, i14, this.f46038u - i14);
                    this.f46038u = -1;
                    b();
                    i10 = this.f46037t;
                    while (i10 != this.f46038u) {
                        bArr = this.f46036s;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f46037t;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f46037t = i10 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public c(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(d.f46040a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f46034q = inputStream;
        this.f46035r = charset;
        this.f46036s = new byte[i10];
    }
}
