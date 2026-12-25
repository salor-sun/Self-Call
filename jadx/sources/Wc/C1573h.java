package Wc;

import Na.AbstractC1193n;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p308vc.C3086d;

/* JADX INFO: renamed from: Wc.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1573h implements InterfaceC1575j, InterfaceC1574i, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public V f18352q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f18353r;

    /* JADX INFO: renamed from: Wc.h$a */
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public C1573h f18354q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f18355r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private V f18356s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public byte[] f18358u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f18357t = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f18359v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f18360w = -1;

        public final V a() {
            return this.f18356s;
        }

        public final int b() {
            long j10 = this.f18357t;
            C1573h c1573h = this.f18354q;
            p026bb.n.d(c1573h);
            if (j10 == c1573h.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j11 = this.f18357t;
            return j(j11 == -1 ? 0L : j11 + ((long) (this.f18360w - this.f18359v)));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f18354q == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f18354q = null;
            m(null);
            this.f18357t = -1L;
            this.f18358u = null;
            this.f18359v = -1;
            this.f18360w = -1;
        }

        public final long e(long j10) {
            C1573h c1573h = this.f18354q;
            if (c1573h == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f18355r) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = c1573h.size();
            if (j10 <= size) {
                if (j10 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
                }
                long j11 = size - j10;
                while (j11 > 0) {
                    V v10 = c1573h.f18352q;
                    p026bb.n.d(v10);
                    V v11 = v10.f18311g;
                    p026bb.n.d(v11);
                    int i10 = v11.f18307c;
                    long j12 = i10 - v11.f18306b;
                    if (j12 > j11) {
                        v11.f18307c = i10 - ((int) j11);
                        break;
                    }
                    c1573h.f18352q = v11.b();
                    W.b(v11);
                    j11 -= j12;
                }
                m(null);
                this.f18357t = j10;
                this.f18358u = null;
                this.f18359v = -1;
                this.f18360w = -1;
            } else if (j10 > size) {
                long j13 = j10 - size;
                boolean z10 = true;
                while (j13 > 0) {
                    V vG0 = c1573h.G0(1);
                    int iMin = (int) Math.min(j13, 8192 - vG0.f18307c);
                    vG0.f18307c += iMin;
                    j13 -= (long) iMin;
                    if (z10) {
                        m(vG0);
                        this.f18357t = size;
                        this.f18358u = vG0.f18305a;
                        int i11 = vG0.f18307c;
                        this.f18359v = i11 - iMin;
                        this.f18360w = i11;
                        z10 = false;
                    }
                }
            }
            c1573h.v0(j10);
            return size;
        }

        public final int j(long j10) {
            V vC;
            C1573h c1573h = this.f18354q;
            if (c1573h == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j10 < -1 || j10 > c1573h.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + c1573h.size());
            }
            if (j10 == -1 || j10 == c1573h.size()) {
                m(null);
                this.f18357t = j10;
                this.f18358u = null;
                this.f18359v = -1;
                this.f18360w = -1;
                return -1;
            }
            long size = c1573h.size();
            V vA = c1573h.f18352q;
            long j11 = 0;
            if (a() != null) {
                long j12 = this.f18357t;
                int i10 = this.f18359v;
                V vA2 = a();
                p026bb.n.d(vA2);
                long j13 = j12 - ((long) (i10 - vA2.f18306b));
                if (j13 > j10) {
                    vC = vA;
                    vA = a();
                    size = j13;
                } else {
                    vC = a();
                    j11 = j13;
                }
            } else {
                vC = vA;
            }
            if (size - j10 > j10 - j11) {
                while (true) {
                    p026bb.n.d(vC);
                    int i11 = vC.f18307c;
                    int i12 = vC.f18306b;
                    if (j10 < ((long) (i11 - i12)) + j11) {
                        break;
                    }
                    j11 += (long) (i11 - i12);
                    vC = vC.f18310f;
                }
            } else {
                while (size > j10) {
                    p026bb.n.d(vA);
                    vA = vA.f18311g;
                    p026bb.n.d(vA);
                    size -= (long) (vA.f18307c - vA.f18306b);
                }
                j11 = size;
                vC = vA;
            }
            if (this.f18355r) {
                p026bb.n.d(vC);
                if (vC.f18308d) {
                    V vF = vC.f();
                    if (c1573h.f18352q == vC) {
                        c1573h.f18352q = vF;
                    }
                    vC = vC.c(vF);
                    V v10 = vC.f18311g;
                    p026bb.n.d(v10);
                    v10.b();
                }
            }
            m(vC);
            this.f18357t = j10;
            p026bb.n.d(vC);
            this.f18358u = vC.f18305a;
            int i13 = vC.f18306b + ((int) (j10 - j11));
            this.f18359v = i13;
            int i14 = vC.f18307c;
            this.f18360w = i14;
            return i14 - i13;
        }

        public final void m(V v10) {
            this.f18356s = v10;
        }
    }

    /* JADX INFO: renamed from: Wc.h$c */
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return C1573h.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            C1573h.this.writeByte(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            p026bb.n.g(bArr, "data");
            C1573h.this.write(bArr, i10, i11);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ a o0(C1573h c1573h, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = AbstractC1570e.d();
        }
        return c1573h.b0(aVar);
    }

    public final C1573h B(C1573h c1573h, long j10, long j11) {
        p026bb.n.g(c1573h, "out");
        long j12 = j10;
        AbstractC1570e.b(size(), j12, j11);
        if (j11 != 0) {
            c1573h.v0(c1573h.size() + j11);
            V v10 = this.f18352q;
            while (true) {
                p026bb.n.d(v10);
                int i10 = v10.f18307c;
                int i11 = v10.f18306b;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                v10 = v10.f18310f;
            }
            V v11 = v10;
            long j13 = j11;
            while (j13 > 0) {
                p026bb.n.d(v11);
                V vD = v11.d();
                int i12 = vD.f18306b + ((int) j12);
                vD.f18306b = i12;
                vD.f18307c = Math.min(i12 + ((int) j13), vD.f18307c);
                V v12 = c1573h.f18352q;
                if (v12 == null) {
                    vD.f18311g = vD;
                    vD.f18310f = vD;
                    c1573h.f18352q = vD;
                } else {
                    p026bb.n.d(v12);
                    V v13 = v12.f18311g;
                    p026bb.n.d(v13);
                    v13.c(vD);
                }
                j13 -= (long) (vD.f18307c - vD.f18306b);
                v11 = v11.f18310f;
                j12 = 0;
            }
        }
        return this;
    }

    public final C1576k B0(int i10) {
        if (i10 == 0) {
            return C1576k.f18364u;
        }
        AbstractC1570e.b(size(), 0L, i10);
        V v10 = this.f18352q;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            p026bb.n.d(v10);
            int i14 = v10.f18307c;
            int i15 = v10.f18306b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            v10 = v10.f18310f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        V v11 = this.f18352q;
        int i16 = 0;
        while (i11 < i10) {
            p026bb.n.d(v11);
            bArr[i16] = v11.f18305a;
            i11 += v11.f18307c - v11.f18306b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = v11.f18306b;
            v11.f18308d = true;
            i16++;
            v11 = v11.f18310f;
        }
        return new X(bArr, iArr);
    }

    @Override // Wc.Y
    public void C(C1573h c1573h, long j10) {
        V v10;
        p026bb.n.g(c1573h, "source");
        if (c1573h == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC1570e.b(c1573h.size(), 0L, j10);
        while (j10 > 0) {
            V v11 = c1573h.f18352q;
            p026bb.n.d(v11);
            int i10 = v11.f18307c;
            V v12 = c1573h.f18352q;
            p026bb.n.d(v12);
            if (j10 < i10 - v12.f18306b) {
                V v13 = this.f18352q;
                if (v13 != null) {
                    p026bb.n.d(v13);
                    v10 = v13.f18311g;
                } else {
                    v10 = null;
                }
                if (v10 != null && v10.f18309e) {
                    if ((((long) v10.f18307c) + j10) - ((long) (v10.f18308d ? 0 : v10.f18306b)) <= 8192) {
                        V v14 = c1573h.f18352q;
                        p026bb.n.d(v14);
                        v14.g(v10, (int) j10);
                        c1573h.v0(c1573h.size() - j10);
                        v0(size() + j10);
                        return;
                    }
                }
                V v15 = c1573h.f18352q;
                p026bb.n.d(v15);
                c1573h.f18352q = v15.e((int) j10);
            }
            V v16 = c1573h.f18352q;
            p026bb.n.d(v16);
            long j11 = v16.f18307c - v16.f18306b;
            c1573h.f18352q = v16.b();
            V v17 = this.f18352q;
            if (v17 == null) {
                this.f18352q = v16;
                v16.f18311g = v16;
                v16.f18310f = v16;
            } else {
                p026bb.n.d(v17);
                V v18 = v17.f18311g;
                p026bb.n.d(v18);
                v18.c(v16).a();
            }
            c1573h.v0(c1573h.size() - j11);
            v0(size() + j11);
            j10 -= j11;
        }
    }

    @Override // Wc.InterfaceC1575j
    public String C0(Charset charset) {
        p026bb.n.g(charset, "charset");
        return r0(this.f18353r, charset);
    }

    @Override // Wc.InterfaceC1575j
    public long F(byte b10, long j10, long j11) {
        V v10;
        int i10;
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > size()) {
            j11 = size();
        }
        if (j10 == j11 || (v10 = this.f18352q) == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                v10 = v10.f18311g;
                p026bb.n.d(v10);
                size -= (long) (v10.f18307c - v10.f18306b);
            }
            while (size < j11) {
                byte[] bArr = v10.f18305a;
                int iMin = (int) Math.min(v10.f18307c, (((long) v10.f18306b) + j11) - size);
                i10 = (int) ((((long) v10.f18306b) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (v10.f18307c - v10.f18306b);
                v10 = v10.f18310f;
                p026bb.n.d(v10);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (v10.f18307c - v10.f18306b)) + size;
            if (j12 > j10) {
                break;
            }
            v10 = v10.f18310f;
            p026bb.n.d(v10);
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = v10.f18305a;
            int iMin2 = (int) Math.min(v10.f18307c, (((long) v10.f18306b) + j11) - size);
            i10 = (int) ((((long) v10.f18306b) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (v10.f18307c - v10.f18306b);
            v10 = v10.f18310f;
            p026bb.n.d(v10);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - v10.f18306b)) + size;
    }

    public final V G0(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        V v10 = this.f18352q;
        if (v10 != null) {
            p026bb.n.d(v10);
            V v11 = v10.f18311g;
            p026bb.n.d(v11);
            return (v11.f18307c + i10 > 8192 || !v11.f18309e) ? v11.c(W.c()) : v11;
        }
        V vC = W.c();
        this.f18352q = vC;
        vC.f18311g = vC;
        vC.f18310f = vC;
        return vC;
    }

    @Override // Wc.InterfaceC1575j
    public String H(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jF = F((byte) 10, 0L, j11);
        if (jF != -1) {
            return Xc.a.d(this, jF);
        }
        if (j11 < size() && S(j11 - 1) == 13 && S(j11) == 10) {
            return Xc.a.d(this, j11);
        }
        C1573h c1573h = new C1573h();
        B(c1573h, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j10) + " content=" + c1573h.p0().q() + (char) 8230);
    }

    @Override // Wc.InterfaceC1575j
    public int I0() {
        return AbstractC1570e.h(readInt());
    }

    @Override // Wc.InterfaceC1575j
    public String J0() {
        return r0(this.f18353r, C3086d.f44783b);
    }

    @Override // Wc.InterfaceC1574i
    public long K(a0 a0Var) {
        p026bb.n.g(a0Var, "source");
        long j10 = 0;
        while (true) {
            long jX = a0Var.x(this, 8192L);
            if (jX == -1) {
                return j10;
            }
            j10 += jX;
        }
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public C1573h S0(C1576k c1576k) {
        p026bb.n.g(c1576k, "byteString");
        c1576k.Q(this, 0, c1576k.J());
        return this;
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public C1573h write(byte[] bArr) {
        p026bb.n.g(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // Wc.InterfaceC1575j
    public void Q(C1573h c1573h, long j10) throws EOFException {
        p026bb.n.g(c1573h, "sink");
        if (size() >= j10) {
            c1573h.C(this, j10);
        } else {
            c1573h.C(this, size());
            throw new EOFException();
        }
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public C1573h write(byte[] bArr, int i10, int i11) {
        p026bb.n.g(bArr, "source");
        long j10 = i11;
        AbstractC1570e.b(bArr.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            V vG0 = G0(1);
            int iMin = Math.min(i12 - i10, 8192 - vG0.f18307c);
            int i13 = i10 + iMin;
            AbstractC1193n.h(bArr, vG0.f18305a, vG0.f18307c, i10, i13);
            vG0.f18307c += iMin;
            i10 = i13;
        }
        v0(size() + j10);
        return this;
    }

    @Override // Wc.InterfaceC1575j
    public boolean R(long j10) {
        return this.f18353r >= j10;
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public C1573h writeByte(int i10) {
        V vG0 = G0(1);
        byte[] bArr = vG0.f18305a;
        int i11 = vG0.f18307c;
        vG0.f18307c = i11 + 1;
        bArr[i11] = (byte) i10;
        v0(size() + 1);
        return this;
    }

    public final byte S(long j10) {
        AbstractC1570e.b(size(), j10, 1L);
        V v10 = this.f18352q;
        if (v10 == null) {
            p026bb.n.d(null);
            throw null;
        }
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                v10 = v10.f18311g;
                p026bb.n.d(v10);
                size -= (long) (v10.f18307c - v10.f18306b);
            }
            p026bb.n.d(v10);
            return v10.f18305a[(int) ((((long) v10.f18306b) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (v10.f18307c - v10.f18306b)) + j11;
            if (j12 > j10) {
                p026bb.n.d(v10);
                return v10.f18305a[(int) ((((long) v10.f18306b) + j10) - j11)];
            }
            v10 = v10.f18310f;
            p026bb.n.d(v10);
            j11 = j12;
        }
    }

    public long T(C1576k c1576k) {
        p026bb.n.g(c1576k, "bytes");
        return U(c1576k, 0L);
    }

    public long U(C1576k c1576k, long j10) {
        int i10;
        long j11 = j10;
        p026bb.n.g(c1576k, "bytes");
        if (c1576k.J() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
        }
        V v10 = this.f18352q;
        if (v10 == null) {
            return -1L;
        }
        if (size() - j11 >= j11) {
            while (true) {
                long j12 = ((long) (v10.f18307c - v10.f18306b)) + size;
                if (j12 > j11) {
                    break;
                }
                v10 = v10.f18310f;
                p026bb.n.d(v10);
                size = j12;
            }
            byte[] bArrX = c1576k.x();
            byte b10 = bArrX[0];
            int iJ = c1576k.J();
            long size2 = (size() - ((long) iJ)) + 1;
            while (size < size2) {
                byte[] bArr = v10.f18305a;
                int iMin = (int) Math.min(v10.f18307c, (((long) v10.f18306b) + size2) - size);
                i10 = (int) ((((long) v10.f18306b) + j11) - size);
                while (i10 < iMin) {
                    if (bArr[i10] == b10 && Xc.a.c(v10, i10 + 1, bArrX, 1, iJ)) {
                    }
                    i10++;
                }
                size += (long) (v10.f18307c - v10.f18306b);
                v10 = v10.f18310f;
                p026bb.n.d(v10);
                j11 = size;
            }
            return -1L;
        }
        size = size();
        while (size > j11) {
            v10 = v10.f18311g;
            p026bb.n.d(v10);
            size -= (long) (v10.f18307c - v10.f18306b);
        }
        byte[] bArrX2 = c1576k.x();
        byte b11 = bArrX2[0];
        int iJ2 = c1576k.J();
        long size3 = (size() - ((long) iJ2)) + 1;
        while (size < size3) {
            byte[] bArr2 = v10.f18305a;
            long j13 = size3;
            int iMin2 = (int) Math.min(v10.f18307c, (((long) v10.f18306b) + size3) - size);
            i10 = (int) ((((long) v10.f18306b) + j11) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b11 || !Xc.a.c(v10, i10 + 1, bArrX2, 1, iJ2)) {
                    i10++;
                }
            }
            size += (long) (v10.f18307c - v10.f18306b);
            v10 = v10.f18310f;
            p026bb.n.d(v10);
            j11 = size;
            size3 = j13;
        }
        return -1L;
        return ((long) (i10 - v10.f18306b)) + size;
    }

    @Override // Wc.InterfaceC1575j
    public long U0() throws EOFException {
        int i10;
        if (size() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            V v10 = this.f18352q;
            p026bb.n.d(v10);
            byte[] bArr = v10.f18305a;
            int i12 = v10.f18306b;
            int i13 = v10.f18307c;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + AbstractC1570e.k(b10));
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new C1573h().E0(j10).writeByte(b10).J0());
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.f18352q = v10.b();
                W.b(v10);
            } else {
                v10.f18306b = i12;
            }
            if (z10) {
                break;
            }
        } while (this.f18352q != null);
        v0(size() - ((long) i11));
        return j10;
    }

    @Override // Wc.InterfaceC1575j
    public String V() {
        return H(Long.MAX_VALUE);
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C1573h h0(long j10) {
        boolean z10;
        if (j10 == 0) {
            return writeByte(48);
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return O("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 < 100000000) {
            if (j10 < 10000) {
                if (j10 >= 100) {
                    i10 = j10 < 1000 ? 3 : 4;
                } else if (j10 >= 10) {
                    i10 = 2;
                }
            } else if (j10 < 1000000) {
                i10 = j10 < 100000 ? 5 : 6;
            } else {
                i10 = j10 < 10000000 ? 7 : 8;
            }
        } else if (j10 < 1000000000000L) {
            if (j10 < 10000000000L) {
                i10 = j10 < 1000000000 ? 9 : 10;
            } else {
                i10 = j10 < 100000000000L ? 11 : 12;
            }
        } else if (j10 < 1000000000000000L) {
            if (j10 < 10000000000000L) {
                i10 = 13;
            } else {
                i10 = j10 < 100000000000000L ? 14 : 15;
            }
        } else if (j10 < 100000000000000000L) {
            i10 = j10 < 10000000000000000L ? 16 : 17;
        } else {
            i10 = j10 < 1000000000000000000L ? 18 : 19;
        }
        if (z10) {
            i10++;
        }
        V vG0 = G0(i10);
        byte[] bArr = vG0.f18305a;
        int i11 = vG0.f18307c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = Xc.a.b()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        vG0.f18307c += i10;
        v0(size() + ((long) i10));
        return this;
    }

    public long W(C1576k c1576k) {
        p026bb.n.g(c1576k, "targetBytes");
        return Y(c1576k, 0L);
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C1573h E0(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        V vG0 = G0(i10);
        byte[] bArr = vG0.f18305a;
        int i11 = vG0.f18307c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = Xc.a.b()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        vG0.f18307c += i10;
        v0(size() + ((long) i10));
        return this;
    }

    @Override // Wc.InterfaceC1575j
    public int X(O o10) throws EOFException {
        p026bb.n.g(o10, "options");
        int iF = Xc.a.f(this, o10, false, 2, null);
        if (iF == -1) {
            return -1;
        }
        skip(o10.q()[iF].J());
        return iF;
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public C1573h writeInt(int i10) {
        V vG0 = G0(4);
        byte[] bArr = vG0.f18305a;
        int i11 = vG0.f18307c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        vG0.f18307c = i11 + 4;
        v0(size() + 4);
        return this;
    }

    public long Y(C1576k c1576k, long j10) {
        int i10;
        int i11;
        p026bb.n.g(c1576k, "targetBytes");
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        V v10 = this.f18352q;
        if (v10 == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                v10 = v10.f18311g;
                p026bb.n.d(v10);
                size -= (long) (v10.f18307c - v10.f18306b);
            }
            if (c1576k.J() == 2) {
                byte bL = c1576k.l(0);
                byte bL2 = c1576k.l(1);
                while (size < size()) {
                    byte[] bArr = v10.f18305a;
                    i10 = (int) ((((long) v10.f18306b) + j10) - size);
                    int i12 = v10.f18307c;
                    while (true) {
                        if (i10 >= i12) {
                            size += (long) (v10.f18307c - v10.f18306b);
                            v10 = v10.f18310f;
                            p026bb.n.d(v10);
                            j10 = size;
                        } else {
                            byte b10 = bArr[i10];
                            if (b10 == bL || b10 == bL2) {
                                i11 = v10.f18306b;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrX = c1576k.x();
                while (size < size()) {
                    byte[] bArr2 = v10.f18305a;
                    i10 = (int) ((((long) v10.f18306b) + j10) - size);
                    int i13 = v10.f18307c;
                    while (true) {
                        if (i10 < i13) {
                            byte b11 = bArr2[i10];
                            int length = bArrX.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length) {
                                    i10++;
                                } else if (b11 == bArrX[i14]) {
                                    i11 = v10.f18306b;
                                } else {
                                    i14++;
                                }
                            }
                        } else {
                            size += (long) (v10.f18307c - v10.f18306b);
                            v10 = v10.f18310f;
                            p026bb.n.d(v10);
                            j10 = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (v10.f18307c - v10.f18306b)) + size;
            if (j11 > j10) {
                break;
            }
            v10 = v10.f18310f;
            p026bb.n.d(v10);
            size = j11;
        }
        if (c1576k.J() == 2) {
            byte bL3 = c1576k.l(0);
            byte bL4 = c1576k.l(1);
            while (size < size()) {
                byte[] bArr3 = v10.f18305a;
                i10 = (int) ((((long) v10.f18306b) + j10) - size);
                int i15 = v10.f18307c;
                while (true) {
                    if (i10 >= i15) {
                        size += (long) (v10.f18307c - v10.f18306b);
                        v10 = v10.f18310f;
                        p026bb.n.d(v10);
                        j10 = size;
                    } else {
                        byte b12 = bArr3[i10];
                        if (b12 == bL3 || b12 == bL4) {
                            i11 = v10.f18306b;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrX2 = c1576k.x();
            while (size < size()) {
                byte[] bArr4 = v10.f18305a;
                i10 = (int) ((((long) v10.f18306b) + j10) - size);
                int i16 = v10.f18307c;
                while (true) {
                    if (i10 < i16) {
                        byte b13 = bArr4[i10];
                        int length2 = bArrX2.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                i10++;
                            } else if (b13 == bArrX2[i17]) {
                                i11 = v10.f18306b;
                            } else {
                                i17++;
                            }
                        }
                    } else {
                        size += (long) (v10.f18307c - v10.f18306b);
                        v10 = v10.f18310f;
                        p026bb.n.d(v10);
                        j10 = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    public C1573h Y0(long j10) {
        V vG0 = G0(8);
        byte[] bArr = vG0.f18305a;
        int i10 = vG0.f18307c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        vG0.f18307c = i10 + 8;
        v0(size() + 8);
        return this;
    }

    @Override // Wc.InterfaceC1575j
    public byte[] Z(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public C1573h writeShort(int i10) {
        V vG0 = G0(2);
        byte[] bArr = vG0.f18305a;
        int i11 = vG0.f18307c;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        vG0.f18307c = i11 + 2;
        v0(size() + 2);
        return this;
    }

    public boolean a0(long j10, C1576k c1576k, int i10, int i11) {
        p026bb.n.g(c1576k, "bytes");
        if (j10 < 0 || i10 < 0 || i11 < 0 || size() - j10 < i11 || c1576k.J() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (S(((long) i12) + j10) != c1576k.l(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    public C1573h a1(String str, int i10, int i11, Charset charset) {
        p026bb.n.g(str, "string");
        p026bb.n.g(charset, "charset");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + str.length()).toString());
        }
        if (p026bb.n.c(charset, C3086d.f44783b)) {
            return d1(str, i10, i11);
        }
        String strSubstring = str.substring(i10, i11);
        p026bb.n.f(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        p026bb.n.f(bytes, "getBytes(...)");
        return write(bytes, 0, bytes.length);
    }

    public final a b0(a aVar) {
        p026bb.n.g(aVar, "unsafeCursor");
        return Xc.a.a(this, aVar);
    }

    public C1573h b1(String str, Charset charset) {
        p026bb.n.g(str, "string");
        p026bb.n.g(charset, "charset");
        return a1(str, 0, str.length(), charset);
    }

    @Override // Wc.InterfaceC1575j
    public short c0() {
        return AbstractC1570e.j(readShort());
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public C1573h O(String str) {
        p026bb.n.g(str, "string");
        return d1(str, 0, str.length());
    }

    @Override // Wc.InterfaceC1575j
    public long d0() {
        return AbstractC1570e.i(readLong());
    }

    public C1573h d1(String str, int i10, int i11) {
        char cCharAt;
        p026bb.n.g(str, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + str.length()).toString());
        }
        while (i10 < i11) {
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 < 128) {
                V vG0 = G0(1);
                byte[] bArr = vG0.f18305a;
                int i12 = vG0.f18307c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = str.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = vG0.f18307c;
                int i15 = (i12 + i10) - i14;
                vG0.f18307c = i14 + i15;
                v0(size() + ((long) i15));
            } else {
                if (cCharAt2 < 2048) {
                    V vG1 = G0(2);
                    byte[] bArr2 = vG1.f18305a;
                    int i16 = vG1.f18307c;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    vG1.f18307c = i16 + 2;
                    v0(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    V vG2 = G0(3);
                    byte[] bArr3 = vG2.f18305a;
                    int i17 = vG2.f18307c;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    vG2.f18307c = i17 + 3;
                    v0(size() + 3);
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? str.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        V vG3 = G0(4);
                        byte[] bArr4 = vG3.f18305a;
                        int i20 = vG3.f18307c;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                        vG3.f18307c = i20 + 4;
                        v0(size() + 4);
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return this;
    }

    public final long e() {
        return this.f18353r;
    }

    public C1573h e1(int i10) {
        if (i10 < 128) {
            writeByte(i10);
            return this;
        }
        if (i10 < 2048) {
            V vG0 = G0(2);
            byte[] bArr = vG0.f18305a;
            int i11 = vG0.f18307c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            vG0.f18307c = i11 + 2;
            v0(size() + 2);
            return this;
        }
        if (55296 <= i10 && i10 < 57344) {
            writeByte(63);
            return this;
        }
        if (i10 < 65536) {
            V vG1 = G0(3);
            byte[] bArr2 = vG1.f18305a;
            int i12 = vG1.f18307c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            vG1.f18307c = i12 + 3;
            v0(size() + 3);
            return this;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + AbstractC1570e.l(i10));
        }
        V vG2 = G0(4);
        byte[] bArr3 = vG2.f18305a;
        int i13 = vG2.f18307c;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        vG2.f18307c = i13 + 4;
        v0(size() + 4);
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1573h)) {
            return false;
        }
        C1573h c1573h = (C1573h) obj;
        if (size() != c1573h.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        V v10 = this.f18352q;
        p026bb.n.d(v10);
        V v11 = c1573h.f18352q;
        p026bb.n.d(v11);
        int i10 = v10.f18306b;
        int i11 = v11.f18306b;
        long j10 = 0;
        while (j10 < size()) {
            long jMin = Math.min(v10.f18307c - i10, v11.f18307c - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (v10.f18305a[i10] != v11.f18305a[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == v10.f18307c) {
                v10 = v10.f18310f;
                p026bb.n.d(v10);
                i10 = v10.f18306b;
            }
            if (i11 == v11.f18307c) {
                v11 = v11.f18310f;
                p026bb.n.d(v11);
                i11 = v11.f18306b;
            }
            j10 += jMin;
        }
        return true;
    }

    @Override // Wc.a0
    public b0 g() {
        return b0.f18324e;
    }

    @Override // Wc.InterfaceC1575j
    public void g0(long j10) throws EOFException {
        if (this.f18353r < j10) {
            throw new EOFException();
        }
    }

    public int hashCode() {
        V v10 = this.f18352q;
        if (v10 == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = v10.f18307c;
            for (int i12 = v10.f18306b; i12 < i11; i12++) {
                i10 = (i10 * 31) + v10.f18305a[i12];
            }
            v10 = v10.f18310f;
            p026bb.n.d(v10);
        } while (v10 != this.f18352q);
        return i10;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final void j() throws EOFException {
        skip(size());
    }

    @Override // Wc.InterfaceC1575j
    public String j0(long j10) throws EOFException {
        return r0(j10, C3086d.f44783b);
    }

    @Override // Wc.InterfaceC1575j
    public C1576k k0(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new C1576k(Z(j10));
        }
        C1576k c1576kB0 = B0((int) j10);
        skip(j10);
        return c1576kB0;
    }

    @Override // Wc.InterfaceC1575j
    public boolean l0(long j10, C1576k c1576k) {
        p026bb.n.g(c1576k, "bytes");
        return a0(j10, c1576k, 0, c1576k.J());
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C1573h clone() {
        return u();
    }

    @Override // Wc.InterfaceC1575j
    public long m0(Y y10) {
        p026bb.n.g(y10, "sink");
        long size = size();
        if (size > 0) {
            y10.C(this, size);
        }
        return size;
    }

    public final long o() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        V v10 = this.f18352q;
        p026bb.n.d(v10);
        V v11 = v10.f18311g;
        p026bb.n.d(v11);
        int i10 = v11.f18307c;
        return (i10 >= 8192 || !v11.f18309e) ? size : size - ((long) (i10 - v11.f18306b));
    }

    @Override // Wc.InterfaceC1574i
    public OutputStream p() {
        return new c();
    }

    public C1576k p0() {
        return k0(size());
    }

    @Override // Wc.InterfaceC1575j
    public InterfaceC1575j peek() {
        return K.d(new S(this));
    }

    @Override // Wc.InterfaceC1575j
    public InputStream q() {
        return new b();
    }

    public String r0(long j10, Charset charset) throws EOFException {
        p026bb.n.g(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.f18353r < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        V v10 = this.f18352q;
        p026bb.n.d(v10);
        int i10 = v10.f18306b;
        if (((long) i10) + j10 > v10.f18307c) {
            return new String(Z(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(v10.f18305a, i10, i11, charset);
        int i12 = v10.f18306b + i11;
        v10.f18306b = i12;
        this.f18353r -= j10;
        if (i12 == v10.f18307c) {
            this.f18352q = v10.b();
            W.b(v10);
        }
        return str;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        p026bb.n.g(byteBuffer, "sink");
        V v10 = this.f18352q;
        if (v10 == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), v10.f18307c - v10.f18306b);
        byteBuffer.put(v10.f18305a, v10.f18306b, iMin);
        int i10 = v10.f18306b + iMin;
        v10.f18306b = i10;
        this.f18353r -= (long) iMin;
        if (i10 == v10.f18307c) {
            this.f18352q = v10.b();
            W.b(v10);
        }
        return iMin;
    }

    @Override // Wc.InterfaceC1575j
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        V v10 = this.f18352q;
        p026bb.n.d(v10);
        int i10 = v10.f18306b;
        int i11 = v10.f18307c;
        int i12 = i10 + 1;
        byte b10 = v10.f18305a[i10];
        v0(size() - 1);
        if (i12 != i11) {
            v10.f18306b = i12;
            return b10;
        }
        this.f18352q = v10.b();
        W.b(v10);
        return b10;
    }

    @Override // Wc.InterfaceC1575j
    public void readFully(byte[] bArr) throws EOFException {
        p026bb.n.g(bArr, "sink");
        int i10 = 0;
        while (i10 < bArr.length) {
            int i11 = read(bArr, i10, bArr.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // Wc.InterfaceC1575j
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        V v10 = this.f18352q;
        p026bb.n.d(v10);
        int i10 = v10.f18306b;
        int i11 = v10.f18307c;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = v10.f18305a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        v0(size() - 4);
        if (i14 != i11) {
            v10.f18306b = i14;
            return i15;
        }
        this.f18352q = v10.b();
        W.b(v10);
        return i15;
    }

    @Override // Wc.InterfaceC1575j
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        V v10 = this.f18352q;
        p026bb.n.d(v10);
        int i10 = v10.f18306b;
        int i11 = v10.f18307c;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = v10.f18305a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        v0(size() - 8);
        if (i13 != i11) {
            v10.f18306b = i13;
            return j11;
        }
        this.f18352q = v10.b();
        W.b(v10);
        return j11;
    }

    @Override // Wc.InterfaceC1575j
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        V v10 = this.f18352q;
        p026bb.n.d(v10);
        int i10 = v10.f18306b;
        int i11 = v10.f18307c;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = v10.f18305a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        v0(size() - 2);
        if (i14 == i11) {
            this.f18352q = v10.b();
            W.b(v10);
        } else {
            v10.f18306b = i14;
        }
        return (short) i15;
    }

    @Override // Wc.InterfaceC1575j
    public byte[] s0() {
        return Z(size());
    }

    public final long size() {
        return this.f18353r;
    }

    @Override // Wc.InterfaceC1575j
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            V v10 = this.f18352q;
            if (v10 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, v10.f18307c - v10.f18306b);
            long j11 = iMin;
            v0(size() - j11);
            j10 -= j11;
            int i10 = v10.f18306b + iMin;
            v10.f18306b = i10;
            if (i10 == v10.f18307c) {
                this.f18352q = v10.b();
                W.b(v10);
            }
        }
    }

    @Override // Wc.InterfaceC1575j
    public boolean t0() {
        return this.f18353r == 0;
    }

    public String toString() {
        return x0().toString();
    }

    public final C1573h u() {
        C1573h c1573h = new C1573h();
        if (size() == 0) {
            return c1573h;
        }
        V v10 = this.f18352q;
        p026bb.n.d(v10);
        V vD = v10.d();
        c1573h.f18352q = vD;
        vD.f18311g = vD;
        vD.f18310f = vD;
        for (V v11 = v10.f18310f; v11 != v10; v11 = v11.f18310f) {
            V v12 = vD.f18311g;
            p026bb.n.d(v12);
            p026bb.n.d(v11);
            v12.c(v11.d());
        }
        c1573h.v0(size());
        return c1573h;
    }

    public final void v0(long j10) {
        this.f18353r = j10;
    }

    @Override // Wc.InterfaceC1575j
    public long w0() throws EOFException {
        long j10;
        byte b10;
        long j11 = 0;
        if (size() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j12 = 0;
        long j13 = -7;
        boolean z11 = false;
        loop0: while (true) {
            V v10 = this.f18352q;
            p026bb.n.d(v10);
            byte[] bArr = v10.f18305a;
            int i11 = v10.f18306b;
            int i12 = v10.f18307c;
            while (true) {
                if (i11 >= i12) {
                    j10 = j11;
                    break;
                }
                b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j12 < -922337203685477580L) {
                        break loop0;
                    }
                    j10 = j11;
                    if (j12 == -922337203685477580L && i13 < j13) {
                        break loop0;
                    }
                    j12 = (j12 * 10) + ((long) i13);
                } else {
                    j10 = j11;
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j13--;
                    z10 = true;
                }
                i11++;
                i10++;
                j11 = j10;
            }
            if (i11 == i12) {
                this.f18352q = v10.b();
                W.b(v10);
            } else {
                v10.f18306b = i11;
            }
            if (z11 || this.f18352q == null) {
                v0(size() - ((long) i10));
                if (i10 >= (z10 ? 2 : 1)) {
                    return z10 ? j12 : -j12;
                }
                if (size() == j10) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + AbstractC1570e.k(S(j10)));
            }
            j11 = j10;
        }
        C1573h c1573hWriteByte = new C1573h().h0(j12).writeByte(b10);
        if (!z10) {
            c1573hWriteByte.readByte();
        }
        throw new NumberFormatException("Number too large: " + c1573hWriteByte.J0());
    }

    @Override // Wc.a0
    public long x(C1573h c1573h, long j10) {
        p026bb.n.g(c1573h, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j10 > size()) {
            j10 = size();
        }
        c1573h.C(this, j10);
        return j10;
    }

    public final C1576k x0() {
        if (size() <= 2147483647L) {
            return B0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    /* JADX INFO: renamed from: Wc.h$b */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C1573h.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (C1573h.this.size() > 0) {
                return C1573h.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C1573h.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            p026bb.n.g(bArr, "sink");
            return C1573h.this.read(bArr, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        p026bb.n.g(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            V vG0 = G0(1);
            int iMin = Math.min(i10, 8192 - vG0.f18307c);
            byteBuffer.get(vG0.f18305a, vG0.f18307c, iMin);
            i10 -= iMin;
            vG0.f18307c += iMin;
        }
        this.f18353r += (long) iRemaining;
        return iRemaining;
    }

    public int read(byte[] bArr, int i10, int i11) {
        p026bb.n.g(bArr, "sink");
        AbstractC1570e.b(bArr.length, i10, i11);
        V v10 = this.f18352q;
        if (v10 == null) {
            return -1;
        }
        int iMin = Math.min(i11, v10.f18307c - v10.f18306b);
        byte[] bArr2 = v10.f18305a;
        int i12 = v10.f18306b;
        AbstractC1193n.h(bArr2, bArr, i10, i12, i12 + iMin);
        v10.f18306b += iMin;
        v0(size() - ((long) iMin));
        if (v10.f18306b == v10.f18307c) {
            this.f18352q = v10.b();
            W.b(v10);
        }
        return iMin;
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C1573h y() {
        return this;
    }

    @Override // Wc.InterfaceC1574i
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public C1573h G() {
        return this;
    }

    @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // Wc.InterfaceC1575j
    public C1573h f() {
        return this;
    }

    @Override // Wc.InterfaceC1574i, Wc.Y, java.io.Flushable
    public void flush() {
    }
}
