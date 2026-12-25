package Pc;

import Wc.C1573h;
import Wc.InterfaceC1574i;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Closeable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f13100w = new a(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Logger f13101x = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1574i f13102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f13103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C1573h f13104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f13105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f13106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d.b f13107v;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(InterfaceC1574i interfaceC1574i, boolean z10) {
        p026bb.n.g(interfaceC1574i, "sink");
        this.f13102q = interfaceC1574i;
        this.f13103r = z10;
        C1573h c1573h = new C1573h();
        this.f13104s = c1573h;
        this.f13105t = 16384;
        this.f13107v = new d.b(0, false, c1573h, 3, null);
    }

    private final void P(int i10, long j10) {
        while (j10 > 0) {
            long jMin = Math.min(this.f13105t, j10);
            j10 -= jMin;
            m(i10, (int) jMin, 9, j10 == 0 ? 4 : 0);
            this.f13102q.C(this.f13104s, jMin);
        }
    }

    public final synchronized void B(int i10, int i11, List list) {
        p026bb.n.g(list, "requestHeaders");
        if (this.f13106u) {
            throw new IOException("closed");
        }
        this.f13107v.g(list);
        long size = this.f13104s.size();
        int iMin = (int) Math.min(((long) this.f13105t) - 4, size);
        long j10 = iMin;
        m(i10, iMin + 4, 5, size == j10 ? 4 : 0);
        this.f13102q.writeInt(i11 & Integer.MAX_VALUE);
        this.f13102q.C(this.f13104s, j10);
        if (size > j10) {
            P(i10, size - j10);
        }
    }

    public final synchronized void E(int i10, b bVar) {
        p026bb.n.g(bVar, "errorCode");
        if (this.f13106u) {
            throw new IOException("closed");
        }
        if (bVar.f() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m(i10, 4, 3, 0);
        this.f13102q.writeInt(bVar.f());
        this.f13102q.flush();
    }

    public final synchronized void J(m mVar) {
        int i10;
        try {
            p026bb.n.g(mVar, "settings");
            if (this.f13106u) {
                throw new IOException("closed");
            }
            int i11 = 0;
            m(0, mVar.i() * 6, 4, 0);
            while (i11 < 10) {
                if (mVar.f(i11)) {
                    if (i11 != 4) {
                        i10 = i11 != 7 ? i11 : 4;
                    } else {
                        i10 = 3;
                    }
                    this.f13102q.writeShort(i10);
                    this.f13102q.writeInt(mVar.a(i11));
                }
                i11++;
            }
            this.f13102q.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void M(int i10, long j10) {
        if (this.f13106u) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        m(i10, 4, 8, 0);
        this.f13102q.writeInt((int) j10);
        this.f13102q.flush();
    }

    public final synchronized void a(m mVar) {
        try {
            p026bb.n.g(mVar, "peerSettings");
            if (this.f13106u) {
                throw new IOException("closed");
            }
            this.f13105t = mVar.e(this.f13105t);
            if (mVar.b() != -1) {
                this.f13107v.e(mVar.b());
            }
            m(0, 0, 4, 1);
            this.f13102q.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f13106u) {
                throw new IOException("closed");
            }
            if (this.f13103r) {
                Logger logger = f13101x;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Ic.e.t(">> CONNECTION " + e.f12970b.q(), new Object[0]));
                }
                this.f13102q.S0(e.f12970b);
                this.f13102q.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f13106u = true;
        this.f13102q.close();
    }

    public final synchronized void e(boolean z10, int i10, C1573h c1573h, int i11) {
        if (this.f13106u) {
            throw new IOException("closed");
        }
        j(i10, z10 ? 1 : 0, c1573h, i11);
    }

    public final synchronized void flush() {
        if (this.f13106u) {
            throw new IOException("closed");
        }
        this.f13102q.flush();
    }

    public final void j(int i10, int i11, C1573h c1573h, int i12) {
        m(i10, i12, 0, i11);
        if (i12 > 0) {
            InterfaceC1574i interfaceC1574i = this.f13102q;
            p026bb.n.d(c1573h);
            interfaceC1574i.C(c1573h, i12);
        }
    }

    public final void m(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        Logger logger = f13101x;
        if (logger.isLoggable(Level.FINE)) {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            logger.fine(e.f12969a.c(false, i14, i15, i16, i17));
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        if (i15 > this.f13105t) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f13105t + ": " + i15).toString());
        }
        if ((Integer.MIN_VALUE & i14) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i14).toString());
        }
        Ic.e.c0(this.f13102q, i15);
        this.f13102q.writeByte(i16 & 255);
        this.f13102q.writeByte(i17 & 255);
        this.f13102q.writeInt(Integer.MAX_VALUE & i14);
    }

    public final synchronized void o(int i10, b bVar, byte[] bArr) {
        try {
            p026bb.n.g(bVar, "errorCode");
            p026bb.n.g(bArr, "debugData");
            if (this.f13106u) {
                throw new IOException("closed");
            }
            if (bVar.f() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m(0, bArr.length + 8, 7, 0);
            this.f13102q.writeInt(i10);
            this.f13102q.writeInt(bVar.f());
            if (!(bArr.length == 0)) {
                this.f13102q.write(bArr);
            }
            this.f13102q.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void s(boolean z10, int i10, List list) {
        p026bb.n.g(list, "headerBlock");
        if (this.f13106u) {
            throw new IOException("closed");
        }
        this.f13107v.g(list);
        long size = this.f13104s.size();
        long jMin = Math.min(this.f13105t, size);
        int i11 = size == jMin ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        m(i10, (int) jMin, 1, i11);
        this.f13102q.C(this.f13104s, jMin);
        if (size > jMin) {
            P(i10, size - jMin);
        }
    }

    public final int u() {
        return this.f13105t;
    }

    public final synchronized void z(boolean z10, int i10, int i11) {
        if (this.f13106u) {
            throw new IOException("closed");
        }
        m(0, 8, 6, z10 ? 1 : 0);
        this.f13102q.writeInt(i10);
        this.f13102q.writeInt(i11);
        this.f13102q.flush();
    }
}
