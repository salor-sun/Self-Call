package L9;

import Ma.D;
import Na.AbstractC1199u;
import Na.O;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.views.GroupViewManagerWrapper;
import expo.modules.kotlin.views.SimpleViewManagerWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f8616a;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8617a;

        static {
            int[] iArr = new int[expo.modules.kotlin.views.s.values().length];
            try {
                iArr[expo.modules.kotlin.views.s.SIMPLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[expo.modules.kotlin.views.s.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8617a = iArr;
        }
    }

    public n(r rVar, p024b9.b bVar, WeakReference weakReference) {
        p026bb.n.g(rVar, "modulesProvider");
        p026bb.n.g(bVar, "legacyModuleRegistry");
        p026bb.n.g(weakReference, "reactContext");
        this.f8616a = new c(rVar, bVar, weakReference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q g() {
        return this.f8616a.r().h();
    }

    public final void b(String str, String str2, ReadableArray readableArray, s sVar) {
        p026bb.n.g(str, "moduleName");
        p026bb.n.g(str2, "method");
        p026bb.n.g(readableArray, "arguments");
        p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            p pVarS = g().s(str);
            if (pVarS != null) {
                Object[] array = readableArray.toArrayList().toArray();
                p026bb.n.f(array, "toArray(...)");
                pVarS.d(str2, array, sVar);
            } else {
                throw new IllegalArgumentException(("Trying to call '" + str2 + "' on the non-existing module '" + str + "'").toString());
            }
        } catch (CodedException e10) {
            sVar.h(e10);
        } catch (Throwable th) {
            sVar.h(new UnexpectedException(th));
        }
    }

    public final void c() {
        this.f8616a.E();
    }

    public final List d() {
        BaseViewManager simpleViewManagerWrapper;
        p018b3.a.c("[ExpoModulesCore] KotlinInteropModuleRegistry.exportViewManagers");
        try {
            q<p> qVarG = g();
            ArrayList arrayList = new ArrayList();
            for (p pVar : qVarG) {
                Map mapH = pVar.e().h();
                ArrayList arrayList2 = new ArrayList(mapH.size());
                for (Map.Entry entry : mapH.entrySet()) {
                    String str = (String) entry.getKey();
                    expo.modules.kotlin.views.r rVar = (expo.modules.kotlin.views.r) entry.getValue();
                    expo.modules.kotlin.views.t tVar = new expo.modules.kotlin.views.t(pVar, rVar, p026bb.n.c(str, "DEFAULT_MODULE_VIEW") ? pVar.h() : null);
                    int i10 = a.f8617a[rVar.j().ordinal()];
                    if (i10 == 1) {
                        simpleViewManagerWrapper = new SimpleViewManagerWrapper(tVar);
                    } else {
                        if (i10 != 2) {
                            throw new Ma.n();
                        }
                        simpleViewManagerWrapper = new GroupViewManagerWrapper(tVar);
                    }
                    arrayList2.add(simpleViewManagerWrapper);
                }
                AbstractC1199u.B(arrayList, arrayList2);
            }
            p018b3.a.f();
            return arrayList;
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }

    public final List e(List list) {
        p026bb.n.g(list, "viewManagers");
        p018b3.a.c("[ExpoModulesCore] KotlinInteropModuleRegistry.extractViewManagersDelegateHolders");
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof expo.modules.kotlin.views.v) {
                    arrayList.add(obj);
                }
            }
            p018b3.a.f();
            return arrayList;
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }

    public final c f() {
        return this.f8616a;
    }

    public final boolean h(String str) {
        p026bb.n.g(str, "name");
        return g().z(str);
    }

    public final void i() {
        this.f8616a.B();
    }

    public final void j() {
        this.f8616a.F();
        e.a().c("✅ KotlinInteropModuleRegistry was destroyed");
    }

    public final void k(NativeModulesProxy nativeModulesProxy) {
        p026bb.n.g(nativeModulesProxy, "proxyModule");
        this.f8616a.L(new WeakReference(nativeModulesProxy));
    }

    public final void l(List list) {
        p026bb.n.g(list, "viewWrapperHolders");
        p018b3.a.c("[ExpoModulesCore] KotlinInteropModuleRegistry.updateModuleHoldersInViewManagers");
        try {
            ArrayList<expo.modules.kotlin.views.t> arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((expo.modules.kotlin.views.v) it.next()).getViewWrapperDelegate());
            }
            for (expo.modules.kotlin.views.t tVar : arrayList) {
                p pVarS = g().s(tVar.c().h());
                if (pVarS == null) {
                    throw new IllegalArgumentException(("Cannot update the module holder for " + tVar.c().h() + ".").toString());
                }
                tVar.i(pVarS);
            }
            D d10 = D.f10906a;
            p018b3.a.f();
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }

    public final Map m() {
        p018b3.a.c("[ExpoModulesCore] KotlinInteropModuleRegistry.viewManagersMetadata");
        try {
            q<p> qVarG = g();
            ArrayList arrayList = new ArrayList();
            for (p pVar : qVarG) {
                Map mapH = pVar.e().h();
                ArrayList arrayList2 = new ArrayList(mapH.size());
                for (Map.Entry entry : mapH.entrySet()) {
                    String str = (String) entry.getKey();
                    expo.modules.kotlin.views.r rVar = (expo.modules.kotlin.views.r) entry.getValue();
                    arrayList2.add(Ma.v.a(p026bb.n.c(str, "DEFAULT_MODULE_VIEW") ? pVar.h() : pVar.h() + "_" + str, O.f(Ma.v.a("propsNames", rVar.h()))));
                }
                AbstractC1199u.B(arrayList, arrayList2);
            }
            return O.r(arrayList);
        } finally {
            p018b3.a.f();
        }
    }
}
