package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p125ib.n nVar, Class cls) {
        super("Cannot convert received '" + cls + "' to the '" + nVar + "', because of the inner ref type mismatch", null, 2, null);
        p026bb.n.g(nVar, "desiredType");
        p026bb.n.g(cls, "receivedClass");
    }
}
