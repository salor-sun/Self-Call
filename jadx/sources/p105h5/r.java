package p105h5;

import p132j4.n;
import p174m4.d;
import p174m4.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    class a implements D {
        a() {
        }

        @Override // p105h5.D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(h hVar) {
            return hVar.size();
        }
    }

    public static n a(n nVar, d dVar, x.a aVar) {
        w wVar = new w(new a(), aVar, nVar, null, false, false);
        dVar.a(wVar);
        return wVar;
    }
}
