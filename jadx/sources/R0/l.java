package R0;

/* JADX INFO: loaded from: classes.dex */
public class l extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f14024k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f14025l;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14026a;

        static {
            int[] iArr = new int[m.b.values().length];
            f14026a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14026a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14026a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(Q0.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f14024k = fVar;
        this.f14025l = null;
        this.f14034h.f13996e = f.a.TOP;
        this.f14035i.f13996e = f.a.BOTTOM;
        fVar.f13996e = f.a.BASELINE;
        this.f14032f = 1;
    }

    @Override // R0.m, R0.d
    public void a(d dVar) {
        float f10;
        float fT;
        float fT2;
        int i10;
        int i11 = a.f14026a[this.f14036j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            Q0.e eVar = this.f14028b;
            n(dVar, eVar.f13321C, eVar.f13323E, 1);
            return;
        }
        g gVar = this.f14031e;
        if (gVar.f13994c && !gVar.f14001j && this.f14030d == Q0.e.b.MATCH_CONSTRAINT) {
            Q0.e eVar2 = this.f14028b;
            int i12 = eVar2.f13369m;
            if (i12 == 2) {
                Q0.e eVarG = eVar2.G();
                if (eVarG != null) {
                    g gVar2 = eVarG.f13355f.f14031e;
                    if (gVar2.f14001j) {
                        this.f14031e.d((int) ((gVar2.f13998g * this.f14028b.f13383t) + 0.5f));
                    }
                }
            } else if (i12 == 3 && eVar2.f13353e.f14031e.f14001j) {
                int iU = eVar2.u();
                if (iU != -1) {
                    if (iU == 0) {
                        Q0.e eVar3 = this.f14028b;
                        fT2 = eVar3.f13353e.f14031e.f13998g * eVar3.t();
                        i10 = (int) (fT2 + 0.5f);
                    } else if (iU != 1) {
                        i10 = 0;
                    } else {
                        Q0.e eVar4 = this.f14028b;
                        f10 = eVar4.f13353e.f14031e.f13998g;
                        fT = eVar4.t();
                    }
                    this.f14031e.d(i10);
                } else {
                    Q0.e eVar5 = this.f14028b;
                    f10 = eVar5.f13353e.f14031e.f13998g;
                    fT = eVar5.t();
                }
                fT2 = f10 / fT;
                i10 = (int) (fT2 + 0.5f);
                this.f14031e.d(i10);
            }
        }
        f fVar = this.f14034h;
        if (fVar.f13994c) {
            f fVar2 = this.f14035i;
            if (fVar2.f13994c) {
                if (fVar.f14001j && fVar2.f14001j && this.f14031e.f14001j) {
                    return;
                }
                if (!this.f14031e.f14001j && this.f14030d == Q0.e.b.MATCH_CONSTRAINT) {
                    Q0.e eVar6 = this.f14028b;
                    if (eVar6.f13367l == 0 && !eVar6.X()) {
                        f fVar3 = (f) this.f14034h.f14003l.get(0);
                        f fVar4 = (f) this.f14035i.f14003l.get(0);
                        int i13 = fVar3.f13998g;
                        f fVar5 = this.f14034h;
                        int i14 = i13 + fVar5.f13997f;
                        int i15 = fVar4.f13998g + this.f14035i.f13997f;
                        fVar5.d(i14);
                        this.f14035i.d(i15);
                        this.f14031e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f14031e.f14001j && this.f14030d == Q0.e.b.MATCH_CONSTRAINT && this.f14027a == 1 && this.f14034h.f14003l.size() > 0 && this.f14035i.f14003l.size() > 0) {
                    f fVar6 = (f) this.f14034h.f14003l.get(0);
                    int i16 = (((f) this.f14035i.f14003l.get(0)).f13998g + this.f14035i.f13997f) - (fVar6.f13998g + this.f14034h.f13997f);
                    g gVar3 = this.f14031e;
                    int i17 = gVar3.f14013m;
                    if (i16 < i17) {
                        gVar3.d(i16);
                    } else {
                        gVar3.d(i17);
                    }
                }
                if (this.f14031e.f14001j && this.f14034h.f14003l.size() > 0 && this.f14035i.f14003l.size() > 0) {
                    f fVar7 = (f) this.f14034h.f14003l.get(0);
                    f fVar8 = (f) this.f14035i.f14003l.get(0);
                    int i18 = fVar7.f13998g + this.f14034h.f13997f;
                    int i19 = fVar8.f13998g + this.f14035i.f13997f;
                    float fK = this.f14028b.K();
                    if (fVar7 == fVar8) {
                        i18 = fVar7.f13998g;
                        i19 = fVar8.f13998g;
                        fK = 0.5f;
                    }
                    this.f14034h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f14031e.f13998g) * fK)));
                    this.f14035i.d(this.f14034h.f13998g + this.f14031e.f13998g);
                }
            }
        }
    }

    @Override // R0.m
    void d() {
        Q0.e eVarG;
        Q0.e eVarG2;
        Q0.e eVar = this.f14028b;
        if (eVar.f13345a) {
            this.f14031e.d(eVar.v());
        }
        if (!this.f14031e.f14001j) {
            this.f14030d = this.f14028b.M();
            if (this.f14028b.S()) {
                this.f14025l = new R0.a(this);
            }
            Q0.e.b bVar = this.f14030d;
            if (bVar != Q0.e.b.MATCH_CONSTRAINT) {
                if (bVar == Q0.e.b.MATCH_PARENT && (eVarG2 = this.f14028b.G()) != null && eVarG2.M() == Q0.e.b.FIXED) {
                    int iV = (eVarG2.v() - this.f14028b.f13321C.c()) - this.f14028b.f13323E.c();
                    b(this.f14034h, eVarG2.f13355f.f14034h, this.f14028b.f13321C.c());
                    b(this.f14035i, eVarG2.f13355f.f14035i, -this.f14028b.f13323E.c());
                    this.f14031e.d(iV);
                    return;
                }
                if (this.f14030d == Q0.e.b.FIXED) {
                    this.f14031e.d(this.f14028b.v());
                }
            }
        } else if (this.f14030d == Q0.e.b.MATCH_PARENT && (eVarG = this.f14028b.G()) != null && eVarG.M() == Q0.e.b.FIXED) {
            b(this.f14034h, eVarG.f13355f.f14034h, this.f14028b.f13321C.c());
            b(this.f14035i, eVarG.f13355f.f14035i, -this.f14028b.f13323E.c());
            return;
        }
        g gVar = this.f14031e;
        boolean z10 = gVar.f14001j;
        if (z10) {
            Q0.e eVar2 = this.f14028b;
            if (eVar2.f13345a) {
                Q0.d[] dVarArr = eVar2.f13328J;
                Q0.d dVar = dVarArr[2];
                Q0.d dVar2 = dVar.f13303d;
                if (dVar2 != null && dVarArr[3].f13303d != null) {
                    if (eVar2.X()) {
                        this.f14034h.f13997f = this.f14028b.f13328J[2].c();
                        this.f14035i.f13997f = -this.f14028b.f13328J[3].c();
                    } else {
                        f fVarH = h(this.f14028b.f13328J[2]);
                        if (fVarH != null) {
                            b(this.f14034h, fVarH, this.f14028b.f13328J[2].c());
                        }
                        f fVarH2 = h(this.f14028b.f13328J[3]);
                        if (fVarH2 != null) {
                            b(this.f14035i, fVarH2, -this.f14028b.f13328J[3].c());
                        }
                        this.f14034h.f13993b = true;
                        this.f14035i.f13993b = true;
                    }
                    if (this.f14028b.S()) {
                        b(this.f14024k, this.f14034h, this.f14028b.n());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f14034h, fVarH3, this.f14028b.f13328J[2].c());
                        b(this.f14035i, this.f14034h, this.f14031e.f13998g);
                        if (this.f14028b.S()) {
                            b(this.f14024k, this.f14034h, this.f14028b.n());
                            return;
                        }
                        return;
                    }
                    return;
                }
                Q0.d dVar3 = dVarArr[3];
                if (dVar3.f13303d != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f14035i, fVarH4, -this.f14028b.f13328J[3].c());
                        b(this.f14034h, this.f14035i, -this.f14031e.f13998g);
                    }
                    if (this.f14028b.S()) {
                        b(this.f14024k, this.f14034h, this.f14028b.n());
                        return;
                    }
                    return;
                }
                Q0.d dVar4 = dVarArr[4];
                if (dVar4.f13303d != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f14024k, fVarH5, 0);
                        b(this.f14034h, this.f14024k, -this.f14028b.n());
                        b(this.f14035i, this.f14034h, this.f14031e.f13998g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof Q0.i) || eVar2.G() == null || this.f14028b.m(Q0.d.b.CENTER).f13303d != null) {
                    return;
                }
                b(this.f14034h, this.f14028b.G().f13355f.f14034h, this.f14028b.R());
                b(this.f14035i, this.f14034h, this.f14031e.f13998g);
                if (this.f14028b.S()) {
                    b(this.f14024k, this.f14034h, this.f14028b.n());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f14030d != Q0.e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            Q0.e eVar3 = this.f14028b;
            int i10 = eVar3.f13369m;
            if (i10 == 2) {
                Q0.e eVarG3 = eVar3.G();
                if (eVarG3 != null) {
                    g gVar2 = eVarG3.f13355f.f14031e;
                    this.f14031e.f14003l.add(gVar2);
                    gVar2.f14002k.add(this.f14031e);
                    g gVar3 = this.f14031e;
                    gVar3.f13993b = true;
                    gVar3.f14002k.add(this.f14034h);
                    this.f14031e.f14002k.add(this.f14035i);
                }
            } else if (i10 == 3 && !eVar3.X()) {
                Q0.e eVar4 = this.f14028b;
                if (eVar4.f13367l != 3) {
                    g gVar4 = eVar4.f13353e.f14031e;
                    this.f14031e.f14003l.add(gVar4);
                    gVar4.f14002k.add(this.f14031e);
                    g gVar5 = this.f14031e;
                    gVar5.f13993b = true;
                    gVar5.f14002k.add(this.f14034h);
                    this.f14031e.f14002k.add(this.f14035i);
                }
            }
        }
        Q0.e eVar5 = this.f14028b;
        Q0.d[] dVarArr2 = eVar5.f13328J;
        Q0.d dVar5 = dVarArr2[2];
        Q0.d dVar6 = dVar5.f13303d;
        if (dVar6 != null && dVarArr2[3].f13303d != null) {
            if (eVar5.X()) {
                this.f14034h.f13997f = this.f14028b.f13328J[2].c();
                this.f14035i.f13997f = -this.f14028b.f13328J[3].c();
            } else {
                f fVarH6 = h(this.f14028b.f13328J[2]);
                f fVarH7 = h(this.f14028b.f13328J[3]);
                fVarH6.b(this);
                fVarH7.b(this);
                this.f14036j = m.b.CENTER;
            }
            if (this.f14028b.S()) {
                c(this.f14024k, this.f14034h, 1, this.f14025l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f14034h, fVarH8, this.f14028b.f13328J[2].c());
                c(this.f14035i, this.f14034h, 1, this.f14031e);
                if (this.f14028b.S()) {
                    c(this.f14024k, this.f14034h, 1, this.f14025l);
                }
                Q0.e.b bVar2 = this.f14030d;
                Q0.e.b bVar3 = Q0.e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f14028b.t() > 0.0f) {
                    j jVar = this.f14028b.f13353e;
                    if (jVar.f14030d == bVar3) {
                        jVar.f14031e.f14002k.add(this.f14031e);
                        this.f14031e.f14003l.add(this.f14028b.f13353e.f14031e);
                        this.f14031e.f13992a = this;
                    }
                }
            }
        } else {
            Q0.d dVar7 = dVarArr2[3];
            if (dVar7.f13303d != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f14035i, fVarH9, -this.f14028b.f13328J[3].c());
                    c(this.f14034h, this.f14035i, -1, this.f14031e);
                    if (this.f14028b.S()) {
                        c(this.f14024k, this.f14034h, 1, this.f14025l);
                    }
                }
            } else {
                Q0.d dVar8 = dVarArr2[4];
                if (dVar8.f13303d != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f14024k, fVarH10, 0);
                        c(this.f14034h, this.f14024k, -1, this.f14025l);
                        c(this.f14035i, this.f14034h, 1, this.f14031e);
                    }
                } else if (!(eVar5 instanceof Q0.i) && eVar5.G() != null) {
                    b(this.f14034h, this.f14028b.G().f13355f.f14034h, this.f14028b.R());
                    c(this.f14035i, this.f14034h, 1, this.f14031e);
                    if (this.f14028b.S()) {
                        c(this.f14024k, this.f14034h, 1, this.f14025l);
                    }
                    Q0.e.b bVar4 = this.f14030d;
                    Q0.e.b bVar5 = Q0.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f14028b.t() > 0.0f) {
                        j jVar2 = this.f14028b.f13353e;
                        if (jVar2.f14030d == bVar5) {
                            jVar2.f14031e.f14002k.add(this.f14031e);
                            this.f14031e.f14003l.add(this.f14028b.f13353e.f14031e);
                            this.f14031e.f13992a = this;
                        }
                    }
                }
            }
        }
        if (this.f14031e.f14003l.size() == 0) {
            this.f14031e.f13994c = true;
        }
    }

    @Override // R0.m
    public void e() {
        f fVar = this.f14034h;
        if (fVar.f14001j) {
            this.f14028b.G0(fVar.f13998g);
        }
    }

    @Override // R0.m
    void f() {
        this.f14029c = null;
        this.f14034h.c();
        this.f14035i.c();
        this.f14024k.c();
        this.f14031e.c();
        this.f14033g = false;
    }

    @Override // R0.m
    boolean m() {
        return this.f14030d != Q0.e.b.MATCH_CONSTRAINT || this.f14028b.f13369m == 0;
    }

    void q() {
        this.f14033g = false;
        this.f14034h.c();
        this.f14034h.f14001j = false;
        this.f14035i.c();
        this.f14035i.f14001j = false;
        this.f14024k.c();
        this.f14024k.f14001j = false;
        this.f14031e.f14001j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f14028b.r();
    }
}
