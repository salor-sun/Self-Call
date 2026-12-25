package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.C1811t;
import androidx.lifecycle.InterfaceC1801i;
import androidx.lifecycle.K;
import androidx.lifecycle.O;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import androidx.lifecycle.V;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public class B implements InterfaceC1801i, W2.i, V {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f23800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final U f23801r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f23802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private T.c f23803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C1811t f23804u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private W2.h f23805v = null;

    B(i iVar, U u10, Runnable runnable) {
        this.f23800q = iVar;
        this.f23801r = u10;
        this.f23802s = runnable;
    }

    void a(AbstractC1803k.a aVar) {
        this.f23804u.i(aVar);
    }

    void b() {
        if (this.f23804u == null) {
            this.f23804u = new C1811t(this);
            W2.h hVarA = W2.h.a(this);
            this.f23805v = hVarA;
            hVarA.c();
            this.f23802s.run();
        }
    }

    boolean c() {
        return this.f23804u != null;
    }

    void d(Bundle bundle) {
        this.f23805v.d(bundle);
    }

    void e(Bundle bundle) {
        this.f23805v.e(bundle);
    }

    void f(AbstractC1803k.b bVar) {
        this.f23804u.n(bVar);
    }

    @Override // androidx.lifecycle.V
    public U g() {
        b();
        return this.f23801r;
    }

    @Override // W2.i
    public W2.f j() {
        b();
        return this.f23805v.b();
    }

    @Override // androidx.lifecycle.InterfaceC1801i
    public T.c r() {
        Application application;
        T.c cVarR = this.f23800q.r();
        if (!cVarR.equals(this.f23800q.f23952m0)) {
            this.f23803t = cVarR;
            return cVarR;
        }
        if (this.f23803t == null) {
            Context applicationContext = this.f23800q.H1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            i iVar = this.f23800q;
            this.f23803t = new O(application, iVar, iVar.F());
        }
        return this.f23803t;
    }

    @Override // androidx.lifecycle.InterfaceC1801i
    public B1.a s() {
        Application application;
        Context applicationContext = this.f23800q.H1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        B1.b bVar = new B1.b();
        if (application != null) {
            bVar.c(T.a.f24219h, application);
        }
        bVar.c(K.f24197a, this.f23800q);
        bVar.c(K.f24198b, this);
        if (this.f23800q.F() != null) {
            bVar.c(K.f24199c, this.f23800q.F());
        }
        return bVar;
    }

    @Override // androidx.lifecycle.r
    public AbstractC1803k y() {
        b();
        return this.f23804u;
    }
}
