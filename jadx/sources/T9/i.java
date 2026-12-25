package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p125ib.d dVar) {
        super(dVar + " module not found, make sure that everything is linked correctly", null, 2, null);
        p026bb.n.g(dVar, "clazz");
    }
}
