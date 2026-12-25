package T9;

import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: renamed from: T9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1464a extends b {
    private C1464a(p125ib.n nVar, p125ib.n nVar2, String str, CodedException codedException) {
        super("Cannot cast '" + str + "' to '" + nVar2 + "' required by the collection of type: '" + nVar + "'.", codedException);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1464a(p125ib.n nVar, p125ib.n nVar2, ReadableType readableType, CodedException codedException) {
        this(nVar, nVar2, readableType.name(), codedException);
        p026bb.n.g(nVar, "collectionType");
        p026bb.n.g(nVar2, "elementType");
        p026bb.n.g(readableType, "providedType");
        p026bb.n.g(codedException, "cause");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1464a(p125ib.n nVar, p125ib.n nVar2, p125ib.d dVar, CodedException codedException) {
        this(nVar, nVar2, dVar.toString(), codedException);
        p026bb.n.g(nVar, "collectionType");
        p026bb.n.g(nVar2, "elementType");
        p026bb.n.g(dVar, "providedType");
        p026bb.n.g(codedException, "cause");
    }
}
