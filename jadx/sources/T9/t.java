package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(p125ib.n nVar) {
        super("Cannot find type converter for '" + nVar + "'. Make sure the class implements `expo.modules.kotlin.records.Record` (i.e. `class MyObj : Record`).", null, 2, null);
        p026bb.n.g(nVar, "forType");
    }
}
