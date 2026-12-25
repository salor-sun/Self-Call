package com.swmansion.rnscreens;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private b f33657L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private a f33658M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private Integer f33659N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Integer f33660O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Integer f33661P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private Integer f33662Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private String f33663R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f33664S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f33665T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f33666U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private m0 f33667V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f33668W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final int f33669a0;

    public enum a {
        NONE,
        WORDS,
        SENTENCES,
        CHARACTERS;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33675v = Ta.a.a(a());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f33676q = new d("TEXT", 0);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f33677r = new c("PHONE", 1);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f33678s = new C0440b("NUMBER", 2);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f33679t = new a("EMAIL", 3);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ b[] f33680u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33681v;

        static final class a extends b {
            a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.l0.b
            public int f(a aVar) {
                p026bb.n.g(aVar, "capitalize");
                return 32;
            }
        }

        /* JADX INFO: renamed from: com.swmansion.rnscreens.l0$b$b, reason: collision with other inner class name */
        static final class C0440b extends b {
            C0440b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.l0.b
            public int f(a aVar) {
                p026bb.n.g(aVar, "capitalize");
                return 2;
            }
        }

        static final class c extends b {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.l0.b
            public int f(a aVar) {
                p026bb.n.g(aVar, "capitalize");
                return 3;
            }
        }

        static final class d extends b {

            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f33682a;

                static {
                    int[] iArr = new int[a.values().length];
                    try {
                        iArr[a.NONE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[a.WORDS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[a.SENTENCES.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[a.CHARACTERS.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f33682a = iArr;
                }
            }

            d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.swmansion.rnscreens.l0.b
            public int f(a aVar) {
                p026bb.n.g(aVar, "capitalize");
                int i10 = a.f33682a[aVar.ordinal()];
                if (i10 == 1) {
                    return 1;
                }
                if (i10 == 2) {
                    return 8192;
                }
                if (i10 == 3) {
                    return 16384;
                }
                if (i10 == 4) {
                    return 4096;
                }
                throw new Ma.n();
            }
        }

        static {
            b[] bVarArrA = a();
            f33680u = bVarArrA;
            f33681v = Ta.a.a(bVarArrA);
        }

        public /* synthetic */ b(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f33676q, f33677r, f33678s, f33679t};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f33680u.clone();
        }

        public abstract int f(a aVar);

        private b(String str, int i10) {
            super(str, i10);
        }
    }

    public static final class c implements SearchView.m {
        c() {
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean a(String str) {
            l0.this.Y(str);
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean b(String str) {
            l0.this.Z(str);
            return true;
        }
    }

    public l0(ReactContext reactContext) {
        super(reactContext);
        this.f33657L = b.f33676q;
        this.f33658M = a.NONE;
        this.f33663R = "";
        this.f33664S = true;
        this.f33666U = true;
        this.f33669a0 = C2121q0.f(this);
    }

    private final void T() {
        d0(new D8.o(this.f33669a0, getId()));
        setToolbarElementsVisibility(0);
    }

    private final void U(boolean z10) {
        d0(z10 ? new D8.p(this.f33669a0, getId()) : new D8.m(this.f33669a0, getId()));
    }

    private final void W() {
        d0(new D8.q(this.f33669a0, getId()));
        setToolbarElementsVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y(String str) {
        d0(new D8.n(this.f33669a0, getId(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(String str) {
        d0(new D8.r(this.f33669a0, getId(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D b0(l0 l0Var, C2306c c2306c) {
        T screenStackFragment;
        C2306c searchView;
        p026bb.n.g(c2306c, "newSearchView");
        if (l0Var.f33667V == null) {
            l0Var.f33667V = new m0(c2306c);
        }
        l0Var.h0();
        if (l0Var.f33665T && (screenStackFragment = l0Var.getScreenStackFragment()) != null && (searchView = screenStackFragment.getSearchView()) != null) {
            searchView.p0();
        }
        return Ma.D.f10906a;
    }

    private final void d0(p218p6.d dVar) {
        Context context = getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.d(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(l0 l0Var, View view, boolean z10) {
        l0Var.U(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f0(l0 l0Var) {
        l0Var.T();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(l0 l0Var, View view) {
        l0Var.W();
    }

    private final W getHeaderConfig() {
        ViewParent parent = getParent();
        if (parent instanceof Y) {
            return ((Y) parent).getConfig();
        }
        return null;
    }

    private final T getScreenStackFragment() {
        W headerConfig = getHeaderConfig();
        if (headerConfig != null) {
            return headerConfig.getScreenFragment();
        }
        return null;
    }

    private final void h0() {
        T screenStackFragment = getScreenStackFragment();
        C2306c searchView = screenStackFragment != null ? screenStackFragment.getSearchView() : null;
        if (searchView != null) {
            if (!this.f33668W) {
                setSearchViewListeners(searchView);
                this.f33668W = true;
            }
            searchView.setInputType(this.f33657L.f(this.f33658M));
            m0 m0Var = this.f33667V;
            if (m0Var != null) {
                m0Var.h(this.f33659N);
            }
            m0 m0Var2 = this.f33667V;
            if (m0Var2 != null) {
                m0Var2.i(this.f33660O);
            }
            m0 m0Var3 = this.f33667V;
            if (m0Var3 != null) {
                m0Var3.e(this.f33661P);
            }
            m0 m0Var4 = this.f33667V;
            if (m0Var4 != null) {
                m0Var4.f(this.f33662Q);
            }
            m0 m0Var5 = this.f33667V;
            if (m0Var5 != null) {
                m0Var5.g(this.f33663R, this.f33666U);
            }
            searchView.setOverrideBackAction(this.f33664S);
        }
    }

    private final void setSearchViewListeners(SearchView searchView) {
        searchView.setOnQueryTextListener(new c());
        searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.swmansion.rnscreens.i0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                l0.e0(this.f33646a, view, z10);
            }
        });
        searchView.setOnCloseListener(new SearchView.l() { // from class: com.swmansion.rnscreens.j0
            @Override // androidx.appcompat.widget.SearchView.l
            public final boolean a() {
                return l0.f0(this.f33653a);
            }
        });
        searchView.setOnSearchClickListener(new View.OnClickListener() { // from class: com.swmansion.rnscreens.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l0.g0(this.f33655q, view);
            }
        });
    }

    private final void setToolbarElementsVisibility(int i10) {
        W headerConfig = getHeaderConfig();
        int i11 = 0;
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() - 1 : 0;
        if (configSubviewsCount < 0) {
            return;
        }
        while (true) {
            W headerConfig2 = getHeaderConfig();
            Y yG = headerConfig2 != null ? headerConfig2.g(i11) : null;
            if ((yG != null ? yG.getType() : null) != Y.a.SEARCH_BAR && yG != null) {
                yG.setVisibility(i10);
            }
            if (i11 == configSubviewsCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final void R() {
        C2306c searchView;
        T screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (searchView = screenStackFragment.getSearchView()) == null) {
            return;
        }
        searchView.clearFocus();
    }

    public final void S() {
        C2306c searchView;
        T screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (searchView = screenStackFragment.getSearchView()) == null) {
            return;
        }
        searchView.o0();
    }

    public final void V() {
        C2306c searchView;
        T screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (searchView = screenStackFragment.getSearchView()) == null) {
            return;
        }
        searchView.p0();
    }

    public final void X(String str) {
        T screenStackFragment;
        C2306c searchView;
        if (str == null || (screenStackFragment = getScreenStackFragment()) == null || (searchView = screenStackFragment.getSearchView()) == null) {
            return;
        }
        searchView.setText(str);
    }

    public final void a0(boolean z10) {
    }

    public final void c0() {
        h0();
    }

    public final a getAutoCapitalize() {
        return this.f33658M;
    }

    public final boolean getAutoFocus() {
        return this.f33665T;
    }

    public final Integer getHeaderIconColor() {
        return this.f33661P;
    }

    public final Integer getHintTextColor() {
        return this.f33662Q;
    }

    public final b getInputType() {
        return this.f33657L;
    }

    public final String getPlaceholder() {
        return this.f33663R;
    }

    public final boolean getShouldOverrideBackButton() {
        return this.f33664S;
    }

    public final boolean getShouldShowHintSearchIcon() {
        return this.f33666U;
    }

    public final Integer getTextColor() {
        return this.f33659N;
    }

    public final Integer getTintColor() {
        return this.f33660O;
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        T screenStackFragment = getScreenStackFragment();
        if (screenStackFragment != null) {
            screenStackFragment.M2(new Function1() { // from class: com.swmansion.rnscreens.h0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return l0.b0(this.f33645q, (C2306c) obj);
                }
            });
        }
    }

    public final void setAutoCapitalize(a aVar) {
        p026bb.n.g(aVar, "<set-?>");
        this.f33658M = aVar;
    }

    public final void setAutoFocus(boolean z10) {
        this.f33665T = z10;
    }

    public final void setHeaderIconColor(Integer num) {
        this.f33661P = num;
    }

    public final void setHintTextColor(Integer num) {
        this.f33662Q = num;
    }

    public final void setInputType(b bVar) {
        p026bb.n.g(bVar, "<set-?>");
        this.f33657L = bVar;
    }

    public final void setPlaceholder(String str) {
        p026bb.n.g(str, "<set-?>");
        this.f33663R = str;
    }

    public final void setShouldOverrideBackButton(boolean z10) {
        this.f33664S = z10;
    }

    public final void setShouldShowHintSearchIcon(boolean z10) {
        this.f33666U = z10;
    }

    public final void setTextColor(Integer num) {
        this.f33659N = num;
    }

    public final void setTintColor(Integer num) {
        this.f33660O = num;
    }
}
