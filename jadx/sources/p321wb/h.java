package p321wb;

import Qb.b;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(b bVar) {
        String strG = q.G(bVar.g().a(), '.', '$', false, 4, null);
        if (bVar.f().c()) {
            return strG;
        }
        return bVar.f() + '.' + strG;
    }
}
