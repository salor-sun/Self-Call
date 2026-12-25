package p205o7;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import p177m7.C2661a;
import p177m7.i;
import p253s.G;
import p303v7.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Y extends AbstractC2724g implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected volatile boolean f40581r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final AtomicReference f40582s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f40583t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final i f40584u;

    Y(InterfaceC2725h interfaceC2725h, i iVar) {
        super(interfaceC2725h);
        this.f40582s = new AtomicReference(null);
        this.f40583t = new h(Looper.getMainLooper());
        this.f40584u = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(C2661a c2661a, int i10) {
        this.f40582s.set(null);
        m(c2661a, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f40582s.set(null);
        n();
    }

    private static final int p(V v10) {
        if (v10 == null) {
            return -1;
        }
        return v10.a();
    }

    @Override // p205o7.AbstractC2724g
    public final void e(int i10, int i11, Intent intent) {
        V v10 = (V) this.f40582s.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iE = this.f40584u.e(b());
                if (iE == 0) {
                    o();
                    return;
                } else {
                    if (v10 == null) {
                        return;
                    }
                    if (v10.b().b() == 18 && iE == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            o();
            return;
        } else if (i11 == 0) {
            if (v10 != null) {
                l(new C2661a(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, v10.b().toString()), p(v10));
                return;
            }
            return;
        }
        if (v10 != null) {
            l(v10.b(), v10.a());
        }
    }

    @Override // p205o7.AbstractC2724g
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f40582s.set(bundle.getBoolean("resolving_error", false) ? new V(new C2661a(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // p205o7.AbstractC2724g
    public final void i(Bundle bundle) {
        super.i(bundle);
        V v10 = (V) this.f40582s.get();
        if (v10 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", v10.a());
        bundle.putInt("failed_status", v10.b().b());
        bundle.putParcelable("failed_resolution", v10.b().d());
    }

    @Override // p205o7.AbstractC2724g
    public void j() {
        super.j();
        this.f40581r = true;
    }

    @Override // p205o7.AbstractC2724g
    public void k() {
        super.k();
        this.f40581r = false;
    }

    protected abstract void m(C2661a c2661a, int i10);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new C2661a(13, null), p((V) this.f40582s.get()));
    }

    public final void s(C2661a c2661a, int i10) {
        AtomicReference atomicReference;
        V v10 = new V(c2661a, i10);
        do {
            atomicReference = this.f40582s;
            if (G.a(atomicReference, null, v10)) {
                this.f40583t.post(new X(this, v10));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
