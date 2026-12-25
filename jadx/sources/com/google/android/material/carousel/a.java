package com.google.android.material.carousel;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f32144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f32145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f32146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f32147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f32148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f32149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f32150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f32151h;

    a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.f32144a = i10;
        this.f32145b = p002a1.a.a(f10, f11, f12);
        this.f32146c = i11;
        this.f32148e = f13;
        this.f32147d = i12;
        this.f32149f = f14;
        this.f32150g = i13;
        d(f15, f11, f12, f14);
        this.f32151h = b(f14);
    }

    private float a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = 0.0f;
        }
        float f12 = i11 / 2.0f;
        return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
    }

    private float b(float f10) {
        if (g()) {
            return Math.abs(f10 - this.f32149f) * this.f32144a;
        }
        return Float.MAX_VALUE;
    }

    static a c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    a aVar2 = new a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (aVar == null || aVar2.f32151h < aVar.f32151h) {
                        if (aVar2.f32151h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return aVar;
    }

    private void d(float f10, float f11, float f12, float f13) {
        float f14 = f10 - f();
        int i10 = this.f32146c;
        if (i10 > 0 && f14 > 0.0f) {
            float f15 = this.f32145b;
            this.f32145b = f15 + Math.min(f14 / i10, f12 - f15);
        } else if (i10 > 0 && f14 < 0.0f) {
            float f16 = this.f32145b;
            this.f32145b = f16 + Math.max(f14 / i10, f11 - f16);
        }
        int i11 = this.f32146c;
        float f17 = i11 > 0 ? this.f32145b : 0.0f;
        this.f32145b = f17;
        float fA = a(f10, i11, f17, this.f32147d, this.f32150g);
        this.f32149f = fA;
        float f18 = (this.f32145b + fA) / 2.0f;
        this.f32148e = f18;
        int i12 = this.f32147d;
        if (i12 <= 0 || fA == f13) {
            return;
        }
        float f19 = (f13 - fA) * this.f32150g;
        float fMin = Math.min(Math.abs(f19), f18 * 0.1f * i12);
        if (f19 > 0.0f) {
            this.f32148e -= fMin / this.f32147d;
            this.f32149f += fMin / this.f32150g;
        } else {
            this.f32148e += fMin / this.f32147d;
            this.f32149f -= fMin / this.f32150g;
        }
    }

    private float f() {
        return (this.f32149f * this.f32150g) + (this.f32148e * this.f32147d) + (this.f32145b * this.f32146c);
    }

    private boolean g() {
        int i10 = this.f32150g;
        if (i10 <= 0 || this.f32146c <= 0 || this.f32147d <= 0) {
            return i10 <= 0 || this.f32146c <= 0 || this.f32149f > this.f32145b;
        }
        float f10 = this.f32149f;
        float f11 = this.f32148e;
        return f10 > f11 && f11 > this.f32145b;
    }

    int e() {
        return this.f32146c + this.f32147d + this.f32150g;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f32144a + ", smallCount=" + this.f32146c + ", smallSize=" + this.f32145b + ", mediumCount=" + this.f32147d + ", mediumSize=" + this.f32148e + ", largeCount=" + this.f32150g + ", largeSize=" + this.f32149f + ", cost=" + this.f32151h + "]";
    }
}
