package com.swmansion.rnscreens;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC1655a;
import androidx.appcompat.widget.Toolbar;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class W extends AbstractC2308e implements com.facebook.react.uimanager.U {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final a f33468T = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f33469A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f33470B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f33471C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f33472D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f33473E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f33474F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f33475G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Integer f33476H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f33477I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f33478J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f33479K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f33480L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f33481M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f33482N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f33483O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final int f33484P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final int f33485Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final View.OnClickListener f33486R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f33487S;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.facebook.react.uimanager.U f33488w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ArrayList f33489x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final C2307d f33490y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f33491z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextView a(Toolbar toolbar) {
            p026bb.n.g(toolbar, "toolbar");
            int childCount = toolbar.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = toolbar.getChildAt(i10);
                if (childAt instanceof TextView) {
                    TextView textView = (TextView) childAt;
                    if (TextUtils.equals(textView.getText(), toolbar.getTitle())) {
                        return textView;
                    }
                }
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33492a;

        static {
            int[] iArr = new int[Y.a.values().length];
            try {
                iArr[Y.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Y.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Y.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33492a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(Context context, com.facebook.react.uimanager.U u10) {
        super(context);
        p026bb.n.g(context, "context");
        p026bb.n.g(u10, "pointerEventsImpl");
        this.f33488w = u10;
        this.f33489x = new ArrayList(3);
        this.f33481M = true;
        this.f33486R = new View.OnClickListener() { // from class: com.swmansion.rnscreens.V
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                W.e(this.f33467q, view);
            }
        };
        setVisibility(8);
        C2307d c2307d = new C2307d(context, this);
        this.f33490y = c2307d;
        this.f33484P = c2307d.getContentInsetStart();
        this.f33485Q = c2307d.getContentInsetStartWithNavigation();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            c2307d.setBackgroundColor(typedValue.data);
        }
        c2307d.setClipChildren(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(W w10, View view) {
        T screenFragment = w10.getScreenFragment();
        if (screenFragment != null) {
            L screenStack = w10.getScreenStack();
            if (screenStack == null || !p026bb.n.c(screenStack.getRootScreen(), screenFragment.f())) {
                if (screenFragment.f().getNativeBackButtonDismissalEnabled()) {
                    screenFragment.u2();
                    return;
                } else {
                    screenFragment.Y1();
                    return;
                }
            }
            androidx.fragment.app.i iVarU = screenFragment.U();
            if (iVarU instanceof T) {
                T t10 = (T) iVarU;
                if (t10.f().getNativeBackButtonDismissalEnabled()) {
                    t10.u2();
                } else {
                    t10.Y1();
                }
            }
        }
    }

    private final C2321s getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof C2321s) {
            return (C2321s) parent;
        }
        return null;
    }

    private final L getScreenStack() {
        C2321s screen = getScreen();
        C2323u container = screen != null ? screen.getContainer() : null;
        if (container instanceof L) {
            return (L) container;
        }
        return null;
    }

    private final void j() {
        C2321s screen;
        if (getParent() == null || this.f33479K || (screen = getScreen()) == null || screen.j()) {
            return;
        }
        l();
    }

    public final void d(Y y10, int i10) {
        p026bb.n.g(y10, "child");
        this.f33489x.add(i10, y10);
        j();
    }

    public final void f() {
        this.f33479K = true;
    }

    public final Y g(int i10) {
        Object obj = this.f33489x.get(i10);
        p026bb.n.f(obj, "get(...)");
        return (Y) obj;
    }

    public final int getConfigSubviewsCount() {
        return this.f33489x.size();
    }

    @Override // com.facebook.react.uimanager.U
    public com.facebook.react.uimanager.K getPointerEvents() {
        return this.f33488w.getPointerEvents();
    }

    public final int getPreferredContentInsetEnd() {
        return this.f33484P;
    }

    public final int getPreferredContentInsetStart() {
        return this.f33484P;
    }

    public final int getPreferredContentInsetStartWithNavigation() {
        if (this.f33487S) {
            return 0;
        }
        return this.f33485Q;
    }

    public final T getScreenFragment() {
        ViewParent parent = getParent();
        if (!(parent instanceof C2321s)) {
            return null;
        }
        androidx.fragment.app.i fragment = ((C2321s) parent).getFragment();
        if (fragment instanceof T) {
            return (T) fragment;
        }
        return null;
    }

    public final C2307d getToolbar() {
        return this.f33490y;
    }

    public final boolean h() {
        return this.f33491z;
    }

    public final boolean i() {
        return this.f33481M;
    }

    public final void k(Toolbar toolbar, boolean z10) {
        Object next;
        p026bb.n.g(toolbar, "toolbar");
        if (z10) {
            int currentContentInsetStart = toolbar.getNavigationIcon() != null ? toolbar.getCurrentContentInsetStart() + toolbar.getPaddingStart() : Math.max(toolbar.getCurrentContentInsetStart(), toolbar.getPaddingStart());
            Iterator it = this.f33489x.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Y) next).getType() != Y.a.LEFT);
            Y y10 = (Y) next;
            if (y10 != null) {
                currentContentInsetStart = y10.getLeft();
            }
            a(toolbar.getWidth(), toolbar.getHeight(), currentContentInsetStart, toolbar.getCurrentContentInsetEnd() + toolbar.getPaddingEnd());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l() {
        Drawable navigationIcon;
        T screenFragment;
        T screenFragment2;
        ReactContext reactContextQ;
        L screenStack = getScreenStack();
        boolean z10 = screenStack == null || p026bb.n.c(screenStack.getTopScreen(), getParent());
        if (this.f33483O && z10 && !this.f33479K) {
            T screenFragment3 = getScreenFragment();
            androidx.appcompat.app.c cVar = (androidx.appcompat.app.c) (screenFragment3 != null ? screenFragment3.B() : null);
            if (cVar == null) {
                return;
            }
            String str = this.f33473E;
            if (str != null) {
                if (p026bb.n.c(str, "rtl")) {
                    this.f33490y.setLayoutDirection(1);
                } else if (p026bb.n.c(this.f33473E, "ltr")) {
                    this.f33490y.setLayoutDirection(0);
                }
            }
            C2321s screen = getScreen();
            if (screen != null) {
                if (getContext() instanceof ReactContext) {
                    Context context = getContext();
                    p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    reactContextQ = (ReactContext) context;
                } else {
                    A fragmentWrapper = screen.getFragmentWrapper();
                    reactContextQ = fragmentWrapper != null ? fragmentWrapper.q() : null;
                }
                d0.f33525a.x(screen, cVar, reactContextQ);
            }
            if (this.f33491z) {
                if (this.f33490y.getParent() == null || (screenFragment2 = getScreenFragment()) == null) {
                    return;
                }
                screenFragment2.H2();
                return;
            }
            if (this.f33490y.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                screenFragment.N2(this.f33490y);
            }
            cVar.x0(this.f33490y);
            AbstractC1655a abstractC1655aO0 = cVar.o0();
            if (abstractC1655aO0 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            T screenFragment4 = getScreenFragment();
            abstractC1655aO0.r((screenFragment4 == null || !screenFragment4.s2() || this.f33477I) ? false : true);
            abstractC1655aO0.u(this.f33470B);
            if (TextUtils.isEmpty(this.f33470B)) {
                this.f33487S = true;
            }
            this.f33490y.X();
            this.f33490y.setNavigationOnClickListener(this.f33486R);
            T screenFragment5 = getScreenFragment();
            if (screenFragment5 != null) {
                screenFragment5.O2(this.f33478J);
            }
            T screenFragment6 = getScreenFragment();
            if (screenFragment6 != null) {
                screenFragment6.P2(this.f33469A);
            }
            TextView textViewA = f33468T.a(this.f33490y);
            int i10 = this.f33471C;
            if (i10 != 0) {
                this.f33490y.setTitleTextColor(i10);
            }
            if (textViewA != null) {
                String str2 = this.f33472D;
                if (str2 != null || this.f33475G > 0) {
                    int i11 = this.f33475G;
                    AssetManager assets = getContext().getAssets();
                    p026bb.n.f(assets, "getAssets(...)");
                    textViewA.setTypeface(com.facebook.react.views.text.p.a(null, 0, i11, str2, assets));
                }
                float f10 = this.f33474F;
                if (f10 > 0.0f) {
                    textViewA.setTextSize(f10);
                }
            }
            Integer num = this.f33476H;
            if (num != null) {
                this.f33490y.setBackgroundColor(num.intValue());
            }
            if (this.f33482N != 0 && (navigationIcon = this.f33490y.getNavigationIcon()) != null) {
                navigationIcon.setColorFilter(new PorterDuffColorFilter(this.f33482N, PorterDuff.Mode.SRC_ATOP));
            }
            for (int childCount = this.f33490y.getChildCount() - 1; -1 < childCount; childCount--) {
                if (this.f33490y.getChildAt(childCount) instanceof Y) {
                    this.f33490y.removeViewAt(childCount);
                }
            }
            int size = this.f33489x.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = this.f33489x.get(i12);
                p026bb.n.f(obj, "get(...)");
                Y y10 = (Y) obj;
                Y.a type = y10.getType();
                if (type == Y.a.BACK) {
                    View childAt = y10.getChildAt(0);
                    ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                    if (imageView == null) {
                        throw new JSApplicationIllegalArgumentException("Back button header config view should have Image as first child");
                    }
                    abstractC1655aO0.s(imageView.getDrawable());
                } else {
                    Toolbar.g gVar = new Toolbar.g(-2, -1);
                    int i13 = b.f33492a[type.ordinal()];
                    if (i13 == 1) {
                        if (!this.f33480L) {
                            this.f33490y.setNavigationIcon((Drawable) null);
                        }
                        this.f33490y.setTitle((CharSequence) null);
                        gVar.f20225a = 8388611;
                    } else if (i13 == 2) {
                        gVar.f20225a = 8388613;
                    } else if (i13 == 3) {
                        ((ViewGroup.MarginLayoutParams) gVar).width = -1;
                        gVar.f20225a = 1;
                        this.f33490y.setTitle((CharSequence) null);
                    }
                    y10.setLayoutParams(gVar);
                    this.f33490y.addView(y10);
                }
            }
        }
    }

    public final void m() {
        this.f33489x.clear();
        j();
    }

    public final void n(int i10) {
        this.f33489x.remove(i10);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f33483O = true;
        int iF = C2121q0.f(this);
        Context context = getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new D8.a(iF, getId()));
        }
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f33483O = false;
        int iF = C2121q0.f(this);
        Context context = getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(new D8.c(iF, getId()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public final void setBackButtonInCustomView(boolean z10) {
        this.f33480L = z10;
    }

    public final void setBackgroundColor(Integer num) {
        this.f33476H = num;
    }

    public final void setDirection(String str) {
        this.f33473E = str;
    }

    public final void setHeaderHidden(boolean z10) {
        this.f33491z = z10;
    }

    public final void setHeaderTranslucent(boolean z10) {
        this.f33469A = z10;
    }

    public final void setHidden(boolean z10) {
        this.f33491z = z10;
    }

    public final void setHideBackButton(boolean z10) {
        this.f33477I = z10;
    }

    public final void setHideShadow(boolean z10) {
        this.f33478J = z10;
    }

    public final void setTintColor(int i10) {
        this.f33482N = i10;
    }

    public final void setTitle(String str) {
        this.f33470B = str;
    }

    public final void setTitleColor(int i10) {
        this.f33471C = i10;
    }

    public final void setTitleEmpty(boolean z10) {
        this.f33487S = z10;
    }

    public final void setTitleFontFamily(String str) {
        this.f33472D = str;
    }

    public final void setTitleFontSize(float f10) {
        this.f33474F = f10;
    }

    public final void setTitleFontWeight(String str) {
        this.f33475G = com.facebook.react.views.text.p.d(str);
    }

    public final void setTopInsetEnabled(boolean z10) {
        this.f33481M = z10;
    }

    public final void setTranslucent(boolean z10) {
        this.f33469A = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W(Context context) {
        this(context, new C2318o());
        p026bb.n.g(context, "context");
    }
}
