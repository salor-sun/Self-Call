package Mc;

import Ma.AbstractC1151c;
import java.io.IOException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final IOException f11051q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private IOException f11052r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(IOException iOException) {
        super(iOException);
        n.g(iOException, "firstConnectException");
        this.f11051q = iOException;
        this.f11052r = iOException;
    }

    public final void a(IOException iOException) {
        n.g(iOException, "e");
        AbstractC1151c.a(this.f11051q, iOException);
        this.f11052r = iOException;
    }

    public final IOException b() {
        return this.f11051q;
    }

    public final IOException c() {
        return this.f11052r;
    }
}
