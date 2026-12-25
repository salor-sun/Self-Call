package com.facebook.react.uimanager;

import Na.AbstractC1199u;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class K0 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f29985q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final L0 f29986r;

    public K0(L0 l10) {
        p026bb.n.g(l10, "viewManagerResolver");
        this.f29985q = new LinkedHashMap();
        this.f29986r = l10;
    }

    private final ViewManager h(String str) {
        L0 l10 = this.f29986r;
        ViewManager viewManagerB = l10 != null ? l10.b(str) : null;
        if (viewManagerB != null) {
            this.f29985q.put(str, viewManagerB);
        }
        return viewManagerB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(p012ab.a aVar) {
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D l(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).invalidate();
        }
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D n(List list, int i10) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).onSurfaceStopped(i10);
        }
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(p012ab.a aVar) {
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D p(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).trimMemory();
        }
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(p012ab.a aVar) {
        aVar.invoke();
    }

    public final synchronized ViewManager g(String str) {
        try {
            p026bb.n.g(str, "className");
            ViewManager viewManager = (ViewManager) this.f29985q.get(str);
            if (viewManager != null) {
                return viewManager;
            }
            String str2 = "RCT" + str;
            ViewManager viewManager2 = (ViewManager) this.f29985q.get(str2);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.f29986r == null) {
                throw new C2125u("No ViewManager found for class " + str);
            }
            ViewManager viewManagerH = h(str);
            if (viewManagerH != null) {
                return viewManagerH;
            }
            ViewManager viewManagerH2 = h(str2);
            if (viewManagerH2 != null) {
                return viewManagerH2;
            }
            throw new C2125u("Can't find ViewManager '" + str + "' nor '" + str2 + "' in ViewManagerRegistry, existing names are: " + this.f29986r.a());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ViewManager i(String str) {
        p026bb.n.g(str, "className");
        ViewManager viewManager = (ViewManager) this.f29985q.get(str);
        if (viewManager != null) {
            return viewManager;
        }
        return this.f29986r != null ? h(str) : null;
    }

    public final void j() {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f29985q.values());
        }
        final p012ab.a aVar = new p012ab.a() { // from class: com.facebook.react.uimanager.E0
            @Override // p012ab.a
            public final Object invoke() {
                return K0.l(arrayList);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            aVar.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.F0
                @Override // java.lang.Runnable
                public final void run() {
                    K0.k(aVar);
                }
            });
        }
    }

    public final void m(final int i10) {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f29985q.values());
        }
        final p012ab.a aVar = new p012ab.a() { // from class: com.facebook.react.uimanager.I0
            @Override // p012ab.a
            public final Object invoke() {
                return K0.n(arrayList, i10);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            aVar.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.J0
                @Override // java.lang.Runnable
                public final void run() {
                    K0.o(aVar);
                }
            });
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        p026bb.n.g(configuration, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(40);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f29985q.values());
        }
        final p012ab.a aVar = new p012ab.a() { // from class: com.facebook.react.uimanager.G0
            @Override // p012ab.a
            public final Object invoke() {
                return K0.p(arrayList);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            aVar.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.H0
                @Override // java.lang.Runnable
                public final void run() {
                    K0.q(aVar);
                }
            });
        }
    }

    public K0(List list) {
        p026bb.n.g(list, "viewManagerList");
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((ViewManager) obj).getName(), obj);
        }
        this.f29985q = Na.O.w(linkedHashMap);
        this.f29986r = null;
    }
}
