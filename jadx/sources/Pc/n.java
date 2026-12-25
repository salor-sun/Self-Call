package Pc;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends IOException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f13121q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b bVar) {
        super("stream was reset: " + bVar);
        p026bb.n.g(bVar, "errorCode");
        this.f13121q = bVar;
    }
}
