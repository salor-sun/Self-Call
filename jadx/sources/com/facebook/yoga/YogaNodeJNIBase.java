package com.facebook.yoga;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class YogaNodeJNIBase extends r implements Cloneable {
    private float[] arr;
    private int mLayoutDirection;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private YogaNodeJNIBase f31097q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c f31098r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f31099s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private o f31100t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f31101u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected long f31102v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f31103w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f31104x;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31105a;

        static {
            int[] iArr = new int[j.values().length];
            f31105a = iArr;
            try {
                iArr[j.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31105a[j.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31105a[j.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31105a[j.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31105a[j.START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31105a[j.END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private YogaNodeJNIBase(long j10) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.f31104x = true;
        if (j10 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f31102v = j10;
    }

    private void p0(r rVar) {
        q0();
    }

    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i10) {
        List list = this.f31099s;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i10);
        this.f31099s.add(i10, yogaNodeJNIBase);
        yogaNodeJNIBase.f31097q = this;
        return yogaNodeJNIBase.f31102v;
    }

    private static YogaValue s0(long j10) {
        return new YogaValue(Float.intBitsToFloat((int) j10), (int) (j10 >> 32));
    }

    @Override // com.facebook.yoga.r
    public void A(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetBorderJNI(this.f31102v, jVar.g(), f10);
    }

    @Override // com.facebook.yoga.r
    public void B(Object obj) {
        this.f31103w = obj;
    }

    @Override // com.facebook.yoga.r
    public void C(h hVar) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.f31102v, hVar.g());
    }

    @Override // com.facebook.yoga.r
    public void D(i iVar) {
        YogaNative.jni_YGNodeStyleSetDisplayJNI(this.f31102v, iVar.f());
    }

    @Override // com.facebook.yoga.r
    public void E(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void F(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void G() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.f31102v);
    }

    @Override // com.facebook.yoga.r
    public void H(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void I(l lVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.f31102v, lVar.f());
    }

    @Override // com.facebook.yoga.r
    public void K(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void L(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void M(m mVar, float f10) {
        YogaNative.jni_YGNodeStyleSetGapJNI(this.f31102v, mVar.f(), f10);
    }

    @Override // com.facebook.yoga.r
    public void N(m mVar, float f10) {
        YogaNative.jni_YGNodeStyleSetGapPercentJNI(this.f31102v, mVar.f(), f10);
    }

    @Override // com.facebook.yoga.r
    public void O(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void Q() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.f31102v);
    }

    @Override // com.facebook.yoga.r
    public void R(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void S(n nVar) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.f31102v, nVar.f());
    }

    @Override // com.facebook.yoga.r
    public void T(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.f31102v, jVar.g(), f10);
    }

    @Override // com.facebook.yoga.r
    public void U(j jVar) {
        YogaNative.jni_YGNodeStyleSetMarginAutoJNI(this.f31102v, jVar.g());
    }

    @Override // com.facebook.yoga.r
    public void V(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginPercentJNI(this.f31102v, jVar.g(), f10);
    }

    @Override // com.facebook.yoga.r
    public void W(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void X(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void Y(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void Z(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void a0(o oVar) {
        this.f31100t = oVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.f31102v, oVar != null);
    }

    @Override // com.facebook.yoga.r
    public void b0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.f31102v, f10);
    }

    public final float baseline(float f10, float f11) {
        return this.f31101u.a(this, f10, f11);
    }

    @Override // com.facebook.yoga.r
    public void c(r rVar, int i10) {
        if (rVar instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) rVar;
            if (yogaNodeJNIBase.f31097q != null) {
                throw new IllegalStateException("Child already has a parent, it must be removed first.");
            }
            if (this.f31099s == null) {
                this.f31099s = new ArrayList(4);
            }
            this.f31099s.add(i10, yogaNodeJNIBase);
            yogaNodeJNIBase.f31097q = this;
            YogaNative.jni_YGNodeInsertChildJNI(this.f31102v, yogaNodeJNIBase.f31102v, i10);
        }
    }

    @Override // com.facebook.yoga.r
    public void c0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void d(float f10, float f11) {
        p0(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i10);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.f31099s;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.p0(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i11 = 0; i11 < yogaNodeJNIBaseArr.length; i11++) {
            jArr[i11] = yogaNodeJNIBaseArr[i11].f31102v;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.f31102v, f10, f11, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.facebook.yoga.r
    public void d0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void e() {
        YogaNative.jni_YGNodeMarkDirtyJNI(this.f31102v);
    }

    @Override // com.facebook.yoga.r
    public void e0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public YogaValue f() {
        return s0(YogaNative.jni_YGNodeStyleGetHeightJNI(this.f31102v));
    }

    @Override // com.facebook.yoga.r
    public void f0(u uVar) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(this.f31102v, uVar.f());
    }

    @Override // com.facebook.yoga.r
    public h g() {
        float[] fArr = this.arr;
        return h.f(fArr != null ? (int) fArr[5] : this.mLayoutDirection);
    }

    @Override // com.facebook.yoga.r
    public void g0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.f31102v, jVar.g(), f10);
    }

    @Override // com.facebook.yoga.r
    public float h() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void h0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(this.f31102v, jVar.g(), f10);
    }

    @Override // com.facebook.yoga.r
    public float i(j jVar) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return 0.0f;
        }
        float f10 = fArr[0];
        if ((((int) f10) & 2) != 2) {
            return 0.0f;
        }
        int i10 = (((int) f10) & 1) != 1 ? 4 : 0;
        int i11 = 10 - i10;
        switch (a.f31105a[jVar.ordinal()]) {
            case 1:
                return this.arr[i11];
            case 2:
                return this.arr[11 - i10];
            case 3:
                return this.arr[12 - i10];
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return this.arr[13 - i10];
            case 5:
                return g() == h.RTL ? this.arr[12 - i10] : this.arr[i11];
            case 6:
                return g() == h.RTL ? this.arr[i11] : this.arr[12 - i10];
            default:
                throw new IllegalArgumentException("Cannot get layout paddings of multi-edge shorthands");
        }
    }

    @Override // com.facebook.yoga.r
    public void i0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.f31102v, jVar.g(), f10);
    }

    @Override // com.facebook.yoga.r
    public float j() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void j0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionPercentJNI(this.f31102v, jVar.g(), f10);
    }

    @Override // com.facebook.yoga.r
    public float k() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void k0(v vVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.f31102v, vVar.f());
    }

    @Override // com.facebook.yoga.r
    public float l() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void l0(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public YogaValue m() {
        return s0(YogaNative.jni_YGNodeStyleGetWidthJNI(this.f31102v));
    }

    @Override // com.facebook.yoga.r
    public void m0() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.f31102v);
    }

    public final long measure(float f10, int i10, float f11, int i11) {
        if (p()) {
            return this.f31100t.D(this, f10, p.f(i10), f11, p.f(i11));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.facebook.yoga.r
    public boolean n() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return (((int) fArr[0]) & 16) == 16;
        }
        return this.f31104x;
    }

    @Override // com.facebook.yoga.r
    public void n0(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public boolean o() {
        return YogaNative.jni_YGNodeIsDirtyJNI(this.f31102v);
    }

    @Override // com.facebook.yoga.r
    public void o0(x xVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.f31102v, xVar.f());
    }

    @Override // com.facebook.yoga.r
    public boolean p() {
        return this.f31100t != null;
    }

    @Override // com.facebook.yoga.r
    public void q() {
        float[] fArr = this.arr;
        if (fArr != null) {
            fArr[0] = ((int) fArr[0]) & (-17);
        }
        this.f31104x = false;
    }

    public Object q0() {
        return this.f31103w;
    }

    @Override // com.facebook.yoga.r
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase r(int i10) {
        List list = this.f31099s;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) list.remove(i10);
        yogaNodeJNIBase.f31097q = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f31102v, yogaNodeJNIBase.f31102v);
        return yogaNodeJNIBase;
    }

    @Override // com.facebook.yoga.r
    public void t() {
        this.f31100t = null;
        this.f31101u = null;
        this.f31103w = null;
        this.arr = null;
        this.f31104x = true;
        this.mLayoutDirection = 0;
        YogaNative.jni_YGNodeResetJNI(this.f31102v);
    }

    @Override // com.facebook.yoga.r
    public void u(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.f31102v, aVar.f());
    }

    @Override // com.facebook.yoga.r
    public void v(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.f31102v, aVar.f());
    }

    @Override // com.facebook.yoga.r
    public void w(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.f31102v, aVar.f());
    }

    @Override // com.facebook.yoga.r
    public void x(float f10) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.f31102v, f10);
    }

    @Override // com.facebook.yoga.r
    public void y(b bVar) {
        this.f31101u = bVar;
        YogaNative.jni_YGNodeSetHasBaselineFuncJNI(this.f31102v, bVar != null);
    }

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    YogaNodeJNIBase(c cVar) {
        this(YogaNative.jni_YGNodeNewWithConfigJNI(((e) cVar).f31123a));
        this.f31098r = cVar;
    }
}
