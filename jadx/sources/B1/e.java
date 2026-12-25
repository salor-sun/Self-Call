package B1;

import androidx.lifecycle.S;
import androidx.lifecycle.T;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final S a(T.c cVar, p125ib.d dVar, a aVar) {
        n.g(cVar, "factory");
        n.g(dVar, "modelClass");
        n.g(aVar, "extras");
        try {
            try {
                return cVar.a(dVar, aVar);
            } catch (AbstractMethodError unused) {
                return cVar.c(Za.a.b(dVar));
            }
        } catch (AbstractMethodError unused2) {
            return cVar.b(Za.a.b(dVar), aVar);
        }
    }
}
