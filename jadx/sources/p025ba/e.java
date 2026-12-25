package p025ba;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public interface e extends j, Iterable, p040cb.a {

    public static final class a {
        public static Iterator a(e eVar) {
            return new k(eVar);
        }
    }

    Object get(int i10);
}
