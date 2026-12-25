package Sb;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class v extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f16368q;

    public v(p pVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f16368q = null;
    }

    public k a() {
        return new k(getMessage());
    }
}
