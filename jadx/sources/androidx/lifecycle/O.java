package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class O extends T.e implements T.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f24206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T.c f24207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f24208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AbstractC1803k f24209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private W2.f f24210f;

    public O(Application application, W2.i iVar, Bundle bundle) {
        p026bb.n.g(iVar, "owner");
        this.f24210f = iVar.j();
        this.f24209e = iVar.y();
        this.f24208d = bundle;
        this.f24206b = application;
        this.f24207c = application != null ? T.a.f24217f.a(application) : new T.a();
    }

    @Override // androidx.lifecycle.T.c
    public S a(p125ib.d dVar, B1.a aVar) {
        p026bb.n.g(dVar, "modelClass");
        p026bb.n.g(aVar, "extras");
        return b(Za.a.b(dVar), aVar);
    }

    @Override // androidx.lifecycle.T.c
    public S b(Class cls, B1.a aVar) {
        p026bb.n.g(cls, "modelClass");
        p026bb.n.g(aVar, "extras");
        String str = (String) aVar.a(T.f24215c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (aVar.a(K.f24197a) == null || aVar.a(K.f24198b) == null) {
            if (this.f24209e != null) {
                return e(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) aVar.a(T.a.f24219h);
        boolean zIsAssignableFrom = AbstractC1793a.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? P.c(cls, P.f24212b) : P.c(cls, P.f24211a);
        if (constructorC == null) {
            return this.f24207c.b(cls, aVar);
        }
        return (!zIsAssignableFrom || application == null) ? P.d(cls, constructorC, K.a(aVar)) : P.d(cls, constructorC, application, K.a(aVar));
    }

    @Override // androidx.lifecycle.T.c
    public S c(Class cls) {
        p026bb.n.g(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.T.e
    public void d(S s10) {
        p026bb.n.g(s10, "viewModel");
        if (this.f24209e != null) {
            W2.f fVar = this.f24210f;
            p026bb.n.d(fVar);
            AbstractC1803k abstractC1803k = this.f24209e;
            p026bb.n.d(abstractC1803k);
            C1802j.a(s10, fVar, abstractC1803k);
        }
    }

    public final S e(String str, Class cls) {
        S sD;
        Application application;
        p026bb.n.g(str, "key");
        p026bb.n.g(cls, "modelClass");
        AbstractC1803k abstractC1803k = this.f24209e;
        if (abstractC1803k == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC1793a.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || this.f24206b == null) ? P.c(cls, P.f24212b) : P.c(cls, P.f24211a);
        if (constructorC == null) {
            return this.f24206b != null ? this.f24207c.c(cls) : T.d.f24223b.a().c(cls);
        }
        W2.f fVar = this.f24210f;
        p026bb.n.d(fVar);
        J jB = C1802j.b(fVar, abstractC1803k, str, this.f24208d);
        if (!zIsAssignableFrom || (application = this.f24206b) == null) {
            sD = P.d(cls, constructorC, jB.b());
        } else {
            p026bb.n.d(application);
            sD = P.d(cls, constructorC, application, jB.b());
        }
        sD.a("androidx.lifecycle.savedstate.vm.tag", jB);
        return sD;
    }
}
