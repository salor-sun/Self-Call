package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1735a0;
import p087g1.B;
import p087g1.E;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p185n1.c f31944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f31945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f31946c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f31948e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f31947d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f31949f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f31950g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f31951h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f31952i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p185n1.c.AbstractC0525c f31953j = new a();

    class a extends p185n1.c.AbstractC0525c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f31954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f31955b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f31954a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f31950g);
            }
            boolean z10 = AbstractC1735a0.z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f31949f;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < 0.0f;
                }
                return f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // p185n1.c.AbstractC0525c
        public int a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = AbstractC1735a0.z(view) == 1;
            int i12 = SwipeDismissBehavior.this.f31949f;
            if (i12 == 0) {
                if (z10) {
                    width = this.f31954a - view.getWidth();
                    width2 = this.f31954a;
                } else {
                    width = this.f31954a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f31954a - view.getWidth();
                width2 = view.getWidth() + this.f31954a;
            } else if (z10) {
                width = this.f31954a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f31954a - view.getWidth();
                width2 = this.f31954a;
            }
            return SwipeDismissBehavior.H(width, i10, width2);
        }

        @Override // p185n1.c.AbstractC0525c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p185n1.c.AbstractC0525c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // p185n1.c.AbstractC0525c
        public void i(View view, int i10) {
            this.f31955b = i10;
            this.f31954a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f31946c = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f31946c = false;
            }
        }

        @Override // p185n1.c.AbstractC0525c
        public void j(int i10) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // p185n1.c.AbstractC0525c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f31951h;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f31952i;
            float fAbs = Math.abs(i10 - this.f31954a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.G(0.0f, 1.0f - SwipeDismissBehavior.J(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // p185n1.c.AbstractC0525c
        public void l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            this.f31955b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f31954a;
                    if (left < i11) {
                        i10 = this.f31954a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f31954a - width;
                }
                z10 = true;
            } else {
                i10 = this.f31954a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f31944a.O(i10, view.getTop())) {
                AbstractC1735a0.e0(view, new c(view, z10));
            } else if (z10) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // p185n1.c.AbstractC0525c
        public boolean m(View view, int i10) {
            int i11 = this.f31955b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.F(view);
        }
    }

    class b implements E {
        b() {
        }

        @Override // p087g1.E
        public boolean a(View view, E.a aVar) {
            if (!SwipeDismissBehavior.this.F(view)) {
                return false;
            }
            boolean z10 = AbstractC1735a0.z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f31949f;
            AbstractC1735a0.W(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final View f31958q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f31959r;

        c(View view, boolean z10) {
            this.f31958q = view;
            this.f31959r = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            p185n1.c cVar = SwipeDismissBehavior.this.f31944a;
            if (cVar != null && cVar.m(true)) {
                AbstractC1735a0.e0(this.f31958q, this);
            } else if (this.f31959r) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    static float G(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int H(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void I(ViewGroup viewGroup) {
        if (this.f31944a == null) {
            this.f31944a = this.f31948e ? p185n1.c.n(viewGroup, this.f31947d, this.f31953j) : p185n1.c.o(viewGroup, this.f31953j);
        }
    }

    static float J(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void N(View view) {
        AbstractC1735a0.g0(view, 1048576);
        if (F(view)) {
            AbstractC1735a0.i0(view, B.a.f35648y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f31944a == null) {
            return false;
        }
        if (this.f31946c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f31944a.F(motionEvent);
        return true;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f10) {
        this.f31952i = G(0.0f, f10, 1.0f);
    }

    public void L(float f10) {
        this.f31951h = G(0.0f, f10, 1.0f);
    }

    public void M(int i10) {
        this.f31949f = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zC = this.f31945b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zC = coordinatorLayout.C(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f31945b = zC;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f31945b = false;
        }
        if (zC) {
            I(coordinatorLayout);
            if (!this.f31946c && this.f31944a.P(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        boolean zL = super.l(coordinatorLayout, view, i10);
        if (AbstractC1735a0.x(view) == 0) {
            AbstractC1735a0.v0(view, 1);
            N(view);
        }
        return zL;
    }
}
