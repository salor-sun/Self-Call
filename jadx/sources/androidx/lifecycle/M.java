package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class M implements W2.f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W2.f f24201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f24203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f24204d;

    public M(W2.f fVar, final V v10) {
        p026bb.n.g(fVar, "savedStateRegistry");
        p026bb.n.g(v10, "viewModelStoreOwner");
        this.f24201a = fVar;
        this.f24204d = Ma.j.b(new p012ab.a() { // from class: androidx.lifecycle.L
            @Override // p012ab.a
            public final Object invoke() {
                return M.f(v10);
            }
        });
    }

    private final N d() {
        return (N) this.f24204d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N f(V v10) {
        return K.e(v10);
    }

    @Override // W2.f.b
    public Bundle a() {
        Pair[] pairArr;
        Map mapI = Na.O.i();
        if (mapI.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(Ma.v.a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = p016b1.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleA2 = W2.j.a(bundleA);
        Bundle bundle = this.f24203c;
        if (bundle != null) {
            W2.j.b(bundleA2, bundle);
        }
        for (Map.Entry entry2 : d().e().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle bundleA3 = ((H) entry2.getValue()).a().a();
            if (!W2.c.f(W2.c.a(bundleA3))) {
                W2.j.c(bundleA2, str, bundleA3);
            }
        }
        this.f24202b = false;
        return bundleA;
    }

    public final Bundle c(String str) {
        Pair[] pairArr;
        p026bb.n.g(str, "key");
        e();
        Bundle bundle = this.f24203c;
        if (bundle == null || !W2.c.b(W2.c.a(bundle), str)) {
            return null;
        }
        Bundle bundleD = W2.c.d(W2.c.a(bundle), str);
        if (bundleD == null) {
            Map mapI = Na.O.i();
            if (mapI.isEmpty()) {
                pairArr = new Pair[0];
            } else {
                ArrayList arrayList = new ArrayList(mapI.size());
                for (Map.Entry entry : mapI.entrySet()) {
                    arrayList.add(Ma.v.a((String) entry.getKey(), entry.getValue()));
                }
                pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            }
            bundleD = p016b1.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            W2.j.a(bundleD);
        }
        W2.j.e(W2.j.a(bundle), str);
        if (W2.c.f(W2.c.a(bundle))) {
            this.f24203c = null;
        }
        return bundleD;
    }

    public final void e() {
        Pair[] pairArr;
        if (this.f24202b) {
            return;
        }
        Bundle bundleA = this.f24201a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Map mapI = Na.O.i();
        if (mapI.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(Ma.v.a((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA2 = p016b1.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleA3 = W2.j.a(bundleA2);
        Bundle bundle = this.f24203c;
        if (bundle != null) {
            W2.j.b(bundleA3, bundle);
        }
        if (bundleA != null) {
            W2.j.b(bundleA3, bundleA);
        }
        this.f24203c = bundleA2;
        this.f24202b = true;
        d();
    }
}
