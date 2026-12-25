package Sb;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f16265q = 0;

    v a() {
        return new v(this);
    }

    public void b(OutputStream outputStream) throws IOException {
        int iF = f();
        f fVarI = f.I(outputStream, f.t(f.u(iF) + iF));
        fVarI.n0(iF);
        e(fVarI);
        fVarI.H();
    }

    /* JADX INFO: renamed from: Sb.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0236a implements p.a {
        protected static v i(p pVar) {
            return new v(pVar);
        }

        /* JADX INFO: renamed from: Sb.a$a$a, reason: collision with other inner class name */
        static final class C0237a extends FilterInputStream {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f16266q;

            C0237a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f16266q = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f16266q);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f16266q <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f16266q--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f16266q));
                if (jSkip >= 0) {
                    this.f16266q = (int) (((long) this.f16266q) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f16266q;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f16266q -= i13;
                }
                return i13;
            }
        }
    }
}
