package R0;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Q0.e f14028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    k f14029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Q0.e.b f14030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f14031e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14032f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f14033g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f14034h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f14035i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f14036j = b.NONE;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14037a;

        static {
            int[] iArr = new int[Q0.d.b.values().length];
            f14037a = iArr;
            try {
                iArr[Q0.d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14037a[Q0.d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14037a[Q0.d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14037a[Q0.d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14037a[Q0.d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public m(Q0.e eVar) {
        this.f14028b = eVar;
    }

    private void l(int i10, int i11) {
        int i12 = this.f14027a;
        if (i12 == 0) {
            this.f14031e.d(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f14031e.d(Math.min(g(this.f14031e.f14013m, i10), i11));
            return;
        }
        if (i12 == 2) {
            Q0.e eVarG = this.f14028b.G();
            if (eVarG != null) {
                g gVar = (i10 == 0 ? eVarG.f13353e : eVarG.f13355f).f14031e;
                if (gVar.f14001j) {
                    Q0.e eVar = this.f14028b;
                    this.f14031e.d(g((int) ((gVar.f13998g * (i10 == 0 ? eVar.f13377q : eVar.f13383t)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        Q0.e eVar2 = this.f14028b;
        m mVar = eVar2.f13353e;
        Q0.e.b bVar = mVar.f14030d;
        Q0.e.b bVar2 = Q0.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && mVar.f14027a == 3) {
            l lVar = eVar2.f13355f;
            if (lVar.f14030d == bVar2 && lVar.f14027a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            mVar = eVar2.f13355f;
        }
        if (mVar.f14031e.f14001j) {
            float fT = eVar2.t();
            this.f14031e.d(i10 == 1 ? (int) ((mVar.f14031e.f13998g / fT) + 0.5f) : (int) ((fT * mVar.f14031e.f13998g) + 0.5f));
        }
    }

    @Override // R0.d
    public abstract void a(d dVar);

    protected final void b(f fVar, f fVar2, int i10) {
        fVar.f14003l.add(fVar2);
        fVar.f13997f = i10;
        fVar2.f14002k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f14003l.add(fVar2);
        fVar.f14003l.add(this.f14031e);
        fVar.f13999h = i10;
        fVar.f14000i = gVar;
        fVar2.f14002k.add(fVar);
        gVar.f14002k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        if (i11 == 0) {
            Q0.e eVar = this.f14028b;
            int i12 = eVar.f13375p;
            int iMax = Math.max(eVar.f13373o, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            Q0.e eVar2 = this.f14028b;
            int i13 = eVar2.f13381s;
            int iMax2 = Math.max(eVar2.f13379r, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    protected final f h(Q0.d dVar) {
        Q0.d dVar2 = dVar.f13303d;
        if (dVar2 == null) {
            return null;
        }
        Q0.e eVar = dVar2.f13301b;
        int i10 = a.f14037a[dVar2.f13302c.ordinal()];
        if (i10 == 1) {
            return eVar.f13353e.f14034h;
        }
        if (i10 == 2) {
            return eVar.f13353e.f14035i;
        }
        if (i10 == 3) {
            return eVar.f13355f.f14034h;
        }
        if (i10 == 4) {
            return eVar.f13355f.f14024k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f13355f.f14035i;
    }

    protected final f i(Q0.d dVar, int i10) {
        Q0.d dVar2 = dVar.f13303d;
        if (dVar2 == null) {
            return null;
        }
        Q0.e eVar = dVar2.f13301b;
        m mVar = i10 == 0 ? eVar.f13353e : eVar.f13355f;
        int i11 = a.f14037a[dVar2.f13302c.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return mVar.f14035i;
        }
        return mVar.f14034h;
    }

    public long j() {
        g gVar = this.f14031e;
        if (gVar.f14001j) {
            return gVar.f13998g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f14033g;
    }

    abstract boolean m();

    protected void n(d dVar, Q0.d dVar2, Q0.d dVar3, int i10) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f14001j && fVarH2.f14001j) {
            int iC = fVarH.f13998g + dVar2.c();
            int iC2 = fVarH2.f13998g - dVar3.c();
            int i11 = iC2 - iC;
            if (!this.f14031e.f14001j && this.f14030d == Q0.e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f14031e;
            if (gVar.f14001j) {
                if (gVar.f13998g == i11) {
                    this.f14034h.d(iC);
                    this.f14035i.d(iC2);
                    return;
                }
                Q0.e eVar = this.f14028b;
                float fW = i10 == 0 ? eVar.w() : eVar.K();
                if (fVarH == fVarH2) {
                    iC = fVarH.f13998g;
                    iC2 = fVarH2.f13998g;
                    fW = 0.5f;
                }
                this.f14034h.d((int) (iC + 0.5f + (((iC2 - iC) - this.f14031e.f13998g) * fW)));
                this.f14035i.d(this.f14034h.f13998g + this.f14031e.f13998g);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
