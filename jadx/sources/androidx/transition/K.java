package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class K extends AbstractC1882k {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String[] f26068d0 = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f26069c0 = 3;

    private static class a extends AnimatorListenerAdapter implements AbstractC1882k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f26070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f26071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f26072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f26073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f26074e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f26075f = false;

        a(View view, int i10, boolean z10) {
            this.f26070a = view;
            this.f26071b = i10;
            this.f26072c = (ViewGroup) view.getParent();
            this.f26073d = z10;
            i(true);
        }

        private void h() {
            if (!this.f26075f) {
                y.f(this.f26070a, this.f26071b);
                ViewGroup viewGroup = this.f26072c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            i(false);
        }

        private void i(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f26073d || this.f26074e == z10 || (viewGroup = this.f26072c) == null) {
                return;
            }
            this.f26074e = z10;
            x.b(viewGroup, z10);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void a(AbstractC1882k abstractC1882k) {
            i(true);
            if (this.f26075f) {
                return;
            }
            y.f(this.f26070a, 0);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void b(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void c(AbstractC1882k abstractC1882k) {
            i(false);
            if (this.f26075f) {
                return;
            }
            y.f(this.f26070a, this.f26071b);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
            abstractC1882k.X(this);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void f(AbstractC1882k abstractC1882k) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f26075f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                y.f(this.f26070a, 0);
                ViewGroup viewGroup = this.f26072c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    private class b extends AnimatorListenerAdapter implements AbstractC1882k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f26076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f26077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f26078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26079d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f26076a = viewGroup;
            this.f26077b = view;
            this.f26078c = view2;
        }

        private void h() {
            this.f26078c.setTag(AbstractC1879h.f26141a, null);
            this.f26076a.getOverlay().remove(this.f26077b);
            this.f26079d = false;
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void a(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void b(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void c(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
            abstractC1882k.X(this);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void f(AbstractC1882k abstractC1882k) {
            if (this.f26079d) {
                h();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f26076a.getOverlay().remove(this.f26077b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f26077b.getParent() == null) {
                this.f26076a.getOverlay().add(this.f26077b);
            } else {
                K.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.f26078c.setTag(AbstractC1879h.f26141a, this.f26077b);
                this.f26076a.getOverlay().add(this.f26077b);
                this.f26079d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            h();
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f26081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f26082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f26084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f26085e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f26086f;

        c() {
        }
    }

    private void k0(v vVar) {
        vVar.f26214a.put("android:visibility:visibility", Integer.valueOf(vVar.f26215b.getVisibility()));
        vVar.f26214a.put("android:visibility:parent", vVar.f26215b.getParent());
        int[] iArr = new int[2];
        vVar.f26215b.getLocationOnScreen(iArr);
        vVar.f26214a.put("android:visibility:screenLocation", iArr);
    }

    private c l0(v vVar, v vVar2) {
        c cVar = new c();
        cVar.f26081a = false;
        cVar.f26082b = false;
        if (vVar == null || !vVar.f26214a.containsKey("android:visibility:visibility")) {
            cVar.f26083c = -1;
            cVar.f26085e = null;
        } else {
            cVar.f26083c = ((Integer) vVar.f26214a.get("android:visibility:visibility")).intValue();
            cVar.f26085e = (ViewGroup) vVar.f26214a.get("android:visibility:parent");
        }
        if (vVar2 == null || !vVar2.f26214a.containsKey("android:visibility:visibility")) {
            cVar.f26084d = -1;
            cVar.f26086f = null;
        } else {
            cVar.f26084d = ((Integer) vVar2.f26214a.get("android:visibility:visibility")).intValue();
            cVar.f26086f = (ViewGroup) vVar2.f26214a.get("android:visibility:parent");
        }
        if (vVar != null && vVar2 != null) {
            int i10 = cVar.f26083c;
            int i11 = cVar.f26084d;
            if (i10 != i11 || cVar.f26085e != cVar.f26086f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f26082b = false;
                        cVar.f26081a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f26082b = true;
                        cVar.f26081a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f26086f == null) {
                        cVar.f26082b = false;
                        cVar.f26081a = true;
                        return cVar;
                    }
                    if (cVar.f26085e == null) {
                        cVar.f26082b = true;
                        cVar.f26081a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (vVar == null && cVar.f26084d == 0) {
                cVar.f26082b = true;
                cVar.f26081a = true;
                return cVar;
            }
            if (vVar2 == null && cVar.f26083c == 0) {
                cVar.f26082b = false;
                cVar.f26081a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.AbstractC1882k
    public String[] H() {
        return f26068d0;
    }

    @Override // androidx.transition.AbstractC1882k
    public boolean K(v vVar, v vVar2) {
        if (vVar == null && vVar2 == null) {
            return false;
        }
        if (vVar != null && vVar2 != null && vVar2.f26214a.containsKey("android:visibility:visibility") != vVar.f26214a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarL0 = l0(vVar, vVar2);
        return cVarL0.f26081a && (cVarL0.f26083c == 0 || cVarL0.f26084d == 0);
    }

    @Override // androidx.transition.AbstractC1882k
    public void h(v vVar) {
        k0(vVar);
    }

    @Override // androidx.transition.AbstractC1882k
    public void k(v vVar) {
        k0(vVar);
    }

    public abstract Animator m0(ViewGroup viewGroup, View view, v vVar, v vVar2);

    public Animator n0(ViewGroup viewGroup, v vVar, int i10, v vVar2, int i11) {
        if ((this.f26069c0 & 1) != 1 || vVar2 == null) {
            return null;
        }
        if (vVar == null) {
            View view = (View) vVar2.f26215b.getParent();
            if (l0(v(view, false), I(view, false)).f26081a) {
                return null;
            }
        }
        return m0(viewGroup, vVar2.f26215b, vVar, vVar2);
    }

    @Override // androidx.transition.AbstractC1882k
    public Animator o(ViewGroup viewGroup, v vVar, v vVar2) {
        c cVarL0 = l0(vVar, vVar2);
        if (!cVarL0.f26081a) {
            return null;
        }
        if (cVarL0.f26085e == null && cVarL0.f26086f == null) {
            return null;
        }
        return cVarL0.f26082b ? n0(viewGroup, vVar, cVarL0.f26083c, vVar2, cVarL0.f26084d) : p0(viewGroup, vVar, cVarL0.f26083c, vVar2, cVarL0.f26084d);
    }

    public abstract Animator o0(ViewGroup viewGroup, View view, v vVar, v vVar2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator p0(ViewGroup viewGroup, v vVar, int i10, v vVar2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.f26069c0 & 2) != 2 || vVar == null) {
            return null;
        }
        View view3 = vVar.f26215b;
        View viewA = vVar2 != null ? vVar2.f26215b : null;
        View view4 = (View) view3.getTag(AbstractC1879h.f26141a);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewA = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewA) {
                view = viewA;
                z10 = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (l0(I(view5, true), v(view5, true)).f26081a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f26162M) {
                            }
                        } else {
                            viewA = u.a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewA;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            y.f(view2, 0);
            Animator animatorO0 = o0(viewGroup, view2, vVar, vVar2);
            if (animatorO0 == null) {
                y.f(view2, visibility);
                return animatorO0;
            }
            a aVar = new a(view2, i11, true);
            animatorO0.addListener(aVar);
            A().c(aVar);
            return animatorO0;
        }
        if (!z11) {
            int[] iArr = (int[]) vVar.f26214a.get("android:visibility:screenLocation");
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorO1 = o0(viewGroup, view4, vVar, vVar2);
        if (!z11) {
            if (animatorO1 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorO1;
            }
            view3.setTag(AbstractC1879h.f26141a, view4);
            b bVar = new b(viewGroup, view4, view3);
            animatorO1.addListener(bVar);
            animatorO1.addPauseListener(bVar);
            A().c(bVar);
        }
        return animatorO1;
    }

    public void q0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f26069c0 = i10;
    }
}
