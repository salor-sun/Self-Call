package R0;

/* JADX INFO: loaded from: classes.dex */
public class j extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f14014k = new int[2];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14015a;

        static {
            int[] iArr = new int[m.b.values().length];
            f14015a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14015a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14015a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(Q0.e eVar) {
        super(eVar);
        this.f14034h.f13996e = f.a.LEFT;
        this.f14035i.f13996e = f.a.RIGHT;
        this.f14032f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // R0.m, R0.d
    public void a(d dVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float fT;
        float fT2;
        int i11;
        int i12 = a.f14015a[this.f14036j.ordinal()];
        if (i12 == 1) {
            p(dVar);
        } else if (i12 == 2) {
            o(dVar);
        } else if (i12 == 3) {
            Q0.e eVar = this.f14028b;
            n(dVar, eVar.f13320B, eVar.f13322D, 0);
            return;
        }
        if (!this.f14031e.f14001j && this.f14030d == Q0.e.b.MATCH_CONSTRAINT) {
            Q0.e eVar2 = this.f14028b;
            int i13 = eVar2.f13367l;
            if (i13 == 2) {
                Q0.e eVarG = eVar2.G();
                if (eVarG != null) {
                    g gVar = eVarG.f13353e.f14031e;
                    if (gVar.f14001j) {
                        this.f14031e.d((int) ((gVar.f13998g * this.f14028b.f13377q) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = eVar2.f13369m;
                if (i14 == 0 || i14 == 3) {
                    l lVar = eVar2.f13355f;
                    f fVar = lVar.f14034h;
                    f fVar2 = lVar.f14035i;
                    boolean z10 = eVar2.f13320B.f13303d != null;
                    boolean z11 = eVar2.f13321C.f13303d != null;
                    boolean z12 = eVar2.f13322D.f13303d != null;
                    boolean z13 = eVar2.f13323E.f13303d != null;
                    int iU = eVar2.u();
                    if (z10 && z11 && z12 && z13) {
                        float fT3 = this.f14028b.t();
                        if (fVar.f14001j && fVar2.f14001j) {
                            f fVar3 = this.f14034h;
                            if (fVar3.f13994c && this.f14035i.f13994c) {
                                q(f14014k, this.f14034h.f13997f + ((f) fVar3.f14003l.get(0)).f13998g, ((f) this.f14035i.f14003l.get(0)).f13998g - this.f14035i.f13997f, fVar.f13997f + fVar.f13998g, fVar2.f13998g - fVar2.f13997f, fT3, iU);
                                this.f14031e.d(f14014k[0]);
                                this.f14028b.f13355f.f14031e.d(f14014k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f14034h;
                        if (fVar4.f14001j) {
                            f fVar5 = this.f14035i;
                            if (fVar5.f14001j) {
                                if (!fVar.f13994c || !fVar2.f13994c) {
                                    return;
                                }
                                q(f14014k, fVar4.f13998g + fVar4.f13997f, fVar5.f13998g - fVar5.f13997f, fVar.f13997f + ((f) fVar.f14003l.get(0)).f13998g, ((f) fVar2.f14003l.get(0)).f13998g - fVar2.f13997f, fT3, iU);
                                this.f14031e.d(f14014k[0]);
                                this.f14028b.f13355f.f14031e.d(f14014k[1]);
                            }
                        }
                        f fVar6 = this.f14034h;
                        if (!fVar6.f13994c || !this.f14035i.f13994c || !fVar.f13994c || !fVar2.f13994c) {
                            return;
                        }
                        q(f14014k, this.f14034h.f13997f + ((f) fVar6.f14003l.get(0)).f13998g, ((f) this.f14035i.f14003l.get(0)).f13998g - this.f14035i.f13997f, fVar.f13997f + ((f) fVar.f14003l.get(0)).f13998g, ((f) fVar2.f14003l.get(0)).f13998g - fVar2.f13997f, fT3, iU);
                        this.f14031e.d(f14014k[0]);
                        this.f14028b.f13355f.f14031e.d(f14014k[1]);
                    } else if (z10 && z12) {
                        if (!this.f14034h.f13994c || !this.f14035i.f13994c) {
                            return;
                        }
                        float fT4 = this.f14028b.t();
                        int i15 = ((f) this.f14034h.f14003l.get(0)).f13998g + this.f14034h.f13997f;
                        int i16 = ((f) this.f14035i.f14003l.get(0)).f13998g - this.f14035i.f13997f;
                        if (iU == -1 || iU == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * fT4) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / fT4) + 0.5f);
                            }
                            this.f14031e.d(iG3);
                            this.f14028b.f13355f.f14031e.d(iG4);
                        } else if (iU == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / fT4) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * fT4) + 0.5f);
                            }
                            this.f14031e.d(iG5);
                            this.f14028b.f13355f.f14031e.d(iG6);
                        }
                    } else if (z11 && z13) {
                        if (!fVar.f13994c || !fVar2.f13994c) {
                            return;
                        }
                        float fT5 = this.f14028b.t();
                        int i19 = ((f) fVar.f14003l.get(0)).f13998g + fVar.f13997f;
                        int i20 = ((f) fVar2.f14003l.get(0)).f13998g - fVar2.f13997f;
                        if (iU == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f14031e.d(iG2);
                            this.f14028b.f13355f.f14031e.d(iG);
                        } else if (iU == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * fT5) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / fT5) + 0.5f);
                            }
                            this.f14031e.d(iG8);
                            this.f14028b.f13355f.f14031e.d(iG7);
                        } else if (iU == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f14031e.d(iG2);
                            this.f14028b.f13355f.f14031e.d(iG);
                        }
                    }
                } else {
                    int iU2 = eVar2.u();
                    if (iU2 != -1) {
                        if (iU2 == 0) {
                            Q0.e eVar3 = this.f14028b;
                            fT2 = eVar3.f13355f.f14031e.f13998g / eVar3.t();
                            i11 = (int) (fT2 + 0.5f);
                        } else if (iU2 != 1) {
                            i11 = 0;
                        } else {
                            Q0.e eVar4 = this.f14028b;
                            f10 = eVar4.f13355f.f14031e.f13998g;
                            fT = eVar4.t();
                        }
                        this.f14031e.d(i11);
                    } else {
                        Q0.e eVar5 = this.f14028b;
                        f10 = eVar5.f13355f.f14031e.f13998g;
                        fT = eVar5.t();
                    }
                    fT2 = f10 * fT;
                    i11 = (int) (fT2 + 0.5f);
                    this.f14031e.d(i11);
                }
            }
        }
        f fVar7 = this.f14034h;
        if (fVar7.f13994c) {
            f fVar8 = this.f14035i;
            if (fVar8.f13994c) {
                if (fVar7.f14001j && fVar8.f14001j && this.f14031e.f14001j) {
                    return;
                }
                if (!this.f14031e.f14001j && this.f14030d == Q0.e.b.MATCH_CONSTRAINT) {
                    Q0.e eVar6 = this.f14028b;
                    if (eVar6.f13367l == 0 && !eVar6.V()) {
                        f fVar9 = (f) this.f14034h.f14003l.get(0);
                        f fVar10 = (f) this.f14035i.f14003l.get(0);
                        int i22 = fVar9.f13998g;
                        f fVar11 = this.f14034h;
                        int i23 = i22 + fVar11.f13997f;
                        int i24 = fVar10.f13998g + this.f14035i.f13997f;
                        fVar11.d(i23);
                        this.f14035i.d(i24);
                        this.f14031e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f14031e.f14001j && this.f14030d == Q0.e.b.MATCH_CONSTRAINT && this.f14027a == 1 && this.f14034h.f14003l.size() > 0 && this.f14035i.f14003l.size() > 0) {
                    int iMin = Math.min((((f) this.f14035i.f14003l.get(0)).f13998g + this.f14035i.f13997f) - (((f) this.f14034h.f14003l.get(0)).f13998g + this.f14034h.f13997f), this.f14031e.f14013m);
                    Q0.e eVar7 = this.f14028b;
                    int i25 = eVar7.f13375p;
                    int iMax = Math.max(eVar7.f13373o, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f14031e.d(iMax);
                }
                if (this.f14031e.f14001j) {
                    f fVar12 = (f) this.f14034h.f14003l.get(0);
                    f fVar13 = (f) this.f14035i.f14003l.get(0);
                    int i26 = fVar12.f13998g + this.f14034h.f13997f;
                    int i27 = fVar13.f13998g + this.f14035i.f13997f;
                    float fW = this.f14028b.w();
                    if (fVar12 == fVar13) {
                        i26 = fVar12.f13998g;
                        i27 = fVar13.f13998g;
                        fW = 0.5f;
                    }
                    this.f14034h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f14031e.f13998g) * fW)));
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
            this.f14031e.d(eVar.P());
        }
        if (this.f14031e.f14001j) {
            Q0.e.b bVar = this.f14030d;
            Q0.e.b bVar2 = Q0.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((eVarG = this.f14028b.G()) != null && eVarG.y() == Q0.e.b.FIXED) || eVarG.y() == bVar2)) {
                b(this.f14034h, eVarG.f13353e.f14034h, this.f14028b.f13320B.c());
                b(this.f14035i, eVarG.f13353e.f14035i, -this.f14028b.f13322D.c());
                return;
            }
        } else {
            Q0.e.b bVarY = this.f14028b.y();
            this.f14030d = bVarY;
            if (bVarY != Q0.e.b.MATCH_CONSTRAINT) {
                Q0.e.b bVar3 = Q0.e.b.MATCH_PARENT;
                if (bVarY == bVar3 && (((eVarG2 = this.f14028b.G()) != null && eVarG2.y() == Q0.e.b.FIXED) || eVarG2.y() == bVar3)) {
                    int iP = (eVarG2.P() - this.f14028b.f13320B.c()) - this.f14028b.f13322D.c();
                    b(this.f14034h, eVarG2.f13353e.f14034h, this.f14028b.f13320B.c());
                    b(this.f14035i, eVarG2.f13353e.f14035i, -this.f14028b.f13322D.c());
                    this.f14031e.d(iP);
                    return;
                }
                if (this.f14030d == Q0.e.b.FIXED) {
                    this.f14031e.d(this.f14028b.P());
                }
            }
        }
        g gVar = this.f14031e;
        if (gVar.f14001j) {
            Q0.e eVar2 = this.f14028b;
            if (eVar2.f13345a) {
                Q0.d[] dVarArr = eVar2.f13328J;
                Q0.d dVar = dVarArr[0];
                Q0.d dVar2 = dVar.f13303d;
                if (dVar2 != null && dVarArr[1].f13303d != null) {
                    if (eVar2.V()) {
                        this.f14034h.f13997f = this.f14028b.f13328J[0].c();
                        this.f14035i.f13997f = -this.f14028b.f13328J[1].c();
                        return;
                    }
                    f fVarH = h(this.f14028b.f13328J[0]);
                    if (fVarH != null) {
                        b(this.f14034h, fVarH, this.f14028b.f13328J[0].c());
                    }
                    f fVarH2 = h(this.f14028b.f13328J[1]);
                    if (fVarH2 != null) {
                        b(this.f14035i, fVarH2, -this.f14028b.f13328J[1].c());
                    }
                    this.f14034h.f13993b = true;
                    this.f14035i.f13993b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f14034h, fVarH3, this.f14028b.f13328J[0].c());
                        b(this.f14035i, this.f14034h, this.f14031e.f13998g);
                        return;
                    }
                    return;
                }
                Q0.d dVar3 = dVarArr[1];
                if (dVar3.f13303d != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f14035i, fVarH4, -this.f14028b.f13328J[1].c());
                        b(this.f14034h, this.f14035i, -this.f14031e.f13998g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof Q0.i) || eVar2.G() == null || this.f14028b.m(Q0.d.b.CENTER).f13303d != null) {
                    return;
                }
                b(this.f14034h, this.f14028b.G().f13353e.f14034h, this.f14028b.Q());
                b(this.f14035i, this.f14034h, this.f14031e.f13998g);
                return;
            }
        }
        if (this.f14030d == Q0.e.b.MATCH_CONSTRAINT) {
            Q0.e eVar3 = this.f14028b;
            int i10 = eVar3.f13367l;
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
            } else if (i10 == 3) {
                if (eVar3.f13369m == 3) {
                    this.f14034h.f13992a = this;
                    this.f14035i.f13992a = this;
                    l lVar = eVar3.f13355f;
                    lVar.f14034h.f13992a = this;
                    lVar.f14035i.f13992a = this;
                    gVar.f13992a = this;
                    if (eVar3.X()) {
                        this.f14031e.f14003l.add(this.f14028b.f13355f.f14031e);
                        this.f14028b.f13355f.f14031e.f14002k.add(this.f14031e);
                        l lVar2 = this.f14028b.f13355f;
                        lVar2.f14031e.f13992a = this;
                        this.f14031e.f14003l.add(lVar2.f14034h);
                        this.f14031e.f14003l.add(this.f14028b.f13355f.f14035i);
                        this.f14028b.f13355f.f14034h.f14002k.add(this.f14031e);
                        this.f14028b.f13355f.f14035i.f14002k.add(this.f14031e);
                    } else if (this.f14028b.V()) {
                        this.f14028b.f13355f.f14031e.f14003l.add(this.f14031e);
                        this.f14031e.f14002k.add(this.f14028b.f13355f.f14031e);
                    } else {
                        this.f14028b.f13355f.f14031e.f14003l.add(this.f14031e);
                    }
                } else {
                    g gVar4 = eVar3.f13355f.f14031e;
                    gVar.f14003l.add(gVar4);
                    gVar4.f14002k.add(this.f14031e);
                    this.f14028b.f13355f.f14034h.f14002k.add(this.f14031e);
                    this.f14028b.f13355f.f14035i.f14002k.add(this.f14031e);
                    g gVar5 = this.f14031e;
                    gVar5.f13993b = true;
                    gVar5.f14002k.add(this.f14034h);
                    this.f14031e.f14002k.add(this.f14035i);
                    this.f14034h.f14003l.add(this.f14031e);
                    this.f14035i.f14003l.add(this.f14031e);
                }
            }
        }
        Q0.e eVar4 = this.f14028b;
        Q0.d[] dVarArr2 = eVar4.f13328J;
        Q0.d dVar4 = dVarArr2[0];
        Q0.d dVar5 = dVar4.f13303d;
        if (dVar5 != null && dVarArr2[1].f13303d != null) {
            if (eVar4.V()) {
                this.f14034h.f13997f = this.f14028b.f13328J[0].c();
                this.f14035i.f13997f = -this.f14028b.f13328J[1].c();
                return;
            }
            f fVarH5 = h(this.f14028b.f13328J[0]);
            f fVarH6 = h(this.f14028b.f13328J[1]);
            fVarH5.b(this);
            fVarH6.b(this);
            this.f14036j = m.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f14034h, fVarH7, this.f14028b.f13328J[0].c());
                c(this.f14035i, this.f14034h, 1, this.f14031e);
                return;
            }
            return;
        }
        Q0.d dVar6 = dVarArr2[1];
        if (dVar6.f13303d != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f14035i, fVarH8, -this.f14028b.f13328J[1].c());
                c(this.f14034h, this.f14035i, -1, this.f14031e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof Q0.i) || eVar4.G() == null) {
            return;
        }
        b(this.f14034h, this.f14028b.G().f13353e.f14034h, this.f14028b.Q());
        c(this.f14035i, this.f14034h, 1, this.f14031e);
    }

    @Override // R0.m
    public void e() {
        f fVar = this.f14034h;
        if (fVar.f14001j) {
            this.f14028b.F0(fVar.f13998g);
        }
    }

    @Override // R0.m
    void f() {
        this.f14029c = null;
        this.f14034h.c();
        this.f14035i.c();
        this.f14031e.c();
        this.f14033g = false;
    }

    @Override // R0.m
    boolean m() {
        return this.f14030d != Q0.e.b.MATCH_CONSTRAINT || this.f14028b.f13367l == 0;
    }

    void r() {
        this.f14033g = false;
        this.f14034h.c();
        this.f14034h.f14001j = false;
        this.f14035i.c();
        this.f14035i.f14001j = false;
        this.f14031e.f14001j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f14028b.r();
    }
}
