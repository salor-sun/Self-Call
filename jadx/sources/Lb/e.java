package Lb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Sb.i.d implements Sb.q {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final e f8804A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static Sb.r f8805B = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Sb.d f8806s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8807t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8808u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f8809v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f8810w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List f8811x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f8812y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f8813z;

    static class a extends Sb.b {
        a() {
        }

        @Override // Sb.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public e c(Sb.e eVar, Sb.g gVar) {
            return new e(eVar, gVar);
        }
    }

    static {
        e eVar = new e(true);
        f8804A = eVar;
        eVar.T();
    }

    public static e L() {
        return f8804A;
    }

    private void T() {
        this.f8808u = 6;
        List list = Collections.EMPTY_LIST;
        this.f8809v = list;
        this.f8810w = list;
        this.f8811x = list;
    }

    public static b U() {
        return b.v();
    }

    public static b V(e eVar) {
        return U().k(eVar);
    }

    public d J(int i10) {
        return (d) this.f8811x.get(i10);
    }

    public int K() {
        return this.f8811x.size();
    }

    @Override // Sb.q
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public e h() {
        return f8804A;
    }

    public int N() {
        return this.f8808u;
    }

    public v O(int i10) {
        return (v) this.f8809v.get(i10);
    }

    public int P() {
        return this.f8809v.size();
    }

    public List Q() {
        return this.f8809v;
    }

    public List R() {
        return this.f8810w;
    }

    public boolean S() {
        return (this.f8807t & 1) == 1;
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public b g() {
        return U();
    }

    @Override // Sb.p
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b c() {
        return V(this);
    }

    @Override // Sb.q
    public final boolean d() {
        byte b10 = this.f8812y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < P(); i10++) {
            if (!O(i10).d()) {
                this.f8812y = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < K(); i11++) {
            if (!J(i11).d()) {
                this.f8812y = (byte) 0;
                return false;
            }
        }
        if (r()) {
            this.f8812y = (byte) 1;
            return true;
        }
        this.f8812y = (byte) 0;
        return false;
    }

    @Override // Sb.p
    public void e(Sb.f fVar) throws IOException {
        f();
        Sb.i.d.a aVarY = y();
        if ((this.f8807t & 1) == 1) {
            fVar.Z(1, this.f8808u);
        }
        for (int i10 = 0; i10 < this.f8809v.size(); i10++) {
            fVar.c0(2, (Sb.p) this.f8809v.get(i10));
        }
        for (int i11 = 0; i11 < this.f8810w.size(); i11++) {
            fVar.Z(31, ((Integer) this.f8810w.get(i11)).intValue());
        }
        for (int i12 = 0; i12 < this.f8811x.size(); i12++) {
            fVar.c0(32, (Sb.p) this.f8811x.get(i12));
        }
        aVarY.a(19000, fVar);
        fVar.h0(this.f8806s);
    }

    @Override // Sb.p
    public int f() {
        int i10 = this.f8813z;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.f8807t & 1) == 1 ? Sb.f.o(1, this.f8808u) : 0;
        for (int i11 = 0; i11 < this.f8809v.size(); i11++) {
            iO += Sb.f.r(2, (Sb.p) this.f8809v.get(i11));
        }
        int iP = 0;
        for (int i12 = 0; i12 < this.f8810w.size(); i12++) {
            iP += Sb.f.p(((Integer) this.f8810w.get(i12)).intValue());
        }
        int size = iO + iP + (R().size() * 2);
        for (int i13 = 0; i13 < this.f8811x.size(); i13++) {
            size += Sb.f.r(32, (Sb.p) this.f8811x.get(i13));
        }
        int iT = size + t() + this.f8806s.size();
        this.f8813z = iT;
        return iT;
    }

    private e(Sb.i.c cVar) {
        super(cVar);
        this.f8812y = (byte) -1;
        this.f8813z = -1;
        this.f8806s = cVar.j();
    }

    private e(boolean z10) {
        this.f8812y = (byte) -1;
        this.f8813z = -1;
        this.f8806s = Sb.d.f16273q;
    }

    private e(Sb.e eVar, Sb.g gVar) {
        this.f8812y = (byte) -1;
        this.f8813z = -1;
        T();
        Sb.d.b bVarY = Sb.d.y();
        Sb.f fVarI = Sb.f.I(bVarY, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iJ = eVar.J();
                    if (iJ != 0) {
                        if (iJ == 8) {
                            this.f8807t |= 1;
                            this.f8808u = eVar.r();
                        } else if (iJ == 18) {
                            if ((i10 & 2) != 2) {
                                this.f8809v = new ArrayList();
                                i10 |= 2;
                            }
                            this.f8809v.add(eVar.t(v.f9167D, gVar));
                        } else if (iJ == 248) {
                            if ((i10 & 4) != 4) {
                                this.f8810w = new ArrayList();
                                i10 |= 4;
                            }
                            this.f8810w.add(Integer.valueOf(eVar.r()));
                        } else if (iJ == 250) {
                            int i11 = eVar.i(eVar.z());
                            if ((i10 & 4) != 4 && eVar.e() > 0) {
                                this.f8810w = new ArrayList();
                                i10 |= 4;
                            }
                            while (eVar.e() > 0) {
                                this.f8810w.add(Integer.valueOf(eVar.r()));
                            }
                            eVar.h(i11);
                        } else if (iJ != 258) {
                            if (!o(eVar, fVarI, gVar, iJ)) {
                            }
                        } else {
                            if ((i10 & 8) != 8) {
                                this.f8811x = new ArrayList();
                                i10 |= 8;
                            }
                            this.f8811x.add(eVar.t(d.f8794y, gVar));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 2) == 2) {
                        this.f8809v = Collections.unmodifiableList(this.f8809v);
                    }
                    if ((i10 & 4) == 4) {
                        this.f8810w = Collections.unmodifiableList(this.f8810w);
                    }
                    if ((i10 & 8) == 8) {
                        this.f8811x = Collections.unmodifiableList(this.f8811x);
                    }
                    try {
                        fVarI.H();
                    } catch (IOException unused) {
                    } finally {
                        this.f8806s = bVarY.j();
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
        if ((i10 & 2) == 2) {
            this.f8809v = Collections.unmodifiableList(this.f8809v);
        }
        if ((i10 & 4) == 4) {
            this.f8810w = Collections.unmodifiableList(this.f8810w);
        }
        if ((i10 & 8) == 8) {
            this.f8811x = Collections.unmodifiableList(this.f8811x);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f8806s = bVarY.j();
        }
        l();
    }

    public static final class b extends Sb.i.c implements Sb.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f8814t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f8815u = 6;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List f8816v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private List f8817w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List f8818x;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f8816v = list;
            this.f8817w = list;
            this.f8818x = list;
            A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b v() {
            return new b();
        }

        private void w() {
            if ((this.f8814t & 8) != 8) {
                this.f8818x = new ArrayList(this.f8818x);
                this.f8814t |= 8;
            }
        }

        private void x() {
            if ((this.f8814t & 2) != 2) {
                this.f8816v = new ArrayList(this.f8816v);
                this.f8814t |= 2;
            }
        }

        private void y() {
            if ((this.f8814t & 4) != 4) {
                this.f8817w = new ArrayList(this.f8817w);
                this.f8814t |= 4;
            }
        }

        @Override // Sb.i.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b k(e eVar) {
            if (eVar == e.L()) {
                return this;
            }
            if (eVar.S()) {
                D(eVar.N());
            }
            if (!eVar.f8809v.isEmpty()) {
                if (this.f8816v.isEmpty()) {
                    this.f8816v = eVar.f8809v;
                    this.f8814t &= -3;
                } else {
                    x();
                    this.f8816v.addAll(eVar.f8809v);
                }
            }
            if (!eVar.f8810w.isEmpty()) {
                if (this.f8817w.isEmpty()) {
                    this.f8817w = eVar.f8810w;
                    this.f8814t &= -5;
                } else {
                    y();
                    this.f8817w.addAll(eVar.f8810w);
                }
            }
            if (!eVar.f8811x.isEmpty()) {
                if (this.f8818x.isEmpty()) {
                    this.f8818x = eVar.f8811x;
                    this.f8814t &= -9;
                } else {
                    w();
                    this.f8818x.addAll(eVar.f8811x);
                }
            }
            p(eVar);
            l(j().b(eVar.f8806s));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // Sb.p.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b s(Sb.e eVar, Sb.g gVar) throws Throwable {
            e eVar2 = null;
            try {
                try {
                    e eVar3 = (e) e.f8805B.c(eVar, gVar);
                    if (eVar3 != null) {
                        k(eVar3);
                    }
                    return this;
                } catch (Sb.k e10) {
                    e eVar4 = (e) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        eVar2 = eVar4;
                        if (eVar2 != null) {
                            k(eVar2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (eVar2 != null) {
                    k(eVar2);
                }
                throw th;
            }
        }

        public b D(int i10) {
            this.f8814t |= 1;
            this.f8815u = i10;
            return this;
        }

        @Override // Sb.p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public e build() {
            e eVarT = t();
            if (eVarT.d()) {
                return eVarT;
            }
            throw Sb.a.AbstractC0236a.i(eVarT);
        }

        public e t() {
            e eVar = new e(this);
            int i10 = (this.f8814t & 1) != 1 ? 0 : 1;
            eVar.f8808u = this.f8815u;
            if ((this.f8814t & 2) == 2) {
                this.f8816v = Collections.unmodifiableList(this.f8816v);
                this.f8814t &= -3;
            }
            eVar.f8809v = this.f8816v;
            if ((this.f8814t & 4) == 4) {
                this.f8817w = Collections.unmodifiableList(this.f8817w);
                this.f8814t &= -5;
            }
            eVar.f8810w = this.f8817w;
            if ((this.f8814t & 8) == 8) {
                this.f8818x = Collections.unmodifiableList(this.f8818x);
                this.f8814t &= -9;
            }
            eVar.f8811x = this.f8818x;
            eVar.f8807t = i10;
            return eVar;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return v().k(t());
        }

        private void A() {
        }
    }
}
