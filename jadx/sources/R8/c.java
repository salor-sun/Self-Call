package R8;

import Na.AbstractC1199u;
import android.util.Log;
import com.facebook.react.P;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f15478b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lazy f15479c = Ma.j.b(new p012ab.a() { // from class: R8.b
        @Override // p012ab.a
        public final Object invoke() {
            return c.c();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final expo.modules.adapters.react.a f15480a = new expo.modules.adapters.react.a(f15478b.a());

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List a() {
            return (List) c.f15479c.getValue();
        }

        private a() {
        }
    }

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            p024b9.a aVar = p024b9.a.f27294a;
            return Pa.a.d(Integer.valueOf(aVar.a(E.b(((p067e9.g) obj2).getClass()).z())), Integer.valueOf(aVar.a(E.b(((p067e9.g) obj).getClass()).z())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c() {
        try {
            Object objInvoke = d.class.getMethod("getPackageList", null).invoke(null, null);
            p026bb.n.e(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<expo.modules.core.interfaces.Package>");
            return AbstractC1199u.N0((List) objInvoke, new b());
        } catch (Exception e10) {
            Log.e("ExpoModulesPackage", "Couldn't get expo package list.", e10);
            return AbstractC1199u.l();
        }
    }

    @Override // com.facebook.react.P
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        List listCreateNativeModules = this.f15480a.createNativeModules(reactApplicationContext);
        p026bb.n.f(listCreateNativeModules, "createNativeModules(...)");
        return listCreateNativeModules;
    }

    @Override // com.facebook.react.P
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        p026bb.n.g(reactApplicationContext, "reactContext");
        List listCreateViewManagers = this.f15480a.createViewManagers(reactApplicationContext);
        p026bb.n.f(listCreateViewManagers, "createViewManagers(...)");
        return listCreateViewManagers;
    }
}
