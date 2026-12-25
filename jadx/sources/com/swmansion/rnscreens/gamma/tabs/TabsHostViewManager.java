package com.swmansion.rnscreens.gamma.tabs;

import Na.O;
import android.view.View;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.reanimated.BuildConfig;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = TabsHostViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001@B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b(\u0010'J!\u0010*\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010%\u001a\u00020)H\u0017¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010%\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b1\u00100J!\u00102\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b2\u00100J!\u00103\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b3\u0010'J!\u00104\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b4\u0010'J!\u00105\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b5\u00100J!\u00106\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b6\u0010'J!\u00107\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b7\u0010'J\u001f\u00108\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010%\u001a\u00020,H\u0017¢\u0006\u0004\b8\u0010.J!\u00109\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b9\u0010'J!\u0010:\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010%\u001a\u00020)H\u0017¢\u0006\u0004\b:\u0010+J!\u0010;\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b;\u0010'J!\u0010<\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b<\u00100R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabsHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/rnscreens/gamma/tabs/m;", "Lv6/r;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/swmansion/rnscreens/gamma/tabs/m;", "Lcom/facebook/react/uimanager/C0;", "getDelegate", "()Lcom/facebook/react/uimanager/C0;", "parent", "Landroid/view/View;", "child", "", "index", "LMa/D;", "addView", "(Lcom/swmansion/rnscreens/gamma/tabs/m;Landroid/view/View;I)V", "removeView", "(Lcom/swmansion/rnscreens/gamma/tabs/m;Landroid/view/View;)V", "removeViewAt", "(Lcom/swmansion/rnscreens/gamma/tabs/m;I)V", "removeAllViews", "(Lcom/swmansion/rnscreens/gamma/tabs/m;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "addEventEmitters", "(Lcom/facebook/react/uimanager/m0;Lcom/swmansion/rnscreens/gamma/tabs/m;)V", "value", "setTabBarBackgroundColor", "(Lcom/swmansion/rnscreens/gamma/tabs/m;Ljava/lang/Integer;)V", "setTabBarTintColor", "", "setTabBarItemTitleFontSize", "(Lcom/swmansion/rnscreens/gamma/tabs/m;F)V", "", "setControlNavigationStateInJS", "(Lcom/swmansion/rnscreens/gamma/tabs/m;Z)V", "setTabBarItemTitleFontFamily", "(Lcom/swmansion/rnscreens/gamma/tabs/m;Ljava/lang/String;)V", "setTabBarItemTitleFontWeight", "setTabBarItemTitleFontStyle", "setTabBarItemTitleFontColor", "setTabBarItemIconColor", "setTabBarMinimizeBehavior", "setTabBarItemTitleFontColorActive", "setTabBarItemActiveIndicatorColor", "setTabBarItemActiveIndicatorEnabled", "setTabBarItemIconColorActive", "setTabBarItemTitleFontSizeActive", "setTabBarItemRippleColor", "setTabBarItemLabelVisibilityMode", "delegate", "Lcom/facebook/react/uimanager/C0;", "Companion", "a", "react-native-screens_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class TabsHostViewManager extends ViewGroupManager<m> implements p302v6.r {
    public static final String REACT_CLASS = "RNSBottomTabs";
    private final C0 delegate;

    public TabsHostViewManager() {
        super(null, 1, null);
        this.delegate = new p302v6.q(this);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected C0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return O.m(G8.a.a(H8.e.f6758j));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // p302v6.r
    public void setControlNavigationStateInJS(m view, boolean value) {
    }

    @Override // p302v6.r
    public void setTabBarMinimizeBehavior(m view, String value) {
        p026bb.n.g(view, "view");
    }

    @Override // p302v6.r
    public void setTabBarTintColor(m view, Integer value) {
        p026bb.n.g(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(C2113m0 reactContext, m view) {
        p026bb.n.g(reactContext, "reactContext");
        p026bb.n.g(view, "view");
        super.addEventEmitters(reactContext, view);
        view.x();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public m createViewInstance(C2113m0 reactContext) {
        p026bb.n.g(reactContext, "reactContext");
        return new m(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC2123s
    public void removeAllViews(m parent) {
        p026bb.n.g(parent, "parent");
        parent.z();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(m parent, View child) {
        p026bb.n.g(parent, "parent");
        p026bb.n.g(child, "child");
        if (!(child instanceof a)) {
            throw new IllegalArgumentException("[RNScreens] Attempt to detach child that is not of type javaClass");
        }
        parent.C((a) child);
    }

    @Override // p302v6.r
    @p162l6.a(customType = "Color", name = "tabBarBackgroundColor")
    public void setTabBarBackgroundColor(m view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarBackgroundColor(value);
    }

    @Override // p302v6.r
    @p162l6.a(customType = "Color", name = "tabBarItemActiveIndicatorColor")
    public void setTabBarItemActiveIndicatorColor(m view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemActiveIndicatorColor(value);
    }

    @Override // p302v6.r
    @p162l6.a(name = "tabBarItemActiveIndicatorEnabled")
    public void setTabBarItemActiveIndicatorEnabled(m view, boolean value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemActiveIndicatorEnabled(value);
    }

    @Override // p302v6.r
    @p162l6.a(customType = "Color", name = "tabBarItemIconColor")
    public void setTabBarItemIconColor(m view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemIconColor(value);
    }

    @Override // p302v6.r
    @p162l6.a(customType = "Color", name = "tabBarItemIconColorActive")
    public void setTabBarItemIconColorActive(m view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemIconColorActive(value);
    }

    @Override // p302v6.r
    @p162l6.a(name = "tabBarItemLabelVisibilityMode")
    public void setTabBarItemLabelVisibilityMode(m view, String value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemLabelVisibilityMode(value);
    }

    @Override // p302v6.r
    @p162l6.a(customType = "Color", name = "tabBarItemRippleColor")
    public void setTabBarItemRippleColor(m view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemRippleColor(value);
    }

    @Override // p302v6.r
    @p162l6.a(customType = "Color", name = "tabBarItemTitleFontColor")
    public void setTabBarItemTitleFontColor(m view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemTitleFontColor(value);
    }

    @Override // p302v6.r
    @p162l6.a(customType = "Color", name = "tabBarItemTitleFontColorActive")
    public void setTabBarItemTitleFontColorActive(m view, Integer value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemTitleFontColorActive(value);
    }

    @Override // p302v6.r
    @p162l6.a(name = "tabBarItemTitleFontFamily")
    public void setTabBarItemTitleFontFamily(m view, String value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemTitleFontFamily(value);
    }

    @Override // p302v6.r
    @p162l6.a(name = "tabBarItemTitleFontSize")
    public void setTabBarItemTitleFontSize(m view, float value) {
        if (view != null) {
            view.setTabBarItemTitleFontSize(Float.valueOf(value));
        }
    }

    @Override // p302v6.r
    @p162l6.a(name = "tabBarItemTitleFontSizeActive")
    public void setTabBarItemTitleFontSizeActive(m view, float value) {
        if (view != null) {
            view.setTabBarItemTitleFontSizeActive(Float.valueOf(value));
        }
    }

    @Override // p302v6.r
    @p162l6.a(name = "tabBarItemTitleFontStyle")
    public void setTabBarItemTitleFontStyle(m view, String value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemTitleFontStyle(value);
    }

    @Override // p302v6.r
    @p162l6.a(name = "tabBarItemTitleFontWeight")
    public void setTabBarItemTitleFontWeight(m view, String value) {
        p026bb.n.g(view, "view");
        view.setTabBarItemTitleFontWeight(value);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(m parent, View child, int index) {
        p026bb.n.g(parent, "parent");
        p026bb.n.g(child, "child");
        if (child instanceof a) {
            parent.w((a) child, index);
            return;
        }
        throw new IllegalArgumentException("[RNScreens] Attempt to attach child that is not of type javaClass");
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(m parent, int index) {
        p026bb.n.g(parent, "parent");
        parent.D(index);
    }
}
