package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p125ib.m mVar) {
        super("Value for field '" + mVar + "' is required, got nil", null, 2, null);
        p026bb.n.g(mVar, "property");
    }
}
