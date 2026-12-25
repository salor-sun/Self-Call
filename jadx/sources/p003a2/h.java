package p003a2;

import D1.C0739v;
import D1.I;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import K1.f;
import L1.F;
import L1.M;
import Q1.t;
import Q1.u;
import Z1.B;
import Z1.C1614y;
import Z1.L;
import Z1.b0;
import Z1.c0;
import Z1.d0;
import androidx.media3.exoplayer.C1849q0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p046d2.k;
import p046d2.m;

/* JADX INFO: loaded from: classes.dex */
public class h implements c0, d0, m.b, m.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final ArrayList f19841A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final List f19842B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final b0 f19843C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final b0[] f19844D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final c f19845E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private e f19846F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private C0739v f19847G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private b f19848H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f19849I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f19850J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f19851K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private p003a2.a f19852L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f19853M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f19854N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    boolean f19855O;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f19856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int[] f19857r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final C0739v[] f19858s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean[] f19859t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final i f19860u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d0.a f19861v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final L.a f19862w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final k f19863x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final m f19864y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final g f19865z;

    public interface b {
        void b(h hVar);
    }

    public h(int i10, int[] iArr, C0739v[] c0739vArr, i iVar, d0.a aVar, p046d2.b bVar, long j10, u uVar, t.a aVar2, k kVar, L.a aVar3, boolean z10, p060e2.a aVar4) {
        this.f19856q = i10;
        int i11 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f19857r = iArr;
        this.f19858s = c0739vArr == null ? new C0739v[0] : c0739vArr;
        this.f19860u = iVar;
        this.f19861v = aVar;
        this.f19862w = aVar3;
        this.f19863x = kVar;
        this.f19853M = z10;
        this.f19864y = aVar4 != null ? new m(aVar4) : new m("ChunkSampleStream");
        this.f19865z = new g();
        ArrayList arrayList = new ArrayList();
        this.f19841A = arrayList;
        this.f19842B = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f19844D = new b0[length];
        this.f19859t = new boolean[length];
        int i12 = length + 1;
        int[] iArr2 = new int[i12];
        b0[] b0VarArr = new b0[i12];
        b0 b0VarL = b0.l(bVar, uVar, aVar2);
        this.f19843C = b0VarL;
        iArr2[0] = i10;
        b0VarArr[0] = b0VarL;
        while (i11 < length) {
            b0 b0VarM = b0.m(bVar);
            this.f19844D[i11] = b0VarM;
            int i13 = i11 + 1;
            b0VarArr[i13] = b0VarM;
            iArr2[i13] = this.f19857r[i11];
            i11 = i13;
        }
        this.f19845E = new c(iArr2, b0VarArr);
        this.f19849I = j10;
        this.f19850J = j10;
    }

    private void D(int i10) {
        int iMin = Math.min(S(i10, 0), this.f19851K);
        if (iMin > 0) {
            Y.j1(this.f19841A, 0, iMin);
            this.f19851K -= iMin;
        }
    }

    private void E(int i10) {
        AbstractC0879a.g(!this.f19864y.j());
        int size = this.f19841A.size();
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (!J(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = I().f19837h;
        p003a2.a aVarF = F(i10);
        if (this.f19841A.isEmpty()) {
            this.f19849I = this.f19850J;
        }
        this.f19855O = false;
        this.f19862w.y(this.f19856q, aVarF.f19836g, j10);
    }

    private p003a2.a F(int i10) {
        p003a2.a aVar = (p003a2.a) this.f19841A.get(i10);
        ArrayList arrayList = this.f19841A;
        Y.j1(arrayList, i10, arrayList.size());
        this.f19851K = Math.max(this.f19851K, this.f19841A.size());
        int i11 = 0;
        this.f19843C.w(aVar.i(0));
        while (true) {
            b0[] b0VarArr = this.f19844D;
            if (i11 >= b0VarArr.length) {
                return aVar;
            }
            b0 b0Var = b0VarArr[i11];
            i11++;
            b0Var.w(aVar.i(i11));
        }
    }

    private p003a2.a I() {
        ArrayList arrayList = this.f19841A;
        return (p003a2.a) arrayList.get(arrayList.size() - 1);
    }

    private boolean J(int i10) {
        int iF;
        p003a2.a aVar = (p003a2.a) this.f19841A.get(i10);
        if (this.f19843C.F() > aVar.i(0)) {
            return true;
        }
        int i11 = 0;
        do {
            b0[] b0VarArr = this.f19844D;
            if (i11 >= b0VarArr.length) {
                return false;
            }
            iF = b0VarArr[i11].F();
            i11++;
        } while (iF <= aVar.i(i11));
        return true;
    }

    private boolean K(e eVar) {
        return eVar instanceof p003a2.a;
    }

    private void M() {
        int iS = S(this.f19843C.F(), this.f19851K - 1);
        while (true) {
            int i10 = this.f19851K;
            if (i10 > iS) {
                return;
            }
            this.f19851K = i10 + 1;
            N(i10);
        }
    }

    private void N(int i10) {
        p003a2.a aVar = (p003a2.a) this.f19841A.get(i10);
        C0739v c0739v = aVar.f19833d;
        if (!c0739v.equals(this.f19847G)) {
            this.f19862w.j(this.f19856q, c0739v, aVar.f19834e, aVar.f19835f, aVar.f19836g);
        }
        this.f19847G = c0739v;
    }

    private int S(int i10, int i11) {
        do {
            i11++;
            if (i11 >= this.f19841A.size()) {
                return this.f19841A.size() - 1;
            }
        } while (((p003a2.a) this.f19841A.get(i11)).i(0) <= i10);
        return i11 - 1;
    }

    private void V() {
        this.f19843C.X();
        for (b0 b0Var : this.f19844D) {
            b0Var.X();
        }
    }

    public boolean C() {
        try {
            return this.f19854N;
        } finally {
            this.f19854N = false;
        }
    }

    public void G(long j10) {
        AbstractC0879a.g(!this.f19864y.j());
        if (L() || j10 == -9223372036854775807L || this.f19841A.isEmpty()) {
            return;
        }
        p003a2.a aVarI = I();
        long j11 = aVarI.f19801l;
        if (j11 == -9223372036854775807L) {
            j11 = aVarI.f19837h;
        }
        if (j11 <= j10) {
            return;
        }
        long jC = this.f19843C.C();
        if (jC <= j10) {
            return;
        }
        this.f19843C.u(Math.max(j10, this.f19843C.D() + 1));
        for (b0 b0Var : this.f19844D) {
            b0Var.u(Math.max(j10, b0Var.D() + 1));
        }
        this.f19862w.y(this.f19856q, j10, jC);
    }

    public i H() {
        return this.f19860u;
    }

    boolean L() {
        return this.f19849I != -9223372036854775807L;
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void p(e eVar, long j10, long j11, boolean z10) {
        this.f19846F = null;
        this.f19852L = null;
        C1614y c1614y = new C1614y(eVar.f19830a, eVar.f19831b, eVar.f(), eVar.e(), j10, j11, eVar.a());
        this.f19863x.c(eVar.f19830a);
        this.f19862w.m(c1614y, eVar.f19832c, this.f19856q, eVar.f19833d, eVar.f19834e, eVar.f19835f, eVar.f19836g, eVar.f19837h);
        if (z10) {
            return;
        }
        if (L()) {
            V();
        } else if (K(eVar)) {
            F(this.f19841A.size() - 1);
            if (this.f19841A.isEmpty()) {
                this.f19849I = this.f19850J;
            }
        }
        this.f19861v.g(this);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void w(e eVar, long j10, long j11) {
        this.f19846F = null;
        this.f19860u.i(eVar);
        C1614y c1614y = new C1614y(eVar.f19830a, eVar.f19831b, eVar.f(), eVar.e(), j10, j11, eVar.a());
        this.f19863x.c(eVar.f19830a);
        this.f19862w.p(c1614y, eVar.f19832c, this.f19856q, eVar.f19833d, eVar.f19834e, eVar.f19835f, eVar.f19836g, eVar.f19837h);
        this.f19861v.g(this);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public m.c t(e eVar, long j10, long j11, IOException iOException, int i10) {
        m.c cVarH;
        long jA = eVar.a();
        boolean zK = K(eVar);
        int size = this.f19841A.size() - 1;
        boolean z10 = (jA != 0 && zK && J(size)) ? false : true;
        C1614y c1614y = new C1614y(eVar.f19830a, eVar.f19831b, eVar.f(), eVar.e(), j10, j11, jA);
        k.c cVar = new k.c(c1614y, new B(eVar.f19832c, this.f19856q, eVar.f19833d, eVar.f19834e, eVar.f19835f, Y.B1(eVar.f19836g), Y.B1(eVar.f19837h)), iOException, i10);
        if (!this.f19860u.k(eVar, z10, cVar, this.f19863x)) {
            cVarH = null;
        } else if (z10) {
            cVarH = m.f34160f;
            if (zK) {
                AbstractC0879a.g(F(size) == eVar);
                if (this.f19841A.isEmpty()) {
                    this.f19849I = this.f19850J;
                }
            }
        } else {
            AbstractC0899v.i("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarH = null;
        }
        if (cVarH == null) {
            long jA2 = this.f19863x.a(cVar);
            cVarH = jA2 != -9223372036854775807L ? m.h(false, jA2) : m.f34161g;
        }
        boolean zC = cVarH.c();
        this.f19862w.r(c1614y, eVar.f19832c, this.f19856q, eVar.f19833d, eVar.f19834e, eVar.f19835f, eVar.f19836g, eVar.f19837h, iOException, !zC);
        if (!zC) {
            this.f19846F = null;
            this.f19863x.c(eVar.f19830a);
            this.f19861v.g(this);
        }
        return cVarH;
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void n(e eVar, long j10, long j11, int i10) {
        this.f19862w.v(i10 == 0 ? new C1614y(eVar.f19830a, eVar.f19831b, j10) : new C1614y(eVar.f19830a, eVar.f19831b, eVar.f(), eVar.e(), j10, j11, eVar.a()), eVar.f19832c, this.f19856q, eVar.f19833d, eVar.f19834e, eVar.f19835f, eVar.f19836g, eVar.f19837h, i10);
    }

    public void T() {
        U(null);
    }

    public void U(b bVar) {
        this.f19848H = bVar;
        this.f19843C.T();
        for (b0 b0Var : this.f19844D) {
            b0Var.T();
        }
        this.f19864y.m(this);
    }

    public void W(long j10) throws Throwable {
        p003a2.a aVar;
        boolean zB0;
        this.f19850J = j10;
        int i10 = 0;
        this.f19853M = false;
        if (L()) {
            this.f19849I = j10;
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 < this.f19841A.size()) {
                aVar = (p003a2.a) this.f19841A.get(i11);
                long j11 = aVar.f19836g;
                if (j11 == j10 && aVar.f19800k == -9223372036854775807L) {
                    break;
                } else if (j11 <= j10) {
                    i11++;
                }
            }
            aVar = null;
            break;
        }
        if (aVar != null) {
            zB0 = this.f19843C.a0(aVar.i(0));
        } else {
            long jC = c();
            zB0 = this.f19843C.b0(j10, jC == Long.MIN_VALUE || j10 < jC);
        }
        if (zB0) {
            this.f19851K = S(this.f19843C.F(), 0);
            b0[] b0VarArr = this.f19844D;
            int length = b0VarArr.length;
            while (i10 < length) {
                b0VarArr[i10].b0(j10, true);
                i10++;
            }
            return;
        }
        this.f19849I = j10;
        this.f19855O = false;
        this.f19841A.clear();
        this.f19851K = 0;
        if (!this.f19864y.j()) {
            this.f19864y.g();
            V();
            return;
        }
        this.f19843C.s();
        b0[] b0VarArr2 = this.f19844D;
        int length2 = b0VarArr2.length;
        while (i10 < length2) {
            b0VarArr2[i10].s();
            i10++;
        }
        this.f19864y.f();
    }

    public a X(long j10, int i10) throws Throwable {
        for (int i11 = 0; i11 < this.f19844D.length; i11++) {
            if (this.f19857r[i11] == i10) {
                AbstractC0879a.g(!this.f19859t[i11]);
                this.f19859t[i11] = true;
                this.f19844D[i11].b0(j10, true);
                return new a(this, this.f19844D[i11], i11);
            }
        }
        throw new IllegalStateException();
    }

    @Override // Z1.d0
    public boolean a(C1849q0 c1849q0) {
        List list;
        long j10;
        if (this.f19855O || this.f19864y.j() || this.f19864y.i()) {
            return false;
        }
        boolean zL = L();
        if (zL) {
            list = Collections.EMPTY_LIST;
            j10 = this.f19849I;
        } else {
            list = this.f19842B;
            j10 = I().f19837h;
        }
        this.f19860u.f(c1849q0, j10, list, this.f19865z);
        g gVar = this.f19865z;
        boolean z10 = gVar.f19840b;
        e eVar = gVar.f19839a;
        gVar.a();
        if (z10) {
            this.f19849I = -9223372036854775807L;
            this.f19855O = true;
            return true;
        }
        if (eVar == null) {
            return false;
        }
        this.f19846F = eVar;
        if (K(eVar)) {
            p003a2.a aVar = (p003a2.a) eVar;
            if (zL) {
                long j11 = aVar.f19836g;
                long j12 = this.f19849I;
                if (j11 < j12) {
                    this.f19843C.d0(j12);
                    for (b0 b0Var : this.f19844D) {
                        b0Var.d0(this.f19849I);
                    }
                    if (this.f19853M) {
                        C0739v c0739v = aVar.f19833d;
                        this.f19854N = !I.a(c0739v.f3357o, c0739v.f3353k);
                    }
                }
                this.f19853M = false;
                this.f19849I = -9223372036854775807L;
            }
            aVar.k(this.f19845E);
            this.f19841A.add(aVar);
        } else if (eVar instanceof l) {
            ((l) eVar).g(this.f19845E);
        }
        this.f19864y.n(eVar, this, this.f19863x.b(eVar.f19832c));
        return true;
    }

    @Override // Z1.c0
    public void b() throws IOException {
        this.f19864y.b();
        this.f19843C.P();
        if (this.f19864y.j()) {
            return;
        }
        this.f19860u.b();
    }

    @Override // Z1.d0
    public long c() {
        if (L()) {
            return this.f19849I;
        }
        if (this.f19855O) {
            return Long.MIN_VALUE;
        }
        return I().f19837h;
    }

    @Override // Z1.d0
    public boolean d() {
        return this.f19864y.j();
    }

    public long e(long j10, M m10) {
        return this.f19860u.e(j10, m10);
    }

    @Override // Z1.c0
    public boolean g() {
        return !L() && this.f19843C.N(this.f19855O);
    }

    @Override // Z1.d0
    public long h() {
        if (this.f19855O) {
            return Long.MIN_VALUE;
        }
        if (L()) {
            return this.f19849I;
        }
        long jMax = this.f19850J;
        p003a2.a aVarI = I();
        if (!aVarI.h()) {
            if (this.f19841A.size() > 1) {
                ArrayList arrayList = this.f19841A;
                aVarI = (p003a2.a) arrayList.get(arrayList.size() - 2);
            } else {
                aVarI = null;
            }
        }
        if (aVarI != null) {
            jMax = Math.max(jMax, aVarI.f19837h);
        }
        return Math.max(jMax, this.f19843C.C());
    }

    @Override // Z1.d0
    public void i(long j10) {
        if (this.f19864y.i() || L()) {
            return;
        }
        if (!this.f19864y.j()) {
            int iJ = this.f19860u.j(j10, this.f19842B);
            if (iJ < this.f19841A.size()) {
                E(iJ);
                return;
            }
            return;
        }
        e eVar = (e) AbstractC0879a.e(this.f19846F);
        if (!(K(eVar) && J(this.f19841A.size() - 1)) && this.f19860u.g(j10, eVar, this.f19842B)) {
            this.f19864y.f();
            if (K(eVar)) {
                this.f19852L = (p003a2.a) eVar;
            }
        }
    }

    @Override // d2.m.f
    public void o() {
        this.f19843C.V();
        for (b0 b0Var : this.f19844D) {
            b0Var.V();
        }
        this.f19860u.a();
        b bVar = this.f19848H;
        if (bVar != null) {
            bVar.b(this);
        }
    }

    @Override // Z1.c0
    public int r(long j10) throws Throwable {
        if (L()) {
            return 0;
        }
        int iH = this.f19843C.H(j10, this.f19855O);
        p003a2.a aVar = this.f19852L;
        if (aVar != null) {
            iH = Math.min(iH, aVar.i(0) - this.f19843C.F());
        }
        this.f19843C.g0(iH);
        M();
        return iH;
    }

    @Override // Z1.c0
    public int s(F f10, f fVar, int i10) {
        if (L()) {
            return -3;
        }
        p003a2.a aVar = this.f19852L;
        if (aVar != null && aVar.i(0) <= this.f19843C.F()) {
            return -3;
        }
        M();
        return this.f19843C.U(f10, fVar, i10, this.f19855O);
    }

    public void v(long j10, boolean z10) {
        if (L()) {
            return;
        }
        int iA = this.f19843C.A();
        this.f19843C.r(j10, z10, true);
        int iA2 = this.f19843C.A();
        if (iA2 > iA) {
            long jB = this.f19843C.B();
            int i10 = 0;
            while (true) {
                b0[] b0VarArr = this.f19844D;
                if (i10 >= b0VarArr.length) {
                    break;
                }
                b0VarArr[i10].r(jB, z10, this.f19859t[i10]);
                i10++;
            }
        }
        D(iA2);
    }

    public final class a implements c0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final h f19866q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final b0 f19867r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f19868s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f19869t;

        public a(h hVar, b0 b0Var, int i10) {
            this.f19866q = hVar;
            this.f19867r = b0Var;
            this.f19868s = i10;
        }

        private void a() {
            if (this.f19869t) {
                return;
            }
            h.this.f19862w.j(h.this.f19857r[this.f19868s], h.this.f19858s[this.f19868s], 0, null, h.this.f19850J);
            this.f19869t = true;
        }

        public void c() {
            AbstractC0879a.g(h.this.f19859t[this.f19868s]);
            h.this.f19859t[this.f19868s] = false;
        }

        @Override // Z1.c0
        public boolean g() {
            return !h.this.L() && this.f19867r.N(h.this.f19855O);
        }

        @Override // Z1.c0
        public int r(long j10) throws Throwable {
            if (h.this.L()) {
                return 0;
            }
            int iH = this.f19867r.H(j10, h.this.f19855O);
            if (h.this.f19852L != null) {
                iH = Math.min(iH, h.this.f19852L.i(this.f19868s + 1) - this.f19867r.F());
            }
            this.f19867r.g0(iH);
            if (iH > 0) {
                a();
            }
            return iH;
        }

        @Override // Z1.c0
        public int s(F f10, f fVar, int i10) {
            if (h.this.L()) {
                return -3;
            }
            if (h.this.f19852L != null && h.this.f19852L.i(this.f19868s + 1) <= this.f19867r.F()) {
                return -3;
            }
            a();
            return this.f19867r.U(f10, fVar, i10, h.this.f19855O);
        }

        @Override // Z1.c0
        public void b() {
        }
    }
}
