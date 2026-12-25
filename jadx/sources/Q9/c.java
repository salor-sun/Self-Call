package Q9;

import Na.AbstractC1199u;
import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public class c implements H9.b, p067e9.d {
    private final EnumSet f(String str, Context context) {
        Object next;
        String str2;
        try {
            String canonicalPath = new File(str).getCanonicalPath();
            Iterator it = g(context).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                str2 = (String) next;
                n.d(canonicalPath);
                if (q.N(canonicalPath, str2 + "/", false, 2, null)) {
                    break;
                }
            } while (!n.c(str2, canonicalPath));
            if (((String) next) != null) {
                return EnumSet.of(H9.c.READ, H9.c.WRITE);
            }
            return null;
        } catch (IOException unused) {
            return EnumSet.noneOf(H9.c.class);
        }
    }

    private final List g(Context context) {
        return AbstractC1199u.o(context.getFilesDir().getCanonicalPath(), context.getCacheDir().getCanonicalPath());
    }

    @Override // H9.b
    public EnumSet a(Context context, String str) {
        n.g(context, "context");
        n.g(str, "path");
        EnumSet enumSetF = f(str, context);
        return enumSetF == null ? b(str) : enumSetF;
    }

    protected EnumSet b(String str) {
        n.g(str, "path");
        File file = new File(str);
        EnumSet enumSetNoneOf = EnumSet.noneOf(H9.c.class);
        if (file.canRead()) {
            enumSetNoneOf.add(H9.c.READ);
        }
        if (file.canWrite()) {
            enumSetNoneOf.add(H9.c.WRITE);
        }
        n.f(enumSetNoneOf, "apply(...)");
        return enumSetNoneOf;
    }

    @Override // p067e9.d
    public List e() {
        return AbstractC1199u.e(H9.b.class);
    }
}
