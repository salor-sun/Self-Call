package p134j6;

import Ma.v;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.O;
import Q5.b;
import U5.a;
import com.facebook.react.AbstractC2041a;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.b0;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.blob.FileReaderModule;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.modules.clipboard.ClipboardModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.facebook.react.modules.devtoolsruntimesettings.ReactDevToolsRuntimeSettingsModule;
import com.facebook.react.modules.dialog.DialogModule;
import com.facebook.react.modules.fresco.FrescoModule;
import com.facebook.react.modules.i18nmanager.I18nManagerModule;
import com.facebook.react.modules.image.ImageLoaderModule;
import com.facebook.react.modules.intent.IntentModule;
import com.facebook.react.modules.network.NetworkingModule;
import com.facebook.react.modules.permissions.PermissionsModule;
import com.facebook.react.modules.reactdevtoolssettings.ReactDevToolsSettingsManagerModule;
import com.facebook.react.modules.share.ShareModule;
import com.facebook.react.modules.sound.SoundManagerModule;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.facebook.react.modules.toast.ToastModule;
import com.facebook.react.modules.vibration.VibrationModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactRawTextManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.ReactVirtualTextViewManager;
import com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Pair;
import p026bb.n;
import p111hb.g;
import p133j5.C2582u;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AbstractC2041a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f38363a;

    public t(a aVar) {
        ModuleSpec.Companion companion = ModuleSpec.INSTANCE;
        this.f38363a = O.l(v.a(ReactDrawerLayoutManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.k
            @Override // javax.inject.Provider
            public final Object get() {
                return t.y();
            }
        })), v.a(ReactHorizontalScrollViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.s
            @Override // javax.inject.Provider
            public final Object get() {
                return t.z();
            }
        })), v.a(ReactHorizontalScrollContainerViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.c
            @Override // javax.inject.Provider
            public final Object get() {
                return t.H();
            }
        })), v.a(ReactProgressBarViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.d
            @Override // javax.inject.Provider
            public final Object get() {
                return t.I();
            }
        })), v.a(ReactSafeAreaViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.e
            @Override // javax.inject.Provider
            public final Object get() {
                return t.J();
            }
        })), v.a(ReactScrollViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.f
            @Override // javax.inject.Provider
            public final Object get() {
                return t.K();
            }
        })), v.a(ReactSwitchManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.g
            @Override // javax.inject.Provider
            public final Object get() {
                return t.L();
            }
        })), v.a(SwipeRefreshLayoutManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.h
            @Override // javax.inject.Provider
            public final Object get() {
                return t.M();
            }
        })), v.a(FrescoBasedReactTextInlineImageViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.i
            @Override // javax.inject.Provider
            public final Object get() {
                return t.N();
            }
        })), v.a(ReactImageManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.j
            @Override // javax.inject.Provider
            public final Object get() {
                return t.O();
            }
        })), v.a(ReactModalHostManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.l
            @Override // javax.inject.Provider
            public final Object get() {
                return t.A();
            }
        })), v.a(ReactRawTextManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.m
            @Override // javax.inject.Provider
            public final Object get() {
                return t.B();
            }
        })), v.a(ReactTextInputManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.n
            @Override // javax.inject.Provider
            public final Object get() {
                return t.C();
            }
        })), v.a("RCTText", companion.viewManagerSpec(new Provider() { // from class: j6.o
            @Override // javax.inject.Provider
            public final Object get() {
                return t.D();
            }
        })), v.a(ReactViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.p
            @Override // javax.inject.Provider
            public final Object get() {
                return t.E();
            }
        })), v.a(ReactVirtualTextViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.q
            @Override // javax.inject.Provider
            public final Object get() {
                return t.F();
            }
        })), v.a(ReactUnimplementedViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: j6.r
            @Override // javax.inject.Provider
            public final Object get() {
                return t.G();
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule A() {
        return new ReactModalHostManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule B() {
        return new ReactRawTextManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule C() {
        return new ReactTextInputManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final NativeModule D() {
        int i10 = 1;
        return b.m() ? new PreparedLayoutTextViewManager(null, i10, 0 == true ? 1 : 0) : new ReactTextViewManager(0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule E() {
        return new ReactViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule F() {
        return new ReactVirtualTextViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule G() {
        return new ReactUnimplementedViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule H() {
        return new ReactHorizontalScrollContainerViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule I() {
        return new ReactProgressBarViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule J() {
        return new ReactSafeAreaViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final NativeModule K() {
        return new ReactScrollViewManager(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule L() {
        return new ReactSwitchManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule M() {
        return new SwipeRefreshLayoutManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final NativeModule N() {
        return new FrescoBasedReactTextInlineImageViewManager(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule O() {
        return new ReactImageManager(null, null, null, 7, null);
    }

    private final a w() {
        Class[] clsArr = (Class[]) AbstractC1193n.O(new Class[]{AccessibilityInfoModule.class, AppearanceModule.class, AppStateModule.class, BlobModule.class, DevLoadingModule.class, FileReaderModule.class, ClipboardModule.class, DialogModule.class, FrescoModule.class, I18nManagerModule.class, ImageLoaderModule.class, ImageStoreManager.class, IntentModule.class, b.c() ? null : NativeAnimatedModule.class, NetworkingModule.class, PermissionsModule.class, ReactDevToolsSettingsManagerModule.class, ReactDevToolsRuntimeSettingsModule.class, ShareModule.class, StatusBarModule.class, SoundManagerModule.class, ToastModule.class, VibrationModule.class, WebSocketModule.class}).toArray(new Class[0]);
        ArrayList<Class> arrayList = new ArrayList();
        for (Class cls : clsArr) {
            if (cls.isAnnotationPresent(T5.a.class)) {
                arrayList.add(cls);
            }
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(O.e(AbstractC1199u.w(arrayList, 10)), 16));
        for (Class cls2 : arrayList) {
            Annotation annotation = cls2.getAnnotation(T5.a.class);
            if (annotation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            T5.a aVar = (T5.a) annotation;
            String strName = aVar.name();
            String strName2 = aVar.name();
            String name = cls2.getName();
            n.f(name, "getName(...)");
            Pair pairA = v.a(strName, new ReactModuleInfo(strName2, name, aVar.canOverrideExistingModule(), aVar.needsEagerInit(), aVar.isCxxModule(), ReactModuleInfo.f29618g.a(cls2)));
            linkedHashMap.put(pairA.c(), pairA.d());
        }
        return new a() { // from class: j6.b
            @Override // U5.a
            public final Map a() {
                return t.x(linkedHashMap);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule y() {
        return new ReactDrawerLayoutManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final NativeModule z() {
        return new ReactHorizontalScrollViewManager(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.facebook.react.b0
    public Collection a(ReactApplicationContext reactApplicationContext) {
        n.g(reactApplicationContext, "reactContext");
        return this.f38363a.keySet();
    }

    @Override // com.facebook.react.b0
    public ViewManager c(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        n.g(reactApplicationContext, "reactContext");
        n.g(str, "viewManagerName");
        ModuleSpec moduleSpec = (ModuleSpec) this.f38363a.get(str);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.AbstractC2041a, com.facebook.react.P
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        n.g(reactApplicationContext, "reactContext");
        int i10 = 1;
        return AbstractC1199u.o(new ReactDrawerLayoutManager(), new ReactHorizontalScrollViewManager(null, i10, 0 == true ? 1 : 0), new ReactHorizontalScrollContainerViewManager(), new ReactProgressBarViewManager(), new ReactScrollViewManager(0 == true ? 1 : 0, i10, 0 == true ? 1 : 0), new ReactSwitchManager(), new ReactSafeAreaViewManager(), new SwipeRefreshLayoutManager(), new FrescoBasedReactTextInlineImageViewManager(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), new ReactImageManager(null, null, null, 7, null), new ReactModalHostManager(), new ReactRawTextManager(), new ReactTextInputManager(), b.m() ? new PreparedLayoutTextViewManager(0 == true ? 1 : 0, i10, 0 == true ? 1 : 0) : new ReactTextViewManager(0 == true ? 1 : 0, i10, 0 == true ? 1 : 0), new ReactViewManager(), new ReactVirtualTextViewManager(), new ReactUnimplementedViewManager());
    }

    @Override // com.facebook.react.AbstractC2041a
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        n.g(str, "name");
        n.g(reactApplicationContext, "reactContext");
        if (n.c(str, "AccessibilityInfo")) {
            return new AccessibilityInfoModule(reactApplicationContext);
        }
        if (n.c(str, "Appearance")) {
            return new AppearanceModule(reactApplicationContext, null, 2, null);
        }
        if (n.c(str, "AppState")) {
            return new AppStateModule(reactApplicationContext);
        }
        if (n.c(str, "BlobModule")) {
            return new BlobModule(reactApplicationContext);
        }
        if (n.c(str, "DevLoadingView")) {
            return new DevLoadingModule(reactApplicationContext);
        }
        if (n.c(str, FileReaderModule.INSTANCE.a())) {
            return new FileReaderModule(reactApplicationContext);
        }
        if (n.c(str, "Clipboard")) {
            return new ClipboardModule(reactApplicationContext);
        }
        if (n.c(str, "DialogManagerAndroid")) {
            return new DialogModule(reactApplicationContext);
        }
        if (n.c(str, FrescoModule.NAME)) {
            return new FrescoModule(reactApplicationContext, true, (C2582u) null);
        }
        if (n.c(str, "I18nManager")) {
            return new I18nManagerModule(reactApplicationContext);
        }
        if (n.c(str, "ImageLoader")) {
            return new ImageLoaderModule(reactApplicationContext);
        }
        if (n.c(str, "ImageStoreManager")) {
            return new ImageStoreManager(reactApplicationContext);
        }
        if (n.c(str, "IntentAndroid")) {
            return new IntentModule(reactApplicationContext);
        }
        if (n.c(str, "NativeAnimatedModule")) {
            if (b.c()) {
                return null;
            }
            return new NativeAnimatedModule(reactApplicationContext);
        }
        if (n.c(str, "Networking")) {
            return new NetworkingModule(reactApplicationContext);
        }
        if (n.c(str, "PermissionsAndroid")) {
            return new PermissionsModule(reactApplicationContext);
        }
        if (n.c(str, "ShareModule")) {
            return new ShareModule(reactApplicationContext);
        }
        if (n.c(str, "StatusBarManager")) {
            return new StatusBarModule(reactApplicationContext);
        }
        if (n.c(str, "SoundManager")) {
            return new SoundManagerModule(reactApplicationContext);
        }
        if (n.c(str, "ToastAndroid")) {
            return new ToastModule(reactApplicationContext);
        }
        if (n.c(str, "Vibration")) {
            return new VibrationModule(reactApplicationContext);
        }
        if (n.c(str, "WebSocketModule")) {
            return new WebSocketModule(reactApplicationContext);
        }
        if (n.c(str, "ReactDevToolsSettingsManager")) {
            return new ReactDevToolsSettingsManagerModule(reactApplicationContext);
        }
        if (n.c(str, "ReactDevToolsRuntimeSettingsModule")) {
            return new ReactDevToolsRuntimeSettingsModule(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC2041a
    public a getReactModuleInfoProvider() {
        if (!E5.a.a()) {
            return w();
        }
        try {
            Class clsB = E5.a.b("com.facebook.react.shell.MainReactPackage$$ReactModuleInfoProvider");
            Object objNewInstance = clsB != null ? clsB.newInstance() : null;
            a aVar = objNewInstance instanceof a ? (a) objNewInstance : null;
            return aVar == null ? w() : aVar;
        } catch (ClassNotFoundException unused) {
            return w();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("No ReactModuleInfoProvider for MainReactPackage$$ReactModuleInfoProvider", e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("No ReactModuleInfoProvider for MainReactPackage$$ReactModuleInfoProvider", e11);
        }
    }

    @Override // com.facebook.react.AbstractC2041a
    public List getViewManagers(ReactApplicationContext reactApplicationContext) {
        n.g(reactApplicationContext, "reactContext");
        return AbstractC1199u.U0(this.f38363a.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map x(Map map) {
        return map;
    }
}
