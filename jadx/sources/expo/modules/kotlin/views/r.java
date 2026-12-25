package expo.modules.kotlin.views;

import Na.AbstractC1199u;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.CodedException;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f35051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f35052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f35053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f35054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f35055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Function1 f35056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f35057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f35058i;

    public r(String str, Function2 function2, Class cls, Map map, Function1 function1, b bVar, q qVar, Function1 function3, List list) {
        p026bb.n.g(function2, "viewFactory");
        p026bb.n.g(cls, "viewType");
        p026bb.n.g(map, "props");
        p026bb.n.g(list, "asyncFunctions");
        this.f35050a = str;
        this.f35051b = function2;
        this.f35052c = cls;
        this.f35053d = map;
        this.f35054e = function1;
        this.f35055f = bVar;
        this.f35056g = function3;
        this.f35057h = list;
        this.f35058i = AbstractC1199u.U0(map.keySet());
    }

    public final View a(Context context, L9.c cVar) {
        p026bb.n.g(context, "context");
        p026bb.n.g(cVar, "appContext");
        return (View) this.f35051b.w(context, cVar);
    }

    public final List b() {
        return this.f35057h;
    }

    public final b c() {
        return this.f35055f;
    }

    public final String d() {
        return this.f35050a;
    }

    public final Function1 e() {
        return this.f35054e;
    }

    public final Function1 f() {
        return this.f35056g;
    }

    public final Map g() {
        return this.f35053d;
    }

    public final List h() {
        return this.f35058i;
    }

    public final q i() {
        return null;
    }

    public final s j() {
        return ViewGroup.class.isAssignableFrom(this.f35052c) ? s.GROUP : s.SIMPLE;
    }

    public final Class k() {
        return this.f35052c;
    }

    public final void l(View view, CodedException codedException) {
        NativeModulesProxy nativeModulesProxyA;
        Q9.d dVarP;
        p026bb.n.g(view, "view");
        p026bb.n.g(codedException, "exception");
        Context context = view.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null || (nativeModulesProxyA = L9.u.a(reactContext)) == null || (dVarP = nativeModulesProxyA.getKotlinInteropModuleRegistry().f().p()) == null) {
            return;
        }
        dVarP.r(codedException);
    }
}
