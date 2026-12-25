package Pc;

import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1575j;
import Wc.a0;
import Wc.b0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Closeable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f13060u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Logger f13061v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1575j f13062q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f13063r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f13064s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d.a f13065t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Logger a() {
            return h.f13061v;
        }

        public final int b(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i12 + " > remaining length " + i10);
        }

        private a() {
        }
    }

    public interface c {
        void a(int i10, Pc.b bVar);

        void b(int i10, Pc.b bVar, C1576k c1576k);

        void d(boolean z10, int i10, int i11, List list);

        void e(int i10, long j10);

        void f(boolean z10, int i10, InterfaceC1575j interfaceC1575j, int i11);

        void i(int i10, int i11, List list);

        void k();

        void l(boolean z10, m mVar);

        void m(boolean z10, int i10, int i11);

        void n(int i10, int i11, int i12, boolean z10);
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        p026bb.n.f(logger, "getLogger(Http2::class.java.name)");
        f13061v = logger;
    }

    public h(InterfaceC1575j interfaceC1575j, boolean z10) {
        p026bb.n.g(interfaceC1575j, "source");
        this.f13062q = interfaceC1575j;
        this.f13063r = z10;
        b bVar = new b(interfaceC1575j);
        this.f13064s = bVar;
        this.f13065t = new d.a(bVar, 4096, 0, 4, null);
    }

    private final void B(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 == 5) {
            if (i12 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            z(cVar, i12);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i10 + " != 5");
        }
    }

    private final void E(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iD = (i11 & 8) != 0 ? Ic.e.d(this.f13062q.readByte(), 255) : 0;
        cVar.i(i12, this.f13062q.readInt() & Integer.MAX_VALUE, o(f13060u.b(i10 - 4, i11, iD), iD, i11, i12));
    }

    private final void J(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i10 + " != 4");
        }
        if (i12 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i13 = this.f13062q.readInt();
        Pc.b bVarA = Pc.b.f12928r.a(i13);
        if (bVarA != null) {
            cVar.a(i12, bVarA);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i13);
    }

    private final void M(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i11 & 1) != 0) {
            if (i10 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.k();
            return;
        }
        if (i10 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i10);
        }
        m mVar = new m();
        p111hb.d dVarP = p111hb.g.p(p111hb.g.q(0, i10), 6);
        int iN = dVarP.n();
        int iO = dVarP.o();
        int iP = dVarP.p();
        if ((iP > 0 && iN <= iO) || (iP < 0 && iO <= iN)) {
            while (true) {
                int iE = Ic.e.e(this.f13062q.readShort(), 65535);
                int i13 = this.f13062q.readInt();
                if (iE != 2) {
                    if (iE == 3) {
                        iE = 4;
                    } else if (iE != 4) {
                        if (iE == 5 && (i13 < 16384 || i13 > 16777215)) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i13);
                        }
                    } else {
                        if (i13 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iE = 7;
                    }
                } else if (i13 != 0 && i13 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                mVar.h(iE, i13);
                if (iN != iO) {
                    iN += iP;
                }
            }
        }
        cVar.l(false, mVar);
    }

    private final void P(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i10);
        }
        long jF = Ic.e.f(this.f13062q.readInt(), 2147483647L);
        if (jF == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.e(i12, jF);
    }

    private final void j(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iD = (i11 & 8) != 0 ? Ic.e.d(this.f13062q.readByte(), 255) : 0;
        cVar.f(z10, i12, this.f13062q, f13060u.b(i10, i11, iD));
        this.f13062q.skip(iD);
    }

    private final void m(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i13 = this.f13062q.readInt();
        int i14 = this.f13062q.readInt();
        int i15 = i10 - 8;
        Pc.b bVarA = Pc.b.f12928r.a(i14);
        if (bVarA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i14);
        }
        C1576k c1576kK0 = C1576k.f18364u;
        if (i15 > 0) {
            c1576kK0 = this.f13062q.k0(i15);
        }
        cVar.b(i13, bVarA, c1576kK0);
    }

    private final List o(int i10, int i11, int i12, int i13) throws IOException {
        this.f13064s.j(i10);
        b bVar = this.f13064s;
        bVar.m(bVar.a());
        this.f13064s.o(i11);
        this.f13064s.e(i12);
        this.f13064s.s(i13);
        this.f13065t.k();
        return this.f13065t.e();
    }

    private final void s(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        int iD = (i11 & 8) != 0 ? Ic.e.d(this.f13062q.readByte(), 255) : 0;
        if ((i11 & 32) != 0) {
            z(cVar, i12);
            i10 -= 5;
        }
        cVar.d(z10, i12, -1, o(f13060u.b(i10, i11, iD), iD, i11, i12));
    }

    private final void u(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.m((i11 & 1) != 0, this.f13062q.readInt(), this.f13062q.readInt());
    }

    private final void z(c cVar, int i10) {
        int i11 = this.f13062q.readInt();
        cVar.n(i10, i11 & Integer.MAX_VALUE, Ic.e.d(this.f13062q.readByte(), 255) + 1, (Integer.MIN_VALUE & i11) != 0);
    }

    public final boolean b(boolean z10, c cVar) throws IOException {
        p026bb.n.g(cVar, "handler");
        try {
            this.f13062q.g0(9L);
            int iK = Ic.e.K(this.f13062q);
            if (iK > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iK);
            }
            int iD = Ic.e.d(this.f13062q.readByte(), 255);
            int iD2 = Ic.e.d(this.f13062q.readByte(), 255);
            int i10 = this.f13062q.readInt() & Integer.MAX_VALUE;
            Logger logger = f13061v;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.f12969a.c(true, i10, iK, iD, iD2));
            }
            if (z10 && iD != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + e.f12969a.b(iD));
            }
            switch (iD) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    j(cVar, iK, iD2, i10);
                    return true;
                case 1:
                    s(cVar, iK, iD2, i10);
                    return true;
                case 2:
                    B(cVar, iK, iD2, i10);
                    return true;
                case 3:
                    J(cVar, iK, iD2, i10);
                    return true;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    M(cVar, iK, iD2, i10);
                    return true;
                case 5:
                    E(cVar, iK, iD2, i10);
                    return true;
                case 6:
                    u(cVar, iK, iD2, i10);
                    return true;
                case 7:
                    m(cVar, iK, iD2, i10);
                    return true;
                case 8:
                    P(cVar, iK, iD2, i10);
                    return true;
                default:
                    this.f13062q.skip(iK);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13062q.close();
    }

    public final void e(c cVar) throws IOException {
        p026bb.n.g(cVar, "handler");
        if (this.f13063r) {
            if (!b(true, cVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        InterfaceC1575j interfaceC1575j = this.f13062q;
        C1576k c1576k = e.f12970b;
        C1576k c1576kK0 = interfaceC1575j.k0(c1576k.J());
        Logger logger = f13061v;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Ic.e.t("<< CONNECTION " + c1576kK0.q(), new Object[0]));
        }
        if (p026bb.n.c(c1576k, c1576kK0)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + c1576kK0.P());
    }

    public static final class b implements a0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final InterfaceC1575j f13066q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f13067r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f13068s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f13069t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f13070u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f13071v;

        public b(InterfaceC1575j interfaceC1575j) {
            p026bb.n.g(interfaceC1575j, "source");
            this.f13066q = interfaceC1575j;
        }

        private final void b() throws IOException {
            int i10 = this.f13069t;
            int iK = Ic.e.K(this.f13066q);
            this.f13070u = iK;
            this.f13067r = iK;
            int iD = Ic.e.d(this.f13066q.readByte(), 255);
            this.f13068s = Ic.e.d(this.f13066q.readByte(), 255);
            a aVar = h.f13060u;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(e.f12969a.c(true, this.f13069t, this.f13067r, iD, this.f13068s));
            }
            int i11 = this.f13066q.readInt() & Integer.MAX_VALUE;
            this.f13069t = i11;
            if (iD == 9) {
                if (i11 != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iD + " != TYPE_CONTINUATION");
            }
        }

        public final int a() {
            return this.f13070u;
        }

        public final void e(int i10) {
            this.f13068s = i10;
        }

        @Override // Wc.a0
        public b0 g() {
            return this.f13066q.g();
        }

        public final void j(int i10) {
            this.f13070u = i10;
        }

        public final void m(int i10) {
            this.f13067r = i10;
        }

        public final void o(int i10) {
            this.f13071v = i10;
        }

        public final void s(int i10) {
            this.f13069t = i10;
        }

        @Override // Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            p026bb.n.g(c1573h, "sink");
            while (true) {
                int i10 = this.f13070u;
                if (i10 != 0) {
                    long jX = this.f13066q.x(c1573h, Math.min(j10, i10));
                    if (jX == -1) {
                        return -1L;
                    }
                    this.f13070u -= (int) jX;
                    return jX;
                }
                this.f13066q.skip(this.f13071v);
                this.f13071v = 0;
                if ((this.f13068s & 4) != 0) {
                    return -1L;
                }
                b();
            }
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
