package Gc;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: Gc.a$a, reason: collision with other inner class name */
    public static final class C0082a {
        public static /* synthetic */ Object a(a aVar, Object obj, Qa.e eVar, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            return aVar.c(obj, eVar);
        }

        public static /* synthetic */ void b(a aVar, Object obj, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            aVar.e(obj);
        }
    }

    Object c(Object obj, Qa.e eVar);

    boolean d();

    void e(Object obj);
}
