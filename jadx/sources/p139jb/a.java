package p139jb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(IllegalAccessException illegalAccessException) {
        super(illegalAccessException);
        n.g(illegalAccessException, "cause");
    }
}
