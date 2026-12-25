package p166la;

import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, Throwable th) {
        super(str, th);
        n.g(str, "message");
    }
}
