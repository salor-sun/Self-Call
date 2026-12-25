package Q0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f13278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f13279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f13280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f13281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f13282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f13283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f13284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList f13285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f13286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f13287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f13288k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f13289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f13290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f13291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f13292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f13295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f13296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f13297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f13298u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f13299v;

    public c(e eVar, int i10, boolean z10) {
        this.f13278a = eVar;
        this.f13293p = i10;
        this.f13294q = z10;
    }

    private void b() {
        int i10 = this.f13293p * 2;
        e eVar = this.f13278a;
        this.f13292o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f13286i++;
            e[] eVarArr = eVar.f13382s0;
            int i11 = this.f13293p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.f13380r0[i11] = null;
            if (eVar.O() != 8) {
                this.f13289l++;
                e.b bVarS = eVar.s(this.f13293p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar) {
                    this.f13290m += eVar.A(this.f13293p);
                }
                int iC = this.f13290m + eVar.f13328J[i10].c();
                this.f13290m = iC;
                int i12 = i10 + 1;
                this.f13290m = iC + eVar.f13328J[i12].c();
                int iC2 = this.f13291n + eVar.f13328J[i10].c();
                this.f13291n = iC2;
                this.f13291n = iC2 + eVar.f13328J[i12].c();
                if (this.f13279b == null) {
                    this.f13279b = eVar;
                }
                this.f13281d = eVar;
                e.b[] bVarArr = eVar.f13331M;
                int i13 = this.f13293p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f13371n[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f13287j++;
                        float f10 = eVar.f13378q0[i13];
                        if (f10 > 0.0f) {
                            this.f13288k += f10;
                        }
                        if (c(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f13295r = true;
                            } else {
                                this.f13296s = true;
                            }
                            if (this.f13285h == null) {
                                this.f13285h = new ArrayList();
                            }
                            this.f13285h.add(eVar);
                        }
                        if (this.f13283f == null) {
                            this.f13283f = eVar;
                        }
                        e eVar4 = this.f13284g;
                        if (eVar4 != null) {
                            eVar4.f13380r0[this.f13293p] = eVar;
                        }
                        this.f13284g = eVar;
                    }
                    if (this.f13293p == 0) {
                        if (eVar.f13367l != 0 || eVar.f13373o != 0 || eVar.f13375p != 0) {
                            this.f13292o = false;
                        }
                    } else if (eVar.f13369m != 0 || eVar.f13379r != 0 || eVar.f13381s != 0) {
                        this.f13292o = false;
                    }
                    if (eVar.f13335Q != 0.0f) {
                        this.f13292o = false;
                        this.f13298u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f13382s0[this.f13293p] = eVar;
            }
            d dVar = eVar.f13328J[i10 + 1].f13303d;
            if (dVar != null) {
                e eVar5 = dVar.f13301b;
                d dVar2 = eVar5.f13328J[i10].f13303d;
                if (dVar2 != null && dVar2.f13301b == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f13279b;
        if (eVar6 != null) {
            this.f13290m -= eVar6.f13328J[i10].c();
        }
        e eVar7 = this.f13281d;
        if (eVar7 != null) {
            this.f13290m -= eVar7.f13328J[i10 + 1].c();
        }
        this.f13280c = eVar;
        if (this.f13293p == 0 && this.f13294q) {
            this.f13282e = eVar;
        } else {
            this.f13282e = this.f13278a;
        }
        this.f13297t = this.f13296s && this.f13295r;
    }

    private static boolean c(e eVar, int i10) {
        if (eVar.O() == 8 || eVar.f13331M[i10] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = eVar.f13371n[i10];
        return i11 == 0 || i11 == 3;
    }

    public void a() {
        if (!this.f13299v) {
            b();
        }
        this.f13299v = true;
    }
}
