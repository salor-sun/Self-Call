package Lb;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final m f8942B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static Sb.r f8943C = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f8944A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f8945s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8946t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f8947u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f8948v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f8949w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private u f8950x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private x f8951y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private byte f8952z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public m c(Sb.e eVar, Sb.g gVar) {
            return new m(eVar, gVar);
        }
    }

    static {
        m mVar = new m(true);
        f8942B = mVar;
        mVar.Z();
    }

    public static m K() {
        return f8942B;
    }

    private void Z() {
        List list = Collections.EMPTY_LIST;
        this.f8947u = list;
        this.f8948v = list;
        this.f8949w = list;
        this.f8950x = u.w();
        this.f8951y = x.u();
    }

    public static b a0() {
        return b.v();
    }

    public static b b0(m mVar) {
        return a0().k(mVar);
    }

    public static m d0(InputStream inputStream, Sb.g gVar) {
        return (m) f8943C.a(inputStream, gVar);
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public m h() {
        return f8942B;
    }

    public j M(int i10) {
        return (j) this.f8947u.get(i10);
    }

    public int N() {
        return this.f8947u.size();
    }

    public List O() {
        return this.f8947u;
    }

    public o P(int i10) {
        return (o) this.f8948v.get(i10);
    }

    public int Q() {
        return this.f8948v.size();
    }

    public List R() {
        return this.f8948v;
    }

    public s S(int i10) {
        return (s) this.f8949w.get(i10);
    }

    public int T() {
        return this.f8949w.size();
    }

    public List U() {
        return this.f8949w;
    }

    public u V() {
        return this.f8950x;
    }

    public x W() {
        return this.f8951y;
    }

    public boolean X() {
        return (this.f8946t & 1) == 1;
    }

    public boolean Y() {
        return (this.f8946t & 2) == 2;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b g() {
        return a0();
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8952z;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < N(); i10++) {
            if (!M(i10).d()) {
                this.f8952z = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < Q(); i11++) {
            if (!P(i11).d()) {
                this.f8952z = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < T(); i12++) {
            if (!S(i12).d()) {
                this.f8952z = (byte) 0;
                return false;
            }
        }
        if (X() && !V().d()) {
            this.f8952z = (byte) 0;
            return false;
        }
        if (r()) {
            this.f8952z = (byte) 1;
            return true;
        }
        this.f8952z = (byte) 0;
        return false;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        for (int i10 = 0; i10 < this.f8947u.size(); i10++) {
            fVar.c0(3, (Sb.p) this.f8947u.get(i10));
        }
        for (int i11 = 0; i11 < this.f8948v.size(); i11++) {
            fVar.c0(4, (Sb.p) this.f8948v.get(i11));
        }
        for (int i12 = 0; i12 < this.f8949w.size(); i12++) {
            fVar.c0(5, (Sb.p) this.f8949w.get(i12));
        }
        if ((this.f8946t & 1) == 1) {
            fVar.c0(30, this.f8950x);
        }
        if ((this.f8946t & 2) == 2) {
            fVar.c0(32, this.f8951y);
        }
        aVarY.a(200, fVar);
        fVar.h0(this.f8945s);
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public b c() {
        return b0(this);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8944A;
        if (i10 != -1) {
            return i10;
        }
        int iR = 0;
        for (int i11 = 0; i11 < this.f8947u.size(); i11++) {
            iR += Sb.f.r(3, (Sb.p) this.f8947u.get(i11));
        }
        for (int i12 = 0; i12 < this.f8948v.size(); i12++) {
            iR += Sb.f.r(4, (Sb.p) this.f8948v.get(i12));
        }
        for (int i13 = 0; i13 < this.f8949w.size(); i13++) {
            iR += Sb.f.r(5, (Sb.p) this.f8949w.get(i13));
        }
        if ((this.f8946t & 1) == 1) {
            iR += Sb.f.r(30, this.f8950x);
        }
        if ((this.f8946t & 2) == 2) {
            iR += Sb.f.r(32, this.f8951y);
        }
        int iT = iR + t() + this.f8945s.size();
        this.f8944A = iT;
        return iT;
    }

    private m(Sb.i.c cVar) {
        super(cVar);
        this.f8952z = (byte) -1;
        this.f8944A = -1;
        this.f8945s = cVar.j();
    }

    private m(boolean z10) {
        this.f8952z = (byte) -1;
        this.f8944A = -1;
        this.f8945s = Sb.d.f16273q;
    }

    private m(Sb.e eVar, Sb.g gVar) {
        this.f8952z = (byte) -1;
        this.f8944A = -1;
        Z();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 26) {
                            int i11 = (i10 == true ? 1 : 0) & 1;
                            i10 = i10;
                            if (i11 != 1) {
                                this.f8947u = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1;
                            }
                            this.f8947u.add(eVar.t(j.f8891N, gVar));
                        } else if (iJ == 34) {
                            int i12 = (i10 == true ? 1 : 0) & 2;
                            i10 = i10;
                            if (i12 != 2) {
                                this.f8948v = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 2;
                            }
                            this.f8948v.add(eVar.t(o.f8975N, gVar));
                        } else if (iJ != 42) {
                            if (iJ == 242) {
                                u.b bVarG = (this.f8946t & 1) == 1 ? this.f8950x.c() : null;
                                u uVar = (u) eVar.t(u.f9156y, gVar);
                                this.f8950x = uVar;
                                if (bVarG != null) {
                                    bVarG.k(uVar);
                                    this.f8950x = bVarG.o();
                                }
                                this.f8946t |= 1;
                            } else if (iJ != 258) {
                                if (!o(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                x.b bVarC = (this.f8946t & 2) == 2 ? this.f8951y.c() : null;
                                x xVar = (x) eVar.t(x.f9217w, gVar);
                                this.f8951y = xVar;
                                if (bVarC != null) {
                                    bVarC.k(xVar);
                                    this.f8951y = bVarC.o();
                                }
                                this.f8946t |= 2;
                            }
                        } else {
                            int i13 = (i10 == true ? 1 : 0) & 4;
                            i10 = i10;
                            if (i13 != 4) {
                                this.f8949w = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4;
                            }
                            this.f8949w.add(eVar.t(s.f9103H, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (((i10 == true ? 1 : 0) & 1) == 1) {
                        this.f8947u = Collections.unmodifiableList(this.f8947u);
                    }
                    if (((i10 == true ? 1 : 0) & 2) == 2) {
                        this.f8948v = Collections.unmodifiableList(this.f8948v);
                    }
                    if (((i10 == true ? 1 : 0) & 4) == 4) {
                        this.f8949w = Collections.unmodifiableList(this.f8949w);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f8945s = bVarY.j();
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
        if (((i10 == true ? 1 : 0) & 1) == 1) {
            this.f8947u = Collections.unmodifiableList(this.f8947u);
        }
        if (((i10 == true ? 1 : 0) & 2) == 2) {
            this.f8948v = Collections.unmodifiableList(this.f8948v);
        }
        if (((i10 == true ? 1 : 0) & 4) == 4) {
            this.f8949w = Collections.unmodifiableList(this.f8949w);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8945s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f8953t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private List f8954u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List f8955v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List f8956w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private u f8957x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private x f8958y;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f8954u = list;
            this.f8955v = list;
            this.f8956w = list;
            this.f8957x = u.w();
            this.f8958y = x.u();
            A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f8953t & 1) != 1) {
                this.f8954u = new ArrayList(this.f8954u);
                this.f8953t |= 1;
            }
        }

        private void x() {
            if ((this.f8953t & 2) != 2) {
                this.f8955v = new ArrayList(this.f8955v);
                this.f8953t |= 2;
            }
        }

        private void y() {
            if ((this.f8953t & 4) != 4) {
                this.f8956w = new ArrayList(this.f8956w);
                this.f8953t |= 4;
            }
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b k(m mVar) {
            if (mVar == m.K()) {
                return this;
            }
            if (!mVar.f8947u.isEmpty()) {
                if (this.f8954u.isEmpty()) {
                    this.f8954u = mVar.f8947u;
                    this.f8953t &= -2;
                } else {
                    w();
                    this.f8954u.addAll(mVar.f8947u);
                }
            }
            if (!mVar.f8948v.isEmpty()) {
                if (this.f8955v.isEmpty()) {
                    this.f8955v = mVar.f8948v;
                    this.f8953t &= -3;
                } else {
                    x();
                    this.f8955v.addAll(mVar.f8948v);
                }
            }
            if (!mVar.f8949w.isEmpty()) {
                if (this.f8956w.isEmpty()) {
                    this.f8956w = mVar.f8949w;
                    this.f8953t &= -5;
                } else {
                    y();
                    this.f8956w.addAll(mVar.f8949w);
                }
            }
            if (mVar.X()) {
                D(mVar.V());
            }
            if (mVar.Y()) {
                E(mVar.W());
            }
            p(mVar);
            l(j().b(mVar.f8945s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            m mVar = null;
            try {
                try {
                    m mVar2 = (m) m.f8943C.c(eVar, gVar);
                    if (mVar2 != null) {
                        k(mVar2);
                    }
                    return this;
                } catch (Sb.k e10) {
                    m mVar3 = (m) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        mVar = mVar3;
                        if (mVar != null) {
                            k(mVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (mVar != null) {
                    k(mVar);
                }
                throw th;
            }
        }

        public b D(u uVar) {
            if ((this.f8953t & 8) != 8 || this.f8957x == u.w()) {
                this.f8957x = uVar;
            } else {
                this.f8957x = u.E(this.f8957x).k(uVar).o();
            }
            this.f8953t |= 8;
            return this;
        }

        public b E(x xVar) {
            if ((this.f8953t & 16) != 16 || this.f8958y == x.u()) {
                this.f8958y = xVar;
            } else {
                this.f8958y = x.z(this.f8958y).k(xVar).o();
            }
            this.f8953t |= 16;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public m build() {
            m mVarT = t();
            if (mVarT.d()) {
                return mVarT;
            }
            throw Sb.a.AbstractC0236a.i(mVarT);
        }

        public m t() {
            m mVar = new m(this);
            int i10 = this.f8953t;
            if ((i10 & 1) == 1) {
                this.f8954u = Collections.unmodifiableList(this.f8954u);
                this.f8953t &= -2;
            }
            mVar.f8947u = this.f8954u;
            if ((this.f8953t & 2) == 2) {
                this.f8955v = Collections.unmodifiableList(this.f8955v);
                this.f8953t &= -3;
            }
            mVar.f8948v = this.f8955v;
            if ((this.f8953t & 4) == 4) {
                this.f8956w = Collections.unmodifiableList(this.f8956w);
                this.f8953t &= -5;
            }
            mVar.f8949w = this.f8956w;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            mVar.f8950x = this.f8957x;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            mVar.f8951y = this.f8958y;
            mVar.f8946t = i11;
            return mVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        private void A() {
        }
    }
}
