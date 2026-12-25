package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f24018a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f24019b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final q.k f24020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f24021b;

        a(q.k kVar, boolean z10) {
            this.f24020a = kVar;
            this.f24021b = z10;
        }
    }

    p(q qVar) {
        this.f24019b = qVar;
    }

    void a(i iVar, Bundle bundle, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().a(iVar, bundle, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentActivityCreated(this.f24019b, iVar, bundle);
            }
        }
    }

    void b(i iVar, boolean z10) {
        Context contextQ = this.f24019b.u0().q();
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().b(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentAttached(this.f24019b, iVar, contextQ);
            }
        }
    }

    void c(i iVar, Bundle bundle, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().c(iVar, bundle, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentCreated(this.f24019b, iVar, bundle);
            }
        }
    }

    void d(i iVar, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().d(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentDestroyed(this.f24019b, iVar);
            }
        }
    }

    void e(i iVar, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().e(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentDetached(this.f24019b, iVar);
            }
        }
    }

    void f(i iVar, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().f(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentPaused(this.f24019b, iVar);
            }
        }
    }

    void g(i iVar, boolean z10) {
        Context contextQ = this.f24019b.u0().q();
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().g(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentPreAttached(this.f24019b, iVar, contextQ);
            }
        }
    }

    void h(i iVar, Bundle bundle, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().h(iVar, bundle, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentPreCreated(this.f24019b, iVar, bundle);
            }
        }
    }

    void i(i iVar, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().i(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentResumed(this.f24019b, iVar);
            }
        }
    }

    void j(i iVar, Bundle bundle, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().j(iVar, bundle, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentSaveInstanceState(this.f24019b, iVar, bundle);
            }
        }
    }

    void k(i iVar, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().k(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentStarted(this.f24019b, iVar);
            }
        }
    }

    void l(i iVar, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().l(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentStopped(this.f24019b, iVar);
            }
        }
    }

    void m(i iVar, View view, Bundle bundle, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().m(iVar, view, bundle, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentViewCreated(this.f24019b, iVar, view, bundle);
            }
        }
    }

    void n(i iVar, boolean z10) {
        i iVarX0 = this.f24019b.x0();
        if (iVarX0 != null) {
            iVarX0.V().w0().n(iVar, true);
        }
        for (a aVar : this.f24018a) {
            if (!z10 || aVar.f24021b) {
                aVar.f24020a.onFragmentViewDestroyed(this.f24019b, iVar);
            }
        }
    }

    public void o(q.k kVar, boolean z10) {
        this.f24018a.add(new a(kVar, z10));
    }
}
