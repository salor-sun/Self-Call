package p251rb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(String str) {
        super(str);
        n.g(str, "message");
    }
}
