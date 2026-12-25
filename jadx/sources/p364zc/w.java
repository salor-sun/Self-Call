package p364zc;

import Qa.e;

/* JADX INFO: loaded from: classes2.dex */
public interface w {

    public static final class a {
        public static /* synthetic */ boolean a(w wVar, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return wVar.i(th);
        }
    }

    Object c(Object obj, e eVar);

    Object d(Object obj);

    boolean i(Throwable th);
}
