package N9;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ Object b(c cVar, d dVar, e eVar, Qa.e eVar2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerForActivityResult");
            }
            if ((i10 & 2) != 0) {
                eVar = new e() { // from class: N9.b
                    @Override // N9.e
                    public final void a(Serializable serializable, Object obj2) {
                        c.a.c(serializable, obj2);
                    }
                };
            }
            return cVar.c(dVar, eVar, eVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Serializable serializable, Object obj) {
            p026bb.n.g(serializable, "<unused var>");
        }
    }

    Object c(d dVar, e eVar, Qa.e eVar2);
}
