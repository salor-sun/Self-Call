package p308vc;

import java.util.NoSuchElementException;
import p026bb.n;
import p111hb.g;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class G extends F {
    public static final String i1(String str, int i10) {
        n.g(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(g.i(i10, str.length()));
            n.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static String j1(String str, int i10) {
        n.g(str, "<this>");
        if (i10 >= 0) {
            return m1(str, g.e(str.length() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static Character k1(CharSequence charSequence) {
        n.g(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    public static char l1(CharSequence charSequence) {
        n.g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(E.a0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String m1(String str, int i10) {
        n.g(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(0, g.i(i10, str.length()));
            n.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }
}
