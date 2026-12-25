package T9;

import Na.AbstractC1193n;
import expo.modules.kotlin.exception.CodedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p125ib.d dVar, Enum[] enumArr, Object obj) {
        super("'" + obj + "' is not present in " + dVar.A() + " enum, it must be one of: " + AbstractC1193n.n0(enumArr, ", ", null, null, 0, null, new Function1() { // from class: T9.c
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj2) {
                return d.b((Enum) obj2);
            }
        }, 30, null), null, 2, null);
        p026bb.n.g(dVar, "enumType");
        p026bb.n.g(enumArr, "enumConstants");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b(Enum r10) {
        p026bb.n.g(r10, "it");
        return "'" + r10.name() + "'";
    }
}
