package Lb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final f f8819v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Sb.r f8820w = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f8821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f8822s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte f8823t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8824u;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public f c(Sb.e eVar, Sb.g gVar) {
            return new f(eVar, gVar);
        }
    }

    static {
        f fVar = new f(true);
        f8819v = fVar;
        fVar.x();
    }

    public static f u() {
        return f8819v;
    }

    private void x() {
        this.f8822s = Collections.EMPTY_LIST;
    }

    public static b y() {
        return b.q();
    }

    public static b z(f fVar) {
        return y().k(fVar);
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
        byte b10 = this.f8823t;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < w(); i10++) {
            if (!v(i10).d()) {
                this.f8823t = (byte) 0;
                return false;
            }
        }
        this.f8823t = (byte) 1;
        return true;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        for (int i10 = 0; i10 < this.f8822s.size(); i10++) {
            fVar.c0(1, (Sb.p) this.f8822s.get(i10));
        }
        fVar.h0(this.f8821r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8824u;
        if (i10 != -1) {
            return i10;
        }
        int iR = 0;
        for (int i11 = 0; i11 < this.f8822s.size(); i11++) {
            iR += Sb.f.r(1, (Sb.p) this.f8822s.get(i11));
        }
        int size = iR + this.f8821r.size();
        this.f8824u = size;
        return size;
    }

    public g v(int i10) {
        return (g) this.f8822s.get(i10);
    }

    public int w() {
        return this.f8822s.size();
    }

    private f(Sb.i.b bVar) {
        super(bVar);
        this.f8823t = (byte) -1;
        this.f8824u = -1;
        this.f8821r = bVar.j();
    }

    private f(boolean z10) {
        this.f8823t = (byte) -1;
        this.f8824u = -1;
        this.f8821r = Sb.d.f16273q;
    }

    private f(Sb.e eVar, Sb.g gVar) {
        this.f8823t = (byte) -1;
        this.f8824u = -1;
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
                                this.f8822s = new ArrayList();
                                z11 = true;
                            }
                            this.f8822s.add(eVar.t(g.f8827A, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (z11) {
                        this.f8822s = Collections.unmodifiableList(this.f8822s);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f8821r = bVarY.j();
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
            this.f8822s = Collections.unmodifiableList(this.f8822s);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8821r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f8825r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f8826s = Collections.EMPTY_LIST;

        private b() {
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f8825r & 1) != 1) {
                this.f8826s = new ArrayList(this.f8826s);
                this.f8825r |= 1;
            }
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public f build() {
            f fVarO = o();
            if (fVarO.d()) {
                return fVarO;
            }
            throw Sb.a.AbstractC0236a.i(fVarO);
        }

        public f o() {
            f fVar = new f(this);
            if ((this.f8825r & 1) == 1) {
                this.f8826s = Collections.unmodifiableList(this.f8826s);
                this.f8825r &= -2;
            }
            fVar.f8822s = this.f8826s;
            return fVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b k(f fVar) {
            if (fVar == f.u()) {
                return this;
            }
            if (!fVar.f8822s.isEmpty()) {
                if (this.f8826s.isEmpty()) {
                    this.f8826s = fVar.f8822s;
                    this.f8825r &= -2;
                } else {
                    r();
                    this.f8826s.addAll(fVar.f8822s);
                }
            }
            l(j().b(fVar.f8821r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            f fVar = null;
            try {
                try {
                    f fVar2 = (f) f.f8820w.c(eVar, gVar);
                    if (fVar2 != null) {
                        k(fVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    f fVar3 = (f) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        fVar = fVar3;
                        if (fVar != null) {
                            k(fVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (fVar != null) {
                    k(fVar);
                }
                throw th;
            }
        }

        private void t() {
        }
    }
}
