package R8;

import Na.AbstractC1199u;
import android.app.Application;
import android.content.Context;
import com.facebook.react.InterfaceC2147z;
import com.facebook.react.O;
import com.facebook.react.V;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.devsupport.S;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f15564f = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InterfaceC2147z a(Context context, O o10) {
            p026bb.n.g(context, "context");
            p026bb.n.g(o10, "reactNativeHost");
            return e.a(context, o10);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Application application, O o10) {
        super(application, o10);
        p026bb.n.g(application, "application");
        p026bb.n.g(o10, "host");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object x(p067e9.j jVar) {
        return jVar.e();
    }

    @Override // com.facebook.react.O
    public boolean d() {
        return p().d();
    }

    @Override // com.facebook.react.O
    public E5.i e() {
        E5.i iVarE = p().e();
        p026bb.n.f(iVarE, "getSurfaceDelegateFactory(...)");
        return iVarE;
    }

    @Override // com.facebook.react.O
    protected S getDevSupportManagerFactory() {
        S s10 = (S) p294uc.l.C(p294uc.l.K(AbstractC1199u.Z(s()), new Function1() { // from class: R8.n
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                android.support.v4.media.session.b.a(obj);
                return o.x(null);
            }
        }));
        return s10 == null ? (S) v("getDevSupportManagerFactory") : s10;
    }

    @Override // com.facebook.react.defaults.d, com.facebook.react.O
    protected V.a getReactPackageTurboModuleManagerDelegateBuilder() {
        return (V.a) v("getReactPackageTurboModuleManagerDelegateBuilder");
    }

    @Override // com.facebook.react.O
    protected M5.i getRedBoxHandler() {
        android.support.v4.media.session.b.a(v("getRedBoxHandler"));
        return null;
    }

    @Override // com.facebook.react.defaults.d, com.facebook.react.O
    protected UIManagerProvider getUIManagerProvider() {
        return (UIManagerProvider) v("getUIManagerProvider");
    }
}
