package Y2;

import Ma.D;
import Ma.v;
import Na.O;
import W2.f;
import W2.i;
import W2.j;
import android.os.Bundle;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1807o;
import androidx.lifecycle.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f18854i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f18855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p012ab.a f18856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f18857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f18858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bundle f18860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18862h;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(i iVar, p012ab.a aVar) {
        n.g(iVar, "owner");
        n.g(aVar, "onAttach");
        this.f18855a = iVar;
        this.f18856b = aVar;
        this.f18857c = new c();
        this.f18858d = new LinkedHashMap();
        this.f18862h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, r rVar, AbstractC1803k.a aVar) {
        n.g(rVar, "<unused var>");
        n.g(aVar, "event");
        if (aVar == AbstractC1803k.a.ON_START) {
            bVar.f18862h = true;
        } else if (aVar == AbstractC1803k.a.ON_STOP) {
            bVar.f18862h = false;
        }
    }

    public final Bundle c(String str) {
        n.g(str, "key");
        if (!this.f18861g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f18860f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = W2.c.a(bundle);
        Bundle bundleC = W2.c.b(bundleA, str) ? W2.c.c(bundleA, str) : null;
        j.e(j.a(bundle), str);
        if (W2.c.f(W2.c.a(bundle))) {
            this.f18860f = null;
        }
        return bundleC;
    }

    public final f.b d(String str) {
        f.b bVar;
        n.g(str, "key");
        synchronized (this.f18857c) {
            Iterator it = this.f18858d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                f.b bVar2 = (f.b) entry.getValue();
                if (n.c(str2, str)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final boolean e() {
        return this.f18862h;
    }

    public final void f() {
        if (this.f18855a.y().b() != AbstractC1803k.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f18859e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f18856b.invoke();
        this.f18855a.y().a(new InterfaceC1807o() { // from class: Y2.a
            @Override // androidx.lifecycle.InterfaceC1807o
            public final void j(r rVar, AbstractC1803k.a aVar) {
                b.g(this.f18853q, rVar, aVar);
            }
        });
        this.f18859e = true;
    }

    public final void h(Bundle bundle) {
        if (!this.f18859e) {
            f();
        }
        if (this.f18855a.y().b().f(AbstractC1803k.b.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.f18855a.y().b()).toString());
        }
        if (this.f18861g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleC = null;
        if (bundle != null) {
            Bundle bundleA = W2.c.a(bundle);
            if (W2.c.b(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleC = W2.c.c(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f18860f = bundleC;
        this.f18861g = true;
    }

    public final void i(Bundle bundle) {
        Pair[] pairArr;
        n.g(bundle, "outBundle");
        Map mapI = O.i();
        if (mapI.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(v.a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = p016b1.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleA2 = j.a(bundleA);
        Bundle bundle2 = this.f18860f;
        if (bundle2 != null) {
            j.b(bundleA2, bundle2);
        }
        synchronized (this.f18857c) {
            try {
                for (Map.Entry entry2 : this.f18858d.entrySet()) {
                    j.c(bundleA2, (String) entry2.getKey(), ((f.b) entry2.getValue()).a());
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (W2.c.f(W2.c.a(bundleA))) {
            return;
        }
        j.c(j.a(bundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA);
    }

    public final void j(String str, f.b bVar) {
        n.g(str, "key");
        n.g(bVar, "provider");
        synchronized (this.f18857c) {
            if (this.f18858d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.f18858d.put(str, bVar);
            D d10 = D.f10906a;
        }
    }

    public final void k(String str) {
        n.g(str, "key");
        synchronized (this.f18857c) {
        }
    }
}
