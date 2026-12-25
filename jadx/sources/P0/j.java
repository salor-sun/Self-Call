package P0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f12623n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12624a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12625b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12626c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f12627d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f12628e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f12629f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f12630g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f12631h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f12632i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f12633j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f12634k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f12635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f12636m;

    j(b bVar, c cVar) {
        this.f12635l = bVar;
        this.f12636m = cVar;
        clear();
    }

    private void l(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f12605c % this.f12626c;
        int[] iArr2 = this.f12627d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f12628e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f12628e[i10] = -1;
    }

    private void m(int i10, i iVar, float f10) {
        this.f12629f[i10] = iVar.f12605c;
        this.f12630g[i10] = f10;
        this.f12631h[i10] = -1;
        this.f12632i[i10] = -1;
        iVar.a(this.f12635l);
        iVar.f12615m++;
        this.f12633j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f12625b; i10++) {
            if (this.f12629f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f12625b * 2;
        this.f12629f = Arrays.copyOf(this.f12629f, i10);
        this.f12630g = Arrays.copyOf(this.f12630g, i10);
        this.f12631h = Arrays.copyOf(this.f12631h, i10);
        this.f12632i = Arrays.copyOf(this.f12632i, i10);
        this.f12628e = Arrays.copyOf(this.f12628e, i10);
        for (int i11 = this.f12625b; i11 < i10; i11++) {
            this.f12629f[i11] = -1;
            this.f12628e[i11] = -1;
        }
        this.f12625b = i10;
    }

    private void q(int i10, i iVar, float f10) {
        int iN = n();
        m(iN, iVar, f10);
        if (i10 != -1) {
            this.f12631h[iN] = i10;
            int[] iArr = this.f12632i;
            iArr[iN] = iArr[i10];
            iArr[i10] = iN;
        } else {
            this.f12631h[iN] = -1;
            if (this.f12633j > 0) {
                this.f12632i[iN] = this.f12634k;
                this.f12634k = iN;
            } else {
                this.f12632i[iN] = -1;
            }
        }
        int i11 = this.f12632i[iN];
        if (i11 != -1) {
            this.f12631h[i11] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i10;
        int i11 = iVar.f12605c;
        int i12 = i11 % this.f12626c;
        int[] iArr2 = this.f12627d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f12629f[i13] == i11) {
            int[] iArr3 = this.f12628e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f12628e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f12629f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f12629f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // P0.b.a
    public void a(i iVar, float f10, boolean z10) {
        float f11 = f12623n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iP = p(iVar);
            if (iP == -1) {
                f(iVar, f10);
                return;
            }
            float[] fArr = this.f12630g;
            float f12 = fArr[iP] + f10;
            fArr[iP] = f12;
            float f13 = f12623n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iP] = 0.0f;
            e(iVar, z10);
        }
    }

    @Override // P0.b.a
    public boolean b(i iVar) {
        return p(iVar) != -1;
    }

    @Override // P0.b.a
    public i c(int i10) {
        int i11 = this.f12633j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f12634k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f12636m.f12568d[this.f12629f[i12]];
            }
            i12 = this.f12632i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // P0.b.a
    public void clear() {
        int i10 = this.f12633j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarC = c(i11);
            if (iVarC != null) {
                iVarC.c(this.f12635l);
            }
        }
        for (int i12 = 0; i12 < this.f12625b; i12++) {
            this.f12629f[i12] = -1;
            this.f12628e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f12626c; i13++) {
            this.f12627d[i13] = -1;
        }
        this.f12633j = 0;
        this.f12634k = -1;
    }

    @Override // P0.b.a
    public void d() {
        int i10 = this.f12633j;
        int i11 = this.f12634k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f12630g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f12632i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // P0.b.a
    public float e(i iVar, boolean z10) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f10 = this.f12630g[iP];
        if (this.f12634k == iP) {
            this.f12634k = this.f12632i[iP];
        }
        this.f12629f[iP] = -1;
        int[] iArr = this.f12631h;
        int i10 = iArr[iP];
        if (i10 != -1) {
            int[] iArr2 = this.f12632i;
            iArr2[i10] = iArr2[iP];
        }
        int i11 = this.f12632i[iP];
        if (i11 != -1) {
            iArr[i11] = iArr[iP];
        }
        this.f12633j--;
        iVar.f12615m--;
        if (z10) {
            iVar.c(this.f12635l);
        }
        return f10;
    }

    @Override // P0.b.a
    public void f(i iVar, float f10) {
        float f11 = f12623n;
        if (f10 > (-f11) && f10 < f11) {
            e(iVar, true);
            return;
        }
        if (this.f12633j == 0) {
            m(0, iVar, f10);
            l(iVar, 0);
            this.f12634k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f12630g[iP] = f10;
            return;
        }
        if (this.f12633j + 1 >= this.f12625b) {
            o();
        }
        int i10 = this.f12633j;
        int i11 = this.f12634k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f12629f[i11];
            int i15 = iVar.f12605c;
            if (i14 == i15) {
                this.f12630g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f12632i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, iVar, f10);
    }

    @Override // P0.b.a
    public float g(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f12630g[iP];
        }
        return 0.0f;
    }

    @Override // P0.b.a
    public int h() {
        return this.f12633j;
    }

    @Override // P0.b.a
    public float i(b bVar, boolean z10) {
        float fG = g(bVar.f12559a);
        e(bVar.f12559a, z10);
        j jVar = (j) bVar.f12563e;
        int iH = jVar.h();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iH) {
            int i12 = jVar.f12629f[i11];
            if (i12 != -1) {
                a(this.f12636m.f12568d[i12], jVar.f12630g[i11] * fG, z10);
                i10++;
            }
            i11++;
        }
        return fG;
    }

    @Override // P0.b.a
    public float j(int i10) {
        int i11 = this.f12633j;
        int i12 = this.f12634k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f12630g[i12];
            }
            i12 = this.f12632i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // P0.b.a
    public void k(float f10) {
        int i10 = this.f12633j;
        int i11 = this.f12634k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f12630g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f12632i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f12633j == 0) {
            return -1;
        }
        int i10 = iVar.f12605c;
        int i11 = this.f12627d[i10 % this.f12626c];
        if (i11 == -1) {
            return -1;
        }
        if (this.f12629f[i11] == i10) {
            return i11;
        }
        do {
            i11 = this.f12628e[i11];
            if (i11 == -1) {
                break;
            }
        } while (this.f12629f[i11] != i10);
        if (i11 != -1 && this.f12629f[i11] == i10) {
            return i11;
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f12633j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarC = c(i11);
            if (iVarC != null) {
                String str2 = str + iVarC + " = " + j(i11) + " ";
                int iP = p(iVarC);
                String str3 = str2 + "[p: ";
                String str4 = (this.f12631h[iP] != -1 ? str3 + this.f12636m.f12568d[this.f12629f[this.f12631h[iP]]] : str3 + "none") + ", n: ";
                str = (this.f12632i[iP] != -1 ? str4 + this.f12636m.f12568d[this.f12629f[this.f12632i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
