package P0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f12563e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f12559a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f12560b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f12561c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f12562d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f12564f = false;

    public interface a {
        void a(i iVar, float f10, boolean z10);

        boolean b(i iVar);

        i c(int i10);

        void clear();

        void d();

        float e(i iVar, boolean z10);

        void f(i iVar, float f10);

        float g(i iVar);

        int h();

        float i(b bVar, boolean z10);

        float j(int i10);

        void k(float f10);
    }

    public b() {
    }

    private boolean v(i iVar, d dVar) {
        return iVar.f12615m <= 1;
    }

    private i x(boolean[] zArr, i iVar) {
        i.a aVar;
        int iH = this.f12563e.h();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iH; i10++) {
            float fJ = this.f12563e.j(i10);
            if (fJ < 0.0f) {
                i iVarC = this.f12563e.c(i10);
                if ((zArr == null || !zArr[iVarC.f12605c]) && iVarC != iVar && (((aVar = iVarC.f12612j) == i.a.SLACK || aVar == i.a.ERROR) && fJ < f10)) {
                    f10 = fJ;
                    iVar2 = iVarC;
                }
            }
        }
        return iVar2;
    }

    String A() {
        boolean z10;
        String str = (this.f12559a == null ? "0" : "" + this.f12559a) + " = ";
        if (this.f12560b != 0.0f) {
            str = str + this.f12560b;
            z10 = true;
        } else {
            z10 = false;
        }
        int iH = this.f12563e.h();
        for (int i10 = 0; i10 < iH; i10++) {
            i iVarC = this.f12563e.c(i10);
            if (iVarC != null) {
                float fJ = this.f12563e.j(i10);
                if (fJ != 0.0f) {
                    String string = iVarC.toString();
                    if (z10) {
                        if (fJ > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fJ *= -1.0f;
                        }
                    } else if (fJ < 0.0f) {
                        str = str + "- ";
                        fJ *= -1.0f;
                    }
                    str = fJ == 1.0f ? str + string : str + fJ + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + "0.0";
    }

    public void B(d dVar, i iVar, boolean z10) {
        if (iVar.f12609g) {
            this.f12560b += iVar.f12608f * this.f12563e.g(iVar);
            this.f12563e.e(iVar, z10);
            if (z10) {
                iVar.c(this);
            }
        }
    }

    public void C(b bVar, boolean z10) {
        this.f12560b += bVar.f12560b * this.f12563e.i(bVar, z10);
        if (z10) {
            bVar.f12559a.c(this);
        }
    }

    public void D(d dVar) {
        if (dVar.f12578f.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iH = this.f12563e.h();
            for (int i10 = 0; i10 < iH; i10++) {
                i iVarC = this.f12563e.c(i10);
                if (iVarC.f12606d != -1 || iVarC.f12609g) {
                    this.f12562d.add(iVarC);
                }
            }
            if (this.f12562d.size() > 0) {
                for (i iVar : this.f12562d) {
                    if (iVar.f12609g) {
                        B(dVar, iVar, true);
                    } else {
                        C(dVar.f12578f[iVar.f12606d], true);
                    }
                }
                this.f12562d.clear();
            } else {
                z10 = true;
            }
        }
    }

    @Override // P0.d.a
    public void a(i iVar) {
        int i10 = iVar.f12607e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f12563e.f(iVar, f10);
    }

    @Override // P0.d.a
    public i b(d dVar, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // P0.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f12559a = null;
            this.f12563e.clear();
            for (int i10 = 0; i10 < bVar.f12563e.h(); i10++) {
                this.f12563e.a(bVar.f12563e.c(i10), bVar.f12563e.j(i10), true);
            }
        }
    }

    @Override // P0.d.a
    public void clear() {
        this.f12563e.clear();
        this.f12559a = null;
        this.f12560b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f12563e.f(dVar.o(i10, "ep"), 1.0f);
        this.f12563e.f(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i10) {
        this.f12563e.f(iVar, i10);
        return this;
    }

    boolean f(d dVar) {
        boolean z10;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z10 = true;
        } else {
            y(iVarG);
            z10 = false;
        }
        if (this.f12563e.h() == 0) {
            this.f12564f = true;
        }
        return z10;
    }

    i g(d dVar) {
        int iH = this.f12563e.h();
        i iVar = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        i iVar2 = null;
        for (int i10 = 0; i10 < iH; i10++) {
            float fJ = this.f12563e.j(i10);
            i iVarC = this.f12563e.c(i10);
            if (iVarC.f12612j == i.a.UNRESTRICTED) {
                if (iVar == null || f10 > fJ) {
                    boolean zV = v(iVarC, dVar);
                    z10 = zV;
                    f10 = fJ;
                    iVar = iVarC;
                } else if (!z10 && v(iVarC, dVar)) {
                    f10 = fJ;
                    iVar = iVarC;
                    z10 = true;
                }
            } else if (iVar == null && fJ < 0.0f) {
                if (iVar2 == null || f11 > fJ) {
                    boolean zV2 = v(iVarC, dVar);
                    z11 = zV2;
                    f11 = fJ;
                    iVar2 = iVarC;
                } else if (!z11 && v(iVarC, dVar)) {
                    f11 = fJ;
                    iVar2 = iVarC;
                    z11 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // P0.d.a
    public i getKey() {
        return this.f12559a;
    }

    b h(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        if (iVar2 == iVar3) {
            this.f12563e.f(iVar, 1.0f);
            this.f12563e.f(iVar4, 1.0f);
            this.f12563e.f(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f12563e.f(iVar, 1.0f);
            this.f12563e.f(iVar2, -1.0f);
            this.f12563e.f(iVar3, -1.0f);
            this.f12563e.f(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f12560b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.f12563e.f(iVar, -1.0f);
                this.f12563e.f(iVar2, 1.0f);
                this.f12560b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.f12563e.f(iVar4, -1.0f);
                this.f12563e.f(iVar3, 1.0f);
                this.f12560b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.f12563e.f(iVar, f11 * 1.0f);
            this.f12563e.f(iVar2, f11 * (-1.0f));
            this.f12563e.f(iVar3, (-1.0f) * f10);
            this.f12563e.f(iVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f12560b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i10) {
        this.f12559a = iVar;
        float f10 = i10;
        iVar.f12608f = f10;
        this.f12560b = f10;
        this.f12564f = true;
        return this;
    }

    b j(i iVar, i iVar2, float f10) {
        this.f12563e.f(iVar, -1.0f);
        this.f12563e.f(iVar2, f10);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f12563e.f(iVar, -1.0f);
        this.f12563e.f(iVar2, 1.0f);
        this.f12563e.f(iVar3, f10);
        this.f12563e.f(iVar4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f12560b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f12563e.f(iVar, 1.0f);
            this.f12563e.f(iVar2, -1.0f);
            this.f12563e.f(iVar4, 1.0f);
            this.f12563e.f(iVar3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.f12563e.f(iVar, 1.0f);
            this.f12563e.f(iVar2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.f12563e.f(iVar3, 1.0f);
            this.f12563e.f(iVar4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f12563e.f(iVar, 1.0f);
        this.f12563e.f(iVar2, -1.0f);
        this.f12563e.f(iVar4, f13);
        this.f12563e.f(iVar3, -f13);
        return this;
    }

    public b m(i iVar, int i10) {
        if (i10 < 0) {
            this.f12560b = i10 * (-1);
            this.f12563e.f(iVar, 1.0f);
            return this;
        }
        this.f12560b = i10;
        this.f12563e.f(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f12560b = i10;
        }
        if (z10) {
            this.f12563e.f(iVar, 1.0f);
            this.f12563e.f(iVar2, -1.0f);
            return this;
        }
        this.f12563e.f(iVar, -1.0f);
        this.f12563e.f(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f12560b = i10;
        }
        if (z10) {
            this.f12563e.f(iVar, 1.0f);
            this.f12563e.f(iVar2, -1.0f);
            this.f12563e.f(iVar3, -1.0f);
            return this;
        }
        this.f12563e.f(iVar, -1.0f);
        this.f12563e.f(iVar2, 1.0f);
        this.f12563e.f(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f12560b = i10;
        }
        if (z10) {
            this.f12563e.f(iVar, 1.0f);
            this.f12563e.f(iVar2, -1.0f);
            this.f12563e.f(iVar3, 1.0f);
            return this;
        }
        this.f12563e.f(iVar, -1.0f);
        this.f12563e.f(iVar2, 1.0f);
        this.f12563e.f(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f12563e.f(iVar3, 0.5f);
        this.f12563e.f(iVar4, 0.5f);
        this.f12563e.f(iVar, -0.5f);
        this.f12563e.f(iVar2, -0.5f);
        this.f12560b = -f10;
        return this;
    }

    void r() {
        float f10 = this.f12560b;
        if (f10 < 0.0f) {
            this.f12560b = f10 * (-1.0f);
            this.f12563e.d();
        }
    }

    boolean s() {
        i iVar = this.f12559a;
        if (iVar != null) {
            return iVar.f12612j == i.a.UNRESTRICTED || this.f12560b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f12563e.b(iVar);
    }

    public String toString() {
        return A();
    }

    public boolean u() {
        return this.f12559a == null && this.f12560b == 0.0f && this.f12563e.h() == 0;
    }

    public i w(i iVar) {
        return x(null, iVar);
    }

    void y(i iVar) {
        i iVar2 = this.f12559a;
        if (iVar2 != null) {
            this.f12563e.f(iVar2, -1.0f);
            this.f12559a = null;
        }
        float fE = this.f12563e.e(iVar, true) * (-1.0f);
        this.f12559a = iVar;
        if (fE == 1.0f) {
            return;
        }
        this.f12560b /= fE;
        this.f12563e.k(fE);
    }

    public void z() {
        this.f12559a = null;
        this.f12563e.clear();
        this.f12560b = 0.0f;
        this.f12564f = false;
    }

    public b(c cVar) {
        this.f12563e = new P0.a(this, cVar);
    }
}
