package A8;

import Na.AbstractC1199u;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f302m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final PointF f303n = new PointF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float[] f304o = new float[2];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Matrix f305p = new Matrix();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float[] f306q = new float[2];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Comparator f307r = new Comparator() { // from class: A8.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return i.t((AbstractC0627d) obj, (AbstractC0627d) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList f313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList f314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet f315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f319l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean h(AbstractC0627d abstractC0627d, AbstractC0627d abstractC0627d2) {
            return abstractC0627d == abstractC0627d2 || abstractC0627d.L0(abstractC0627d2) || abstractC0627d2.L0(abstractC0627d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean i(int i10) {
            return i10 == 3 || i10 == 1 || i10 == 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean j(float f10, float f11, View view) {
            return 0.0f <= f10 && f10 <= ((float) view.getWidth()) && 0.0f <= f11 && f11 <= ((float) view.getHeight());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean k(AbstractC0627d abstractC0627d, AbstractC0627d abstractC0627d2) {
            if (!abstractC0627d.Y(abstractC0627d2) || h(abstractC0627d, abstractC0627d2)) {
                return false;
            }
            if (abstractC0627d == abstractC0627d2) {
                return true;
            }
            if (abstractC0627d.a0() || abstractC0627d.S() == 4) {
                return abstractC0627d.K0(abstractC0627d2);
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean l(AbstractC0627d abstractC0627d, AbstractC0627d abstractC0627d2) {
            if (abstractC0627d != abstractC0627d2) {
                return abstractC0627d.N0(abstractC0627d2) || abstractC0627d2.M0(abstractC0627d);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean m(View view, float[] fArr) {
            return !((view instanceof ViewGroup) && view.getBackground() == null) && j(fArr[0], fArr[1], view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void n(float f10, float f11, ViewGroup viewGroup, View view, PointF pointF) {
            float scrollX = (f10 + viewGroup.getScrollX()) - view.getLeft();
            float scrollY = (f11 + viewGroup.getScrollY()) - view.getTop();
            Matrix matrix = view.getMatrix();
            if (!matrix.isIdentity()) {
                float[] fArr = i.f304o;
                fArr[0] = scrollX;
                fArr[1] = scrollY;
                matrix.invert(i.f305p);
                i.f305p.mapPoints(fArr);
                float f12 = fArr[0];
                scrollY = fArr[1];
                scrollX = f12;
            }
            pointF.set(scrollX, scrollY);
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f320a;

        static {
            int[] iArr = new int[v.values().length];
            try {
                iArr[v.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v.BOX_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v.BOX_NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[v.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f320a = iArr;
        }
    }

    public i(ViewGroup viewGroup, j jVar, D d10) {
        p026bb.n.g(viewGroup, "wrapperView");
        p026bb.n.g(jVar, "handlerRegistry");
        p026bb.n.g(d10, "viewConfigHelper");
        this.f308a = viewGroup;
        this.f309b = jVar;
        this.f310c = d10;
        this.f312e = new ArrayList();
        this.f313f = new ArrayList();
        this.f314g = new ArrayList();
        this.f315h = new HashSet();
    }

    private final void C(AbstractC0627d abstractC0627d, View view) {
        if (this.f312e.contains(abstractC0627d)) {
            return;
        }
        this.f312e.add(abstractC0627d);
        abstractC0627d.w0(false);
        abstractC0627d.x0(false);
        abstractC0627d.v0(Integer.MAX_VALUE);
        abstractC0627d.q0(view, this);
    }

    private final boolean D(View view, float[] fArr, int i10, MotionEvent motionEvent) {
        boolean z10;
        ArrayList arrayListA = this.f309b.a(view);
        if (arrayListA != null) {
            synchronized (arrayListA) {
                try {
                    Iterator it = arrayListA.iterator();
                    p026bb.n.f(it, "iterator(...)");
                    z10 = false;
                    while (it.hasNext()) {
                        AbstractC0627d abstractC0627d = (AbstractC0627d) it.next();
                        if (abstractC0627d.d0() && abstractC0627d.g0(view, fArr[0], fArr[1]) && !I(abstractC0627d, motionEvent.getAction())) {
                            C(abstractC0627d, view);
                            abstractC0627d.O0(i10);
                            z10 = true;
                        }
                    }
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            z10 = false;
        }
        float width = view.getWidth();
        float f10 = fArr[0];
        if (0.0f <= f10 && f10 <= width) {
            float height = view.getHeight();
            float f11 = fArr[1];
            if (0.0f <= f11 && f11 <= height && y(view) && p(view, fArr, i10)) {
                return true;
            }
        }
        return z10;
    }

    private final void E() {
        if (this.f316i || this.f317j != 0) {
            this.f318k = true;
        } else {
            l();
        }
    }

    private final boolean G(AbstractC0627d abstractC0627d) {
        ArrayList<AbstractC0627d> arrayList = this.f312e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (AbstractC0627d abstractC0627d2 : arrayList) {
            if (abstractC0627d.Y(abstractC0627d2) && abstractC0627d2.S() == 4 && !f302m.h(abstractC0627d, abstractC0627d2) && abstractC0627d.c0(abstractC0627d2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean H(AbstractC0627d abstractC0627d) {
        ArrayList<AbstractC0627d> arrayList = this.f312e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (AbstractC0627d abstractC0627d2 : arrayList) {
            if (f302m.l(abstractC0627d, abstractC0627d2) && abstractC0627d2.S() == 5) {
                return true;
            }
        }
        return false;
    }

    private final boolean I(AbstractC0627d abstractC0627d, int i10) {
        return ((abstractC0627d instanceof m) || (abstractC0627d instanceof com.swmansion.gesturehandler.react.k.b) || !AbstractC1199u.o(10, 9, 7).contains(Integer.valueOf(i10))) ? false : true;
    }

    private final boolean L(View view, float[] fArr, int i10, MotionEvent motionEvent) {
        int i11 = b.f320a[this.f310c.a(view).ordinal()];
        if (i11 == 1) {
            return false;
        }
        if (i11 == 2) {
            return D(view, fArr, i10, motionEvent) || f302m.m(view, fArr);
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return D(view, fArr, i10, motionEvent) || (view instanceof ViewGroup ? r((ViewGroup) view, fArr, i10, motionEvent) : false) || f302m.m(view, fArr);
            }
            throw new Ma.n();
        }
        if (!(view instanceof ViewGroup)) {
            if (view instanceof EditText) {
                return D(view, fArr, i10, motionEvent);
            }
            return false;
        }
        boolean zR = r((ViewGroup) view, fArr, i10, motionEvent);
        if (zR) {
            D(view, fArr, i10, motionEvent);
        }
        return zR;
    }

    private final void M(AbstractC0627d abstractC0627d) {
        if (H(abstractC0627d) || G(abstractC0627d)) {
            abstractC0627d.q();
        } else if (u(abstractC0627d)) {
            h(abstractC0627d);
        } else {
            z(abstractC0627d);
            abstractC0627d.x0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D g(AbstractC0627d abstractC0627d) {
        abstractC0627d.p();
        abstractC0627d.k();
        abstractC0627d.B();
        return Ma.D.f10906a;
    }

    private final void h(AbstractC0627d abstractC0627d) {
        if (this.f313f.contains(abstractC0627d)) {
            return;
        }
        this.f313f.add(abstractC0627d);
        this.f315h.add(Integer.valueOf(abstractC0627d.T()));
        abstractC0627d.x0(true);
        int i10 = this.f319l;
        this.f319l = i10 + 1;
        abstractC0627d.v0(i10);
    }

    private final boolean i(View view) {
        return view.getVisibility() == 0 && view.getAlpha() >= this.f311d;
    }

    private final void j() {
        Iterator it = AbstractC1199u.U0(AbstractC1199u.S(this.f313f)).iterator();
        while (it.hasNext()) {
            ((AbstractC0627d) it.next()).q();
        }
        this.f314g.clear();
        this.f314g.addAll(this.f312e);
        Iterator it2 = AbstractC1199u.S(this.f312e).iterator();
        while (it2.hasNext()) {
            ((AbstractC0627d) it2.next()).q();
        }
    }

    private final void k() {
        for (AbstractC0627d abstractC0627d : AbstractC1199u.U0(this.f313f)) {
            if (!abstractC0627d.a0()) {
                this.f313f.remove(abstractC0627d);
                this.f315h.remove(Integer.valueOf(abstractC0627d.T()));
            }
        }
    }

    private final void l() {
        for (AbstractC0627d abstractC0627d : AbstractC1199u.S(this.f312e)) {
            if (f302m.i(abstractC0627d.S()) && !abstractC0627d.a0()) {
                abstractC0627d.r0();
                abstractC0627d.w0(false);
                abstractC0627d.x0(false);
                abstractC0627d.v0(Integer.MAX_VALUE);
            }
        }
        AbstractC1199u.I(this.f312e, new Function1() { // from class: A8.g
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(i.m((AbstractC0627d) obj));
            }
        });
        this.f318k = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "it");
        return f302m.i(abstractC0627d.S()) && !abstractC0627d.a0();
    }

    private final void n(AbstractC0627d abstractC0627d, MotionEvent motionEvent) {
        if (!x(abstractC0627d.W())) {
            abstractC0627d.q();
            return;
        }
        if (abstractC0627d.S0(motionEvent)) {
            int actionMasked = motionEvent.getActionMasked();
            View viewW = abstractC0627d.W();
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            p026bb.n.f(motionEventObtain, "obtain(...)");
            MotionEvent motionEventJ = J(viewW, motionEventObtain);
            if (abstractC0627d.N() && abstractC0627d.S() != 0) {
                abstractC0627d.R0(motionEventJ, motionEvent);
            }
            if (!abstractC0627d.a0() || actionMasked != 2) {
                boolean z10 = abstractC0627d.S() == 0;
                abstractC0627d.X(motionEventJ, motionEvent);
                if (abstractC0627d.Z()) {
                    if (abstractC0627d.R()) {
                        abstractC0627d.H0(false);
                        abstractC0627d.t0();
                    }
                    abstractC0627d.v(motionEventJ);
                }
                if (abstractC0627d.N() && z10) {
                    abstractC0627d.R0(motionEventJ, motionEvent);
                }
                if (actionMasked == 1 || actionMasked == 6 || actionMasked == 10) {
                    abstractC0627d.P0(motionEventJ.getPointerId(motionEventJ.getActionIndex()));
                }
            }
            motionEventJ.recycle();
        }
    }

    private final void o(MotionEvent motionEvent) {
        this.f314g.clear();
        this.f314g.addAll(this.f312e);
        AbstractC1199u.A(this.f314g, f307r);
        Iterator it = this.f314g.iterator();
        p026bb.n.f(it, "iterator(...)");
        while (it.hasNext()) {
            n((AbstractC0627d) it.next(), motionEvent);
        }
    }

    private final boolean p(View view, float[] fArr, int i10) {
        boolean z10 = false;
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                ArrayList arrayListA = this.f309b.a((View) parent);
                if (arrayListA != null) {
                    synchronized (arrayListA) {
                        try {
                            Iterator it = arrayListA.iterator();
                            p026bb.n.f(it, "iterator(...)");
                            while (it.hasNext()) {
                                AbstractC0627d abstractC0627d = (AbstractC0627d) it.next();
                                if (abstractC0627d.d0() && abstractC0627d.g0(view, fArr[0], fArr[1])) {
                                    C(abstractC0627d, viewGroup);
                                    abstractC0627d.O0(i10);
                                    z10 = true;
                                }
                            }
                            Ma.D d10 = Ma.D.f10906a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return z10;
    }

    private final void q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float[] fArr = f306q;
        fArr[0] = motionEvent.getX(actionIndex);
        fArr[1] = motionEvent.getY(actionIndex);
        L(this.f308a, fArr, pointerId, motionEvent);
        r(this.f308a, fArr, pointerId, motionEvent);
    }

    private final boolean r(ViewGroup viewGroup, float[] fArr, int i10, MotionEvent motionEvent) {
        ViewGroup viewGroup2;
        int childCount = viewGroup.getChildCount() - 1;
        while (-1 < childCount) {
            View viewC = this.f310c.c(viewGroup, childCount);
            if (i(viewC)) {
                PointF pointF = f303n;
                a aVar = f302m;
                viewGroup2 = viewGroup;
                aVar.n(fArr[0], fArr[1], viewGroup2, viewC, pointF);
                float f10 = fArr[0];
                float f11 = fArr[1];
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                boolean zL = (!w(viewC) || aVar.j(fArr[0], fArr[1], viewC)) ? L(viewC, fArr, i10, motionEvent) : false;
                fArr[0] = f10;
                fArr[1] = f11;
                if (zL) {
                    return true;
                }
            } else {
                viewGroup2 = viewGroup;
            }
            childCount--;
            viewGroup = viewGroup2;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(AbstractC0627d abstractC0627d, AbstractC0627d abstractC0627d2) {
        if ((abstractC0627d.Z() && abstractC0627d2.Z()) || (abstractC0627d.a0() && abstractC0627d2.a0())) {
            return Integer.signum(abstractC0627d2.G() - abstractC0627d.G());
        }
        if (abstractC0627d.Z()) {
            return -1;
        }
        if (abstractC0627d2.Z()) {
            return 1;
        }
        if (abstractC0627d.a0()) {
            return -1;
        }
        return abstractC0627d2.a0() ? 1 : 0;
    }

    private final boolean u(AbstractC0627d abstractC0627d) {
        ArrayList<AbstractC0627d> arrayList = this.f312e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (AbstractC0627d abstractC0627d2 : arrayList) {
            a aVar = f302m;
            if (!aVar.i(abstractC0627d2.S()) && aVar.l(abstractC0627d, abstractC0627d2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean w(View view) {
        return !(view instanceof ViewGroup) || this.f310c.b((ViewGroup) view);
    }

    private final boolean x(View view) {
        if (view == null) {
            return false;
        }
        if (view == this.f308a) {
            return true;
        }
        ViewParent parent = view.getParent();
        while (parent != null && parent != this.f308a) {
            parent = parent.getParent();
        }
        return parent == this.f308a;
    }

    private final boolean y(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return false;
        }
        Matrix matrix = view.getMatrix();
        float[] fArr = f304o;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        matrix.mapPoints(fArr);
        float left = fArr[0] + view.getLeft();
        float top = fArr[1] + view.getTop();
        return left < 0.0f || left + ((float) view.getWidth()) > ((float) viewGroup.getWidth()) || top < 0.0f || top + ((float) view.getHeight()) > ((float) viewGroup.getHeight());
    }

    private final void z(AbstractC0627d abstractC0627d) {
        int iS = abstractC0627d.S();
        abstractC0627d.x0(false);
        abstractC0627d.w0(true);
        abstractC0627d.H0(true);
        int i10 = this.f319l;
        this.f319l = i10 + 1;
        abstractC0627d.v0(i10);
        for (AbstractC0627d abstractC0627d2 : AbstractC1199u.S(this.f312e)) {
            if (f302m.k(abstractC0627d2, abstractC0627d)) {
                abstractC0627d2.q();
            }
        }
        for (AbstractC0627d abstractC0627d3 : AbstractC1199u.S(this.f313f)) {
            if (f302m.k(abstractC0627d3, abstractC0627d)) {
                abstractC0627d3.x0(false);
            }
        }
        k();
        if (iS == 1 || iS == 3) {
            return;
        }
        abstractC0627d.w(4, 2);
        if (iS != 4) {
            abstractC0627d.w(5, 4);
            if (iS != 5) {
                abstractC0627d.w(0, 5);
            }
        }
    }

    public final void A(AbstractC0627d abstractC0627d, int i10, int i11) {
        p026bb.n.g(abstractC0627d, "handler");
        this.f317j++;
        if (f302m.i(i10)) {
            for (AbstractC0627d abstractC0627d2 : AbstractC1199u.U0(this.f313f)) {
                if (f302m.l(abstractC0627d2, abstractC0627d) && this.f315h.contains(Integer.valueOf(abstractC0627d2.T()))) {
                    if (i10 == 5) {
                        abstractC0627d2.q();
                        if (abstractC0627d2.S() == 5) {
                            abstractC0627d2.w(3, 2);
                        }
                        abstractC0627d2.x0(false);
                    } else {
                        M(abstractC0627d2);
                    }
                }
            }
            k();
        }
        if (i10 == 4) {
            M(abstractC0627d);
        } else if (i11 == 4 || i11 == 5) {
            if (abstractC0627d.Z()) {
                abstractC0627d.w(i10, i11);
            } else if (i11 == 4 && (i10 == 3 || i10 == 1)) {
                abstractC0627d.w(i10, 2);
            }
        } else if (i11 != 0 || i10 != 3) {
            abstractC0627d.w(i10, i11);
        }
        this.f317j--;
        E();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    public final boolean B(MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "event");
        this.f316i = true;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            q(motionEvent);
        } else if (actionMasked == 3) {
            j();
        } else if (actionMasked == 5 || actionMasked == 7) {
            q(motionEvent);
        }
        o(motionEvent);
        this.f316i = false;
        if (this.f318k && this.f317j == 0) {
            l();
        }
        return true;
    }

    public final void F(float f10) {
        this.f311d = f10;
    }

    public final MotionEvent J(View view, MotionEvent motionEvent) {
        p026bb.n.g(motionEvent, "event");
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (!p026bb.n.c(viewGroup, this.f308a)) {
                J(viewGroup, motionEvent);
            }
            if (viewGroup != null) {
                motionEvent.setLocation((motionEvent.getX() + viewGroup.getScrollX()) - view.getLeft(), (motionEvent.getY() + viewGroup.getScrollY()) - view.getTop());
            }
            if (!view.getMatrix().isIdentity()) {
                Matrix matrix = view.getMatrix();
                Matrix matrix2 = f305p;
                matrix.invert(matrix2);
                motionEvent.transform(matrix2);
            }
        }
        return motionEvent;
    }

    public final PointF K(View view, PointF pointF) {
        p026bb.n.g(pointF, "point");
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (!p026bb.n.c(viewGroup, this.f308a)) {
                K(viewGroup, pointF);
            }
            if (viewGroup != null) {
                pointF.x += viewGroup.getScrollX() - view.getLeft();
                pointF.y += viewGroup.getScrollY() - view.getTop();
            }
            if (!view.getMatrix().isIdentity()) {
                Matrix matrix = view.getMatrix();
                Matrix matrix2 = f305p;
                matrix.invert(matrix2);
                float[] fArr = f306q;
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                matrix2.mapPoints(fArr);
                pointF.x = fArr[0];
                pointF.y = fArr[1];
            }
        }
        return pointF;
    }

    public final void f(View view) {
        p026bb.n.g(view, "view");
        ArrayList<AbstractC0627d> arrayListA = this.f309b.a(view);
        if (arrayListA != null) {
            for (final AbstractC0627d abstractC0627d : arrayListA) {
                if (abstractC0627d instanceof q) {
                    C(abstractC0627d, view);
                    abstractC0627d.T0(new p012ab.a() { // from class: A8.h
                        @Override // p012ab.a
                        public final Object invoke() {
                            return i.g(abstractC0627d);
                        }
                    });
                }
            }
        }
    }

    public final ArrayList s(View view) {
        p026bb.n.g(view, "view");
        return this.f309b.a(view);
    }

    public final boolean v() {
        ArrayList arrayList = this.f312e;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((AbstractC0627d) it.next()).S() == 4) {
                return true;
            }
        }
        return false;
    }
}
