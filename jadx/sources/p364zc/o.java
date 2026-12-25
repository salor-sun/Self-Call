package p364zc;

import java.util.concurrent.CancellationException;
import p336xc.AbstractC3154m0;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class o {
    public static final void a(v vVar, Throwable th) {
        CancellationException cancellationExceptionA = null;
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = AbstractC3154m0.a("Channel was consumed, consumer had failed", th);
            }
        }
        vVar.j(cancellationExceptionA);
    }
}
