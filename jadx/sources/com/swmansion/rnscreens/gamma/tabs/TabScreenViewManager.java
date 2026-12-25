package com.swmansion.rnscreens.gamma.tabs;

import Ma.D;
import Na.O;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.reanimated.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p061e3.u;
import p302v6.s;
import p302v6.t;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = TabScreenViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002PQB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010'J!\u0010*\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010)H\u0017¢\u0006\u0004\b*\u0010+J#\u0010,\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b,\u0010-J#\u0010/\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J#\u00101\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b1\u0010-J#\u00102\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b2\u00100J#\u00103\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b3\u0010-J\u001f\u00105\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u000204H\u0017¢\u0006\u0004\b5\u00106J!\u00107\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b7\u0010-J!\u00108\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b8\u0010-J!\u00109\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b9\u0010-J!\u0010:\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b:\u00100J\u001f\u0010;\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u000204H\u0016¢\u0006\u0004\b;\u00106J!\u0010<\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010)H\u0017¢\u0006\u0004\b<\u0010+J!\u0010=\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b=\u0010-J!\u0010>\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b>\u0010-J!\u0010?\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b?\u0010-J!\u0010@\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010.H\u0017¢\u0006\u0004\b@\u00100R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010D\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010\u0007\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/rnscreens/gamma/tabs/a;", "Lv6/t;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;", "source", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "LMa/D;", "onLoad", "loadUsingCoil", "(Landroid/content/Context;Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;Lkotlin/jvm/functions/Function1;)V", "", "uri", "resolveSource", "(Landroid/content/Context;Ljava/lang/String;)Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/swmansion/rnscreens/gamma/tabs/a;", "Lcom/facebook/react/uimanager/C0;", "getDelegate", "()Lcom/facebook/react/uimanager/C0;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "addEventEmitters", "(Lcom/facebook/react/uimanager/m0;Lcom/swmansion/rnscreens/gamma/tabs/a;)V", "Lcom/facebook/react/bridge/Dynamic;", "value", "setStandardAppearance", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Lcom/facebook/react/bridge/Dynamic;)V", "setScrollEdgeAppearance", "", "setTabBarItemBadgeBackgroundColor", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Ljava/lang/Integer;)V", "setIconType", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setIconImageSource", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Lcom/facebook/react/bridge/ReadableMap;)V", "setIconSfSymbolName", "setSelectedIconImageSource", "setSelectedIconSfSymbolName", "", "setIsFocused", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Z)V", "setTabKey", "setBadgeValue", "setTitle", "setSpecialEffects", "setOverrideScrollViewContentInsetAdjustmentBehavior", "setTabBarItemBadgeTextColor", "setIconResourceName", "setOrientation", "setSystemItem", "setIconResource", "delegate", "Lcom/facebook/react/uimanager/C0;", "Le3/r;", "imageLoader", "Le3/r;", "getImageLoader", "()Le3/r;", "setImageLoader", "(Le3/r;)V", "Lcom/facebook/react/uimanager/m0;", "getContext", "()Lcom/facebook/react/uimanager/m0;", "setContext", "(Lcom/facebook/react/uimanager/m0;)V", "Companion", "b", "a", "react-native-screens_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class TabScreenViewManager extends ViewGroupManager<a> implements t {
    public static final String REACT_CLASS = "RNSBottomTabsScreen";
    private C2113m0 context;
    private final C0 delegate;
    private p061e3.r imageLoader;

    private static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f33556a;

            public a(int i10) {
                super(null);
                this.f33556a = i10;
            }

            public final int a() {
                return this.f33556a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && this.f33556a == ((a) obj).f33556a;
            }

            public int hashCode() {
                return Integer.hashCode(this.f33556a);
            }

            public String toString() {
                return "DrawableRes(resId=" + this.f33556a + ")";
            }
        }

        /* JADX INFO: renamed from: com.swmansion.rnscreens.gamma.tabs.TabScreenViewManager$b$b, reason: collision with other inner class name */
        public static final class C0437b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f33557a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0437b(String str) {
                super(null);
                p026bb.n.g(str, "uri");
                this.f33557a = str;
            }

            public final String a() {
                return this.f33557a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0437b) && p026bb.n.c(this.f33557a, ((C0437b) obj).f33557a);
            }

            public int hashCode() {
                return this.f33557a.hashCode();
            }

            public String toString() {
                return "UriString(uri=" + this.f33557a + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public TabScreenViewManager() {
        super(null, 1, null);
        this.delegate = new s(this);
    }

    private final void loadUsingCoil(Context context, b source, Function1 onLoad) {
        Object objA;
        if (source instanceof b.a) {
            objA = Integer.valueOf(((b.a) source).a());
        } else {
            if (!(source instanceof b.C0437b)) {
                throw new Ma.n();
            }
            objA = ((b.C0437b) source).a();
        }
        p229q3.f fVarA = new q3.f.a(context).b(objA).h(new d(context, onLoad)).d(new c(objA, objA)).a();
        p061e3.r rVar = this.imageLoader;
        if (rVar != null) {
            rVar.e(fVarA);
        }
    }

    private final b resolveSource(Context context, String uri) {
        if (!p308vc.q.N(uri, "_", false, 2, null)) {
            return new b.C0437b(uri);
        }
        int identifier = context.getResources().getIdentifier(uri, "drawable", context.getPackageName());
        if (identifier != 0) {
            return new b.a(identifier);
        }
        int identifier2 = context.getResources().getIdentifier(uri, "raw", context.getPackageName());
        if (identifier2 != 0) {
            return new b.a(identifier2);
        }
        Log.e("[RNScreens]", "Resource not found in drawable or raw: " + uri);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D setIconResource$lambda$1(a aVar, Drawable drawable) {
        p026bb.n.g(drawable, "it");
        aVar.setIcon(drawable);
        return D.f10906a;
    }

    public final C2113m0 getContext() {
        return this.context;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected C0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return O.m(G8.a.a(H8.c.f6756i), G8.a.a(H8.a.f6754i), G8.a.a(H8.d.f6757i), G8.a.a(H8.b.f6755i));
    }

    public final p061e3.r getImageLoader() {
        return this.imageLoader;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC2123s
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public final void setContext(C2113m0 c2113m0) {
        this.context = c2113m0;
    }

    @Override // p302v6.t
    public void setIconImageSource(a view, ReadableMap value) {
    }

    @Override // p302v6.t
    public void setIconSfSymbolName(a view, String value) {
    }

    @Override // p302v6.t
    public void setIconType(a view, String value) {
    }

    public final void setImageLoader(p061e3.r rVar) {
        this.imageLoader = rVar;
    }

    @Override // p302v6.t
    public void setOrientation(a view, String value) {
        p026bb.n.g(view, "view");
    }

    @Override // p302v6.t
    public void setOverrideScrollViewContentInsetAdjustmentBehavior(a view, boolean value) {
        p026bb.n.g(view, "view");
    }

    @Override // p302v6.t
    public void setScrollEdgeAppearance(a view, Dynamic value) {
        p026bb.n.g(view, "view");
        p026bb.n.g(value, "value");
    }

    @Override // p302v6.t
    public void setSelectedIconImageSource(a view, ReadableMap value) {
    }

    @Override // p302v6.t
    public void setSelectedIconSfSymbolName(a view, String value) {
    }

    @Override // p302v6.t
    public void setSpecialEffects(a view, ReadableMap value) {
        p026bb.n.g(view, "view");
    }

    @Override // p302v6.t
    public void setStandardAppearance(a view, Dynamic value) {
        p026bb.n.g(view, "view");
        p026bb.n.g(value, "value");
    }

    @Override // p302v6.t
    public void setSystemItem(a view, String value) {
        p026bb.n.g(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(C2113m0 reactContext, a view) {
        p026bb.n.g(reactContext, "reactContext");
        p026bb.n.g(view, "view");
        super.addEventEmitters(reactContext, view);
        view.f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(C2113m0 reactContext) {
        p026bb.n.g(reactContext, "reactContext");
        e3.r.a aVar = new e3.r.a(reactContext);
        e3.h.a aVar2 = new e3.h.a();
        aVar2.g(new s3.d.a(false, false, false, 7, null));
        D d10 = D.f10906a;
        this.imageLoader = aVar.f(aVar2.p()).c();
        this.context = reactContext;
        L8.e.f8589a.a(REACT_CLASS, "createViewInstance");
        return new a(reactContext);
    }

    @Override // p302v6.t
    @p162l6.a(name = "badgeValue")
    public void setBadgeValue(a view, String value) {
        p026bb.n.g(view, "view");
        view.setBadgeValue(value);
    }

    @Override // p302v6.t
    @p162l6.a(name = "iconResource")
    public void setIconResource(final a view, ReadableMap value) {
        p026bb.n.g(view, "view");
        String string = value != null ? value.getString("uri") : null;
        if (string != null) {
            Context context = view.getContext();
            p026bb.n.d(context);
            b bVarResolveSource = resolveSource(context, string);
            if (bVarResolveSource != null) {
                loadUsingCoil(context, bVarResolveSource, new Function1() { // from class: com.swmansion.rnscreens.gamma.tabs.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return TabScreenViewManager.setIconResource$lambda$1(view, (Drawable) obj);
                    }
                });
            }
        }
    }

    @Override // p302v6.t
    @p162l6.a(name = "iconResourceName")
    public void setIconResourceName(a view, String value) {
        p026bb.n.g(view, "view");
        view.setIconResourceName(value);
    }

    @Override // p302v6.t
    @p162l6.a(name = "isFocused")
    public void setIsFocused(a view, boolean value) {
        p026bb.n.g(view, "view");
        L8.e.f8589a.a(REACT_CLASS, "TabScreen [" + view.getId() + "] setIsFocused " + value);
        view.setFocusedTab(value);
    }

    @Override // p302v6.t
    @p162l6.a(customType = "Color", name = "tabBarItemBadgeBackgroundColor")
    public void setTabBarItemBadgeBackgroundColor(a view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemBadgeBackgroundColor(value);
    }

    @Override // p302v6.t
    @p162l6.a(customType = "Color", name = "tabBarItemBadgeTextColor")
    public void setTabBarItemBadgeTextColor(a view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemBadgeTextColor(value);
    }

    @Override // p302v6.t
    @p162l6.a(name = "tabKey")
    public void setTabKey(a view, String value) {
        p026bb.n.g(view, "view");
        view.setTabKey(value);
    }

    @Override // p302v6.t
    @p162l6.a(name = "title")
    public void setTitle(a view, String value) {
        p026bb.n.g(view, "view");
        view.setTabTitle(value);
    }

    public static final class c implements q3.f.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f33558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f33559b;

        public c(Object obj, Object obj2) {
            this.f33558a = obj;
            this.f33559b = obj2;
        }

        @Override // q3.f.d
        public void a(p229q3.f fVar) {
            Log.w("[RNScreens]", "Image loading request cancelled: " + this.f33558a);
        }

        @Override // q3.f.d
        public void d(p229q3.f fVar, p229q3.e eVar) {
            Log.e("[RNScreens]", "Error loading image: " + this.f33559b, eVar.c());
        }

        @Override // q3.f.d
        public void b(p229q3.f fVar) {
        }

        @Override // q3.f.d
        public void c(p229q3.f fVar, p229q3.s sVar) {
        }
    }

    public static final class d implements p285u3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f33560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f33561b;

        public d(Context context, Function1 function1) {
            this.f33560a = context;
            this.f33561b = function1;
        }

        @Override // p285u3.a
        public void b(p061e3.n nVar) {
            Resources resources = this.f33560a.getResources();
            p026bb.n.f(resources, "getResources(...)");
            this.f33561b.c(u.a(nVar, resources));
        }

        @Override // p285u3.a
        public void a(p061e3.n nVar) {
        }

        @Override // p285u3.a
        public void c(p061e3.n nVar) {
        }
    }
}
