package com.facebook.react;

import Na.AbstractC1199u;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.CxxModuleWrapper;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class V extends TurboModuleManagerDelegate {
    private final List<b> moduleProviders;
    private final Map<b, Map<String, ReactModuleInfo>> packageModuleInfos;
    private final boolean shouldEnableLegacyModuleInterop;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f29150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ReactApplicationContext f29151b;

        public final V a() {
            ReactApplicationContext reactApplicationContext = this.f29151b;
            if (reactApplicationContext == null) {
                throw new IllegalArgumentException("The ReactApplicationContext must be provided to create ReactPackageTurboModuleManagerDelegate");
            }
            List list = this.f29150a;
            if (list != null) {
                return b(reactApplicationContext, list);
            }
            throw new IllegalArgumentException("A set of ReactPackages must be provided to create ReactPackageTurboModuleManagerDelegate");
        }

        protected abstract V b(ReactApplicationContext reactApplicationContext, List list);

        public final a c(List list) {
            p026bb.n.g(list, "packages");
            this.f29150a = AbstractC1199u.U0(list);
            return this;
        }

        public final a d(ReactApplicationContext reactApplicationContext) {
            this.f29151b = reactApplicationContext;
            return this;
        }
    }

    public interface b {
        NativeModule getModule(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected V(ReactApplicationContext reactApplicationContext, List list, HybridData hybridData) {
        super(hybridData);
        p026bb.n.g(reactApplicationContext, "reactApplicationContext");
        p026bb.n.g(list, "packages");
        p026bb.n.g(hybridData, "hybridData");
        this.moduleProviders = new ArrayList();
        this.packageModuleInfos = new LinkedHashMap();
        this.shouldEnableLegacyModuleInterop = Q5.i.a() && Q5.i.d();
        c(reactApplicationContext, list);
    }

    private final void c(final ReactApplicationContext reactApplicationContext, List list) {
        String name;
        ReactModuleInfo reactModuleInfo;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final P p10 = (P) it.next();
            if (p10 instanceof AbstractC2041a) {
                b bVar = new b() { // from class: com.facebook.react.T
                    @Override // com.facebook.react.V.b
                    public final NativeModule getModule(String str) {
                        return V.d(p10, reactApplicationContext, str);
                    }
                };
                this.moduleProviders.add(bVar);
                this.packageModuleInfos.put(bVar, ((AbstractC2041a) p10).getReactModuleInfoProvider().a());
            } else {
                f();
                if (f()) {
                    List<NativeModule> listCreateNativeModules = p10.createNativeModules(reactApplicationContext);
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (NativeModule nativeModule : listCreateNativeModules) {
                        Class<?> cls = nativeModule.getClass();
                        T5.a aVar = (T5.a) cls.getAnnotation(T5.a.class);
                        if (aVar == null || (name = aVar.name()) == null) {
                            name = nativeModule.getName();
                            p026bb.n.f(name, "getName(...)");
                        }
                        String str = name;
                        if (aVar != null) {
                            String name2 = cls.getName();
                            p026bb.n.f(name2, "getName(...)");
                            reactModuleInfo = new ReactModuleInfo(str, name2, aVar.canOverrideExistingModule(), true, aVar.isCxxModule(), ReactModuleInfo.f29618g.a(cls));
                        } else {
                            String name3 = cls.getName();
                            p026bb.n.f(name3, "getName(...)");
                            reactModuleInfo = new ReactModuleInfo(str, name3, nativeModule.canOverrideExistingModule(), true, CxxModuleWrapper.class.isAssignableFrom(cls), ReactModuleInfo.f29618g.a(cls));
                        }
                        linkedHashMap2.put(str, reactModuleInfo);
                        linkedHashMap.put(str, nativeModule);
                    }
                    b bVar2 = new b() { // from class: com.facebook.react.U
                        @Override // com.facebook.react.V.b
                        public final NativeModule getModule(String str2) {
                            return V.e(linkedHashMap, str2);
                        }
                    };
                    this.moduleProviders.add(bVar2);
                    this.packageModuleInfos.put(bVar2, linkedHashMap2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule d(P p10, ReactApplicationContext reactApplicationContext, String str) {
        p026bb.n.g(str, "moduleName");
        return ((AbstractC2041a) p10).getModule(str, reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NativeModule e(Map map, String str) {
        p026bb.n.g(str, "module");
        return (NativeModule) map.get(str);
    }

    private final boolean f() {
        return unstable_shouldEnableLegacyModuleInterop();
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public List<String> getEagerInitModuleNames() {
        Collection<ReactModuleInfo> collectionL;
        List listC = AbstractC1199u.c();
        Iterator<b> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            if (map == null || (collectionL = map.values()) == null) {
                collectionL = AbstractC1199u.l();
            }
            for (ReactModuleInfo reactModuleInfo : collectionL) {
                if (reactModuleInfo.d() && reactModuleInfo.f()) {
                    listC.add(reactModuleInfo.e());
                }
            }
        }
        return AbstractC1199u.a(listC);
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public NativeModule getLegacyModule(String str) {
        p026bb.n.g(str, "moduleName");
        if (!unstable_shouldEnableLegacyModuleInterop()) {
            return null;
        }
        NativeModule nativeModule = null;
        for (b bVar : this.moduleProviders) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(bVar);
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && !reactModuleInfo.d() && (nativeModule == null || reactModuleInfo.a())) {
                NativeModule module = bVar.getModule(str);
                if (module != null) {
                    nativeModule = module;
                }
            }
        }
        if (nativeModule instanceof TurboModule) {
            return null;
        }
        return nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public TurboModule getModule(String str) {
        p026bb.n.g(str, "moduleName");
        NativeModule nativeModule = null;
        for (b bVar : this.moduleProviders) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(bVar);
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.d() && (nativeModule == null || reactModuleInfo.a())) {
                NativeModule module = bVar.getModule(str);
                if (module != null) {
                    nativeModule = module;
                }
            }
        }
        if (!(nativeModule instanceof TurboModule)) {
            return null;
        }
        p026bb.n.e(nativeModule, "null cannot be cast to non-null type com.facebook.react.turbomodule.core.interfaces.TurboModule");
        return (TurboModule) nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isLegacyModuleRegistered(String str) {
        p026bb.n.g(str, "moduleName");
        Iterator<b> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && !reactModuleInfo.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isModuleRegistered(String str) {
        p026bb.n.g(str, "moduleName");
        Iterator<b> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_shouldEnableLegacyModuleInterop() {
        return this.shouldEnableLegacyModuleInterop;
    }
}
