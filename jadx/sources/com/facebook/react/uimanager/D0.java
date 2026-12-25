package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D0 f29940a = new D0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f29941b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f29942c = new HashMap();

    private static final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f29943a;

        public a(Class cls) {
            p026bb.n.g(cls, "shadowNodeClass");
            Map mapH = N0.h(cls);
            p026bb.n.f(mapH, "getNativePropSettersForShadowNodeClass(...)");
            this.f29943a = mapH;
        }

        @Override // com.facebook.react.uimanager.D0.d
        public void a(Map map) {
            p026bb.n.g(map, "props");
            for (N0.m mVar : this.f29943a.values()) {
                map.put(mVar.a(), mVar.b());
            }
        }

        @Override // com.facebook.react.uimanager.D0.e
        public void c(X x10, String str, Object obj) {
            p026bb.n.g(x10, "node");
            p026bb.n.g(str, "name");
            N0.m mVar = (N0.m) this.f29943a.get(str);
            if (mVar != null) {
                mVar.d(x10, obj);
            }
        }
    }

    private static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f29944a;

        public b(Class cls) {
            p026bb.n.g(cls, "viewManagerClass");
            Map mapI = N0.i(cls);
            p026bb.n.f(mapI, "getNativePropSettersForViewManagerClass(...)");
            this.f29944a = mapI;
        }

        @Override // com.facebook.react.uimanager.D0.d
        public void a(Map map) {
            p026bb.n.g(map, "props");
            for (N0.m mVar : this.f29944a.values()) {
                map.put(mVar.a(), mVar.b());
            }
        }

        @Override // com.facebook.react.uimanager.D0.f
        public void b(ViewManager viewManager, View view, String str, Object obj) {
            p026bb.n.g(viewManager, "manager");
            p026bb.n.g(view, "view");
            p026bb.n.g(str, "name");
            N0.m mVar = (N0.m) this.f29944a.get(str);
            if (mVar != null) {
                mVar.e(viewManager, view, obj);
            }
        }
    }

    public static final class c implements C0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewManager f29945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f29946b;

        public c(ViewManager viewManager) {
            p026bb.n.g(viewManager, "manager");
            this.f29945a = viewManager;
            this.f29946b = D0.f29940a.d(viewManager.getClass());
        }

        @Override // com.facebook.react.uimanager.C0
        public void a(View view, String str, Object obj) {
            p026bb.n.g(view, "view");
            p026bb.n.g(str, "propName");
            this.f29946b.b(this.f29945a, view, str, obj);
        }

        @Override // com.facebook.react.uimanager.C0
        public void b(View view, String str, ReadableArray readableArray) {
            p026bb.n.g(view, "view");
            p026bb.n.g(str, "commandName");
            p026bb.n.g(readableArray, "args");
        }
    }

    public interface d {
        void a(Map map);
    }

    public interface e extends d {
        void c(X x10, String str, Object obj);
    }

    public interface f extends d {
        void b(ViewManager viewManager, View view, String str, Object obj);
    }

    private D0() {
    }

    public static final void b() {
        N0.b();
        f29941b.clear();
        f29942c.clear();
    }

    private final Object c(Class cls) {
        String name = cls.getName();
        try {
            return Class.forName(name + "$$PropsSetter").newInstance();
        } catch (ClassNotFoundException unused) {
            p146k4.a.I("ViewManagerPropertyUpdater", "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f d(Class cls) {
        Map map = f29941b;
        f bVar = (f) map.get(cls);
        if (bVar == null) {
            bVar = (f) c(cls);
            if (bVar == null) {
                bVar = new b(cls);
            }
            map.put(cls, bVar);
        }
        return bVar;
    }

    private final e e(Class cls) {
        Map map = f29942c;
        e aVar = (e) map.get(cls);
        if (aVar == null) {
            aVar = (e) c(cls);
            if (aVar == null) {
                p026bb.n.e(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Nothing>");
                aVar = new a(cls);
            }
            map.put(cls, aVar);
        }
        return aVar;
    }

    public static final Map f(Class cls, Class cls2) {
        p026bb.n.g(cls, "viewManagerTopClass");
        HashMap map = new HashMap();
        D0 d10 = f29940a;
        d10.d(cls).a(map);
        if (cls2 != null) {
            d10.e(cls2).a(map);
        }
        return map;
    }

    public static final void g(X x10, Z z10) {
        p026bb.n.g(x10, "node");
        p026bb.n.g(z10, "props");
        e eVarE = f29940a.e(x10.getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = z10.d().getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            eVarE.c(x10, next.getKey(), next.getValue());
        }
    }
}
