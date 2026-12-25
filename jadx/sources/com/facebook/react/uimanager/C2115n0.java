package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import kotlin.enums.EnumEntries;

/* JADX INFO: renamed from: com.facebook.react.uimanager.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2115n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2115n0 f30193a = new C2115n0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f30194b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final PointF f30195c = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float[] f30196d = new float[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Matrix f30197e = new Matrix();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.n0$a */
    private enum a {
        SELF,
        CHILD;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30201t = Ta.a.a(a());
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.n0$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f30203b;

        public b(int i10, View view) {
            this.f30202a = i10;
            this.f30203b = view;
        }

        public final View a() {
            return this.f30203b;
        }

        public final int b() {
            return this.f30202a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && ((b) obj).b() == this.f30202a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f30202a);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.n0$c */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30204a;

        static {
            int[] iArr = new int[K.values().length];
            try {
                iArr[K.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[K.BOX_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[K.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[K.BOX_NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f30204a = iArr;
        }
    }

    private C2115n0() {
    }

    private final View a(View view) {
        while (view != null && view.getId() <= 0) {
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return view;
    }

    public static final List b(float f10, float f11, ViewGroup viewGroup, float[] fArr) {
        int iH;
        p026bb.n.g(viewGroup, "viewGroup");
        p026bb.n.g(fArr, "viewCoords");
        UiThreadUtil.assertOnUiThread();
        fArr[0] = f10;
        fArr[1] = f11;
        ArrayList arrayList = new ArrayList();
        View viewF = f30193a.f(fArr, viewGroup, arrayList);
        if (viewF != null) {
            int i10 = 0;
            while (viewF != null && viewF.getId() <= 0) {
                Object parent = viewF.getParent();
                viewF = parent instanceof View ? (View) parent : null;
                i10++;
            }
            if (i10 > 0 && i10 <= arrayList.size()) {
                arrayList.subList(i10, arrayList.size());
            }
            if (viewF != null && (iH = f30193a.h(viewF, fArr[0], fArr[1])) != viewF.getId()) {
                arrayList.add(0, new b(iH, null));
            }
        }
        return arrayList;
    }

    public static final int c(float f10, float f11, ViewGroup viewGroup, float[] fArr, int[] iArr) {
        View viewA;
        p026bb.n.g(viewGroup, "viewGroup");
        p026bb.n.g(fArr, "viewCoords");
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        fArr[0] = f10;
        fArr[1] = f11;
        C2115n0 c2115n0 = f30193a;
        View viewF = c2115n0.f(fArr, viewGroup, null);
        if (viewF == null || (viewA = c2115n0.a(viewF)) == null) {
            return id;
        }
        if (iArr != null) {
            iArr[0] = viewA.getId();
        }
        return c2115n0.h(viewA, fArr[0], fArr[1]);
    }

    public static final int d(float f10, float f11, ViewGroup viewGroup) {
        p026bb.n.g(viewGroup, "viewGroup");
        return c(f10, f11, viewGroup, f30194b, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View e(float[] fArr, View view, EnumSet enumSet, List list) {
        if (enumSet.contains(a.CHILD) && (view instanceof ViewGroup)) {
            if (!i(fArr[0], fArr[1], view)) {
                if (view instanceof T) {
                    if (p176m6.a.a(view.getId()) == 2 && !j(fArr[0], fArr[1], view)) {
                        return null;
                    }
                    String overflow = ((S) view).getOverflow();
                    if (p026bb.n.c("hidden", overflow) || p026bb.n.c("scroll", overflow)) {
                        return null;
                    }
                }
                if (((ViewGroup) view).getClipChildren()) {
                    return null;
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            InterfaceC2097e0 interfaceC2097e0 = view instanceof InterfaceC2097e0 ? (InterfaceC2097e0) view : null;
            for (int i10 = childCount - 1; -1 < i10; i10--) {
                View childAt = viewGroup.getChildAt(interfaceC2097e0 != null ? interfaceC2097e0.a(i10) : i10);
                PointF pointF = f30195c;
                float f10 = fArr[0];
                float f11 = fArr[1];
                p026bb.n.d(childAt);
                g(f10, f11, viewGroup, childAt, pointF);
                float f12 = fArr[0];
                float f13 = fArr[1];
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                View viewF = f(fArr, childAt, list);
                if (viewF != null) {
                    return viewF;
                }
                fArr[0] = f12;
                fArr[1] = f13;
            }
        }
        if (enumSet.contains(a.SELF) && i(fArr[0], fArr[1], view)) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View f(float[] fArr, View view, List list) {
        K pointerEvents = view instanceof U ? ((U) view).getPointerEvents() : K.AUTO;
        if (!view.isEnabled()) {
            int i10 = c.f30204a[pointerEvents.ordinal()];
            if (i10 == 1) {
                pointerEvents = K.BOX_NONE;
            } else if (i10 == 2) {
                pointerEvents = K.NONE;
            }
        }
        int i11 = c.f30204a[pointerEvents.ordinal()];
        if (i11 == 2) {
            EnumSet enumSetOf = EnumSet.of(a.SELF);
            p026bb.n.f(enumSetOf, "of(...)");
            View viewE = e(fArr, view, enumSetOf, list);
            if (viewE != null && list != null) {
                list.add(new b(view.getId(), view));
            }
            return viewE;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                if (pointerEvents != K.AUTO) {
                    p146k4.a.I("ReactNative", "Unknown pointer event type: " + pointerEvents);
                }
                if (!(view instanceof Q) || !i(fArr[0], fArr[1], view) || !((Q) view).e(fArr[0], fArr[1])) {
                    EnumSet enumSetOf2 = EnumSet.of(a.SELF, a.CHILD);
                    p026bb.n.f(enumSetOf2, "of(...)");
                    View viewE2 = e(fArr, view, enumSetOf2, list);
                    if (viewE2 != null && list != null) {
                        list.add(new b(view.getId(), view));
                    }
                    return viewE2;
                }
                if (list != null) {
                    list.add(new b(view.getId(), view));
                    return view;
                }
            } else {
                EnumSet enumSetOf3 = EnumSet.of(a.CHILD);
                p026bb.n.f(enumSetOf3, "of(...)");
                View viewE3 = e(fArr, view, enumSetOf3, list);
                if (viewE3 != null) {
                    if (list != null) {
                        list.add(new b(view.getId(), view));
                    }
                    return viewE3;
                }
                if ((view instanceof P) && i(fArr[0], fArr[1], view) && ((P) view).d(fArr[0], fArr[1]) != view.getId()) {
                    if (list != null) {
                        list.add(new b(view.getId(), view));
                    }
                }
            }
            return view;
        }
        return null;
    }

    private final void g(float f10, float f11, ViewGroup viewGroup, View view, PointF pointF) {
        float scrollX = (f10 + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f11 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = f30196d;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = f30197e;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            float f12 = fArr[0];
            scrollY = fArr[1];
            scrollX = f12;
        }
        pointF.set(scrollX, scrollY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int h(View view, float f10, float f11) {
        return view instanceof P ? ((P) view).d(f10, f11) : view.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean i(float f10, float f11, View view) {
        p148k6.c cVar = view instanceof p148k6.c ? (p148k6.c) view : null;
        Rect hitSlopRect = cVar != null ? cVar.getHitSlopRect() : null;
        if (hitSlopRect != null) {
            return f10 >= ((float) (-hitSlopRect.left)) && f10 < ((float) (view.getWidth() + hitSlopRect.right)) && f11 >= ((float) (-hitSlopRect.top)) && f11 < ((float) (view.getHeight() + hitSlopRect.bottom));
        }
        return f10 >= 0.0f && f10 < ((float) view.getWidth()) && f11 >= 0.0f && f11 < ((float) view.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean j(float f10, float f11, View view) {
        if (!(view instanceof T)) {
            return false;
        }
        Rect overflowInset = ((T) view).getOverflowInset();
        return f10 >= ((float) overflowInset.left) && f10 < ((float) (view.getWidth() - overflowInset.right)) && f11 >= ((float) overflowInset.top) && f11 < ((float) (view.getHeight() - overflowInset.bottom));
    }
}
