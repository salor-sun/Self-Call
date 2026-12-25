package p185n1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.List;
import p087g1.B;
import p087g1.C;
import p087g1.D;
import p225q.g0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends C1734a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Rect f39604n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final n1.b.a f39605o = new C0523a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final p185n1.b.InterfaceC0524b f39606p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f39611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f39612i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f39613j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f39607d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f39608e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f39609f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f39610g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f39614k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f39615l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f39616m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n1.a$a, reason: collision with other inner class name */
    class C0523a implements n1.b.a {
        C0523a() {
        }

        @Override // n1.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(B b10, Rect rect) {
            b10.m(rect);
        }
    }

    class b implements p185n1.b.InterfaceC0524b {
        b() {
        }

        @Override // p185n1.b.InterfaceC0524b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public B a(g0 g0Var, int i10) {
            return (B) g0Var.m(i10);
        }

        @Override // p185n1.b.InterfaceC0524b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(g0 g0Var) {
            return g0Var.l();
        }
    }

    private class c extends C {
        c() {
        }

        @Override // p087g1.C
        public B b(int i10) {
            return B.h0(a.this.H(i10));
        }

        @Override // p087g1.C
        public B d(int i10) {
            int i11 = i10 == 2 ? a.this.f39614k : a.this.f39615l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // p087g1.C
        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.P(i10, i11, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f39612i = view;
        this.f39611h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (AbstractC1735a0.x(view) == 0) {
            AbstractC1735a0.v0(view, 1);
        }
    }

    private static Rect D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f39612i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f39612i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int F(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean G(int i10, Rect rect) {
        B b10;
        g0 g0VarY = y();
        int i11 = this.f39615l;
        B b11 = i11 == Integer.MIN_VALUE ? null : (B) g0VarY.g(i11);
        if (i10 == 1 || i10 == 2) {
            b10 = (B) p185n1.b.d(g0VarY, f39606p, f39605o, b11, i10, AbstractC1735a0.z(this.f39612i) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.f39615l;
            if (i12 != Integer.MIN_VALUE) {
                z(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f39612i, i10, rect2);
            }
            b10 = (B) p185n1.b.c(g0VarY, f39606p, f39605o, b11, rect2, i10);
        }
        return T(b10 != null ? g0VarY.j(g0VarY.i(b10)) : Integer.MIN_VALUE);
    }

    private boolean Q(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return T(i10);
        }
        if (i11 == 2) {
            return o(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? J(i10, i11, bundle) : n(i10);
        }
        return S(i10);
    }

    private boolean R(int i10, Bundle bundle) {
        return AbstractC1735a0.b0(this.f39612i, i10, bundle);
    }

    private boolean S(int i10) {
        int i11;
        if (!this.f39611h.isEnabled() || !this.f39611h.isTouchExplorationEnabled() || (i11 = this.f39614k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            n(i11);
        }
        this.f39614k = i10;
        this.f39612i.invalidate();
        U(i10, 32768);
        return true;
    }

    private void V(int i10) {
        int i11 = this.f39616m;
        if (i11 == i10) {
            return;
        }
        this.f39616m = i10;
        U(i10, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        U(i11, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
    }

    private boolean n(int i10) {
        if (this.f39614k != i10) {
            return false;
        }
        this.f39614k = Integer.MIN_VALUE;
        this.f39612i.invalidate();
        U(i10, 65536);
        return true;
    }

    private boolean p() {
        int i10 = this.f39615l;
        return i10 != Integer.MIN_VALUE && J(i10, 16, null);
    }

    private AccessibilityEvent q(int i10, int i11) {
        return i10 != -1 ? r(i10, i11) : s(i11);
    }

    private AccessibilityEvent r(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        B bH = H(i10);
        accessibilityEventObtain.getText().add(bH.F());
        accessibilityEventObtain.setContentDescription(bH.u());
        accessibilityEventObtain.setScrollable(bH.a0());
        accessibilityEventObtain.setPassword(bH.Y());
        accessibilityEventObtain.setEnabled(bH.R());
        accessibilityEventObtain.setChecked(bH.O());
        L(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(bH.q());
        D.c(accessibilityEventObtain, this.f39612i, i10);
        accessibilityEventObtain.setPackageName(this.f39612i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent s(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f39612i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private B t(int i10) {
        B bF0 = B.f0();
        bF0.C0(true);
        bF0.E0(true);
        bF0.u0("android.view.View");
        Rect rect = f39604n;
        bF0.q0(rect);
        bF0.r0(rect);
        bF0.R0(this.f39612i);
        N(i10, bF0);
        if (bF0.F() == null && bF0.u() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        bF0.m(this.f39608e);
        if (this.f39608e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iK = bF0.k();
        if ((iK & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iK & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        bF0.P0(this.f39612i.getContext().getPackageName());
        bF0.b1(this.f39612i, i10);
        if (this.f39614k == i10) {
            bF0.n0(true);
            bF0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        } else {
            bF0.n0(false);
            bF0.a(64);
        }
        boolean z10 = this.f39615l == i10;
        if (z10) {
            bF0.a(2);
        } else if (bF0.T()) {
            bF0.a(1);
        }
        bF0.F0(z10);
        this.f39612i.getLocationOnScreen(this.f39610g);
        bF0.n(this.f39607d);
        if (this.f39607d.equals(rect)) {
            bF0.m(this.f39607d);
            if (bF0.f35604b != -1) {
                B bF1 = B.f0();
                for (int i11 = bF0.f35604b; i11 != -1; i11 = bF1.f35604b) {
                    bF1.S0(this.f39612i, -1);
                    bF1.q0(f39604n);
                    N(i11, bF1);
                    bF1.m(this.f39608e);
                    Rect rect2 = this.f39607d;
                    Rect rect3 = this.f39608e;
                    rect2.offset(rect3.left, rect3.top);
                }
                bF1.j0();
            }
            this.f39607d.offset(this.f39610g[0] - this.f39612i.getScrollX(), this.f39610g[1] - this.f39612i.getScrollY());
        }
        if (this.f39612i.getLocalVisibleRect(this.f39609f)) {
            this.f39609f.offset(this.f39610g[0] - this.f39612i.getScrollX(), this.f39610g[1] - this.f39612i.getScrollY());
            if (this.f39607d.intersect(this.f39609f)) {
                bF0.r0(this.f39607d);
                if (E(this.f39607d)) {
                    bF0.k1(true);
                }
            }
        }
        return bF0;
    }

    private B u() {
        B bG0 = B.g0(this.f39612i);
        AbstractC1735a0.Z(this.f39612i, bG0);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (bG0.p() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            bG0.d(this.f39612i, ((Integer) arrayList.get(i10)).intValue());
        }
        return bG0;
    }

    private g0 y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        g0 g0Var = new g0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            g0Var.k(((Integer) arrayList.get(i10)).intValue(), t(((Integer) arrayList.get(i10)).intValue()));
        }
        return g0Var;
    }

    private void z(int i10, Rect rect) {
        H(i10).m(rect);
    }

    public final int A() {
        return this.f39615l;
    }

    protected abstract int B(float f10, float f11);

    protected abstract void C(List list);

    B H(int i10) {
        return i10 == -1 ? u() : t(i10);
    }

    public final void I(boolean z10, int i10, Rect rect) {
        int i11 = this.f39615l;
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (z10) {
            G(i10, rect);
        }
    }

    protected abstract boolean J(int i10, int i11, Bundle bundle);

    protected abstract void N(int i10, B b10);

    boolean P(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? Q(i10, i11, bundle) : R(i11, bundle);
    }

    public final boolean T(int i10) {
        int i11;
        if ((!this.f39612i.isFocused() && !this.f39612i.requestFocus()) || (i11 = this.f39615l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f39615l = i10;
        O(i10, true);
        U(i10, 8);
        return true;
    }

    public final boolean U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f39611h.isEnabled() || (parent = this.f39612i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f39612i, q(i10, i11));
    }

    @Override // androidx.core.view.C1734a
    public C b(View view) {
        if (this.f39613j == null) {
            this.f39613j = new c();
        }
        return this.f39613j;
    }

    @Override // androidx.core.view.C1734a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // androidx.core.view.C1734a
    public void g(View view, B b10) {
        super.g(view, b10);
        M(b10);
    }

    public final boolean o(int i10) {
        if (this.f39615l != i10) {
            return false;
        }
        this.f39615l = Integer.MIN_VALUE;
        O(i10, false);
        U(i10, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.f39611h.isEnabled() && this.f39611h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f39616m == Integer.MIN_VALUE) {
                    return false;
                }
                V(Integer.MIN_VALUE);
                return true;
            }
            int iB = B(motionEvent.getX(), motionEvent.getY());
            V(iB);
            if (iB != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final boolean w(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iF = F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && G(iF, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                p();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return G(1, null);
                }
            }
        }
        return false;
    }

    public final int x() {
        return this.f39614k;
    }

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void M(B b10) {
    }

    protected void L(int i10, AccessibilityEvent accessibilityEvent) {
    }

    protected void O(int i10, boolean z10) {
    }
}
