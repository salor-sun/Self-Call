package Lb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final x f9216v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Sb.r f9217w = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f9218r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f9219s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte f9220t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9221u;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public x c(Sb.e eVar, Sb.g gVar) {
            return new x(eVar, gVar);
        }
    }

    static {
        x xVar = new x(true);
        f9216v = xVar;
        xVar.x();
    }

    public static x u() {
        return f9216v;
    }

    private void x() {
        this.f9219s = Collections.EMPTY_LIST;
    }

    public static b y() {
        return b.q();
    }

    public static b z(x xVar) {
        return y().k(xVar);
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public b g() {
        return y();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b c() {
        return z(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f9220t;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f9220t = (byte) 1;
        return true;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        for (int i10 = 0; i10 < this.f9219s.size(); i10++) {
            fVar.c0(1, (Sb.p) this.f9219s.get(i10));
        }
        fVar.h0(this.f9218r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9221u;
        if (i10 != -1) {
            return i10;
        }
        int iR = 0;
        for (int i11 = 0; i11 < this.f9219s.size(); i11++) {
            iR += Sb.f.r(1, (Sb.p) this.f9219s.get(i11));
        }
        int size = iR + this.f9218r.size();
        this.f9221u = size;
        return size;
    }

    public int v() {
        return this.f9219s.size();
    }

    public List w() {
        return this.f9219s;
    }

    private x(Sb.i.b bVar) {
        super(bVar);
        this.f9220t = (byte) -1;
        this.f9221u = -1;
        this.f9218r = bVar.j();
    }

    private x(boolean z10) {
        this.f9220t = (byte) -1;
        this.f9221u = -1;
        this.f9218r = Sb.d.f16273q;
    }

    private x(Sb.e eVar, Sb.g gVar) {
        this.f9220t = (byte) -1;
        this.f9221u = -1;
        x();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ != 10) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            if (!z11) {
                                this.f9219s = new ArrayList();
                                z11 = true;
                            }
                            this.f9219s.add(eVar.t(w.f9186C, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (z11) {
                        this.f9219s = Collections.unmodifiableList(this.f9219s);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f9218r = bVarY.j();
                    }
                    l();
                    throw th;
                }
            } catch (Sb.k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new Sb.k(e11.getMessage()).i(this);
            }
        }
        if (z11) {
            this.f9219s = Collections.unmodifiableList(this.f9219s);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f9218r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f9222r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f9223s = Collections.EMPTY_LIST;

        private b() {
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f9222r & 1) != 1) {
                this.f9223s = new ArrayList(this.f9223s);
                this.f9222r |= 1;
            }
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public x build() {
            x xVarO = o();
            if (xVarO.d()) {
                return xVarO;
            }
            throw Sb.a.AbstractC0236a.i(xVarO);
        }

        public x o() {
            x xVar = new x(this);
            if ((this.f9222r & 1) == 1) {
                this.f9223s = Collections.unmodifiableList(this.f9223s);
                this.f9222r &= -2;
            }
            xVar.f9219s = this.f9223s;
            return xVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b k(x xVar) {
            if (xVar == x.u()) {
                return this;
            }
            if (!xVar.f9219s.isEmpty()) {
                if (this.f9223s.isEmpty()) {
                    this.f9223s = xVar.f9219s;
                    this.f9222r &= -2;
                } else {
                    r();
                    this.f9223s.addAll(xVar.f9219s);
                }
            }
            l(j().b(xVar.f9218r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            x xVar = null;
            try {
                try {
                    x xVar2 = (x) x.f9217w.c(eVar, gVar);
                    if (xVar2 != null) {
                        k(xVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    x xVar3 = (x) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        xVar = xVar3;
                        if (xVar != null) {
                            k(xVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (xVar != null) {
                    k(xVar);
                }
                throw th;
            }
        }

        private void t() {
        }
    }
}
