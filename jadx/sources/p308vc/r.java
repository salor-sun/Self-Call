package p308vc;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r {
    public static void a(Appendable appendable, Object obj, Function1 function1) throws IOException {
        n.g(appendable, "<this>");
        if (function1 != null) {
            appendable.append((CharSequence) function1.c(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }
}
