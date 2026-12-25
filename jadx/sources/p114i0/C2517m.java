package p114i0;

import I.c;
import androidx.compose.ui.e;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;
import p128j0.b;
import p170m0.i;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.t0;
import p198o0.u0;
import p225q.C2878x;
import p225q.L;

/* JADX INFO: renamed from: i0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2517m extends C2518n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.c f37479c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f37482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C2521q f37483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f37484h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f37480d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2878x f37481e = new C2878x(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f37485i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f37486j = true;

    public C2517m(e.c cVar) {
        this.f37479c = cVar;
    }

    private final void j() {
        this.f37481e.c();
        this.f37482f = null;
    }

    private final boolean m(C2521q c2521q, C2521q c2521q2) {
        if (c2521q == null || c2521q.c().size() != c2521q2.c().size()) {
            return true;
        }
        int size = c2521q2.c().size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!Z.e.j(((C) c2521q.c().get(i10)).h(), ((C) c2521q2.c().get(i10)).h())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0279  */
    /* JADX WARN: Code duplicated, block: B:107:0x0287  */
    /* JADX WARN: Code duplicated, block: B:98:0x0259  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [I.c] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [I.c] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    @Override // p114i0.C2518n
    public boolean a(C2878x c2878x, i iVar, C2511g c2511g, boolean z10) {
        Object obj;
        boolean z11;
        int iF;
        u.a aVar;
        boolean z12;
        int i10;
        boolean zA = super.a(c2878x, iVar, c2511g, z10);
        boolean z13 = true;
        if (!this.f37479c.t1()) {
            return true;
        }
        ?? H10 = this.f37479c;
        int iA = AbstractC2695f0.a(16);
        ?? cVar = 0;
        while (H10 != 0) {
            if (H10 instanceof t0) {
                this.f37482f = u0.a((t0) H10);
            } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                e.c cVarN1 = ((AbstractC2705m) H10).N1();
                int i11 = 0;
                H10 = H10;
                cVar = cVar;
                while (cVarN1 != null) {
                    if ((cVarN1.o1() & iA) != 0) {
                        i11++;
                        cVar = cVar;
                        if (i11 == 1) {
                            H10 = cVarN1;
                        } else {
                            if (cVar == 0) {
                                cVar = new c(new e.c[16], 0);
                            }
                            if (H10 != 0) {
                                cVar.b(H10);
                                H10 = 0;
                            }
                            cVar.b(cVarN1);
                        }
                    }
                    cVarN1 = cVarN1.k1();
                    H10 = H10;
                    cVar = cVar;
                }
                if (i11 == 1) {
                }
            }
            H10 = AbstractC2703k.h(cVar);
        }
        if (this.f37482f == null) {
            return true;
        }
        int i12 = 0;
        for (int iM = c2878x.m(); i12 < iM; iM = iM) {
            long jI = c2878x.i(i12);
            C c10 = (C) c2878x.n(i12);
            if (this.f37480d.c(jI)) {
                boolean z14 = z13;
                int i13 = i12;
                long jK = c10.k();
                z12 = z14;
                long jH = c10.h();
                if ((((jK & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((jH & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                    ArrayList arrayList = new ArrayList(c10.e().size());
                    List listE = c10.e();
                    int size = listE.size();
                    int i14 = 0;
                    while (i14 < size) {
                        C2508d c2508d = (C2508d) listE.get(i14);
                        int i15 = size;
                        int i16 = i14;
                        long jB = c2508d.b();
                        if ((((jB & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            long jC = c2508d.c();
                            i iVar2 = this.f37482f;
                            n.d(iVar2);
                            arrayList.add(new C2508d(jC, iVar2.Y(iVar, jB), c2508d.a(), null));
                        }
                        i14 = i16 + 1;
                        size = i15;
                        i13 = i13;
                    }
                    i10 = i13;
                    C2878x c2878x2 = this.f37481e;
                    i iVar3 = this.f37482f;
                    n.d(iVar3);
                    long jY = iVar3.Y(iVar, jK);
                    i iVar4 = this.f37482f;
                    n.d(iVar4);
                    c2878x2.j(jI, C.c(c10, 0L, 0L, iVar4.Y(iVar, jH), false, 0L, jY, false, 0, arrayList, 0L, 731, null));
                } else {
                    i10 = i13;
                }
            } else {
                z12 = z13;
                i10 = i12;
            }
            i12 = i10 + 1;
            z13 = z12;
            zA = zA;
        }
        boolean z15 = zA;
        boolean z16 = z13;
        if (this.f37481e.h()) {
            this.f37480d.b();
            g().l();
            return z16;
        }
        int iE = this.f37480d.e();
        while (true) {
            iE--;
            if (-1 >= iE) {
                break;
            }
            if (!c2878x.e(this.f37480d.d(iE))) {
                this.f37480d.h(iE);
            }
        }
        ArrayList arrayList2 = new ArrayList(this.f37481e.m());
        int iM2 = this.f37481e.m();
        for (int i17 = 0; i17 < iM2; i17++) {
            arrayList2.add(this.f37481e.n(i17));
        }
        C2521q c2521q = new C2521q(arrayList2, c2511g);
        List listC = c2521q.c();
        int size2 = listC.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size2) {
                obj = null;
                break;
            }
            Object obj2 = listC.get(i18);
            if (c2511g.a(((C) obj2).f())) {
                obj = obj2;
                break;
            }
            i18++;
        }
        C c11 = (C) obj;
        if (c11 != null) {
            if (z10) {
                z11 = false;
                if (!this.f37485i && (c11.i() || c11.l())) {
                    i iVar5 = this.f37482f;
                    n.d(iVar5);
                    this.f37485i = !r.e(c11, iVar5.g());
                }
            } else {
                z11 = false;
                this.f37485i = false;
            }
            if (this.f37485i != this.f37484h) {
                int iF2 = c2521q.f();
                u.a aVar2 = u.f37500a;
                if (u.i(iF2, aVar2.c()) || u.i(c2521q.f(), aVar2.a()) || u.i(c2521q.f(), aVar2.b())) {
                    c2521q.g(this.f37485i ? aVar2.a() : aVar2.b());
                } else {
                    iF = c2521q.f();
                    aVar = u.f37500a;
                    if (!u.i(iF, aVar.a()) && this.f37484h && !this.f37486j) {
                        c2521q.g(aVar.c());
                    } else if (u.i(c2521q.f(), aVar.b()) && this.f37485i && c11.i()) {
                        c2521q.g(aVar.c());
                    }
                }
            } else {
                iF = c2521q.f();
                aVar = u.f37500a;
                if (!u.i(iF, aVar.a())) {
                    if (u.i(c2521q.f(), aVar.b())) {
                        c2521q.g(aVar.c());
                    }
                } else if (u.i(c2521q.f(), aVar.b())) {
                    c2521q.g(aVar.c());
                }
            }
        } else {
            z11 = false;
        }
        boolean z17 = (z15 || !u.i(c2521q.f(), u.f37500a.c()) || m(this.f37483g, c2521q)) ? z16 : z11;
        this.f37483g = c2521q;
        return z17;
    }

    @Override // p114i0.C2518n
    public void b(C2511g c2511g) {
        super.b(c2511g);
        C2521q c2521q = this.f37483g;
        if (c2521q == null) {
            return;
        }
        this.f37484h = this.f37485i;
        List listC = c2521q.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            C c10 = (C) listC.get(i10);
            boolean zI = c10.i();
            boolean zA = c2511g.a(c10.f());
            boolean z10 = this.f37485i;
            if ((!zI && !zA) || (!zI && !z10)) {
                this.f37480d.g(c10.f());
            }
        }
        this.f37485i = false;
        this.f37486j = u.i(c2521q.f(), u.f37500a.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // p114i0.C2518n
    public void d() {
        c cVarG = g();
        Object[] objArr = cVarG.f7230q;
        int iO = cVarG.o();
        for (int i10 = 0; i10 < iO; i10++) {
            ((C2517m) objArr[i10]).d();
        }
        ?? H10 = this.f37479c;
        int iA = AbstractC2695f0.a(16);
        ?? cVar = 0;
        while (H10 != 0) {
            if (H10 instanceof t0) {
                ((t0) H10).J0();
            } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                e.c cVarN1 = ((AbstractC2705m) H10).N1();
                int i11 = 0;
                H10 = H10;
                cVar = cVar;
                while (cVarN1 != null) {
                    if ((cVarN1.o1() & iA) != 0) {
                        i11++;
                        cVar = cVar;
                        if (i11 == 1) {
                            H10 = cVarN1;
                        } else {
                            if (cVar == 0) {
                                cVar = new c(new e.c[16], 0);
                            }
                            if (H10 != 0) {
                                cVar.b(H10);
                                H10 = 0;
                            }
                            cVar.b(cVarN1);
                        }
                    }
                    cVarN1 = cVarN1.k1();
                    H10 = H10;
                    cVar = cVar;
                }
                if (i11 == 1) {
                }
            }
            H10 = AbstractC2703k.h(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p114i0.C2518n
    public boolean e(C2511g c2511g) {
        boolean z10 = false;
        z10 = false;
        if (!this.f37481e.h() && this.f37479c.t1()) {
            C2521q c2521q = this.f37483g;
            n.d(c2521q);
            i iVar = this.f37482f;
            n.d(iVar);
            long jG = iVar.g();
            ?? H10 = this.f37479c;
            int iA = AbstractC2695f0.a(16);
            ?? cVar = 0;
            while (H10 != 0) {
                if (H10 instanceof t0) {
                    ((t0) H10).I0(c2521q, EnumC2522s.Final, jG);
                } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                    e.c cVarN1 = ((AbstractC2705m) H10).N1();
                    int i10 = 0;
                    H10 = H10;
                    cVar = cVar;
                    while (cVarN1 != null) {
                        if ((cVarN1.o1() & iA) != 0) {
                            i10++;
                            cVar = cVar;
                            if (i10 == 1) {
                                H10 = cVarN1;
                            } else {
                                if (cVar == 0) {
                                    cVar = new c(new e.c[16], 0);
                                }
                                if (H10 != 0) {
                                    cVar.b(H10);
                                    H10 = 0;
                                }
                                cVar.b(cVarN1);
                            }
                        }
                        cVarN1 = cVarN1.k1();
                        H10 = H10;
                        cVar = cVar;
                    }
                    if (i10 == 1) {
                    }
                }
                H10 = AbstractC2703k.h(cVar);
            }
            if (this.f37479c.t1()) {
                c cVarG = g();
                Object[] objArr = cVarG.f7230q;
                int iO = cVarG.o();
                for (int i11 = 0; i11 < iO; i11++) {
                    ((C2517m) objArr[i11]).e(c2511g);
                }
            }
            z10 = true;
        }
        b(c2511g);
        j();
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v3, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r14v4, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v10, types: [I.c] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [I.c] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [I.c] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [I.c] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p114i0.C2518n
    public boolean f(C2878x c2878x, i iVar, C2511g c2511g, boolean z10) {
        if (this.f37481e.h() || !this.f37479c.t1()) {
            return false;
        }
        C2521q c2521q = this.f37483g;
        n.d(c2521q);
        i iVar2 = this.f37482f;
        n.d(iVar2);
        long jG = iVar2.g();
        ?? H10 = this.f37479c;
        int iA = AbstractC2695f0.a(16);
        ?? cVar = 0;
        while (H10 != 0) {
            if (H10 instanceof t0) {
                ((t0) H10).I0(c2521q, EnumC2522s.Initial, jG);
            } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                e.c cVarN1 = ((AbstractC2705m) H10).N1();
                int i10 = 0;
                H10 = H10;
                cVar = cVar;
                while (cVarN1 != null) {
                    if ((cVarN1.o1() & iA) != 0) {
                        i10++;
                        cVar = cVar;
                        if (i10 == 1) {
                            H10 = cVarN1;
                        } else {
                            if (cVar == 0) {
                                cVar = new c(new e.c[16], 0);
                            }
                            if (H10 != 0) {
                                cVar.b(H10);
                                H10 = 0;
                            }
                            cVar.b(cVarN1);
                        }
                    }
                    cVarN1 = cVarN1.k1();
                    H10 = H10;
                    cVar = cVar;
                }
                if (i10 == 1) {
                }
            }
            H10 = AbstractC2703k.h(cVar);
        }
        if (this.f37479c.t1()) {
            c cVarG = g();
            Object[] objArr = cVarG.f7230q;
            int iO = cVarG.o();
            for (int i11 = 0; i11 < iO; i11++) {
                C2517m c2517m = (C2517m) objArr[i11];
                C2878x c2878x2 = this.f37481e;
                i iVar3 = this.f37482f;
                n.d(iVar3);
                c2517m.f(c2878x2, iVar3, c2511g, z10);
            }
        }
        if (this.f37479c.t1()) {
            ?? H11 = this.f37479c;
            int iA2 = AbstractC2695f0.a(16);
            ?? cVar2 = 0;
            while (H11 != 0) {
                if (H11 instanceof t0) {
                    ((t0) H11).I0(c2521q, EnumC2522s.Main, jG);
                } else if ((H11.o1() & iA2) != 0 && (H11 instanceof AbstractC2705m)) {
                    e.c cVarN2 = ((AbstractC2705m) H11).N1();
                    int i12 = 0;
                    cVar2 = cVar2;
                    H11 = H11;
                    while (cVarN2 != null) {
                        if ((cVarN2.o1() & iA2) != 0) {
                            i12++;
                            cVar2 = cVar2;
                            if (i12 == 1) {
                                H11 = cVarN2;
                            } else {
                                if (cVar2 == 0) {
                                    cVar2 = new c(new e.c[16], 0);
                                }
                                if (H11 != 0) {
                                    cVar2.b(H11);
                                    H11 = 0;
                                }
                                cVar2.b(cVarN2);
                            }
                        }
                        cVarN2 = cVarN2.k1();
                        cVar2 = cVar2;
                        H11 = H11;
                    }
                    if (i12 == 1) {
                    }
                }
                H11 = AbstractC2703k.h(cVar2);
            }
        }
        return true;
    }

    @Override // p114i0.C2518n
    public void h(long j10, L l10) {
        if (this.f37480d.c(j10) && !l10.a(this)) {
            this.f37480d.g(j10);
            this.f37481e.k(j10);
        }
        c cVarG = g();
        Object[] objArr = cVarG.f7230q;
        int iO = cVarG.o();
        for (int i10 = 0; i10 < iO; i10++) {
            ((C2517m) objArr[i10]).h(j10, l10);
        }
    }

    public final e.c k() {
        return this.f37479c;
    }

    public final b l() {
        return this.f37480d;
    }

    public final void n() {
        this.f37485i = true;
    }

    public String toString() {
        return "Node(modifierNode=" + this.f37479c + ", children=" + g() + ", pointerIds=" + this.f37480d + ')';
    }
}
