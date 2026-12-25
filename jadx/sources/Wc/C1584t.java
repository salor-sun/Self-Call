package Wc;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: Wc.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1584t implements a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private byte f18394q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final U f18395r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Inflater f18396s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C1585u f18397t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CRC32 f18398u;

    public C1584t(a0 a0Var) {
        p026bb.n.g(a0Var, "source");
        U u10 = new U(a0Var);
        this.f18395r = u10;
        Inflater inflater = new Inflater(true);
        this.f18396s = inflater;
        this.f18397t = new C1585u((InterfaceC1575j) u10, inflater);
        this.f18398u = new CRC32();
    }

    private final void a(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        throw new IOException(str + ": actual 0x" + p308vc.q.r0(AbstractC1570e.l(i11), 8, '0') + " != expected 0x" + p308vc.q.r0(AbstractC1570e.l(i10), 8, '0'));
    }

    private final void b() throws IOException {
        this.f18395r.g0(10L);
        byte bS = this.f18395r.f18301r.S(3L);
        boolean z10 = ((bS >> 1) & 1) == 1;
        if (z10) {
            j(this.f18395r.f18301r, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f18395r.readShort());
        this.f18395r.skip(8L);
        if (((bS >> 2) & 1) == 1) {
            this.f18395r.g0(2L);
            if (z10) {
                j(this.f18395r.f18301r, 0L, 2L);
            }
            long jC0 = this.f18395r.f18301r.c0() & 65535;
            this.f18395r.g0(jC0);
            if (z10) {
                j(this.f18395r.f18301r, 0L, jC0);
            }
            this.f18395r.skip(jC0);
        }
        if (((bS >> 3) & 1) == 1) {
            long jA = this.f18395r.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z10) {
                j(this.f18395r.f18301r, 0L, jA + 1);
            }
            this.f18395r.skip(jA + 1);
        }
        if (((bS >> 4) & 1) == 1) {
            long jA2 = this.f18395r.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                j(this.f18395r.f18301r, 0L, jA2 + 1);
            }
            this.f18395r.skip(jA2 + 1);
        }
        if (z10) {
            a("FHCRC", this.f18395r.c0(), (short) this.f18398u.getValue());
            this.f18398u.reset();
        }
    }

    private final void e() throws IOException {
        a("CRC", this.f18395r.I0(), (int) this.f18398u.getValue());
        a("ISIZE", this.f18395r.I0(), (int) this.f18396s.getBytesWritten());
    }

    private final void j(C1573h c1573h, long j10, long j11) {
        V v10 = c1573h.f18352q;
        p026bb.n.d(v10);
        while (true) {
            int i10 = v10.f18307c;
            int i11 = v10.f18306b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            v10 = v10.f18310f;
            p026bb.n.d(v10);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) v10.f18306b) + j10);
            int iMin = (int) Math.min(v10.f18307c - i12, j11);
            this.f18398u.update(v10.f18305a, i12, iMin);
            j11 -= (long) iMin;
            v10 = v10.f18310f;
            p026bb.n.d(v10);
            j10 = 0;
        }
    }

    @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18397t.close();
    }

    @Override // Wc.a0
    public b0 g() {
        return this.f18395r.g();
    }

    @Override // Wc.a0
    public long x(C1573h c1573h, long j10) throws IOException {
        C1584t c1584t;
        p026bb.n.g(c1573h, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f18394q == 0) {
            b();
            this.f18394q = (byte) 1;
        }
        if (this.f18394q == 1) {
            long size = c1573h.size();
            long jX = this.f18397t.x(c1573h, j10);
            if (jX != -1) {
                j(c1573h, size, jX);
                return jX;
            }
            c1584t = this;
            c1584t.f18394q = (byte) 2;
        } else {
            c1584t = this;
        }
        if (c1584t.f18394q == 2) {
            e();
            c1584t.f18394q = (byte) 3;
            if (!c1584t.f18395r.t0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
