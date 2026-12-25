package p221p9;

import java.util.regex.Pattern;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f41480a = m.class.getSimpleName();

    public static final String b(String str) {
        if (str == null) {
            return null;
        }
        return q.N(str, "file:///", false, 2, null) ? str : Pattern.compile("^file:/*").matcher(str).replaceAll("file:///");
    }
}
