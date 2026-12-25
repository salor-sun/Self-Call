package p321wb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final Class a(ClassLoader classLoader, String str) {
        n.g(classLoader, "<this>");
        n.g(str, "fqName");
        try {
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
