package p207o9;

import H9.c;
import expo.modules.kotlin.exception.CodedException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(c cVar) {
        super("Missing '" + cVar.name() + "' permission for accessing the file.", null, 2, null);
        n.g(cVar, "permission");
    }
}
