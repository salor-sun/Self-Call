package W2;

import java.util.ArrayList;
import java.util.Collection;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class l {
    public static final ArrayList a(Collection collection) {
        n.g(collection, "<this>");
        return collection instanceof ArrayList ? (ArrayList) collection : new ArrayList(collection);
    }
}
