package p250ra;

import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str) {
        super(str, null, 2, null);
        n.g(str, "message");
    }
}
