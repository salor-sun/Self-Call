package androidx.lifecycle;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B1.a.c f24197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B1.a.c f24198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B1.a.c f24199c;

    public static final class a implements T.c {
        a() {
        }

        @Override // androidx.lifecycle.T.c
        public S a(p125ib.d dVar, B1.a aVar) {
            p026bb.n.g(dVar, "modelClass");
            p026bb.n.g(aVar, "extras");
            return new N();
        }
    }

    public static final class b implements B1.a.c {
    }

    public static final class c implements B1.a.c {
    }

    public static final class d implements B1.a.c {
    }

    static {
        B1.a.C0017a c0017a = B1.a.f1018b;
        f24197a = new b();
        f24198b = new c();
        f24199c = new d();
    }

    public static final H a(B1.a aVar) {
        p026bb.n.g(aVar, "<this>");
        W2.i iVar = (W2.i) aVar.a(f24197a);
        if (iVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        V v10 = (V) aVar.a(f24198b);
        if (v10 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f24199c);
        String str = (String) aVar.a(T.f24215c);
        if (str != null) {
            return b(iVar, v10, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final H b(W2.i iVar, V v10, String str, Bundle bundle) {
        M mD = d(iVar);
        N nE = e(v10);
        H h10 = (H) nE.e().get(str);
        if (h10 != null) {
            return h10;
        }
        H hA = H.f24190c.a(mD.c(str), bundle);
        nE.e().put(str, hA);
        return hA;
    }

    public static final void c(W2.i iVar) {
        p026bb.n.g(iVar, "<this>");
        AbstractC1803k.b bVarB = iVar.y().b();
        if (bVarB != AbstractC1803k.b.INITIALIZED && bVarB != AbstractC1803k.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iVar.j().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            M m10 = new M(iVar.j(), (V) iVar);
            iVar.j().c("androidx.lifecycle.internal.SavedStateHandlesProvider", m10);
            iVar.y().a(new I(m10));
        }
    }

    public static final M d(W2.i iVar) {
        p026bb.n.g(iVar, "<this>");
        W2.f.b bVarB = iVar.j().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        M m10 = bVarB instanceof M ? (M) bVarB : null;
        if (m10 != null) {
            return m10;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final N e(V v10) {
        p026bb.n.g(v10, "<this>");
        return (N) T.b.b(T.f24214b, v10, new a(), null, 4, null).c("androidx.lifecycle.internal.SavedStateHandlesVM", p026bb.E.b(N.class));
    }
}
