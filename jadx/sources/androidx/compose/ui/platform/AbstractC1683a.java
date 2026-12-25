package androidx.compose.ui.platform;

import G.AbstractC0867w;
import G.AbstractC0873y;
import G.C0831j1;
import G.InterfaceC0838m;
import G.InterfaceC0870x;
import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.platform.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1683a extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private WeakReference f22357q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private IBinder f22358r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private InterfaceC0870x f22359s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AbstractC0873y f22360t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p012ab.a f22361u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22362v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22363w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f22364x;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a, reason: collision with other inner class name */
    static final class C0308a extends p026bb.p implements Function2 {
        C0308a() {
            super(2);
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            if (!interfaceC0838m.p((i10 & 3) != 2, i10 & 1)) {
                interfaceC0838m.M();
                return;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-656146368, i10, -1, "androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated.<anonymous> (ComposeView.android.kt:249)");
            }
            AbstractC1683a.this.a(interfaceC0838m, 0);
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    public AbstractC1683a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.f22361u = b1.f22370a.a().a(this);
    }

    private final AbstractC0873y b(AbstractC0873y abstractC0873y) {
        AbstractC0873y abstractC0873y2 = i(abstractC0873y) ? abstractC0873y : null;
        if (abstractC0873y2 != null) {
            this.f22357q = new WeakReference(abstractC0873y2);
        }
        return abstractC0873y;
    }

    private final void c() {
        if (this.f22363w) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    private final void f() {
        if (this.f22359s == null) {
            try {
                this.f22363w = true;
                this.f22359s = q1.c(this, j(), O.g.c(-656146368, true, new C0308a()));
            } finally {
                this.f22363w = false;
            }
        }
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final boolean i(AbstractC0873y abstractC0873y) {
        return !(abstractC0873y instanceof C0831j1) || ((C0831j1.d) ((C0831j1) abstractC0873y).n0().getValue()).compareTo(C0831j1.d.ShuttingDown) > 0;
    }

    private final AbstractC0873y j() {
        AbstractC0873y abstractC0873y;
        AbstractC0873y abstractC0873yB = this.f22360t;
        if (abstractC0873yB == null) {
            AbstractC0873y abstractC0873yD = m1.d(this);
            AbstractC0873y abstractC0873y2 = null;
            abstractC0873yB = abstractC0873yD != null ? b(abstractC0873yD) : null;
            if (abstractC0873yB == null) {
                WeakReference weakReference = this.f22357q;
                if (weakReference != null && (abstractC0873y = (AbstractC0873y) weakReference.get()) != null && i(abstractC0873y)) {
                    abstractC0873y2 = abstractC0873y;
                }
                return abstractC0873y2 == null ? b(m1.h(this)) : abstractC0873y2;
            }
        }
        return abstractC0873yB;
    }

    private final void setParentContext(AbstractC0873y abstractC0873y) {
        if (this.f22360t != abstractC0873y) {
            this.f22360t = abstractC0873y;
            if (abstractC0873y != null) {
                this.f22357q = null;
            }
            InterfaceC0870x interfaceC0870x = this.f22359s;
            if (interfaceC0870x != null) {
                interfaceC0870x.a();
                this.f22359s = null;
                if (isAttachedToWindow()) {
                    f();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f22358r != iBinder) {
            this.f22358r = iBinder;
            this.f22357q = null;
        }
    }

    public abstract void a(InterfaceC0838m interfaceC0838m, int i10);

    @Override // android.view.ViewGroup
    public void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i10, layoutParams);
    }

    public final void d() {
        if (this.f22360t == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        f();
    }

    public final void e() {
        InterfaceC0870x interfaceC0870x = this.f22359s;
        if (interfaceC0870x != null) {
            interfaceC0870x.a();
        }
        this.f22359s = null;
        requestLayout();
    }

    public void g(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i12 - i10) - getPaddingRight(), (i13 - i11) - getPaddingBottom());
        }
    }

    public final boolean getHasComposition() {
        return this.f22359s != null;
    }

    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f22362v;
    }

    public void h(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i10, i11);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i10)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i11)));
        setMeasuredDimension(childAt.getMeasuredWidth() + getPaddingLeft() + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
        return !this.f22364x || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            f();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        g(z10, i10, i11, i12, i13);
    }

    @Override // android.view.View
    protected final void onMeasure(int i10, int i11) {
        f();
        h(i10, i11);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i10);
        }
    }

    public final void setParentCompositionContext(AbstractC0873y abstractC0873y) {
        setParentContext(abstractC0873y);
    }

    public final void setShowLayoutBounds(boolean z10) {
        this.f22362v = z10;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((p198o0.n0) childAt).setShowLayoutBounds(z10);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z10) {
        super.setTransitionGroup(z10);
        this.f22364x = true;
    }

    public final void setViewCompositionStrategy(b1 b1Var) {
        p012ab.a aVar = this.f22361u;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f22361u = b1Var.a(this);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        c();
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        c();
        return super.addViewInLayout(view, i10, layoutParams, z10);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, int i11) {
        c();
        super.addView(view, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i10, layoutParams);
    }
}
