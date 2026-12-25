package T9;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str) {
        super("Promise passed to '" + str + "' was already settled. It will lead to a crash in the production environment!", null, 2, null);
        p026bb.n.g(str, "functionName");
    }
}
