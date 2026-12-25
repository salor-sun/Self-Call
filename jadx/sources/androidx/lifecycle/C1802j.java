package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.lifecycle.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1802j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1802j f24239a = new C1802j();

    /* JADX INFO: renamed from: androidx.lifecycle.j$a */
    public static final class a implements W2.f.a {
        @Override // W2.f.a
        public void a(W2.i iVar) {
            p026bb.n.g(iVar, "owner");
            if (!(iVar instanceof V)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + iVar).toString());
            }
            U uG = ((V) iVar).g();
            W2.f fVarJ = iVar.j();
            Iterator it = uG.c().iterator();
            while (it.hasNext()) {
                S sB = uG.b((String) it.next());
                if (sB != null) {
                    C1802j.a(sB, fVarJ, iVar.y());
                }
            }
            if (uG.c().isEmpty()) {
                return;
            }
            fVarJ.d(a.class);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.j$b */
    public static final class b implements InterfaceC1807o {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AbstractC1803k f24240q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ W2.f f24241r;

        b(AbstractC1803k abstractC1803k, W2.f fVar) {
            this.f24240q = abstractC1803k;
            this.f24241r = fVar;
        }

        @Override // androidx.lifecycle.InterfaceC1807o
        public void j(r rVar, AbstractC1803k.a aVar) {
            p026bb.n.g(rVar, "source");
            p026bb.n.g(aVar, "event");
            if (aVar == AbstractC1803k.a.ON_START) {
                this.f24240q.d(this);
                this.f24241r.d(a.class);
            }
        }
    }

    private C1802j() {
    }

    public static final void a(S s10, W2.f fVar, AbstractC1803k abstractC1803k) {
        p026bb.n.g(s10, "viewModel");
        p026bb.n.g(fVar, "registry");
        p026bb.n.g(abstractC1803k, "lifecycle");
        J j10 = (J) s10.c("androidx.lifecycle.savedstate.vm.tag");
        if (j10 == null || j10.m()) {
            return;
        }
        j10.a(fVar, abstractC1803k);
        f24239a.c(fVar, abstractC1803k);
    }

    public static final J b(W2.f fVar, AbstractC1803k abstractC1803k, String str, Bundle bundle) {
        p026bb.n.g(fVar, "registry");
        p026bb.n.g(abstractC1803k, "lifecycle");
        p026bb.n.d(str);
        J j10 = new J(str, H.f24190c.a(fVar.a(str), bundle));
        j10.a(fVar, abstractC1803k);
        f24239a.c(fVar, abstractC1803k);
        return j10;
    }

    private final void c(W2.f fVar, AbstractC1803k abstractC1803k) {
        AbstractC1803k.b bVarB = abstractC1803k.b();
        if (bVarB == AbstractC1803k.b.INITIALIZED || bVarB.f(AbstractC1803k.b.STARTED)) {
            fVar.d(a.class);
        } else {
            abstractC1803k.a(new b(abstractC1803k, fVar));
        }
    }
}
