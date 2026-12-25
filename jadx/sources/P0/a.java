package P0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f12547l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f12549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f12550c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12548a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12551d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f12552e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f12553f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f12554g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f12555h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12556i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12557j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12558k = false;

    a(b bVar, c cVar) {
        this.f12549b = bVar;
        this.f12550c = cVar;
    }

    @Override // P0.b.a
    public void a(i iVar, float f10, boolean z10) {
        float f11 = f12547l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f12556i;
            if (i10 == -1) {
                this.f12556i = 0;
                this.f12555h[0] = f10;
                this.f12553f[0] = iVar.f12605c;
                this.f12554g[0] = -1;
                iVar.f12615m++;
                iVar.a(this.f12549b);
                this.f12548a++;
                if (this.f12558k) {
                    return;
                }
                int i11 = this.f12557j + 1;
                this.f12557j = i11;
                int[] iArr = this.f12553f;
                if (i11 >= iArr.length) {
                    this.f12558k = true;
                    this.f12557j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f12548a; i13++) {
                int i14 = this.f12553f[i10];
                int i15 = iVar.f12605c;
                if (i14 == i15) {
                    float[] fArr = this.f12555h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f12547l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f12556i) {
                            this.f12556i = this.f12554g[i10];
                        } else {
                            int[] iArr2 = this.f12554g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.c(this.f12549b);
                        }
                        if (this.f12558k) {
                            this.f12557j = i10;
                        }
                        iVar.f12615m--;
                        this.f12548a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f12554g[i10];
            }
            int length = this.f12557j;
            int i16 = length + 1;
            if (this.f12558k) {
                int[] iArr3 = this.f12553f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f12553f;
            if (length >= iArr4.length && this.f12548a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f12553f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f12553f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f12551d * 2;
                this.f12551d = i18;
                this.f12558k = false;
                this.f12557j = length - 1;
                this.f12555h = Arrays.copyOf(this.f12555h, i18);
                this.f12553f = Arrays.copyOf(this.f12553f, this.f12551d);
                this.f12554g = Arrays.copyOf(this.f12554g, this.f12551d);
            }
            this.f12553f[length] = iVar.f12605c;
            this.f12555h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f12554g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f12554g[length] = this.f12556i;
                this.f12556i = length;
            }
            iVar.f12615m++;
            iVar.a(this.f12549b);
            this.f12548a++;
            if (!this.f12558k) {
                this.f12557j++;
            }
            int i19 = this.f12557j;
            int[] iArr8 = this.f12553f;
            if (i19 >= iArr8.length) {
                this.f12558k = true;
                this.f12557j = iArr8.length - 1;
            }
        }
    }

    @Override // P0.b.a
    public boolean b(i iVar) {
        int i10 = this.f12556i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f12548a; i11++) {
            if (this.f12553f[i10] == iVar.f12605c) {
                return true;
            }
            i10 = this.f12554g[i10];
        }
        return false;
    }

    @Override // P0.b.a
    public i c(int i10) {
        int i11 = this.f12556i;
        for (int i12 = 0; i11 != -1 && i12 < this.f12548a; i12++) {
            if (i12 == i10) {
                return this.f12550c.f12568d[this.f12553f[i11]];
            }
            i11 = this.f12554g[i11];
        }
        return null;
    }

    @Override // P0.b.a
    public final void clear() {
        int i10 = this.f12556i;
        for (int i11 = 0; i10 != -1 && i11 < this.f12548a; i11++) {
            i iVar = this.f12550c.f12568d[this.f12553f[i10]];
            if (iVar != null) {
                iVar.c(this.f12549b);
            }
            i10 = this.f12554g[i10];
        }
        this.f12556i = -1;
        this.f12557j = -1;
        this.f12558k = false;
        this.f12548a = 0;
    }

    @Override // P0.b.a
    public void d() {
        int i10 = this.f12556i;
        for (int i11 = 0; i10 != -1 && i11 < this.f12548a; i11++) {
            float[] fArr = this.f12555h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f12554g[i10];
        }
    }

    @Override // P0.b.a
    public final float e(i iVar, boolean z10) {
        if (this.f12552e == iVar) {
            this.f12552e = null;
        }
        int i10 = this.f12556i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f12548a) {
            if (this.f12553f[i10] == iVar.f12605c) {
                if (i10 == this.f12556i) {
                    this.f12556i = this.f12554g[i10];
                } else {
                    int[] iArr = this.f12554g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.c(this.f12549b);
                }
                iVar.f12615m--;
                this.f12548a--;
                this.f12553f[i10] = -1;
                if (this.f12558k) {
                    this.f12557j = i10;
                }
                return this.f12555h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f12554g[i10];
        }
        return 0.0f;
    }

    @Override // P0.b.a
    public final void f(i iVar, float f10) {
        if (f10 == 0.0f) {
            e(iVar, true);
            return;
        }
        int i10 = this.f12556i;
        if (i10 == -1) {
            this.f12556i = 0;
            this.f12555h[0] = f10;
            this.f12553f[0] = iVar.f12605c;
            this.f12554g[0] = -1;
            iVar.f12615m++;
            iVar.a(this.f12549b);
            this.f12548a++;
            if (this.f12558k) {
                return;
            }
            int i11 = this.f12557j + 1;
            this.f12557j = i11;
            int[] iArr = this.f12553f;
            if (i11 >= iArr.length) {
                this.f12558k = true;
                this.f12557j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f12548a; i13++) {
            int i14 = this.f12553f[i10];
            int i15 = iVar.f12605c;
            if (i14 == i15) {
                this.f12555h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f12554g[i10];
        }
        int length = this.f12557j;
        int i16 = length + 1;
        if (this.f12558k) {
            int[] iArr2 = this.f12553f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f12553f;
        if (length >= iArr3.length && this.f12548a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f12553f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f12553f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f12551d * 2;
            this.f12551d = i18;
            this.f12558k = false;
            this.f12557j = length - 1;
            this.f12555h = Arrays.copyOf(this.f12555h, i18);
            this.f12553f = Arrays.copyOf(this.f12553f, this.f12551d);
            this.f12554g = Arrays.copyOf(this.f12554g, this.f12551d);
        }
        this.f12553f[length] = iVar.f12605c;
        this.f12555h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f12554g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f12554g[length] = this.f12556i;
            this.f12556i = length;
        }
        iVar.f12615m++;
        iVar.a(this.f12549b);
        int i19 = this.f12548a + 1;
        this.f12548a = i19;
        if (!this.f12558k) {
            this.f12557j++;
        }
        int[] iArr7 = this.f12553f;
        if (i19 >= iArr7.length) {
            this.f12558k = true;
        }
        if (this.f12557j >= iArr7.length) {
            this.f12558k = true;
            this.f12557j = iArr7.length - 1;
        }
    }

    @Override // P0.b.a
    public final float g(i iVar) {
        int i10 = this.f12556i;
        for (int i11 = 0; i10 != -1 && i11 < this.f12548a; i11++) {
            if (this.f12553f[i10] == iVar.f12605c) {
                return this.f12555h[i10];
            }
            i10 = this.f12554g[i10];
        }
        return 0.0f;
    }

    @Override // P0.b.a
    public int h() {
        return this.f12548a;
    }

    @Override // P0.b.a
    public float i(b bVar, boolean z10) {
        float fG = g(bVar.f12559a);
        e(bVar.f12559a, z10);
        b.a aVar = bVar.f12563e;
        int iH = aVar.h();
        for (int i10 = 0; i10 < iH; i10++) {
            i iVarC = aVar.c(i10);
            a(iVarC, aVar.g(iVarC) * fG, z10);
        }
        return fG;
    }

    @Override // P0.b.a
    public float j(int i10) {
        int i11 = this.f12556i;
        for (int i12 = 0; i11 != -1 && i12 < this.f12548a; i12++) {
            if (i12 == i10) {
                return this.f12555h[i11];
            }
            i11 = this.f12554g[i11];
        }
        return 0.0f;
    }

    @Override // P0.b.a
    public void k(float f10) {
        int i10 = this.f12556i;
        for (int i11 = 0; i10 != -1 && i11 < this.f12548a; i11++) {
            float[] fArr = this.f12555h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f12554g[i10];
        }
    }

    public String toString() {
        int i10 = this.f12556i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f12548a; i11++) {
            str = ((str + " -> ") + this.f12555h[i10] + " : ") + this.f12550c.f12568d[this.f12553f[i10]];
            i10 = this.f12554g[i10];
        }
        return str;
    }
}
