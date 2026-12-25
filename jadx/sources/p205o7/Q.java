package p205o7;

import A7.g;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p191n7.b;

/* JADX INFO: loaded from: classes2.dex */
abstract class Q extends G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final g f40570b;

    public Q(int i10, g gVar) {
        super(i10);
        this.f40570b = gVar;
    }

    @Override // p205o7.U
    public final void a(Status status) {
        this.f40570b.c(new b(status));
    }

    @Override // p205o7.U
    public final void b(Exception exc) {
        this.f40570b.c(exc);
    }

    @Override // p205o7.U
    public final void c(C2741y c2741y) throws DeadObjectException {
        try {
            h(c2741y);
        } catch (DeadObjectException e10) {
            a(U.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(U.e(e11));
        } catch (RuntimeException e12) {
            this.f40570b.c(e12);
        }
    }

    protected abstract void h(C2741y c2741y);
}
