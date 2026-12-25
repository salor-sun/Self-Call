package p205o7;

import A7.g;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p177m7.C2663c;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC2731n f40571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f40572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2730m f40573d;

    public S(int i10, AbstractC2731n abstractC2731n, g gVar, InterfaceC2730m interfaceC2730m) {
        super(i10);
        this.f40572c = gVar;
        this.f40571b = abstractC2731n;
        this.f40573d = interfaceC2730m;
        if (i10 == 2 && abstractC2731n.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p205o7.U
    public final void a(Status status) {
        this.f40572c.c(this.f40573d.a(status));
    }

    @Override // p205o7.U
    public final void b(Exception exc) {
        this.f40572c.c(exc);
    }

    @Override // p205o7.U
    public final void c(C2741y c2741y) throws DeadObjectException {
        try {
            this.f40571b.b(c2741y.s(), this.f40572c);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(U.e(e11));
        } catch (RuntimeException e12) {
            this.f40572c.c(e12);
        }
    }

    @Override // p205o7.U
    public final void d(C2733p c2733p, boolean z10) {
        c2733p.b(this.f40572c, z10);
    }

    @Override // p205o7.G
    public final boolean f(C2741y c2741y) {
        return this.f40571b.c();
    }

    @Override // p205o7.G
    public final C2663c[] g(C2741y c2741y) {
        return this.f40571b.e();
    }
}
