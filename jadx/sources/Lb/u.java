package Lb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends Sb.i implements Sb.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final u f9155x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Sb.r f9156y = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Sb.d f9157r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9158s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f9159t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f9160u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f9161v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9162w;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public u c(Sb.e eVar, Sb.g gVar) {
            return new u(eVar, gVar);
        }
    }

    static {
        u uVar = new u(true);
        f9155x = uVar;
        uVar.C();
    }

    private void C() {
        this.f9159t = Collections.EMPTY_LIST;
        this.f9160u = -1;
    }

    public static b D() {
        return b.q();
    }

    public static b E(u uVar) {
        return D().k(uVar);
    }

    public static u w() {
        return f9155x;
    }

    public List A() {
        return this.f9159t;
    }

    public boolean B() {
        return (this.f9158s & 1) == 1;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b g() {
        return D();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b c() {
        return E(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f9161v;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < z(); i10++) {
            if (!y(i10).d()) {
                this.f9161v = (byte) 0;
                return false;
            }
        }
        this.f9161v = (byte) 1;
        return true;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        for (int i10 = 0; i10 < this.f9159t.size(); i10++) {
            fVar.c0(1, (Sb.p) this.f9159t.get(i10));
        }
        if ((this.f9158s & 1) == 1) {
            fVar.Z(2, this.f9160u);
        }
        fVar.h0(this.f9157r);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f9162w;
        if (i10 != -1) {
            return i10;
        }
        int iO = 0;
        for (int i11 = 0; i11 < this.f9159t.size(); i11++) {
            iO += Sb.f.r(1, (Sb.p) this.f9159t.get(i11));
        }
        if ((this.f9158s & 1) == 1) {
            iO += Sb.f.o(2, this.f9160u);
        }
        int size = iO + this.f9157r.size();
        this.f9162w = size;
        return size;
    }

    public int x() {
        return this.f9160u;
    }

    public r y(int i10) {
        return (r) this.f9159t.get(i10);
    }

    public int z() {
        return this.f9159t.size();
    }

    private u(Sb.i.b bVar) {
        super(bVar);
        this.f9161v = (byte) -1;
        this.f9162w = -1;
        this.f9157r = bVar.j();
    }

    private u(boolean z10) {
        this.f9161v = (byte) -1;
        this.f9162w = -1;
        this.f9157r = Sb.d.f16273q;
    }

    private u(Sb.e eVar, Sb.g gVar) {
        this.f9161v = (byte) -1;
        this.f9162w = -1;
        C();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 10) {
                            if (!z11) {
                                this.f9159t = new ArrayList();
                                z11 = true;
                            }
                            this.f9159t.add(eVar.t(r.f9048L, gVar));
                        } else if (iJ != 16) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            this.f9158s |= 1;
                            this.f9160u = eVar.r();
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (z11) {
                        this.f9159t = Collections.unmodifiableList(this.f9159t);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f9157r = bVarY.j();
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
            this.f9159t = Collections.unmodifiableList(this.f9159t);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f9157r = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.b implements Sb.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f9163r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f9164s = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f9165t = -1;

        private b() {
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f9163r & 1) != 1) {
                this.f9164s = new ArrayList(this.f9164s);
                this.f9163r |= 1;
            }
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public u build() {
            u uVarO = o();
            if (uVarO.d()) {
                return uVarO;
            }
            throw Sb.a.AbstractC0236a.i(uVarO);
        }

        public u o() {
            u uVar = new u(this);
            int i10 = this.f9163r;
            if ((i10 & 1) == 1) {
                this.f9164s = Collections.unmodifiableList(this.f9164s);
                this.f9163r &= -2;
            }
            uVar.f9159t = this.f9164s;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            uVar.f9160u = this.f9165t;
            uVar.f9158s = i11;
            return uVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b k(u uVar) {
            if (uVar == u.w()) {
                return this;
            }
            if (!uVar.f9159t.isEmpty()) {
                if (this.f9164s.isEmpty()) {
                    this.f9164s = uVar.f9159t;
                    this.f9163r &= -2;
                } else {
                    r();
                    this.f9164s.addAll(uVar.f9159t);
                }
            }
            if (uVar.B()) {
                w(uVar.x());
            }
            l(j().b(uVar.f9157r));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            u uVar = null;
            try {
                try {
                    u uVar2 = (u) u.f9156y.c(eVar, gVar);
                    if (uVar2 != null) {
                        k(uVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    u uVar3 = (u) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        uVar = uVar3;
                        if (uVar != null) {
                            k(uVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (uVar != null) {
                    k(uVar);
                }
                throw th;
            }
        }

        public b w(int i10) {
            this.f9163r |= 2;
            this.f9165t = i10;
            return this;
        }

        private void t() {
        }
    }
}
