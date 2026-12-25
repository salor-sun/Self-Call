package K9;

import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str) {
        super("Module '" + str + "' not found. Are you sure all modules are linked correctly?", null, 2, null);
        n.g(str, "moduleName");
    }
}
