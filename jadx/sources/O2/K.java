package O2;

import G1.AbstractC0879a;
import G1.Y;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC2472p {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p102h2.u f11880v = new p102h2.u() { // from class: O2.J
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return K.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f11884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final G1.H f11885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseIntArray f11886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final L.c f11887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final E2.r.a f11888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseArray f11889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SparseBooleanArray f11890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SparseBooleanArray f11891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final I f11892l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private H f11893m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p102h2.r f11894n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11895o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11896p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11897q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11898r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private L f11899s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11900t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f11901u;

    public K(int i10, E2.r.a aVar) {
        this(1, i10, aVar, new G1.M(0L), new C1214j(0), 112800);
    }

    private void A() {
        this.f11890j.clear();
        this.f11889i.clear();
        SparseArray sparseArrayA = this.f11887g.a();
        int size = sparseArrayA.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f11889i.put(sparseArrayA.keyAt(i10), (L) sparseArrayA.valueAt(i10));
        }
        this.f11889i.put(0, new E(new a()));
        this.f11899s = null;
    }

    private boolean B(int i10) {
        return this.f11881a == 2 || this.f11896p || !this.f11891k.get(i10, false);
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new K(1, E2.r.a.f4536a)};
    }

    static /* synthetic */ int m(K k10) {
        int i10 = k10.f11895o;
        k10.f11895o = i10 + 1;
        return i10;
    }

    private boolean x(InterfaceC2473q interfaceC2473q) {
        byte[] bArrF = this.f11885e.f();
        if (9400 - this.f11885e.g() < 188) {
            int iA = this.f11885e.a();
            if (iA > 0) {
                System.arraycopy(bArrF, this.f11885e.g(), bArrF, 0, iA);
            }
            this.f11885e.Z(bArrF, iA);
        }
        while (this.f11885e.a() < 188) {
            int iJ = this.f11885e.j();
            int i10 = interfaceC2473q.read(bArrF, iJ, 9400 - iJ);
            if (i10 == -1) {
                return false;
            }
            this.f11885e.a0(iJ + i10);
        }
        return true;
    }

    private int y() throws D1.J {
        int iG = this.f11885e.g();
        int iJ = this.f11885e.j();
        int iA = M.a(this.f11885e.f(), iG, iJ);
        this.f11885e.b0(iA);
        int i10 = iA + 188;
        if (i10 <= iJ) {
            this.f11900t = 0;
            return i10;
        }
        int i11 = this.f11900t + (iA - iG);
        this.f11900t = i11;
        if (this.f11881a != 2 || i11 <= 376) {
            return i10;
        }
        throw D1.J.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    private void z(long j10) {
        if (this.f11897q) {
            return;
        }
        this.f11897q = true;
        if (this.f11892l.b() == -9223372036854775807L) {
            this.f11894n.g(new h2.J.b(this.f11892l.b()));
            return;
        }
        H h10 = new H(this.f11892l.c(), this.f11892l.b(), j10, this.f11901u, this.f11883c);
        this.f11893m = h10;
        this.f11894n.g(h10.b());
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        H h10;
        AbstractC0879a.g(this.f11881a != 2);
        int size = this.f11884d.size();
        for (int i10 = 0; i10 < size; i10++) {
            G1.M m10 = (G1.M) this.f11884d.get(i10);
            boolean z10 = m10.f() == -9223372036854775807L;
            if (!z10) {
                long jD = m10.d();
                z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
            }
            if (z10) {
                m10.i(j11);
            }
        }
        if (j11 != 0 && (h10 = this.f11893m) != null) {
            h10.h(j11);
        }
        this.f11885e.X(0);
        this.f11886f.clear();
        for (int i11 = 0; i11 < this.f11889i.size(); i11++) {
            ((L) this.f11889i.valueAt(i11)).c();
        }
        this.f11900t = 0;
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        if ((this.f11882b & 1) == 0) {
            rVar = new E2.s(rVar, this.f11888h);
        }
        this.f11894n = rVar;
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        byte[] bArrF = this.f11885e.f();
        interfaceC2473q.o(bArrF, 0, 940);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    interfaceC2473q.m(i10);
                    return true;
                }
                if (bArrF[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, p102h2.I i10) throws D1.J {
        int i11;
        long length = interfaceC2473q.getLength();
        boolean z10 = this.f11881a == 2;
        if (this.f11896p) {
            if (length != -1 && !z10 && !this.f11892l.d()) {
                return this.f11892l.e(interfaceC2473q, i10, this.f11901u);
            }
            z(length);
            if (this.f11898r) {
                this.f11898r = false;
                b(0L, 0L);
                if (interfaceC2473q.getPosition() != 0) {
                    i10.f36864a = 0L;
                    return 1;
                }
            }
            H h10 = this.f11893m;
            if (h10 != null && h10.d()) {
                return this.f11893m.c(interfaceC2473q, i10);
            }
        }
        if (!x(interfaceC2473q)) {
            for (int i12 = 0; i12 < this.f11889i.size(); i12++) {
                L l10 = (L) this.f11889i.valueAt(i12);
                if (l10 instanceof y) {
                    y yVar = (y) l10;
                    if (yVar.d(z10)) {
                        yVar.b(new G1.H(), 1);
                    }
                }
            }
            return -1;
        }
        int iY = y();
        int iJ = this.f11885e.j();
        if (iY > iJ) {
            return 0;
        }
        int iV = this.f11885e.v();
        if ((8388608 & iV) != 0) {
            this.f11885e.b0(iY);
            return 0;
        }
        int i13 = (4194304 & iV) != 0 ? 1 : 0;
        int i14 = (2096896 & iV) >> 8;
        boolean z11 = (iV & 32) != 0;
        L l11 = (iV & 16) != 0 ? (L) this.f11889i.get(i14) : null;
        if (l11 == null) {
            this.f11885e.b0(iY);
            return 0;
        }
        if (this.f11881a != 2) {
            int i15 = iV & 15;
            i11 = 0;
            int i16 = this.f11886f.get(i14, i15 - 1);
            this.f11886f.put(i14, i15);
            if (i16 == i15) {
                this.f11885e.b0(iY);
                return 0;
            }
            if (i15 != ((i16 + 1) & 15)) {
                l11.c();
            }
        } else {
            i11 = 0;
        }
        if (z11) {
            int iM = this.f11885e.M();
            i13 |= (this.f11885e.M() & 64) != 0 ? 2 : i11;
            this.f11885e.c0(iM - 1);
        }
        boolean z12 = this.f11896p;
        if (B(i14)) {
            this.f11885e.a0(iY);
            l11.b(this.f11885e, i13);
            this.f11885e.a0(iJ);
        }
        if (this.f11881a != 2 && !z12 && this.f11896p && length != -1) {
            this.f11898r = true;
        }
        this.f11885e.b0(iY);
        return i11;
    }

    public K(int i10, int i11, E2.r.a aVar, G1.M m10, L.c cVar, int i12) {
        this.f11887g = (L.c) AbstractC0879a.e(cVar);
        this.f11883c = i12;
        this.f11881a = i10;
        this.f11882b = i11;
        this.f11888h = aVar;
        if (i10 == 1 || i10 == 2) {
            this.f11884d = Collections.singletonList(m10);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f11884d = arrayList;
            arrayList.add(m10);
        }
        this.f11885e = new G1.H(new byte[9400], 0);
        this.f11890j = new SparseBooleanArray();
        this.f11891k = new SparseBooleanArray();
        this.f11889i = new SparseArray();
        this.f11886f = new SparseIntArray();
        this.f11892l = new I(i12);
        this.f11894n = p102h2.r.f37039j;
        this.f11901u = -1;
        A();
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }

    private class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G1.G f11902a = new G1.G(new byte[4]);

        public a() {
        }

        @Override // O2.D
        public void b(G1.H h10) {
            if (h10.M() == 0 && (h10.M() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                h10.c0(6);
                int iA = h10.a() / 4;
                for (int i10 = 0; i10 < iA; i10++) {
                    h10.p(this.f11902a, 4);
                    int iH = this.f11902a.h(16);
                    this.f11902a.r(3);
                    if (iH == 0) {
                        this.f11902a.r(13);
                    } else {
                        int iH2 = this.f11902a.h(13);
                        if (K.this.f11889i.get(iH2) == null) {
                            K.this.f11889i.put(iH2, new E(K.this.new b(iH2)));
                            K.m(K.this);
                        }
                    }
                }
                if (K.this.f11881a != 2) {
                    K.this.f11889i.remove(0);
                }
            }
        }

        @Override // O2.D
        public void a(G1.M m10, p102h2.r rVar, L.d dVar) {
        }
    }

    private class b implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G1.G f11904a = new G1.G(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f11905b = new SparseArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f11906c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f11907d;

        public b(int i10) {
            this.f11907d = i10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        private L.b c(G1.H h10, int i10) {
            int i11;
            int iG = h10.g();
            int i12 = iG + i10;
            int i13 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iM = 0;
            while (h10.g() < i12) {
                int iM2 = h10.M();
                int iG2 = h10.g() + h10.M();
                if (iG2 > i12) {
                    break;
                }
                if (iM2 == 5) {
                    long jO = h10.O();
                    if (jO == 1094921523) {
                        i13 = 129;
                    } else if (jO == 1161904947) {
                        i13 = 135;
                    } else if (jO == 1094921524) {
                        i13 = 172;
                    } else if (jO == 1212503619) {
                        i13 = 36;
                    }
                } else if (iM2 == 106) {
                    i13 = 129;
                } else if (iM2 == 122) {
                    i13 = 135;
                } else if (iM2 == 127) {
                    int iM3 = h10.M();
                    if (iM3 == 21) {
                        i13 = 172;
                    } else if (iM3 == 14) {
                        i13 = 136;
                    } else if (iM3 == 33) {
                        i13 = 139;
                    }
                } else {
                    if (iM2 == 123) {
                        i11 = 138;
                    } else if (iM2 == 10) {
                        String strTrim = h10.J(3).trim();
                        iM = h10.M();
                        str = strTrim;
                    } else if (iM2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (h10.g() < iG2) {
                            String strTrim2 = h10.J(3).trim();
                            int iM4 = h10.M();
                            byte[] bArr = new byte[4];
                            h10.q(bArr, 0, 4);
                            arrayList2.add(new L.a(strTrim2, iM4, bArr));
                        }
                        arrayList = arrayList2;
                        i13 = 89;
                    } else if (iM2 == 111) {
                        i11 = 257;
                    }
                    i13 = i11;
                }
                h10.c0(iG2 - h10.g());
            }
            h10.b0(i12);
            return new L.b(i13, str, iM, arrayList, Arrays.copyOfRange(h10.f(), iG, i12));
        }

        @Override // O2.D
        public void b(G1.H h10) {
            G1.M m10;
            if (h10.M() != 2) {
                return;
            }
            if (K.this.f11881a == 1 || K.this.f11881a == 2 || K.this.f11895o == 1) {
                m10 = (G1.M) K.this.f11884d.get(0);
            } else {
                m10 = new G1.M(((G1.M) K.this.f11884d.get(0)).d());
                K.this.f11884d.add(m10);
            }
            if ((h10.M() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                return;
            }
            h10.c0(1);
            int iU = h10.U();
            int i10 = 3;
            h10.c0(3);
            h10.p(this.f11904a, 2);
            this.f11904a.r(3);
            int i11 = 13;
            K.this.f11901u = this.f11904a.h(13);
            h10.p(this.f11904a, 2);
            int i12 = 4;
            this.f11904a.r(4);
            h10.c0(this.f11904a.h(12));
            if (K.this.f11881a == 2 && K.this.f11899s == null) {
                L.b bVar = new L.b(21, null, 0, null, Y.f6145f);
                K k10 = K.this;
                k10.f11899s = k10.f11887g.b(21, bVar);
                if (K.this.f11899s != null) {
                    K.this.f11899s.a(m10, K.this.f11894n, new L.d(iU, 21, 8192));
                }
            }
            this.f11905b.clear();
            this.f11906c.clear();
            int iA = h10.a();
            while (iA > 0) {
                h10.p(this.f11904a, 5);
                int iH = this.f11904a.h(8);
                this.f11904a.r(i10);
                int iH2 = this.f11904a.h(i11);
                this.f11904a.r(i12);
                int iH3 = this.f11904a.h(12);
                L.b bVarC = c(h10, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarC.f11912a;
                }
                iA -= iH3 + 5;
                int i13 = K.this.f11881a == 2 ? iH : iH2;
                if (!K.this.f11890j.get(i13)) {
                    L lB = (K.this.f11881a == 2 && iH == 21) ? K.this.f11899s : K.this.f11887g.b(iH, bVarC);
                    if (K.this.f11881a != 2 || iH2 < this.f11906c.get(i13, 8192)) {
                        this.f11906c.put(i13, iH2);
                        this.f11905b.put(i13, lB);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f11906c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f11906c.keyAt(i14);
                int iValueAt = this.f11906c.valueAt(i14);
                K.this.f11890j.put(iKeyAt, true);
                K.this.f11891k.put(iValueAt, true);
                L l10 = (L) this.f11905b.valueAt(i14);
                if (l10 != null) {
                    if (l10 != K.this.f11899s) {
                        l10.a(m10, K.this.f11894n, new L.d(iU, iKeyAt, 8192));
                    }
                    K.this.f11889i.put(iValueAt, l10);
                }
            }
            if (K.this.f11881a == 2) {
                if (K.this.f11896p) {
                    return;
                }
                K.this.f11894n.r();
                K.this.f11895o = 0;
                K.this.f11896p = true;
                return;
            }
            K.this.f11889i.remove(this.f11907d);
            K k11 = K.this;
            k11.f11895o = k11.f11881a == 1 ? 0 : K.this.f11895o - 1;
            if (K.this.f11895o == 0) {
                K.this.f11894n.r();
                K.this.f11896p = true;
            }
        }

        @Override // O2.D
        public void a(G1.M m10, p102h2.r rVar, L.d dVar) {
        }
    }
}
