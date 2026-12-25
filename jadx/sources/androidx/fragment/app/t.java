package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.S;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class t extends S {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final T.c f24091i = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f24095e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f24092b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f24093c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap f24094d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24096f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24097g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24098h = false;

    class a implements T.c {
        a() {
        }

        @Override // androidx.lifecycle.T.c
        public S c(Class cls) {
            return new t(true);
        }
    }

    t(boolean z10) {
        this.f24095e = z10;
    }

    private void h(String str) {
        t tVar = (t) this.f24093c.get(str);
        if (tVar != null) {
            tVar.d();
            this.f24093c.remove(str);
        }
        U u10 = (U) this.f24094d.get(str);
        if (u10 != null) {
            u10.a();
            this.f24094d.remove(str);
        }
    }

    static t k(U u10) {
        return (t) new T(u10, f24091i).b(t.class);
    }

    @Override // androidx.lifecycle.S
    protected void d() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f24096f = true;
    }

    void e(i iVar) {
        if (this.f24098h) {
            if (q.H0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f24092b.containsKey(iVar.f23963v)) {
                return;
            }
            this.f24092b.put(iVar.f23963v, iVar);
            if (q.H0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + iVar);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f24092b.equals(tVar.f24092b) && this.f24093c.equals(tVar.f24093c) && this.f24094d.equals(tVar.f24094d)) {
                return true;
            }
        }
        return false;
    }

    void f(i iVar) {
        if (q.H0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + iVar);
        }
        h(iVar.f23963v);
    }

    void g(String str) {
        if (q.H0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        h(str);
    }

    public int hashCode() {
        return (((this.f24092b.hashCode() * 31) + this.f24093c.hashCode()) * 31) + this.f24094d.hashCode();
    }

    i i(String str) {
        return (i) this.f24092b.get(str);
    }

    t j(i iVar) {
        t tVar = (t) this.f24093c.get(iVar.f23963v);
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this.f24095e);
        this.f24093c.put(iVar.f23963v, tVar2);
        return tVar2;
    }

    Collection l() {
        return new ArrayList(this.f24092b.values());
    }

    U m(i iVar) {
        U u10 = (U) this.f24094d.get(iVar.f23963v);
        if (u10 != null) {
            return u10;
        }
        U u11 = new U();
        this.f24094d.put(iVar.f23963v, u11);
        return u11;
    }

    boolean n() {
        return this.f24096f;
    }

    void o(i iVar) {
        if (this.f24098h) {
            if (q.H0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f24092b.remove(iVar.f23963v) == null || !q.H0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + iVar);
        }
    }

    void p(boolean z10) {
        this.f24098h = z10;
    }

    boolean q(i iVar) {
        if (this.f24092b.containsKey(iVar.f23963v)) {
            return this.f24095e ? this.f24096f : !this.f24097g;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f24092b.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f24093c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f24094d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
