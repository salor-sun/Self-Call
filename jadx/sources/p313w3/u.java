package p313w3;

import java.util.Locale;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f44927a = new u();

    private u() {
    }

    public final String a(String str) {
        if (q.i0(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        n.f(lowerCase, "toLowerCase(...)");
        String str2 = (String) v.f44928a.get(lowerCase);
        return str2 == null ? w.a(lowerCase) : str2;
    }

    public final String b(String str) {
        if (q.i0(str)) {
            return null;
        }
        return a(q.T0(q.V0(q.d1(q.d1(str, '#', null, 2, null), '?', null, 2, null), '/', null, 2, null), '.', ""));
    }
}
