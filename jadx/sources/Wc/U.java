package Wc;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p308vc.AbstractC3083a;

/* JADX INFO: loaded from: classes2.dex */
public final class U implements InterfaceC1575j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a0 f18300q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C1573h f18301r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f18302s;

    public U(a0 a0Var) {
        p026bb.n.g(a0Var, "source");
        this.f18300q = a0Var;
        this.f18301r = new C1573h();
    }

    @Override // Wc.InterfaceC1575j
    public String C0(Charset charset) {
        p026bb.n.g(charset, "charset");
        this.f18301r.K(this.f18300q);
        return this.f18301r.C0(charset);
    }

    @Override // Wc.InterfaceC1575j
    public long F(byte b10, long j10, long j11) {
        if (this.f18302s) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jF = this.f18301r.F(b11, jMax, j12);
            if (jF != -1) {
                return jF;
            }
            long size = this.f18301r.size();
            if (size >= j12 || this.f18300q.x(this.f18301r, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    @Override // Wc.InterfaceC1575j
    public String H(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jF = F((byte) 10, 0L, j11);
        if (jF != -1) {
            return Xc.a.d(this.f18301r, jF);
        }
        if (j11 < Long.MAX_VALUE && R(j11) && this.f18301r.S(j11 - 1) == 13 && R(j11 + 1) && this.f18301r.S(j11) == 10) {
            return Xc.a.d(this.f18301r, j11);
        }
        C1573h c1573h = new C1573h();
        C1573h c1573h2 = this.f18301r;
        c1573h2.B(c1573h, 0L, Math.min(32, c1573h2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f18301r.size(), j10) + " content=" + c1573h.p0().q() + (char) 8230);
    }

    @Override // Wc.InterfaceC1575j
    public int I0() throws EOFException {
        g0(4L);
        return this.f18301r.I0();
    }

    @Override // Wc.InterfaceC1575j
    public String J0() {
        this.f18301r.K(this.f18300q);
        return this.f18301r.J0();
    }

    @Override // Wc.InterfaceC1575j
    public void Q(C1573h c1573h, long j10) throws EOFException {
        p026bb.n.g(c1573h, "sink");
        try {
            g0(j10);
            this.f18301r.Q(c1573h, j10);
        } catch (EOFException e10) {
            c1573h.K(this.f18301r);
            throw e10;
        }
    }

    @Override // Wc.InterfaceC1575j
    public boolean R(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f18302s) {
            throw new IllegalStateException("closed");
        }
        while (this.f18301r.size() < j10) {
            if (this.f18300q.x(this.f18301r, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // Wc.InterfaceC1575j
    public long U0() throws EOFException {
        g0(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!R(i11)) {
                break;
            }
            byte bS = this.f18301r.S(i10);
            if ((bS < 48 || bS > 57) && ((bS < 97 || bS > 102) && (bS < 65 || bS > 70))) {
                if (i10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bS, AbstractC3083a.a(16));
                p026bb.n.f(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            i10 = i11;
        }
        return this.f18301r.U0();
    }

    @Override // Wc.InterfaceC1575j
    public String V() {
        return H(Long.MAX_VALUE);
    }

    @Override // Wc.InterfaceC1575j
    public int X(O o10) throws EOFException {
        p026bb.n.g(o10, "options");
        if (this.f18302s) {
            throw new IllegalStateException("closed");
        }
        do {
            int iE = Xc.a.e(this.f18301r, o10, true);
            if (iE != -2) {
                if (iE == -1) {
                    return -1;
                }
                this.f18301r.skip(o10.q()[iE].J());
                return iE;
            }
        } while (this.f18300q.x(this.f18301r, 8192L) != -1);
        return -1;
    }

    @Override // Wc.InterfaceC1575j
    public byte[] Z(long j10) throws EOFException {
        g0(j10);
        return this.f18301r.Z(j10);
    }

    public long a(byte b10) {
        return F(b10, 0L, Long.MAX_VALUE);
    }

    public boolean b(long j10, C1576k c1576k, int i10, int i11) {
        p026bb.n.g(c1576k, "bytes");
        if (this.f18302s) {
            throw new IllegalStateException("closed");
        }
        if (j10 < 0 || i10 < 0 || i11 < 0 || c1576k.J() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            long j11 = ((long) i12) + j10;
            if (!R(1 + j11) || this.f18301r.S(j11) != c1576k.l(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // Wc.InterfaceC1575j
    public short c0() throws EOFException {
        g0(2L);
        return this.f18301r.c0();
    }

    @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.f18302s) {
            return;
        }
        this.f18302s = true;
        this.f18300q.close();
        this.f18301r.j();
    }

    @Override // Wc.InterfaceC1575j
    public long d0() throws EOFException {
        g0(8L);
        return this.f18301r.d0();
    }

    @Override // Wc.InterfaceC1575j
    public C1573h f() {
        return this.f18301r;
    }

    @Override // Wc.a0
    public b0 g() {
        return this.f18300q.g();
    }

    @Override // Wc.InterfaceC1575j
    public void g0(long j10) throws EOFException {
        if (!R(j10)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f18302s;
    }

    @Override // Wc.InterfaceC1575j
    public String j0(long j10) throws EOFException {
        g0(j10);
        return this.f18301r.j0(j10);
    }

    @Override // Wc.InterfaceC1575j
    public C1576k k0(long j10) throws EOFException {
        g0(j10);
        return this.f18301r.k0(j10);
    }

    @Override // Wc.InterfaceC1575j
    public boolean l0(long j10, C1576k c1576k) {
        p026bb.n.g(c1576k, "bytes");
        return b(j10, c1576k, 0, c1576k.J());
    }

    @Override // Wc.InterfaceC1575j
    public long m0(Y y10) {
        p026bb.n.g(y10, "sink");
        long j10 = 0;
        while (this.f18300q.x(this.f18301r, 8192L) != -1) {
            long jO = this.f18301r.o();
            if (jO > 0) {
                j10 += jO;
                y10.C(this.f18301r, jO);
            }
        }
        if (this.f18301r.size() <= 0) {
            return j10;
        }
        long size = j10 + this.f18301r.size();
        C1573h c1573h = this.f18301r;
        y10.C(c1573h, c1573h.size());
        return size;
    }

    @Override // Wc.InterfaceC1575j
    public InterfaceC1575j peek() {
        return K.d(new S(this));
    }

    @Override // Wc.InterfaceC1575j
    public InputStream q() {
        return new a();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        p026bb.n.g(byteBuffer, "sink");
        if (this.f18301r.size() == 0 && this.f18300q.x(this.f18301r, 8192L) == -1) {
            return -1;
        }
        return this.f18301r.read(byteBuffer);
    }

    @Override // Wc.InterfaceC1575j
    public byte readByte() throws EOFException {
        g0(1L);
        return this.f18301r.readByte();
    }

    @Override // Wc.InterfaceC1575j
    public void readFully(byte[] bArr) throws EOFException {
        p026bb.n.g(bArr, "sink");
        try {
            g0(bArr.length);
            this.f18301r.readFully(bArr);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f18301r.size() > 0) {
                C1573h c1573h = this.f18301r;
                int i11 = c1573h.read(bArr, i10, (int) c1573h.size());
                if (i11 == -1) {
                    throw new AssertionError();
                }
                i10 += i11;
            }
            throw e10;
        }
    }

    @Override // Wc.InterfaceC1575j
    public int readInt() throws EOFException {
        g0(4L);
        return this.f18301r.readInt();
    }

    @Override // Wc.InterfaceC1575j
    public long readLong() throws EOFException {
        g0(8L);
        return this.f18301r.readLong();
    }

    @Override // Wc.InterfaceC1575j
    public short readShort() throws EOFException {
        g0(2L);
        return this.f18301r.readShort();
    }

    @Override // Wc.InterfaceC1575j
    public byte[] s0() {
        this.f18301r.K(this.f18300q);
        return this.f18301r.s0();
    }

    @Override // Wc.InterfaceC1575j
    public void skip(long j10) throws EOFException {
        if (this.f18302s) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            if (this.f18301r.size() == 0 && this.f18300q.x(this.f18301r, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, this.f18301r.size());
            this.f18301r.skip(jMin);
            j10 -= jMin;
        }
    }

    @Override // Wc.InterfaceC1575j
    public boolean t0() {
        if (this.f18302s) {
            throw new IllegalStateException("closed");
        }
        return this.f18301r.t0() && this.f18300q.x(this.f18301r, 8192L) == -1;
    }

    public String toString() {
        return "buffer(" + this.f18300q + ')';
    }

    @Override // Wc.InterfaceC1575j
    public long w0() throws EOFException {
        g0(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!R(j11)) {
                break;
            }
            byte bS = this.f18301r.S(j10);
            if ((bS < 48 || bS > 57) && !(j10 == 0 && bS == 45)) {
                if (j10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected a digit or '-' but was 0x");
                String string = Integer.toString(bS, AbstractC3083a.a(16));
                p026bb.n.f(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            j10 = j11;
        }
        return this.f18301r.w0();
    }

    @Override // Wc.a0
    public long x(C1573h c1573h, long j10) {
        p026bb.n.g(c1573h, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f18302s) {
            throw new IllegalStateException("closed");
        }
        if (this.f18301r.size() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.f18300q.x(this.f18301r, 8192L) == -1) {
                return -1L;
            }
        }
        return this.f18301r.x(c1573h, Math.min(j10, this.f18301r.size()));
    }

    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            U u10 = U.this;
            if (u10.f18302s) {
                throw new IOException("closed");
            }
            return (int) Math.min(u10.f18301r.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            U.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            U u10 = U.this;
            if (u10.f18302s) {
                throw new IOException("closed");
            }
            if (u10.f18301r.size() == 0) {
                U u11 = U.this;
                if (u11.f18300q.x(u11.f18301r, 8192L) == -1) {
                    return -1;
                }
            }
            return U.this.f18301r.readByte() & 255;
        }

        public String toString() {
            return U.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            p026bb.n.g(bArr, "data");
            if (!U.this.f18302s) {
                AbstractC1570e.b(bArr.length, i10, i11);
                if (U.this.f18301r.size() == 0) {
                    U u10 = U.this;
                    if (u10.f18300q.x(u10.f18301r, 8192L) == -1) {
                        return -1;
                    }
                }
                return U.this.f18301r.read(bArr, i10, i11);
            }
            throw new IOException("closed");
        }
    }
}
