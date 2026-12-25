package R0;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Q0.f f13983a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Q0.f f13986d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13984b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13985c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f13987e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f13988f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0204b f13989g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f13990h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList f13991i = new ArrayList();

    public e(Q0.f fVar) {
        this.f13983a = fVar;
        this.f13986d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList arrayList, k kVar) {
        int i12;
        f fVar3;
        ArrayList arrayList2;
        m mVar = fVar.f13995d;
        if (mVar.f14029c == null) {
            Q0.f fVar4 = this.f13983a;
            if (mVar == fVar4.f13353e || mVar == fVar4.f13355f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(mVar, i11);
                arrayList.add(kVar);
            }
            k kVar2 = kVar;
            mVar.f14029c = kVar2;
            kVar2.a(mVar);
            for (d dVar : mVar.f14034h.f14002k) {
                if (dVar instanceof f) {
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    a((f) dVar, i12, 0, fVar3, arrayList2, kVar2);
                } else {
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                i10 = i12;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            int i13 = i10;
            f fVar5 = fVar2;
            ArrayList arrayList3 = arrayList;
            for (d dVar2 : mVar.f14035i.f14002k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i13, 1, fVar5, arrayList3, kVar2);
                }
            }
            if (i13 == 1 && (mVar instanceof l)) {
                for (d dVar3 : ((l) mVar).f14024k.f14002k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i13, 2, fVar5, arrayList3, kVar2);
                    }
                }
            }
            for (f fVar6 : mVar.f14034h.f14003l) {
                if (fVar6 == fVar5) {
                    kVar2.f14018b = true;
                }
                a(fVar6, i13, 0, fVar5, arrayList3, kVar2);
            }
            for (f fVar7 : mVar.f14035i.f14003l) {
                if (fVar7 == fVar5) {
                    kVar2.f14018b = true;
                }
                a(fVar7, i13, 1, fVar5, arrayList3, kVar2);
            }
            if (i13 == 1 && (mVar instanceof l)) {
                Iterator it = ((l) mVar).f14024k.f14003l.iterator();
                while (it.hasNext()) {
                    a((f) it.next(), i13, 2, fVar5, arrayList3, kVar2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private boolean b(Q0.f fVar) {
        Q0.e.b bVar;
        int i10;
        char c10;
        Q0.e.b bVar2;
        Q0.e.b bVar3;
        Q0.e.b[] bVarArr;
        Q0.e.b bVar4;
        Q0.e.b bVar5;
        Q0.e.b bVar6;
        Q0.e.b bVar7;
        for (Q0.e eVar : fVar.f13488w0) {
            Q0.e.b[] bVarArr2 = eVar.f13331M;
            Q0.e.b bVar8 = bVarArr2[0];
            Q0.e.b bVar9 = bVarArr2[1];
            if (eVar.O() == 8) {
                eVar.f13345a = true;
            } else {
                if (eVar.f13377q < 1.0f && bVar8 == Q0.e.b.MATCH_CONSTRAINT) {
                    eVar.f13367l = 2;
                }
                if (eVar.f13383t < 1.0f && bVar9 == Q0.e.b.MATCH_CONSTRAINT) {
                    eVar.f13369m = 2;
                }
                if (eVar.t() > 0.0f) {
                    Q0.e.b bVar10 = Q0.e.b.MATCH_CONSTRAINT;
                    if (bVar8 == bVar10 && (bVar9 == Q0.e.b.WRAP_CONTENT || bVar9 == Q0.e.b.FIXED)) {
                        eVar.f13367l = 3;
                    } else if (bVar9 == bVar10 && (bVar8 == Q0.e.b.WRAP_CONTENT || bVar8 == Q0.e.b.FIXED)) {
                        eVar.f13369m = 3;
                    } else if (bVar8 == bVar10 && bVar9 == bVar10) {
                        if (eVar.f13367l == 0) {
                            eVar.f13367l = 3;
                        }
                        if (eVar.f13369m == 0) {
                            eVar.f13369m = 3;
                        }
                    }
                }
                Q0.e.b bVar11 = Q0.e.b.MATCH_CONSTRAINT;
                if (bVar8 == bVar11 && eVar.f13367l == 1 && (eVar.f13320B.f13303d == null || eVar.f13322D.f13303d == null)) {
                    bVar8 = Q0.e.b.WRAP_CONTENT;
                }
                if (bVar9 == bVar11 && eVar.f13369m == 1 && (eVar.f13321C.f13303d == null || eVar.f13323E.f13303d == null)) {
                    bVar9 = Q0.e.b.WRAP_CONTENT;
                }
                j jVar = eVar.f13353e;
                jVar.f14030d = bVar8;
                int i11 = eVar.f13367l;
                jVar.f14027a = i11;
                l lVar = eVar.f13355f;
                lVar.f14030d = bVar9;
                int i12 = eVar.f13369m;
                lVar.f14027a = i12;
                Q0.e.b bVar12 = Q0.e.b.MATCH_PARENT;
                if ((bVar8 == bVar12 || bVar8 == Q0.e.b.FIXED || bVar8 == Q0.e.b.WRAP_CONTENT) && (bVar9 == bVar12 || bVar9 == Q0.e.b.FIXED || bVar9 == Q0.e.b.WRAP_CONTENT)) {
                    Q0.e.b bVar13 = bVar9;
                    Q0.e.b bVar14 = bVar8;
                    int iP = eVar.P();
                    if (bVar14 == bVar12) {
                        iP = (fVar.P() - eVar.f13320B.f13304e) - eVar.f13322D.f13304e;
                        bVar14 = Q0.e.b.FIXED;
                    }
                    int i13 = iP;
                    int iV = eVar.v();
                    if (bVar13 == bVar12) {
                        iV = (fVar.v() - eVar.f13321C.f13304e) - eVar.f13323E.f13304e;
                        bVar13 = Q0.e.b.FIXED;
                    }
                    l(eVar, bVar14, i13, bVar13, iV);
                    eVar.f13353e.f14031e.d(eVar.P());
                    eVar.f13355f.f14031e.d(eVar.v());
                    eVar.f13345a = true;
                } else {
                    if (bVar8 == bVar11) {
                        bVar2 = bVar11;
                        Q0.e.b bVar15 = Q0.e.b.WRAP_CONTENT;
                        c10 = 0;
                        if (bVar9 != bVar15 && bVar9 != Q0.e.b.FIXED) {
                            bVar = bVar9;
                            i10 = 3;
                        } else if (i11 == 3) {
                            if (bVar9 == bVar15) {
                                l(eVar, bVar15, 0, bVar15, 0);
                            }
                            int iV2 = eVar.v();
                            int i14 = (int) ((iV2 * eVar.f13335Q) + 0.5f);
                            Q0.e.b bVar16 = Q0.e.b.FIXED;
                            l(eVar, bVar16, i14, bVar16, iV2);
                            eVar.f13353e.f14031e.d(eVar.P());
                            eVar.f13355f.f14031e.d(eVar.v());
                            eVar.f13345a = true;
                        } else if (i11 == 1) {
                            l(eVar, bVar15, 0, bVar9, 0);
                            eVar.f13353e.f14031e.f14013m = eVar.P();
                        } else {
                            bVar = bVar9;
                            i10 = 3;
                            if (i11 == 2) {
                                Q0.e.b bVar17 = fVar.f13331M[0];
                                Q0.e.b bVar18 = Q0.e.b.FIXED;
                                if (bVar17 == bVar18 || bVar17 == bVar12) {
                                    l(eVar, bVar18, (int) ((eVar.f13377q * fVar.P()) + 0.5f), bVar, eVar.v());
                                    eVar.f13353e.f14031e.d(eVar.P());
                                    eVar.f13355f.f14031e.d(eVar.v());
                                    eVar.f13345a = true;
                                }
                            } else {
                                Q0.d[] dVarArr = eVar.f13328J;
                                if (dVarArr[0].f13303d == null || dVarArr[1].f13303d == null) {
                                    l(eVar, bVar15, 0, bVar, 0);
                                    eVar.f13353e.f14031e.d(eVar.P());
                                    eVar.f13355f.f14031e.d(eVar.v());
                                    eVar.f13345a = true;
                                } else if (bVar == bVar2 || !(bVar8 == (bVar6 = Q0.e.b.WRAP_CONTENT) || bVar8 == Q0.e.b.FIXED)) {
                                    bVar3 = bVar8;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i11 == 1 || i12 == 1) {
                                            Q0.e.b bVar19 = Q0.e.b.WRAP_CONTENT;
                                            l(eVar, bVar19, 0, bVar19, 0);
                                            eVar.f13353e.f14031e.f14013m = eVar.P();
                                            eVar.f13355f.f14031e.f14013m = eVar.v();
                                        } else if (i12 == 2 && i11 == 2 && ((bVar4 = (bVarArr = fVar.f13331M)[c10]) == (bVar5 = Q0.e.b.FIXED) || bVar4 == bVar5)) {
                                            Q0.e.b bVar20 = bVarArr[1];
                                            if (bVar20 == bVar5 || bVar20 == bVar5) {
                                                l(eVar, bVar5, (int) ((eVar.f13377q * fVar.P()) + 0.5f), bVar5, (int) ((eVar.f13383t * fVar.v()) + 0.5f));
                                                eVar.f13353e.f14031e.d(eVar.P());
                                                eVar.f13355f.f14031e.d(eVar.v());
                                                eVar.f13345a = true;
                                            }
                                        }
                                    }
                                } else if (i12 == i10) {
                                    if (bVar8 == bVar6) {
                                        l(eVar, bVar6, 0, bVar6, 0);
                                    }
                                    int iP2 = eVar.P();
                                    float f10 = eVar.f13335Q;
                                    if (eVar.u() == -1) {
                                        f10 = 1.0f / f10;
                                    }
                                    Q0.e.b bVar21 = Q0.e.b.FIXED;
                                    l(eVar, bVar21, iP2, bVar21, (int) ((iP2 * f10) + 0.5f));
                                    eVar.f13353e.f14031e.d(eVar.P());
                                    eVar.f13355f.f14031e.d(eVar.v());
                                    eVar.f13345a = true;
                                } else if (i12 == 1) {
                                    l(eVar, bVar8, 0, bVar6, 0);
                                    eVar.f13355f.f14031e.f14013m = eVar.v();
                                } else {
                                    bVar3 = bVar8;
                                    if (i12 == 2) {
                                        Q0.e.b bVar22 = fVar.f13331M[1];
                                        bVar7 = bVar;
                                        Q0.e.b bVar23 = Q0.e.b.FIXED;
                                        if (bVar22 == bVar23 || bVar22 == bVar12) {
                                            l(eVar, bVar3, eVar.P(), bVar23, (int) ((eVar.f13383t * fVar.v()) + 0.5f));
                                            eVar.f13353e.f14031e.d(eVar.P());
                                            eVar.f13355f.f14031e.d(eVar.v());
                                            eVar.f13345a = true;
                                        } else {
                                            bVar = bVar7;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar7 = bVar;
                                        Q0.d[] dVarArr2 = eVar.f13328J;
                                        if (dVarArr2[2].f13303d == null || dVarArr2[i10].f13303d == null) {
                                            l(eVar, bVar6, 0, bVar7, 0);
                                            eVar.f13353e.f14031e.d(eVar.P());
                                            eVar.f13355f.f14031e.d(eVar.v());
                                            eVar.f13345a = true;
                                        } else {
                                            bVar = bVar7;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        bVar = bVar9;
                        i10 = 3;
                        c10 = 0;
                        bVar2 = bVar11;
                    }
                    if (bVar == bVar2) {
                    }
                    bVar3 = bVar8;
                    if (bVar3 != bVar2) {
                    }
                }
            }
        }
        return false;
    }

    private int e(Q0.f fVar, int i10) {
        int size = this.f13991i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, ((k) this.f13991i.get(i11)).b(fVar, i10));
        }
        return (int) jMax;
    }

    private void i(m mVar, int i10, ArrayList arrayList) {
        for (d dVar : mVar.f14034h.f14002k) {
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, mVar.f14035i, arrayList, null);
            } else if (dVar instanceof m) {
                a(((m) dVar).f14034h, i10, 0, mVar.f14035i, arrayList, null);
            }
        }
        for (d dVar2 : mVar.f14035i.f14002k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, mVar.f14034h, arrayList, null);
            } else if (dVar2 instanceof m) {
                a(((m) dVar2).f14035i, i10, 1, mVar.f14034h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (d dVar3 : ((l) mVar).f14024k.f14002k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    private void l(Q0.e eVar, Q0.e.b bVar, int i10, Q0.e.b bVar2, int i11) {
        b.a aVar = this.f13990h;
        aVar.f13971a = bVar;
        aVar.f13972b = bVar2;
        aVar.f13973c = i10;
        aVar.f13974d = i11;
        this.f13989g.b(eVar, aVar);
        eVar.E0(this.f13990h.f13975e);
        eVar.h0(this.f13990h.f13976f);
        eVar.g0(this.f13990h.f13978h);
        eVar.b0(this.f13990h.f13977g);
    }

    public void c() {
        d(this.f13987e);
        this.f13991i.clear();
        k.f14016h = 0;
        i(this.f13983a.f13353e, 0, this.f13991i);
        i(this.f13983a.f13355f, 1, this.f13991i);
        this.f13984b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.f13986d.f13353e.f();
        this.f13986d.f13355f.f();
        arrayList.add(this.f13986d.f13353e);
        arrayList.add(this.f13986d.f13355f);
        HashSet hashSet = null;
        for (Q0.e eVar : this.f13986d.f13488w0) {
            if (eVar instanceof Q0.h) {
                arrayList.add(new h(eVar));
            } else {
                if (eVar.V()) {
                    if (eVar.f13349c == null) {
                        eVar.f13349c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f13349c);
                } else {
                    arrayList.add(eVar.f13353e);
                }
                if (eVar.X()) {
                    if (eVar.f13351d == null) {
                        eVar.f13351d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f13351d);
                } else {
                    arrayList.add(eVar.f13355f);
                }
                if (eVar instanceof Q0.j) {
                    arrayList.add(new i(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m) it.next()).f();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m mVar = (m) it2.next();
            if (mVar.f14028b != this.f13986d) {
                mVar.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f13984b || this.f13985c) {
            for (Q0.e eVar : this.f13983a.f13488w0) {
                eVar.f13345a = false;
                eVar.f13353e.r();
                eVar.f13355f.q();
            }
            Q0.f fVar = this.f13983a;
            fVar.f13345a = false;
            fVar.f13353e.r();
            this.f13983a.f13355f.q();
            this.f13985c = false;
        }
        if (b(this.f13986d)) {
            return false;
        }
        this.f13983a.F0(0);
        this.f13983a.G0(0);
        Q0.e.b bVarS = this.f13983a.s(0);
        Q0.e.b bVarS2 = this.f13983a.s(1);
        if (this.f13984b) {
            c();
        }
        int iQ = this.f13983a.Q();
        int iR = this.f13983a.R();
        this.f13983a.f13353e.f14034h.d(iQ);
        this.f13983a.f13355f.f14034h.d(iR);
        m();
        Q0.e.b bVar = Q0.e.b.WRAP_CONTENT;
        if (bVarS == bVar || bVarS2 == bVar) {
            if (z10) {
                Iterator it = this.f13987e.iterator();
                while (it.hasNext()) {
                    if (!((m) it.next()).m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarS == Q0.e.b.WRAP_CONTENT) {
                this.f13983a.l0(Q0.e.b.FIXED);
                Q0.f fVar2 = this.f13983a;
                fVar2.E0(e(fVar2, 0));
                Q0.f fVar3 = this.f13983a;
                fVar3.f13353e.f14031e.d(fVar3.P());
            }
            if (z10 && bVarS2 == Q0.e.b.WRAP_CONTENT) {
                this.f13983a.A0(Q0.e.b.FIXED);
                Q0.f fVar4 = this.f13983a;
                fVar4.h0(e(fVar4, 1));
                Q0.f fVar5 = this.f13983a;
                fVar5.f13355f.f14031e.d(fVar5.v());
            }
        }
        Q0.f fVar6 = this.f13983a;
        Q0.e.b bVar2 = fVar6.f13331M[0];
        Q0.e.b bVar3 = Q0.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == Q0.e.b.MATCH_PARENT) {
            int iP = fVar6.P() + iQ;
            this.f13983a.f13353e.f14035i.d(iP);
            this.f13983a.f13353e.f14031e.d(iP - iQ);
            m();
            Q0.f fVar7 = this.f13983a;
            Q0.e.b bVar4 = fVar7.f13331M[1];
            if (bVar4 == bVar3 || bVar4 == Q0.e.b.MATCH_PARENT) {
                int iV = fVar7.v() + iR;
                this.f13983a.f13355f.f14035i.d(iV);
                this.f13983a.f13355f.f14031e.d(iV - iR);
            }
            m();
            z11 = true;
        } else {
            z11 = false;
        }
        for (m mVar : this.f13987e) {
            if (mVar.f14028b != this.f13983a || mVar.f14033g) {
                mVar.e();
            }
        }
        for (m mVar2 : this.f13987e) {
            if (z11 || mVar2.f14028b != this.f13983a) {
                if (!mVar2.f14034h.f14001j || ((!mVar2.f14035i.f14001j && !(mVar2 instanceof h)) || (!mVar2.f14031e.f14001j && !(mVar2 instanceof c) && !(mVar2 instanceof h)))) {
                    this.f13983a.l0(bVarS);
                    this.f13983a.A0(bVarS2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f13983a.l0(bVarS);
        this.f13983a.A0(bVarS2);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f13984b) {
            for (Q0.e eVar : this.f13983a.f13488w0) {
                eVar.f13345a = false;
                j jVar = eVar.f13353e;
                jVar.f14031e.f14001j = false;
                jVar.f14033g = false;
                jVar.r();
                l lVar = eVar.f13355f;
                lVar.f14031e.f14001j = false;
                lVar.f14033g = false;
                lVar.q();
            }
            Q0.f fVar = this.f13983a;
            fVar.f13345a = false;
            j jVar2 = fVar.f13353e;
            jVar2.f14031e.f14001j = false;
            jVar2.f14033g = false;
            jVar2.r();
            l lVar2 = this.f13983a.f13355f;
            lVar2.f14031e.f14001j = false;
            lVar2.f14033g = false;
            lVar2.q();
            c();
        }
        if (b(this.f13986d)) {
            return false;
        }
        this.f13983a.F0(0);
        this.f13983a.G0(0);
        this.f13983a.f13353e.f14034h.d(0);
        this.f13983a.f13355f.f14034h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z10, int i10) {
        boolean z11;
        Q0.e.b bVar;
        boolean z12 = false;
        Q0.e.b bVarS = this.f13983a.s(0);
        Q0.e.b bVarS2 = this.f13983a.s(1);
        int iQ = this.f13983a.Q();
        int iR = this.f13983a.R();
        if (z10 && (bVarS == (bVar = Q0.e.b.WRAP_CONTENT) || bVarS2 == bVar)) {
            for (m mVar : this.f13987e) {
                if (mVar.f14032f == i10 && !mVar.m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarS == Q0.e.b.WRAP_CONTENT) {
                    this.f13983a.l0(Q0.e.b.FIXED);
                    Q0.f fVar = this.f13983a;
                    fVar.E0(e(fVar, 0));
                    Q0.f fVar2 = this.f13983a;
                    fVar2.f13353e.f14031e.d(fVar2.P());
                }
            } else if (z10 && bVarS2 == Q0.e.b.WRAP_CONTENT) {
                this.f13983a.A0(Q0.e.b.FIXED);
                Q0.f fVar3 = this.f13983a;
                fVar3.h0(e(fVar3, 1));
                Q0.f fVar4 = this.f13983a;
                fVar4.f13355f.f14031e.d(fVar4.v());
            }
        }
        if (i10 == 0) {
            Q0.f fVar5 = this.f13983a;
            Q0.e.b bVar2 = fVar5.f13331M[0];
            if (bVar2 == Q0.e.b.FIXED || bVar2 == Q0.e.b.MATCH_PARENT) {
                int iP = fVar5.P() + iQ;
                this.f13983a.f13353e.f14035i.d(iP);
                this.f13983a.f13353e.f14031e.d(iP - iQ);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            Q0.f fVar6 = this.f13983a;
            Q0.e.b bVar3 = fVar6.f13331M[1];
            if (bVar3 == Q0.e.b.FIXED || bVar3 == Q0.e.b.MATCH_PARENT) {
                int iV = fVar6.v() + iR;
                this.f13983a.f13355f.f14035i.d(iV);
                this.f13983a.f13355f.f14031e.d(iV - iR);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m();
        for (m mVar2 : this.f13987e) {
            if (mVar2.f14032f == i10 && (mVar2.f14028b != this.f13983a || mVar2.f14033g)) {
                mVar2.e();
            }
        }
        for (m mVar3 : this.f13987e) {
            if (mVar3.f14032f == i10 && (z11 || mVar3.f14028b != this.f13983a)) {
                if (!mVar3.f14034h.f14001j || !mVar3.f14035i.f14001j || (!(mVar3 instanceof c) && !mVar3.f14031e.f14001j)) {
                    this.f13983a.l0(bVarS);
                    this.f13983a.A0(bVarS2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f13983a.l0(bVarS);
        this.f13983a.A0(bVarS2);
        return z12;
    }

    public void j() {
        this.f13984b = true;
    }

    public void k() {
        this.f13985c = true;
    }

    public void m() {
        g gVar;
        for (Q0.e eVar : this.f13983a.f13488w0) {
            if (!eVar.f13345a) {
                Q0.e.b[] bVarArr = eVar.f13331M;
                boolean z10 = false;
                Q0.e.b bVar = bVarArr[0];
                Q0.e.b bVar2 = bVarArr[1];
                int i10 = eVar.f13367l;
                int i11 = eVar.f13369m;
                Q0.e.b bVar3 = Q0.e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == Q0.e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == Q0.e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                g gVar2 = eVar.f13353e.f14031e;
                boolean z12 = gVar2.f14001j;
                g gVar3 = eVar.f13355f.f14031e;
                boolean z13 = gVar3.f14001j;
                if (z12 && z13) {
                    Q0.e.b bVar4 = Q0.e.b.FIXED;
                    l(eVar, bVar4, gVar2.f13998g, bVar4, gVar3.f13998g);
                    eVar.f13345a = true;
                } else if (z12 && z10) {
                    l(eVar, Q0.e.b.FIXED, gVar2.f13998g, bVar3, gVar3.f13998g);
                    if (bVar2 == Q0.e.b.MATCH_CONSTRAINT) {
                        eVar.f13355f.f14031e.f14013m = eVar.v();
                    } else {
                        eVar.f13355f.f14031e.d(eVar.v());
                        eVar.f13345a = true;
                    }
                } else if (z13 && z11) {
                    l(eVar, bVar3, gVar2.f13998g, Q0.e.b.FIXED, gVar3.f13998g);
                    if (bVar == Q0.e.b.MATCH_CONSTRAINT) {
                        eVar.f13353e.f14031e.f14013m = eVar.P();
                    } else {
                        eVar.f13353e.f14031e.d(eVar.P());
                        eVar.f13345a = true;
                    }
                }
                if (eVar.f13345a && (gVar = eVar.f13355f.f14025l) != null) {
                    gVar.d(eVar.n());
                }
            }
        }
    }

    public void n(b.InterfaceC0204b interfaceC0204b) {
        this.f13989g = interfaceC0204b;
    }
}
