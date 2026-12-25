package Ma;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Ma.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1152d {
    public static void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        p026bb.n.g(th, "<this>");
        p026bb.n.g(th2, "exception");
        if (th != th2) {
            Ua.b.f17479a.a(th, th2);
        }
    }

    public static List b(Throwable th) {
        p026bb.n.g(th, "<this>");
        return Ua.b.f17479a.c(th);
    }

    public static String c(Throwable th) {
        p026bb.n.g(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        p026bb.n.f(string, "toString(...)");
        return string;
    }
}
