package expo.modules.adapters.react;

import L9.e;
import L9.n;
import L9.r;
import com.facebook.react.P;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.ExpoBridgeModule;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p067e9.d;

/* JADX INFO: loaded from: classes2.dex */
public class a implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f34796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected r f34797b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NativeModulesProxy f34799d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ReactAdapterPackage f34798c = new ReactAdapterPackage();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f34800e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FabricComponentsRegistry f34801f = null;

    public a(List list) {
        this.f34796a = new b(list, null);
    }

    private synchronized NativeModulesProxy b(ReactApplicationContext reactApplicationContext, p024b9.b bVar) {
        try {
            NativeModulesProxy nativeModulesProxy = this.f34799d;
            if (nativeModulesProxy != null && nativeModulesProxy.getReactContext() != reactApplicationContext) {
                c(null);
            }
            if (this.f34799d == null) {
                p024b9.b bVarB = bVar != null ? bVar : this.f34796a.b(reactApplicationContext);
                r rVar = this.f34797b;
                if (rVar != null) {
                    c(new NativeModulesProxy(reactApplicationContext, bVarB, rVar));
                } else {
                    c(new NativeModulesProxy(reactApplicationContext, bVarB));
                }
            }
            if (bVar != null && bVar != this.f34799d.getModuleRegistry()) {
                e.a().a("❌ NativeModuleProxy was configured with a different instance of the modules registry.", null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f34799d;
    }

    private void c(NativeModulesProxy nativeModulesProxy) {
        this.f34799d = nativeModulesProxy;
        if (nativeModulesProxy != null) {
            nativeModulesProxy.getKotlinInteropModuleRegistry().k(this.f34799d);
        }
    }

    protected List a(ReactApplicationContext reactApplicationContext, p024b9.b bVar, p067e9.c cVar) {
        ArrayList arrayList = new ArrayList(2);
        NativeModulesProxy nativeModulesProxyB = b(reactApplicationContext, bVar);
        if (cVar != null) {
            cVar.apply(nativeModulesProxyB.getKotlinInteropModuleRegistry().f());
        }
        arrayList.add(nativeModulesProxyB);
        arrayList.add(new ModuleRegistryReadyNotifier(bVar));
        Iterator it = ((c) bVar.b(c.class)).b().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((P) it.next()).createNativeModules(reactApplicationContext));
        }
        arrayList.add(new ExpoBridgeModule(reactApplicationContext, new WeakReference(nativeModulesProxyB)));
        return arrayList;
    }

    @Override // com.facebook.react.P
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        NativeModulesProxy nativeModulesProxyB = b(reactApplicationContext, null);
        p024b9.b moduleRegistry = nativeModulesProxyB.getModuleRegistry();
        Iterator it = this.f34798c.f(reactApplicationContext).iterator();
        while (it.hasNext()) {
            moduleRegistry.e((d) it.next());
        }
        List listA = a(reactApplicationContext, moduleRegistry, null);
        if (this.f34800e != null) {
            nativeModulesProxyB.getKotlinInteropModuleRegistry().l(this.f34800e);
        }
        return listA;
    }

    @Override // com.facebook.react.P
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList(this.f34796a.c(reactApplicationContext));
        NativeModulesProxy nativeModulesProxyB = b(reactApplicationContext, null);
        Objects.requireNonNull(nativeModulesProxyB);
        n kotlinInteropModuleRegistry = nativeModulesProxyB.getKotlinInteropModuleRegistry();
        List listD = kotlinInteropModuleRegistry.d();
        this.f34800e = kotlinInteropModuleRegistry.e(listD);
        arrayList.addAll(listD);
        this.f34801f = new FabricComponentsRegistry(listD);
        return arrayList;
    }
}
