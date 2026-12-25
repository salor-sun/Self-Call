package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(p125ib.d dVar) {
        super("Unsupported type: '" + dVar + "'", null, 2, null);
        p026bb.n.g(dVar, "clazz");
    }
}
