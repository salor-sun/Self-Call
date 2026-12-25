package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f32185d = {1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f32186e = {1, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32187c = 0;

    @Override // com.google.android.material.carousel.d
    f g(b bVar, View view) {
        float fB = bVar.b();
        if (bVar.f()) {
            fB = bVar.a();
        }
        float f10 = fB;
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        float f11 = ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (bVar.f()) {
            f11 = ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f12 = f11;
        float fD = d() + f12;
        float fMax = Math.max(c() + f12, fD);
        float fMin = Math.min(measuredHeight + f12, f10);
        float fA = p002a1.a.a((measuredHeight / 3.0f) + f12, fD + f12, fMax + f12);
        float f13 = (fMin + fA) / 2.0f;
        int[] iArrA = f32185d;
        if (f10 < 2.0f * fD) {
            iArrA = new int[]{0};
        }
        int[] iArrA2 = f32186e;
        if (bVar.d() == 1) {
            iArrA = d.a(iArrA);
            iArrA2 = d.a(iArrA2);
        }
        int[] iArr = iArrA2;
        int[] iArr2 = iArrA;
        int iMax = (int) Math.max(1.0d, Math.floor(((f10 - (e.i(iArr) * f13)) - (e.i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f10 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        a aVarC = a.c(f10, fA, fD, fMax, iArr2, f13, iArr, fMin, iArr3);
        this.f32187c = aVarC.e();
        if (i(aVarC, bVar.e())) {
            aVarC = a.c(f10, fA, fD, fMax, new int[]{aVarC.f32146c}, f13, new int[]{aVarC.f32147d}, fMin, new int[]{aVarC.f32150g});
        }
        return e.d(view.getContext(), f12, f10, aVarC, bVar.d());
    }

    @Override // com.google.android.material.carousel.d
    boolean h(b bVar, int i10) {
        if (i10 >= this.f32187c || bVar.e() < this.f32187c) {
            return i10 >= this.f32187c && bVar.e() < this.f32187c;
        }
        return true;
    }

    boolean i(a aVar, int i10) {
        int iE = aVar.e() - i10;
        boolean z10 = iE > 0 && (aVar.f32146c > 0 || aVar.f32147d > 1);
        while (iE > 0) {
            int i11 = aVar.f32146c;
            if (i11 > 0) {
                aVar.f32146c = i11 - 1;
            } else {
                int i12 = aVar.f32147d;
                if (i12 > 1) {
                    aVar.f32147d = i12 - 1;
                }
            }
            iE--;
        }
        return z10;
    }
}
