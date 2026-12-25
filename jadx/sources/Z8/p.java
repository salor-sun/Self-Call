package Z8;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str) {
        super("Missing " + str + " permission", null, 2, null);
        p026bb.n.g(str, "permission");
    }
}
