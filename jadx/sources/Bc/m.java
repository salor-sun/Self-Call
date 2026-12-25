package Bc;

import Ac.InterfaceC0651c;

/* JADX INFO: loaded from: classes2.dex */
public interface m extends InterfaceC0651c {

    public static final class a {
        public static /* synthetic */ InterfaceC0651c a(m mVar, Qa.i iVar, int i10, p364zc.a aVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i11 & 1) != 0) {
                iVar = Qa.j.f13810q;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                aVar = p364zc.a.SUSPEND;
            }
            return mVar.b(iVar, i10, aVar);
        }
    }

    InterfaceC0651c b(Qa.i iVar, int i10, p364zc.a aVar);
}
