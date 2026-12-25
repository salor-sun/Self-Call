package Xa;

import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends l {
    public static h c(File file, i iVar) {
        p026bb.n.g(file, "<this>");
        p026bb.n.g(iVar, "direction");
        return new h(file, iVar);
    }

    public static final h d(File file) {
        p026bb.n.g(file, "<this>");
        return c(file, i.BOTTOM_UP);
    }

    public static final h e(File file) {
        p026bb.n.g(file, "<this>");
        return c(file, i.TOP_DOWN);
    }
}
