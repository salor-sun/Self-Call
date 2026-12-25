package R8;

import Na.AbstractC1199u;
import android.app.Application;
import com.facebook.react.A;
import com.facebook.react.I;
import com.facebook.react.O;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p225q.C2856a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t extends com.facebook.react.defaults.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O f15567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f15568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2856a f15569e;

    public static final class a implements A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15571b;

        a(boolean z10) {
            this.f15571b = z10;
        }

        @Override // com.facebook.react.A
        public void a(ReactContext reactContext) {
            p026bb.n.g(reactContext, "context");
            Iterator it = t.this.s().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Application application, O o10) {
        super(application);
        p026bb.n.g(application, "application");
        p026bb.n.g(o10, "host");
        this.f15567c = o10;
        List listA = c.f15478b.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            List listA2 = ((p067e9.g) it.next()).a(application);
            p026bb.n.f(listA2, "createReactNativeHostHandlers(...)");
            AbstractC1199u.B(arrayList, listA2);
        }
        this.f15568d = arrayList;
        this.f15569e = new C2856a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(t tVar, p067e9.j jVar) {
        return jVar.a(tVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(t tVar, p067e9.j jVar) {
        return jVar.b(tVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JavaScriptExecutorFactory r(p067e9.j jVar) {
        return jVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean t(p067e9.j jVar) {
        return jVar.d();
    }

    private final void u(I i10) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = O.class.getDeclaredField("b");
        declaredField.setAccessible(true);
        declaredField.set(this.f15567c, i10);
    }

    @Override // com.facebook.react.O
    protected I createReactInstanceManager() throws IllegalAccessException, NoSuchFieldException {
        boolean zF = f();
        Iterator it = this.f15568d.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        I iCreateReactInstanceManager = super.createReactInstanceManager();
        p026bb.n.f(iCreateReactInstanceManager, "createReactInstanceManager(...)");
        Iterator it2 = this.f15568d.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.session.b.a(it2.next());
            iCreateReactInstanceManager.E();
            throw null;
        }
        iCreateReactInstanceManager.s(new a(zF));
        u(iCreateReactInstanceManager);
        return iCreateReactInstanceManager;
    }

    @Override // com.facebook.react.O
    public boolean f() {
        Boolean bool = (Boolean) p294uc.l.C(p294uc.l.K(AbstractC1199u.Z(this.f15568d), new Function1() { // from class: R8.p
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                android.support.v4.media.session.b.a(obj);
                return t.t(null);
            }
        }));
        return bool != null ? bool.booleanValue() : this.f15567c.f();
    }

    @Override // com.facebook.react.O
    public String getBundleAssetName() {
        String str = (String) p294uc.l.C(p294uc.l.K(AbstractC1199u.Z(this.f15568d), new Function1() { // from class: R8.s
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                t tVar = this.f15566q;
                android.support.v4.media.session.b.a(obj);
                return t.o(tVar, null);
            }
        }));
        return str == null ? (String) v("getBundleAssetName") : str;
    }

    @Override // com.facebook.react.O
    public String getJSBundleFile() {
        String str = (String) p294uc.l.C(p294uc.l.K(AbstractC1199u.Z(this.f15568d), new Function1() { // from class: R8.q
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                t tVar = this.f15565q;
                android.support.v4.media.session.b.a(obj);
                return t.q(tVar, null);
            }
        }));
        return str == null ? (String) v("getJSBundleFile") : str;
    }

    @Override // com.facebook.react.O
    public String getJSMainModuleName() {
        return (String) v("getJSMainModuleName");
    }

    @Override // com.facebook.react.O
    protected JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        JavaScriptExecutorFactory javaScriptExecutorFactory = (JavaScriptExecutorFactory) p294uc.l.C(p294uc.l.K(AbstractC1199u.Z(this.f15568d), new Function1() { // from class: R8.r
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                android.support.v4.media.session.b.a(obj);
                return t.r(null);
            }
        }));
        return javaScriptExecutorFactory == null ? (JavaScriptExecutorFactory) v("getJavaScriptExecutorFactory") : javaScriptExecutorFactory;
    }

    @Override // com.facebook.react.O
    public List getPackages() {
        return (List) v("getPackages");
    }

    protected final O p() {
        return this.f15567c;
    }

    public final List s() {
        return this.f15568d;
    }

    public final Object v(String str) throws NoSuchMethodException {
        p026bb.n.g(str, "name");
        Method declaredMethod = (Method) this.f15569e.get(str);
        if (declaredMethod == null) {
            declaredMethod = O.class.getDeclaredMethod(str, null);
            declaredMethod.setAccessible(true);
            this.f15569e.put(str, declaredMethod);
        }
        p026bb.n.d(declaredMethod);
        return declaredMethod.invoke(this.f15567c, null);
    }
}
