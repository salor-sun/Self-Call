package p207o9;

import android.net.Uri;
import java.util.regex.Pattern;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final boolean a(Uri uri) {
        n.g(uri, "<this>");
        return n.c(uri.getScheme(), "asset");
    }

    public static final boolean b(Uri uri) {
        n.g(uri, "<this>");
        return n.c(uri.getScheme(), "content");
    }

    public static final String c(String str) {
        if (str == null) {
            return null;
        }
        return q.N(str, "file:///", false, 2, null) ? str : Pattern.compile("^file:/*").matcher(str).replaceAll("file:///");
    }

    public static final void d(String str) throws s {
        n.g(str, "name");
        if (str.length() != 0 && !n.c(str, ".") && !n.c(str, "..")) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '/' && cCharAt != '\\') {
                }
            }
            return;
        }
        throw new s("child name must be a single path segment");
    }
}
