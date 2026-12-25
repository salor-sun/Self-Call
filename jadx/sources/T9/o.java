package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, String str2, CodedException codedException) {
        super("Call to function '" + str2 + "." + str + "' has been rejected.", codedException);
        p026bb.n.g(str, "methodName");
        p026bb.n.g(str2, "moduleName");
        p026bb.n.g(codedException, "cause");
    }
}
