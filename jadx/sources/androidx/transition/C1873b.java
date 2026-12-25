package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1873b extends AbstractC1882k {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String[] f26087d0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final Property f26088e0 = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Property f26089f0 = new C0350b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Property f26090g0 = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final Property f26091h0 = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Property f26092i0 = new e(PointF.class, "position");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final C1880i f26093j0 = new C1880i();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f26094c0 = false;

    /* JADX INFO: renamed from: androidx.transition.b$a */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    class C0350b extends Property {
        C0350b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$c */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            y.d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$d */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            y.d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$e */
    class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            y.d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$f */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f26095a;
        private final i mViewBounds;

        f(i iVar) {
            this.f26095a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$g */
    private static class g extends AnimatorListenerAdapter implements AbstractC1882k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f26097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f26098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f26099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f26100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f26101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f26102f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f26103g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f26104h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f26105i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f26106j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f26107k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f26108l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f26109m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f26110n;

        g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f26097a = view;
            this.f26098b = rect;
            this.f26099c = z10;
            this.f26100d = rect2;
            this.f26101e = z11;
            this.f26102f = i10;
            this.f26103g = i11;
            this.f26104h = i12;
            this.f26105i = i13;
            this.f26106j = i14;
            this.f26107k = i15;
            this.f26108l = i16;
            this.f26109m = i17;
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void a(AbstractC1882k abstractC1882k) {
            Rect rect = (Rect) this.f26097a.getTag(AbstractC1879h.f26142b);
            this.f26097a.setTag(AbstractC1879h.f26142b, null);
            this.f26097a.setClipBounds(rect);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void b(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void c(AbstractC1882k abstractC1882k) {
            this.f26097a.setTag(AbstractC1879h.f26142b, this.f26097a.getClipBounds());
            this.f26097a.setClipBounds(this.f26101e ? null : this.f26100d);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void f(AbstractC1882k abstractC1882k) {
            this.f26110n = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f26110n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f26099c) {
                    rect = this.f26098b;
                }
            } else if (!this.f26101e) {
                rect = this.f26100d;
            }
            this.f26097a.setClipBounds(rect);
            if (z10) {
                y.d(this.f26097a, this.f26102f, this.f26103g, this.f26104h, this.f26105i);
            } else {
                y.d(this.f26097a, this.f26106j, this.f26107k, this.f26108l, this.f26109m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f26104h - this.f26102f, this.f26108l - this.f26106j);
            int iMax2 = Math.max(this.f26105i - this.f26103g, this.f26109m - this.f26107k);
            int i10 = z10 ? this.f26106j : this.f26102f;
            int i11 = z10 ? this.f26107k : this.f26103g;
            y.d(this.f26097a, i10, i11, iMax + i10, iMax2 + i11);
            this.f26097a.setClipBounds(z10 ? this.f26100d : this.f26098b);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$h */
    private static class h extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f26111a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ViewGroup f26112b;

        h(ViewGroup viewGroup) {
            this.f26112b = viewGroup;
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1882k.f
        public void a(AbstractC1882k abstractC1882k) {
            x.b(this.f26112b, true);
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1882k.f
        public void c(AbstractC1882k abstractC1882k) {
            x.b(this.f26112b, false);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
            if (!this.f26111a) {
                x.b(this.f26112b, false);
            }
            abstractC1882k.X(this);
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1882k.f
        public void f(AbstractC1882k abstractC1882k) {
            x.b(this.f26112b, false);
            this.f26111a = true;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$i */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26116d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f26117e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f26118f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26119g;

        i(View view) {
            this.f26117e = view;
        }

        private void b() {
            y.d(this.f26117e, this.f26113a, this.f26114b, this.f26115c, this.f26116d);
            this.f26118f = 0;
            this.f26119g = 0;
        }

        void a(PointF pointF) {
            this.f26115c = Math.round(pointF.x);
            this.f26116d = Math.round(pointF.y);
            int i10 = this.f26119g + 1;
            this.f26119g = i10;
            if (this.f26118f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f26113a = Math.round(pointF.x);
            this.f26114b = Math.round(pointF.y);
            int i10 = this.f26118f + 1;
            this.f26118f = i10;
            if (i10 == this.f26119g) {
                b();
            }
        }
    }

    private void k0(v vVar) {
        View view = vVar.f26215b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        vVar.f26214a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        vVar.f26214a.put("android:changeBounds:parent", vVar.f26215b.getParent());
        if (this.f26094c0) {
            vVar.f26214a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.AbstractC1882k
    public String[] H() {
        return f26087d0;
    }

    @Override // androidx.transition.AbstractC1882k
    public void h(v vVar) {
        k0(vVar);
    }

    @Override // androidx.transition.AbstractC1882k
    public void k(v vVar) {
        Rect rect;
        k0(vVar);
        if (!this.f26094c0 || (rect = (Rect) vVar.f26215b.getTag(AbstractC1879h.f26142b)) == null) {
            return;
        }
        vVar.f26214a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.AbstractC1882k
    public Animator o(ViewGroup viewGroup, v vVar, v vVar2) {
        int i10;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorC;
        if (vVar == null || vVar2 == null) {
            return null;
        }
        Map map = vVar.f26214a;
        Map map2 = vVar2.f26214a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = vVar2.f26215b;
        Rect rect2 = (Rect) vVar.f26214a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) vVar2.f26214a.get("android:changeBounds:bounds");
        int i12 = rect2.left;
        int i13 = rect3.left;
        int i14 = rect2.top;
        int i15 = rect3.top;
        int i16 = rect2.right;
        int i17 = rect3.right;
        int i18 = rect2.bottom;
        int i19 = rect3.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect4 = (Rect) vVar.f26214a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) vVar2.f26214a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        int i24 = i10;
        if (i24 <= 0) {
            return null;
        }
        if (this.f26094c0) {
            y.d(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorA = (i12 == i13 && i14 == i15) ? null : AbstractC1877f.a(view, f26092i0, x().a(i12, i14, i13, i15));
            boolean z10 = rect4 == null;
            if (z10) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
                rect = rect4;
            }
            int i25 = rect5 == null ? 1 : i11;
            Rect rect6 = i25 != 0 ? new Rect(i11, i11, i22, i23) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", f26093j0, rect, rect6);
                g gVar = new g(view, rect, z10, rect6, i25, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(gVar);
                c(gVar);
            }
            animatorC = u.c(objectAnimatorA, objectAnimatorOfObject);
        } else {
            y.d(view, i12, i14, i16, i18);
            if (i24 != 2) {
                animatorC = (i12 == i13 && i14 == i15) ? AbstractC1877f.a(view, f26090g0, x().a(i16, i18, i17, i19)) : AbstractC1877f.a(view, f26091h0, x().a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorC = AbstractC1877f.a(view, f26092i0, x().a(i12, i14, i13, i15));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorA2 = AbstractC1877f.a(iVar, f26088e0, x().a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorA3 = AbstractC1877f.a(iVar, f26089f0, x().a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new f(iVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            x.b(viewGroup4, true);
            A().c(new h(viewGroup4));
        }
        return animatorC;
    }
}
