package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C2129y;
import com.facebook.react.uimanager.G;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.P0;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends C2129y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private n f33891A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final float[] f33892B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final float[] f33893C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f33894D;

    public p() {
        int[] iArr = P0.f30126c;
        this.f33892B = new float[iArr.length];
        this.f33893C = new float[iArr.length];
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f33892B[i10] = Float.NaN;
            this.f33893C[i10] = Float.NaN;
        }
    }

    private final float w1(l lVar, float f10, float f11) {
        if (lVar == l.OFF) {
            return f11;
        }
        return lVar == l.MAXIMUM ? Math.max(f10, f11) : f10 + f11;
    }

    private final void x1(o oVar) {
        if (oVar == o.PADDING) {
            super.l(1, this.f33892B[1]);
            super.l(2, this.f33892B[2]);
            super.l(3, this.f33892B[3]);
            super.l(0, this.f33892B[0]);
        } else {
            super.V0(1, this.f33893C[1]);
            super.V0(2, this.f33893C[2]);
            super.V0(3, this.f33893C[3]);
            super.V0(0, this.f33893C[0]);
        }
        y0();
    }

    private final void y1() {
        n nVar = this.f33891A;
        if (nVar == null) {
            return;
        }
        o oVarC = nVar.c();
        o oVar = o.PADDING;
        float[] fArr = oVarC == oVar ? this.f33892B : this.f33893C;
        float f10 = fArr[8];
        if (Float.isNaN(f10)) {
            f10 = 0.0f;
        }
        float f11 = f10;
        float f12 = f11;
        float f13 = f12;
        float f14 = fArr[7];
        if (!Float.isNaN(f14)) {
            f10 = f14;
            f12 = f10;
        }
        float f15 = fArr[6];
        if (!Float.isNaN(f15)) {
            f11 = f15;
            f13 = f11;
        }
        float f16 = fArr[1];
        if (!Float.isNaN(f16)) {
            f10 = f16;
        }
        float f17 = fArr[2];
        if (!Float.isNaN(f17)) {
            f11 = f17;
        }
        float f18 = fArr[3];
        if (!Float.isNaN(f18)) {
            f12 = f18;
        }
        float f19 = fArr[0];
        if (!Float.isNaN(f19)) {
            f13 = f19;
        }
        float fI = J.i(f10);
        float fI2 = J.i(f11);
        float fI3 = J.i(f12);
        float fI4 = J.i(f13);
        m mVarA = nVar.a();
        a aVarB = nVar.b();
        if (nVar.c() == oVar) {
            super.l(1, w1(mVarA.d(), aVarB.d(), fI));
            super.l(2, w1(mVarA.c(), aVarB.c(), fI2));
            super.l(3, w1(mVarA.a(), aVarB.a(), fI3));
            super.l(0, w1(mVarA.b(), aVarB.b(), fI4));
            return;
        }
        super.V0(1, w1(mVarA.d(), aVarB.d(), fI));
        super.V0(2, w1(mVarA.c(), aVarB.c(), fI2));
        super.V0(3, w1(mVarA.a(), aVarB.a(), fI3));
        super.V0(0, w1(mVarA.b(), aVarB.b(), fI4));
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public void a0(G g10) {
        p026bb.n.g(g10, "nativeViewHierarchyOptimizer");
        if (this.f33894D) {
            this.f33894D = false;
            y1();
        }
    }

    @Override // com.facebook.react.uimanager.C2129y
    @p162l6.b(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i10, Dynamic dynamic) {
        p026bb.n.g(dynamic, "margin");
        this.f33893C[P0.f30126c[i10]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setMargins(i10, dynamic);
        this.f33894D = true;
    }

    @Override // com.facebook.react.uimanager.C2129y
    @p162l6.b(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i10, Dynamic dynamic) {
        p026bb.n.g(dynamic, "padding");
        this.f33892B[P0.f30126c[i10]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setPaddings(i10, dynamic);
        this.f33894D = true;
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public void u(Object obj) {
        p026bb.n.g(obj, "data");
        if (obj instanceof n) {
            n nVar = this.f33891A;
            if (nVar != null && nVar.c() != ((n) obj).c()) {
                x1(nVar.c());
            }
            this.f33891A = (n) obj;
            this.f33894D = false;
            y1();
        }
    }
}
