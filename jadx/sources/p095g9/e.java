package p095g9;

import Na.AbstractC1199u;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final String a(Throwable th) {
        n.g(th, "<this>");
        String localizedMessage = th.getLocalizedMessage();
        Throwable cause = th.getCause();
        return AbstractC1199u.t0(AbstractC1199u.q(localizedMessage, cause != null ? a(cause) : null), ": ", null, null, 0, null, null, 62, null);
    }
}
