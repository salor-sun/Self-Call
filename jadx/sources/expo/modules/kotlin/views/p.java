package expo.modules.kotlin.views;

import Na.AbstractC1199u;
import Na.O;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p125ib.d f35040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p125ib.n f35041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f35042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f35043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f35044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Function1 f35045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Function1 f35046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f35047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f35048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f35049j;

    public p(p125ib.d dVar, p125ib.n nVar, a0 a0Var) {
        p026bb.n.g(dVar, "viewClass");
        p026bb.n.g(nVar, "viewType");
        this.f35040a = dVar;
        this.f35041b = nVar;
        this.f35042c = a0Var;
        this.f35043d = dVar.A();
        this.f35044e = new LinkedHashMap();
        this.f35048i = new LinkedHashMap();
        this.f35049j = new LinkedHashMap();
    }

    private final Function2 d() {
        return new Function2() { // from class: expo.modules.kotlin.views.o
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return p.e(this.f35039q, (Context) obj, (L9.c) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View e(p pVar, Context context, L9.c cVar) {
        Constructor constructor;
        p026bb.n.g(context, "context");
        p026bb.n.g(cVar, "appContext");
        Constructor constructor2 = null;
        try {
            constructor = Za.a.b(pVar.f35040a).getConstructor(Context.class, L9.c.class);
        } catch (NoSuchMethodException unused) {
            constructor = null;
        }
        if (constructor != null) {
            try {
                Object objNewInstance = constructor.newInstance(context, cVar);
                p026bb.n.d(objNewInstance);
                return (View) objNewInstance;
            } catch (Throwable th) {
                return pVar.h(context, cVar, th);
            }
        }
        try {
            constructor2 = Za.a.b(pVar.f35040a).getConstructor(Context.class);
        } catch (NoSuchMethodException unused2) {
        }
        if (constructor2 != null) {
            try {
                Object objNewInstance2 = constructor2.newInstance(context);
                p026bb.n.d(objNewInstance2);
                return (View) objNewInstance2;
            } catch (Throwable th2) {
                return pVar.h(context, cVar, th2);
            }
        }
        throw new IllegalStateException("Didn't find a correct constructor for " + pVar.f35040a);
    }

    private final View h(Context context, L9.c cVar, Throwable th) {
        Log.e("ExpoModulesCore", "Couldn't create view of type " + this.f35040a, th);
        Q9.d dVarP = cVar.p();
        if (dVarP != null) {
            CodedException unexpectedException = th instanceof CodedException ? (CodedException) th : null;
            if (unexpectedException == null) {
                unexpectedException = new UnexpectedException(th);
            }
            dVarP.r(unexpectedException);
        }
        return ViewGroup.class.isAssignableFrom(Za.a.b(this.f35040a)) ? new d(context) : new e(context);
    }

    public final void b(String... strArr) {
        p026bb.n.g(strArr, "callbacks");
        this.f35047h = new b(strArr);
    }

    public final r c() {
        Map map = this.f35048i;
        Map map2 = this.f35049j;
        LinkedHashMap linkedHashMap = new LinkedHashMap(O.e(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((U9.b) entry.getValue()).a());
        }
        Map mapO = O.o(map, linkedHashMap);
        Iterator it = mapO.entrySet().iterator();
        while (it.hasNext()) {
            U9.g gVar = (U9.g) ((Map.Entry) it.next()).getValue();
            gVar.n(U9.m.MAIN);
            gVar.l(this.f35041b);
            gVar.k(true);
        }
        return new r(this.f35043d, d(), Za.a.b(this.f35040a), this.f35044e, this.f35045f, this.f35047h, null, this.f35046g, AbstractC1199u.U0(mapO.values()));
    }

    public final Map f() {
        return this.f35048i;
    }

    public final Map g() {
        return this.f35044e;
    }

    public final void i(Function1 function1) {
        this.f35045f = function1;
    }

    public final void j(Function1 function1) {
        this.f35046g = function1;
    }
}
