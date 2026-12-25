package T9;

import expo.modules.kotlin.exception.CodedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends CodedException {
    public /* synthetic */ p(p125ib.d dVar, p125ib.d dVar2, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, dVar2, (i10 & 4) != 0 ? null : th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(p125ib.d dVar, p125ib.d dVar2, Throwable th) {
        super("Argument type '" + dVar + "' is not compatible with expected type '" + dVar2 + "'.", th);
        p026bb.n.g(dVar, "argumentType");
        p026bb.n.g(dVar2, "desiredType");
    }
}
