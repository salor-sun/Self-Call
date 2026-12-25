package com.swmansion.rnscreens.gamma.tabs;

import Na.AbstractC1199u;
import android.content.res.Configuration;
import android.view.Choreographer;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.x;
import com.facebook.react.uimanager.C2113m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends LinearLayout implements com.swmansion.rnscreens.gamma.tabs.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final com.swmansion.rnscreens.gamma.tabs.p f33591A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p069eb.d f33592B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p069eb.d f33593C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final p069eb.d f33594D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p069eb.d f33595E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final p069eb.d f33596F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final p069eb.d f33597G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final p069eb.d f33598H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final p069eb.d f33599I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final p069eb.d f33600J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final p069eb.d f33601K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final p069eb.d f33602L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final p069eb.d f33603M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final p069eb.d f33604N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final p069eb.d f33605O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Choreographer.FrameCallback f33606P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2113m0 f33607q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f33608r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final androidx.appcompat.view.d f33609s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.material.bottomnavigation.c f33610t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final FrameLayout f33611u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public r f33612v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private androidx.fragment.app.q f33613w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List f33614x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Integer f33615y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f33616z;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f33590R = {E.d(new p026bb.r(m.class, "tabBarBackgroundColor", "getTabBarBackgroundColor()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(m.class, "tabBarItemActiveIndicatorColor", "getTabBarItemActiveIndicatorColor()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(m.class, "isTabBarItemActiveIndicatorEnabled", "isTabBarItemActiveIndicatorEnabled()Z", 0)), E.d(new p026bb.r(m.class, "tabBarItemIconColor", "getTabBarItemIconColor()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(m.class, "tabBarItemTitleFontFamily", "getTabBarItemTitleFontFamily()Ljava/lang/String;", 0)), E.d(new p026bb.r(m.class, "tabBarItemIconColorActive", "getTabBarItemIconColorActive()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(m.class, "tabBarItemTitleFontColor", "getTabBarItemTitleFontColor()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(m.class, "tabBarItemTitleFontColorActive", "getTabBarItemTitleFontColorActive()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(m.class, "tabBarItemTitleFontSize", "getTabBarItemTitleFontSize()Ljava/lang/Float;", 0)), E.d(new p026bb.r(m.class, "tabBarItemTitleFontSizeActive", "getTabBarItemTitleFontSizeActive()Ljava/lang/Float;", 0)), E.d(new p026bb.r(m.class, "tabBarItemTitleFontWeight", "getTabBarItemTitleFontWeight()Ljava/lang/String;", 0)), E.d(new p026bb.r(m.class, "tabBarItemTitleFontStyle", "getTabBarItemTitleFontStyle()Ljava/lang/String;", 0)), E.d(new p026bb.r(m.class, "tabBarItemRippleColor", "getTabBarItemRippleColor()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(m.class, "tabBarItemLabelVisibilityMode", "getTabBarItemLabelVisibilityMode()Ljava/lang/String;", 0))};

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final a f33589Q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f33617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f33618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f33619c;

        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(b bVar) {
            bVar.i();
        }

        private final void i() {
            if (this.f33617a) {
                h();
            }
        }

        public final void b() {
            d();
            c();
        }

        public final void c() {
            this.f33619c = true;
        }

        public final void d() {
            this.f33618b = true;
        }

        public final void e() {
            this.f33617a = true;
            m.this.post(new Runnable() { // from class: com.swmansion.rnscreens.gamma.tabs.n
                @Override // java.lang.Runnable
                public final void run() {
                    m.b.f(this.f33635q);
                }
            });
        }

        public final void g() {
            if (this.f33617a) {
                return;
            }
            e();
        }

        public final void h() {
            this.f33617a = false;
            if (this.f33618b) {
                this.f33618b = false;
                m.this.H();
            }
            if (this.f33619c) {
                this.f33619c = false;
                m.this.E();
            }
        }
    }

    public static final class c extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33621b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, m mVar) {
            super(obj);
            this.f33621b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33621b;
            mVar.G((Float) obj, (Float) obj2);
        }
    }

    public static final class d extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33622b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, m mVar) {
            super(obj);
            this.f33622b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33622b;
            mVar.G((String) obj, (String) obj2);
        }
    }

    public static final class e extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33623b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, m mVar) {
            super(obj);
            this.f33623b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33623b;
            mVar.G((String) obj, (String) obj2);
        }
    }

    public static final class f extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33624b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj, m mVar) {
            super(obj);
            this.f33624b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33624b;
            mVar.G((Integer) obj, (Integer) obj2);
        }
    }

    public static final class g extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33625b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Object obj, m mVar) {
            super(obj);
            this.f33625b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33625b;
            mVar.G((String) obj, (String) obj2);
        }
    }

    public static final class h extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33626b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Object obj, m mVar) {
            super(obj);
            this.f33626b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33626b;
            mVar.G((Integer) obj, (Integer) obj2);
        }
    }

    public static final class i extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33627b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Object obj, m mVar) {
            super(obj);
            this.f33627b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33627b;
            mVar.G((Integer) obj, (Integer) obj2);
        }
    }

    public static final class j extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33628b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Object obj, m mVar) {
            super(obj);
            this.f33628b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            Boolean bool = (Boolean) obj2;
            bool.booleanValue();
            Boolean bool2 = (Boolean) obj;
            bool2.booleanValue();
            this.f33628b.G(bool2, bool);
        }
    }

    public static final class k extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33629b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Object obj, m mVar) {
            super(obj);
            this.f33629b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33629b;
            mVar.G((Integer) obj, (Integer) obj2);
        }
    }

    public static final class l extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33630b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Object obj, m mVar) {
            super(obj);
            this.f33630b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33630b;
            mVar.G((String) obj, (String) obj2);
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.gamma.tabs.m$m, reason: collision with other inner class name */
    public static final class C0439m extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33631b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0439m(Object obj, m mVar) {
            super(obj);
            this.f33631b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33631b;
            mVar.G((Integer) obj, (Integer) obj2);
        }
    }

    public static final class n extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33632b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Object obj, m mVar) {
            super(obj);
            this.f33632b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33632b;
            mVar.G((Integer) obj, (Integer) obj2);
        }
    }

    public static final class o extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33633b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Object obj, m mVar) {
            super(obj);
            this.f33633b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33633b;
            mVar.G((Integer) obj, (Integer) obj2);
        }
    }

    public static final class p extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f33634b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Object obj, m mVar) {
            super(obj);
            this.f33634b = mVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            m mVar = this.f33634b;
            mVar.G((Float) obj, (Float) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(C2113m0 c2113m0) {
        super(c2113m0);
        p026bb.n.g(c2113m0, "reactContext");
        this.f33607q = c2113m0;
        this.f33608r = new b();
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(c2113m0, B7.j.f1573e);
        this.f33609s = dVar;
        com.google.android.material.bottomnavigation.c cVar = new com.google.android.material.bottomnavigation.c(dVar);
        cVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f33610t = cVar;
        FrameLayout frameLayout = new FrameLayout(c2113m0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 1.0f;
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setId(G8.e.f6402a.a());
        this.f33611u = frameLayout;
        ArrayList arrayList = new ArrayList();
        this.f33614x = arrayList;
        this.f33591A = new com.swmansion.rnscreens.gamma.tabs.p(dVar, cVar, arrayList);
        p069eb.a aVar = p069eb.a.f34637a;
        this.f33592B = new h(null, this);
        this.f33593C = new i(null, this);
        this.f33594D = new j(Boolean.TRUE, this);
        this.f33595E = new k(null, this);
        this.f33596F = new l(null, this);
        this.f33597G = new C0439m(null, this);
        this.f33598H = new n(null, this);
        this.f33599I = new o(null, this);
        this.f33600J = new p(null, this);
        this.f33601K = new c(null, this);
        this.f33602L = new d(null, this);
        this.f33603M = new e(null, this);
        this.f33604N = new f(null, this);
        this.f33605O = new g(null, this);
        setOrientation(1);
        addView(frameLayout);
        addView(cVar);
        cVar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.swmansion.rnscreens.gamma.tabs.g
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                m.k(view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        cVar.setOnItemSelectedListener(new com.google.android.material.navigation.f.c() { // from class: com.swmansion.rnscreens.gamma.tabs.h
            @Override // com.google.android.material.navigation.f.c
            public final boolean a(MenuItem menuItem) {
                return m.l(this.f33584a, menuItem);
            }
        });
        this.f33606P = new Choreographer.FrameCallback() { // from class: com.swmansion.rnscreens.gamma.tabs.i
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                m.v(this.f33585q, j10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(com.swmansion.rnscreens.gamma.tabs.a aVar, com.swmansion.rnscreens.gamma.tabs.e eVar) {
        p026bb.n.g(eVar, "it");
        return eVar.W1() == aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(Function1 function1, Object obj) {
        return ((Boolean) function1.c(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        L8.e.f8589a.a("TabsHost", "updateBottomNavigationViewAppearance");
        this.f33591A.c(this);
        com.google.android.material.bottomnavigation.c cVar = this.f33610t;
        Integer selectedTabScreenFragmentId = getSelectedTabScreenFragmentId();
        if (selectedTabScreenFragmentId == null) {
            throw new IllegalStateException("[RNScreens] A single selected tab must be present");
        }
        cVar.setSelectedItemId(selectedTabScreenFragmentId.intValue());
        post(new Runnable() { // from class: com.swmansion.rnscreens.gamma.tabs.l
            @Override // java.lang.Runnable
            public final void run() {
                m.F(this.f33588q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(m mVar) {
        mVar.y();
        L8.e.f8589a.a("TabsHost", "BottomNavigationView request layout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(Object obj, Object obj2) {
        if (p026bb.n.c(obj2, obj)) {
            return;
        }
        b bVar = this.f33608r;
        bVar.c();
        bVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H() {
        Object next;
        Iterator it = this.f33614x.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((com.swmansion.rnscreens.gamma.tabs.e) next).W1().b());
        if (next == null) {
            throw new IllegalStateException("[RNScreens] No focused tab present");
        }
        com.swmansion.rnscreens.gamma.tabs.e eVar = (com.swmansion.rnscreens.gamma.tabs.e) next;
        if (getRequireFragmentManager().t0().size() > 1) {
            throw new IllegalStateException("[RNScreens] There can be only a single focused tab");
        }
        List listT0 = getRequireFragmentManager().t0();
        p026bb.n.f(listT0, "getFragments(...)");
        androidx.fragment.app.i iVar = (androidx.fragment.app.i) AbstractC1199u.l0(listT0);
        if (eVar == iVar) {
            return;
        }
        x xVarS = getRequireFragmentManager().m().s(true);
        if (iVar != null) {
            xVarS.m(iVar);
        }
        xVarS.b(this.f33611u.getId(), eVar);
        xVarS.j();
    }

    private final androidx.fragment.app.q getRequireFragmentManager() {
        androidx.fragment.app.q qVar = this.f33613w;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("[RNScreens] Nullish fragment manager");
    }

    private final Integer getSelectedTabScreenFragmentId() {
        if (this.f33614x.isEmpty()) {
            return null;
        }
        Iterator it = this.f33614x.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((com.swmansion.rnscreens.gamma.tabs.e) it.next()).W1().b()) {
                return Integer.valueOf(i10);
            }
            i10++;
        }
        i10 = -1;
        return Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        L8.e.f8589a.a("TabsHost", "BottomNavigationView layout changed {" + i10 + ", " + i11 + "} {" + (i12 - i10) + ", " + (i13 - i11) + "}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(m mVar, MenuItem menuItem) {
        String tabKey;
        com.swmansion.rnscreens.gamma.tabs.a aVarW1;
        p026bb.n.g(menuItem, "item");
        L8.e.f8589a.a("TabsHost", "Item selected " + menuItem);
        com.swmansion.rnscreens.gamma.tabs.e eVarR = mVar.r(menuItem.getItemId());
        if (eVarR == null || (aVarW1 = eVarR.W1()) == null || (tabKey = aVarW1.getTabKey()) == null) {
            tabKey = "undefined";
        }
        mVar.getEventEmitter$react_native_screens_release().d(tabKey);
        return true;
    }

    private final void p(int i10) {
        Integer num = this.f33615y;
        if (num != null && i10 == num.intValue()) {
            return;
        }
        if (i10 == 16) {
            this.f33609s.setTheme(B7.j.f1574f);
        } else if (i10 != 32) {
            this.f33609s.setTheme(B7.j.f1573e);
        } else {
            this.f33609s.setTheme(B7.j.f1572d);
        }
        this.f33591A.c(this);
        this.f33615y = Integer.valueOf(i10);
    }

    private final void q() {
        measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        layout(getLeft(), getTop(), getRight(), getBottom());
    }

    private final com.swmansion.rnscreens.gamma.tabs.e r(int i10) {
        return (com.swmansion.rnscreens.gamma.tabs.e) AbstractC1199u.m0(this.f33614x, i10);
    }

    private final MenuItem t(com.swmansion.rnscreens.gamma.tabs.a aVar) {
        Iterator it = this.f33614x.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (((com.swmansion.rnscreens.gamma.tabs.e) it.next()).W1() == aVar) {
                break;
            }
            i10++;
        }
        Integer numValueOf = Integer.valueOf(i10);
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        return this.f33610t.getMenu().findItem(numValueOf.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(m mVar, long j10) {
        mVar.f33616z = false;
        mVar.q();
    }

    private final void y() {
        if (this.f33616z || this.f33606P == null) {
            return;
        }
        this.f33616z = true;
        com.facebook.react.modules.core.b.f29661f.a().k(com.facebook.react.modules.core.b.a.NATIVE_ANIMATED_MODULE, this.f33606P);
    }

    public final void C(final com.swmansion.rnscreens.gamma.tabs.a aVar) {
        p026bb.n.g(aVar, "reactSubview");
        List list = this.f33614x;
        final Function1 function1 = new Function1() { // from class: com.swmansion.rnscreens.gamma.tabs.j
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(m.A(aVar, (e) obj));
            }
        };
        boolean zRemoveIf = list.removeIf(new Predicate() { // from class: com.swmansion.rnscreens.gamma.tabs.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return m.B(function1, obj);
            }
        });
        Boolean boolValueOf = Boolean.valueOf(zRemoveIf);
        if (!zRemoveIf) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            aVar.setTabScreenDelegate$react_native_screens_release(null);
            b bVar = this.f33608r;
            bVar.b();
            bVar.g();
        }
    }

    public final void D(int i10) {
        ((com.swmansion.rnscreens.gamma.tabs.e) this.f33614x.remove(i10)).W1().setTabScreenDelegate$react_native_screens_release(null);
        b bVar = this.f33608r;
        bVar.b();
        bVar.g();
    }

    @Override // com.swmansion.rnscreens.gamma.tabs.b
    public void b(com.swmansion.rnscreens.gamma.tabs.a aVar, Configuration configuration) {
        p026bb.n.g(aVar, "tabScreen");
        p026bb.n.g(configuration, "config");
        onConfigurationChanged(configuration);
    }

    @Override // com.swmansion.rnscreens.gamma.tabs.b
    public void c(com.swmansion.rnscreens.gamma.tabs.a aVar) {
        p026bb.n.g(aVar, "tabScreen");
        MenuItem menuItemT = t(aVar);
        if (menuItemT != null) {
            this.f33591A.a(menuItemT, aVar);
        }
    }

    @Override // com.swmansion.rnscreens.gamma.tabs.b
    public void d(com.swmansion.rnscreens.gamma.tabs.a aVar, boolean z10) {
        p026bb.n.g(aVar, "tabScreen");
        b bVar = this.f33608r;
        bVar.b();
        bVar.g();
    }

    public final r getEventEmitter$react_native_screens_release() {
        r rVar = this.f33612v;
        if (rVar != null) {
            return rVar;
        }
        p026bb.n.t("eventEmitter");
        return null;
    }

    public final C2113m0 getReactContext() {
        return this.f33607q;
    }

    public final Integer getTabBarBackgroundColor() {
        return (Integer) this.f33592B.a(this, f33590R[0]);
    }

    public final Integer getTabBarItemActiveIndicatorColor() {
        return (Integer) this.f33593C.a(this, f33590R[1]);
    }

    public final Integer getTabBarItemIconColor() {
        return (Integer) this.f33595E.a(this, f33590R[3]);
    }

    public final Integer getTabBarItemIconColorActive() {
        return (Integer) this.f33597G.a(this, f33590R[5]);
    }

    public final String getTabBarItemLabelVisibilityMode() {
        return (String) this.f33605O.a(this, f33590R[13]);
    }

    public final Integer getTabBarItemRippleColor() {
        return (Integer) this.f33604N.a(this, f33590R[12]);
    }

    public final Integer getTabBarItemTitleFontColor() {
        return (Integer) this.f33598H.a(this, f33590R[6]);
    }

    public final Integer getTabBarItemTitleFontColorActive() {
        return (Integer) this.f33599I.a(this, f33590R[7]);
    }

    public final String getTabBarItemTitleFontFamily() {
        return (String) this.f33596F.a(this, f33590R[4]);
    }

    public final Float getTabBarItemTitleFontSize() {
        return (Float) this.f33600J.a(this, f33590R[8]);
    }

    public final Float getTabBarItemTitleFontSizeActive() {
        return (Float) this.f33601K.a(this, f33590R[9]);
    }

    public final String getTabBarItemTitleFontStyle() {
        return (String) this.f33603M.a(this, f33590R[11]);
    }

    public final String getTabBarItemTitleFontWeight() {
        return (String) this.f33602L.a(this, f33590R[10]);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        L8.e.f8589a.a("TabsHost", "TabsHost [" + getId() + "] attached to window");
        super.onAttachedToWindow();
        androidx.fragment.app.q qVarA = G8.b.f6400a.a(this);
        if (qVarA == null) {
            throw new IllegalStateException("[RNScreens] Nullish fragment manager - can't run container operations");
        }
        this.f33613w = qVarA;
        b bVar = this.f33608r;
        bVar.b();
        bVar.h();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration != null) {
            p(configuration.uiMode & 48);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        y();
    }

    @Override // com.swmansion.rnscreens.gamma.tabs.b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public com.swmansion.rnscreens.gamma.tabs.e a(com.swmansion.rnscreens.gamma.tabs.a aVar) {
        Object next;
        p026bb.n.g(aVar, "tabScreen");
        Iterator it = this.f33614x.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((com.swmansion.rnscreens.gamma.tabs.e) next).W1() == aVar) {
                return (com.swmansion.rnscreens.gamma.tabs.e) next;
            }
        }
        next = null;
        return (com.swmansion.rnscreens.gamma.tabs.e) next;
    }

    public final void setEventEmitter$react_native_screens_release(r rVar) {
        p026bb.n.g(rVar, "<set-?>");
        this.f33612v = rVar;
    }

    public final void setTabBarBackgroundColor(Integer num) {
        this.f33592B.b(this, f33590R[0], num);
    }

    public final void setTabBarItemActiveIndicatorColor(Integer num) {
        this.f33593C.b(this, f33590R[1], num);
    }

    public final void setTabBarItemActiveIndicatorEnabled(boolean z10) {
        this.f33594D.b(this, f33590R[2], Boolean.valueOf(z10));
    }

    public final void setTabBarItemIconColor(Integer num) {
        this.f33595E.b(this, f33590R[3], num);
    }

    public final void setTabBarItemIconColorActive(Integer num) {
        this.f33597G.b(this, f33590R[5], num);
    }

    public final void setTabBarItemLabelVisibilityMode(String str) {
        this.f33605O.b(this, f33590R[13], str);
    }

    public final void setTabBarItemRippleColor(Integer num) {
        this.f33604N.b(this, f33590R[12], num);
    }

    public final void setTabBarItemTitleFontColor(Integer num) {
        this.f33598H.b(this, f33590R[6], num);
    }

    public final void setTabBarItemTitleFontColorActive(Integer num) {
        this.f33599I.b(this, f33590R[7], num);
    }

    public final void setTabBarItemTitleFontFamily(String str) {
        this.f33596F.b(this, f33590R[4], str);
    }

    public final void setTabBarItemTitleFontSize(Float f10) {
        this.f33600J.b(this, f33590R[8], f10);
    }

    public final void setTabBarItemTitleFontSizeActive(Float f10) {
        this.f33601K.b(this, f33590R[9], f10);
    }

    public final void setTabBarItemTitleFontStyle(String str) {
        this.f33603M.b(this, f33590R[11], str);
    }

    public final void setTabBarItemTitleFontWeight(String str) {
        this.f33602L.b(this, f33590R[10], str);
    }

    public final boolean u() {
        return ((Boolean) this.f33594D.a(this, f33590R[2])).booleanValue();
    }

    public final void w(com.swmansion.rnscreens.gamma.tabs.a aVar, int i10) {
        p026bb.n.g(aVar, "tabScreen");
        if (i10 < this.f33610t.getMaxItemCount()) {
            this.f33614x.add(i10, new com.swmansion.rnscreens.gamma.tabs.e(aVar));
            aVar.setTabScreenDelegate$react_native_screens_release(this);
            b bVar = this.f33608r;
            bVar.b();
            bVar.g();
            return;
        }
        throw new IllegalArgumentException(("[RNScreens] Attempt to insert TabScreen at index " + i10 + "; BottomNavigationView supports at most " + this.f33610t.getMaxItemCount() + " items").toString());
    }

    public final void x() {
        if (getId() == -1) {
            throw new IllegalStateException("[RNScreens] TabsHost must have its tag set when registering event emitters");
        }
        setEventEmitter$react_native_screens_release(new r(this.f33607q, getId()));
    }

    public final void z() {
        Iterator it = this.f33614x.iterator();
        while (it.hasNext()) {
            ((com.swmansion.rnscreens.gamma.tabs.e) it.next()).W1().setTabScreenDelegate$react_native_screens_release(null);
        }
        this.f33614x.clear();
        b bVar = this.f33608r;
        bVar.b();
        bVar.g();
    }
}
