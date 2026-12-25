package p297v1;

import Na.AbstractC1199u;
import Na.O;
import Na.X;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.i;
import androidx.fragment.app.q;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f44535a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0604c f44536b = C0604c.f44548d;

    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    public interface b {
    }

    /* JADX INFO: renamed from: v1.c$c, reason: collision with other inner class name */
    public static final class C0604c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f44547c = new a(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0604c f44548d = new C0604c(X.d(), null, O.i());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f44549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f44550b;

        /* JADX INFO: renamed from: v1.c$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public C0604c(Set set, b bVar, Map map) {
            n.g(set, "flags");
            n.g(map, "allowedViolations");
            this.f44549a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f44550b = linkedHashMap;
        }

        public final Set a() {
            return this.f44549a;
        }

        public final b b() {
            return null;
        }

        public final Map c() {
            return this.f44550b;
        }
    }

    private c() {
    }

    private final C0604c b(i iVar) {
        while (iVar != null) {
            if (iVar.o0()) {
                q qVarV = iVar.V();
                n.f(qVarV, "declaringFragment.parentFragmentManager");
                if (qVarV.A0() != null) {
                    C0604c c0604cA0 = qVarV.A0();
                    n.d(c0604cA0);
                    return c0604cA0;
                }
            }
            iVar = iVar.U();
        }
        return f44536b;
    }

    private final void c(C0604c c0604c, final g gVar) {
        i iVarA = gVar.a();
        final String name = iVarA.getClass().getName();
        if (c0604c.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, gVar);
        }
        c0604c.b();
        if (c0604c.a().contains(a.PENALTY_DEATH)) {
            k(iVarA, new Runnable() { // from class: v1.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.d(name, gVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, g gVar) {
        n.g(gVar, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, gVar);
        throw gVar;
    }

    private final void e(g gVar) {
        if (q.H0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + gVar.a().getClass().getName(), gVar);
        }
    }

    public static final void f(i iVar, String str) {
        n.g(iVar, "fragment");
        n.g(str, "previousFragmentId");
        p297v1.a aVar = new p297v1.a(iVar, str);
        c cVar = f44535a;
        cVar.e(aVar);
        C0604c c0604cB = cVar.b(iVar);
        if (c0604cB.a().contains(a.DETECT_FRAGMENT_REUSE) && cVar.l(c0604cB, iVar.getClass(), aVar.getClass())) {
            cVar.c(c0604cB, aVar);
        }
    }

    public static final void g(i iVar, ViewGroup viewGroup) {
        n.g(iVar, "fragment");
        d dVar = new d(iVar, viewGroup);
        c cVar = f44535a;
        cVar.e(dVar);
        C0604c c0604cB = cVar.b(iVar);
        if (c0604cB.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && cVar.l(c0604cB, iVar.getClass(), dVar.getClass())) {
            cVar.c(c0604cB, dVar);
        }
    }

    public static final void h(i iVar) {
        n.g(iVar, "fragment");
        e eVar = new e(iVar);
        c cVar = f44535a;
        cVar.e(eVar);
        C0604c c0604cB = cVar.b(iVar);
        if (c0604cB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.l(c0604cB, iVar.getClass(), eVar.getClass())) {
            cVar.c(c0604cB, eVar);
        }
    }

    public static final void i(i iVar, ViewGroup viewGroup) {
        n.g(iVar, "fragment");
        n.g(viewGroup, "container");
        h hVar = new h(iVar, viewGroup);
        c cVar = f44535a;
        cVar.e(hVar);
        C0604c c0604cB = cVar.b(iVar);
        if (c0604cB.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && cVar.l(c0604cB, iVar.getClass(), hVar.getClass())) {
            cVar.c(c0604cB, hVar);
        }
    }

    public static final void j(i iVar, i iVar2, int i10) {
        n.g(iVar, "fragment");
        n.g(iVar2, "expectedParentFragment");
        i iVar3 = new i(iVar, iVar2, i10);
        c cVar = f44535a;
        cVar.e(iVar3);
        C0604c c0604cB = cVar.b(iVar);
        if (c0604cB.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && cVar.l(c0604cB, iVar.getClass(), iVar3.getClass())) {
            cVar.c(c0604cB, iVar3);
        }
    }

    private final void k(i iVar, Runnable runnable) {
        if (!iVar.o0()) {
            runnable.run();
            return;
        }
        Handler handlerR = iVar.V().u0().r();
        n.f(handlerR, "fragment.parentFragmentManager.host.handler");
        if (n.c(handlerR.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerR.post(runnable);
        }
    }

    private final boolean l(C0604c c0604c, Class cls, Class cls2) {
        Set set = (Set) c0604c.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (n.c(cls2.getSuperclass(), g.class) || !AbstractC1199u.b0(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
