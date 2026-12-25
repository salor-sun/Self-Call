package com.th3rdwave.safeareacontext;

import Ma.D;
import Ma.v;
import Na.O;
import android.view.View;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.M0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.reanimated.BuildConfig;
import java.util.Map;
import kotlin.Metadata;
import p026bb.AbstractC1954l;

/* JADX INFO: loaded from: classes2.dex */
@T5.a(name = SafeAreaProviderManager.REACT_CLASS)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\b\u001a\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00000\u00000\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00110\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R0\u0010\u0019\u001a\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00000\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaProviderManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/th3rdwave/safeareacontext/f;", "", "<init>", "()V", "Lv6/m;", "kotlin.jvm.PlatformType", "getDelegate", "()Lv6/m;", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/m0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/m0;)Lcom/th3rdwave/safeareacontext/f;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "reactContext", "view", "LMa/D;", "addEventEmitters", "(Lcom/facebook/react/uimanager/m0;Lcom/th3rdwave/safeareacontext/f;)V", "mDelegate", "Lv6/m;", "Companion", "a", "react-native-safe-area-context_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class SafeAreaProviderManager extends ViewGroupManager<f> implements M0 {
    public static final String REACT_CLASS = "RNCSafeAreaProvider";
    private final p302v6.m mDelegate;

    /* synthetic */ class b extends AbstractC1954l implements p012ab.o {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f33850z = new b();

        b() {
            super(3, g.class, "handleOnInsetsChange", "handleOnInsetsChange(Lcom/th3rdwave/safeareacontext/SafeAreaProvider;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/Rect;)V", 1);
        }

        public final void J(f fVar, a aVar, c cVar) {
            p026bb.n.g(fVar, "p0");
            p026bb.n.g(aVar, "p1");
            p026bb.n.g(cVar, "p2");
            g.b(fVar, aVar, cVar);
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            J((f) obj, (a) obj2, (c) obj3);
            return D.f10906a;
        }
    }

    public SafeAreaProviderManager() {
        super(null, 1, null);
        this.mDelegate = new p302v6.m(this);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        return O.m(v.a("topInsetsChange", O.m(v.a("registrationName", "onInsetsChange"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC2123s
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(C2113m0 reactContext, f view) {
        p026bb.n.g(reactContext, "reactContext");
        p026bb.n.g(view, "view");
        super.addEventEmitters(reactContext, view);
        view.setOnInsetsChangeHandler(b.f33850z);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public f createViewInstance(C2113m0 context) {
        p026bb.n.g(context, "context");
        return new f(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    /* JADX INFO: renamed from: getDelegate, reason: from getter */
    public p302v6.m getMDelegate() {
        return this.mDelegate;
    }
}
