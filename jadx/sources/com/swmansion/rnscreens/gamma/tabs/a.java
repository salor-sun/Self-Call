package com.swmansion.rnscreens.gamma.tabs;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.facebook.react.uimanager.C2113m0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ViewGroup implements F8.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f33564A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2113m0 f33565q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WeakReference f33566r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.swmansion.rnscreens.gamma.tabs.c f33567s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f33568t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p069eb.d f33569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p069eb.d f33570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p069eb.d f33571w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p069eb.d f33572x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p069eb.d f33573y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p069eb.d f33574z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f33563C = {E.d(new p026bb.r(a.class, "tabTitle", "getTabTitle()Ljava/lang/String;", 0)), E.d(new p026bb.r(a.class, "badgeValue", "getBadgeValue()Ljava/lang/String;", 0)), E.d(new p026bb.r(a.class, "tabBarItemBadgeTextColor", "getTabBarItemBadgeTextColor()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(a.class, "tabBarItemBadgeBackgroundColor", "getTabBarItemBadgeBackgroundColor()Ljava/lang/Integer;", 0)), E.d(new p026bb.r(a.class, "iconResourceName", "getIconResourceName()Ljava/lang/String;", 0)), E.d(new p026bb.r(a.class, "icon", "getIcon()Landroid/graphics/drawable/Drawable;", 0))};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final C0438a f33562B = new C0438a(null);

    /* JADX INFO: renamed from: com.swmansion.rnscreens.gamma.tabs.a$a, reason: collision with other inner class name */
    public static final class C0438a {
        public /* synthetic */ C0438a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0438a() {
        }
    }

    public static final class b extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f33575b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, a aVar) {
            super(obj);
            this.f33575b = aVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            a aVar = this.f33575b;
            aVar.g((String) obj, (String) obj2);
        }
    }

    public static final class c extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f33576b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, a aVar) {
            super(obj);
            this.f33576b = aVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            a aVar = this.f33576b;
            aVar.g((String) obj, (String) obj2);
        }
    }

    public static final class d extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f33577b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, a aVar) {
            super(obj);
            this.f33577b = aVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            a aVar = this.f33577b;
            aVar.g((Integer) obj, (Integer) obj2);
        }
    }

    public static final class e extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f33578b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, a aVar) {
            super(obj);
            this.f33578b = aVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            a aVar = this.f33578b;
            aVar.g((Integer) obj, (Integer) obj2);
        }
    }

    public static final class f extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f33579b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj, a aVar) {
            super(obj);
            this.f33579b = aVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            String str = (String) obj2;
            if (p026bb.n.c(str, (String) obj)) {
                return;
            }
            a aVar = this.f33579b;
            aVar.setIcon(G8.d.a(aVar.getReactContext(), str));
        }
    }

    public static final class g extends p069eb.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f33580b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Object obj, a aVar) {
            super(obj);
            this.f33580b = aVar;
        }

        @Override // p069eb.b
        protected void c(p125ib.k kVar, Object obj, Object obj2) {
            p026bb.n.g(kVar, "property");
            a aVar = this.f33580b;
            aVar.g((Drawable) obj, (Drawable) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(C2113m0 c2113m0) {
        super(c2113m0);
        p026bb.n.g(c2113m0, "reactContext");
        this.f33565q = c2113m0;
        this.f33566r = new WeakReference(null);
        p069eb.a aVar = p069eb.a.f34637a;
        this.f33569u = new b(null, this);
        this.f33570v = new c(null, this);
        this.f33571w = new d(null, this);
        this.f33572x = new e(null, this);
        this.f33573y = new f(null, this);
        this.f33574z = new g(null, this);
    }

    private final void d() {
        com.swmansion.rnscreens.gamma.tabs.b bVar = (com.swmansion.rnscreens.gamma.tabs.b) this.f33566r.get();
        if (bVar != null) {
            bVar.c(this);
        }
    }

    private final void e() {
        com.swmansion.rnscreens.gamma.tabs.b bVar = (com.swmansion.rnscreens.gamma.tabs.b) this.f33566r.get();
        if (bVar != null) {
            bVar.d(this, this.f33564A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Object obj, Object obj2) {
        if (p026bb.n.c(obj2, obj)) {
            return;
        }
        d();
    }

    public final boolean b() {
        return this.f33564A;
    }

    public final void c(com.swmansion.rnscreens.gamma.tabs.e eVar, Configuration configuration) {
        p026bb.n.g(eVar, "fragment");
        p026bb.n.g(configuration, "config");
        com.swmansion.rnscreens.gamma.tabs.b bVar = (com.swmansion.rnscreens.gamma.tabs.b) this.f33566r.get();
        if (bVar != null) {
            bVar.b(this, configuration);
        }
    }

    public final void f() {
        if (getId() == -1) {
            throw new IllegalStateException("[RNScreens] TabScreen must have its tag set when registering event emitters");
        }
        setEventEmitter$react_native_screens_release(new com.swmansion.rnscreens.gamma.tabs.c(this.f33565q, getId()));
    }

    @Override // F8.b
    public androidx.fragment.app.i getAssociatedFragment() {
        com.swmansion.rnscreens.gamma.tabs.b bVar = (com.swmansion.rnscreens.gamma.tabs.b) this.f33566r.get();
        if (bVar != null) {
            return bVar.a(this);
        }
        return null;
    }

    public final String getBadgeValue() {
        return (String) this.f33570v.a(this, f33563C[1]);
    }

    public final com.swmansion.rnscreens.gamma.tabs.c getEventEmitter$react_native_screens_release() {
        com.swmansion.rnscreens.gamma.tabs.c cVar = this.f33567s;
        if (cVar != null) {
            return cVar;
        }
        p026bb.n.t("eventEmitter");
        return null;
    }

    public final Drawable getIcon() {
        return (Drawable) this.f33574z.a(this, f33563C[5]);
    }

    public final String getIconResourceName() {
        return (String) this.f33573y.a(this, f33563C[4]);
    }

    public final C2113m0 getReactContext() {
        return this.f33565q;
    }

    public final Integer getTabBarItemBadgeBackgroundColor() {
        return (Integer) this.f33572x.a(this, f33563C[3]);
    }

    public final Integer getTabBarItemBadgeTextColor() {
        return (Integer) this.f33571w.a(this, f33563C[2]);
    }

    public final String getTabKey() {
        return this.f33568t;
    }

    public final String getTabTitle() {
        return (String) this.f33569u.a(this, f33563C[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        L8.e.f8589a.a("TabScreen", "TabScreen [" + getId() + "] attached to window");
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public final void setBadgeValue(String str) {
        this.f33570v.b(this, f33563C[1], str);
    }

    public final void setEventEmitter$react_native_screens_release(com.swmansion.rnscreens.gamma.tabs.c cVar) {
        p026bb.n.g(cVar, "<set-?>");
        this.f33567s = cVar;
    }

    public final void setFocusedTab(boolean z10) {
        if (this.f33564A != z10) {
            this.f33564A = z10;
            e();
        }
    }

    public final void setIcon(Drawable drawable) {
        this.f33574z.b(this, f33563C[5], drawable);
    }

    public final void setIconResourceName(String str) {
        this.f33573y.b(this, f33563C[4], str);
    }

    public final void setTabBarItemBadgeBackgroundColor(Integer num) {
        this.f33572x.b(this, f33563C[3], num);
    }

    public final void setTabBarItemBadgeTextColor(Integer num) {
        this.f33571w.b(this, f33563C[2], num);
    }

    public final void setTabKey(String str) {
        if (str != null && p308vc.q.i0(str)) {
            str = null;
        }
        this.f33568t = str;
    }

    public final void setTabScreenDelegate$react_native_screens_release(com.swmansion.rnscreens.gamma.tabs.b bVar) {
        this.f33566r = new WeakReference(bVar);
    }

    public final void setTabTitle(String str) {
        this.f33569u.b(this, f33563C[0], str);
    }
}
