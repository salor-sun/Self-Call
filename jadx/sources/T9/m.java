package T9;

import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, p125ib.n nVar, ReadableType readableType, CodedException codedException) {
        super("Cannot cast '" + readableType.name() + "' for field '" + str + "' ('" + nVar + "').", codedException);
        p026bb.n.g(str, "fieldName");
        p026bb.n.g(nVar, "fieldType");
        p026bb.n.g(readableType, "providedType");
        p026bb.n.g(codedException, "cause");
    }
}
