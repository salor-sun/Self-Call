package R8;

import android.content.Context;
import com.facebook.react.A;
import com.facebook.react.InterfaceC2147z;
import com.facebook.react.O;
import com.facebook.react.V;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.BindingsInstaller;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p106h6.InterfaceC2485f;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f15483a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static InterfaceC2147z f15484b;

    public static final class b implements A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ O f15490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15491b;

        b(O o10, boolean z10) {
            this.f15490a = o10;
            this.f15491b = z10;
        }

        @Override // com.facebook.react.A
        public void a(ReactContext reactContext) {
            p026bb.n.g(reactContext, "context");
            Iterator it = ((o) this.f15490a).s().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        }
    }

    private e() {
    }

    public static final InterfaceC2147z a(Context context, O o10) {
        p026bb.n.g(context, "context");
        p026bb.n.g(o10, "reactNativeHost");
        if (!(o10 instanceof o)) {
            throw new IllegalArgumentException("You can call createFromReactNativeHost only with instances of ReactNativeHostWrapper");
        }
        if (f15484b == null) {
            o oVar = (o) o10;
            boolean zF = oVar.f();
            a aVar = new a(new WeakReference(context), oVar, null, null, 12, null);
            ComponentFactory componentFactory = new ComponentFactory();
            DefaultComponentsRegistry.register(componentFactory);
            Iterator it = oVar.s().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
            ReactHostImpl reactHostImpl = new ReactHostImpl(context, aVar, componentFactory, true, zF);
            Iterator it2 = oVar.s().iterator();
            if (it2.hasNext()) {
                android.support.v4.media.session.b.a(it2.next());
                reactHostImpl.getDevSupportManager();
                throw null;
            }
            reactHostImpl.c0(new b(o10, zF));
            f15484b = reactHostImpl;
        }
        InterfaceC2147z interfaceC2147z = f15484b;
        p026bb.n.e(interfaceC2147z, "null cannot be cast to non-null type com.facebook.react.ReactHost");
        return interfaceC2147z;
    }

    private static final class a implements InterfaceC2485f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f15485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o f15486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final BindingsInstaller f15487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final V.a f15488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private JSBundleLoader f15489e;

        public a(WeakReference weakReference, o oVar, BindingsInstaller bindingsInstaller, V.a aVar) {
            p026bb.n.g(weakReference, "weakContext");
            p026bb.n.g(oVar, "reactNativeHostWrapper");
            p026bb.n.g(aVar, "turboModuleManagerDelegateBuilder");
            this.f15485a = weakReference;
            this.f15486b = oVar;
            this.f15487c = bindingsInstaller;
            this.f15488d = aVar;
        }

        @Override // p106h6.InterfaceC2485f
        /* JADX INFO: renamed from: a */
        public JSRuntimeFactory getJsRuntimeFactory() {
            return new HermesInstance();
        }

        @Override // p106h6.InterfaceC2485f
        /* JADX INFO: renamed from: b */
        public JSBundleLoader getJsBundleLoader() {
            JSBundleLoader jSBundleLoader = this.f15489e;
            if (jSBundleLoader != null) {
                return jSBundleLoader;
            }
            Context context = (Context) this.f15485a.get();
            if (context == null) {
                throw new IllegalStateException("Unable to get concrete Context");
            }
            String jSBundleFile = this.f15486b.getJSBundleFile();
            if (jSBundleFile != null) {
                return p308vc.q.N(jSBundleFile, "assets://", false, 2, null) ? JSBundleLoader.INSTANCE.createAssetLoader(context, jSBundleFile, true) : JSBundleLoader.INSTANCE.createFileLoader(jSBundleFile);
            }
            String bundleAssetName = this.f15486b.getBundleAssetName();
            return JSBundleLoader.INSTANCE.createAssetLoader(context, "assets://" + bundleAssetName, true);
        }

        @Override // p106h6.InterfaceC2485f
        /* JADX INFO: renamed from: c */
        public String getJsMainModulePath() {
            return this.f15486b.getJSMainModuleName();
        }

        @Override // p106h6.InterfaceC2485f
        /* JADX INFO: renamed from: d */
        public List getReactPackages() {
            return this.f15486b.getPackages();
        }

        @Override // p106h6.InterfaceC2485f
        public void e(Exception exc) throws Exception {
            p026bb.n.g(exc, "error");
            List listS = this.f15486b.s();
            if (listS.isEmpty()) {
                throw exc;
            }
            this.f15486b.f();
            Iterator it = listS.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        }

        @Override // p106h6.InterfaceC2485f
        /* JADX INFO: renamed from: f */
        public V.a getTurboModuleManagerDelegateBuilder() {
            return this.f15488d;
        }

        @Override // p106h6.InterfaceC2485f
        public BindingsInstaller getBindingsInstaller() {
            return this.f15487c;
        }

        public /* synthetic */ a(WeakReference weakReference, o oVar, BindingsInstaller bindingsInstaller, V.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(weakReference, oVar, (i10 & 4) != 0 ? null : bindingsInstaller, (i10 & 8) != 0 ? new DefaultTurboModuleManagerDelegate.a() : aVar);
        }
    }
}
