package Ac;

/* JADX INFO: renamed from: Ac.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC0657i {
    public static final InterfaceC0651c a(InterfaceC0651c interfaceC0651c, int i10, p364zc.a aVar) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
        }
        if (i10 == -1 && aVar != p364zc.a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            aVar = p364zc.a.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        p364zc.a aVar2 = aVar;
        return interfaceC0651c instanceof Bc.m ? Bc.m.a.a((Bc.m) interfaceC0651c, null, i11, aVar2, 1, null) : new Bc.h(interfaceC0651c, null, i11, aVar2, 2, null);
    }

    public static /* synthetic */ InterfaceC0651c b(InterfaceC0651c interfaceC0651c, int i10, p364zc.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            aVar = p364zc.a.SUSPEND;
        }
        return AbstractC0653e.b(interfaceC0651c, i10, aVar);
    }
}
