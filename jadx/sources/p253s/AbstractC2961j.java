package p253s;

/* JADX INFO: renamed from: s.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2961j {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2968q b(V v10, Object obj) {
        if (obj == null) {
            return null;
        }
        return (AbstractC2968q) v10.a().c(obj);
    }

    public static final U c(int i10, int i11, InterfaceC2973w interfaceC2973w) {
        return new U(i10, i11, interfaceC2973w);
    }

    public static /* synthetic */ U d(int i10, int i11, InterfaceC2973w interfaceC2973w, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 300;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            interfaceC2973w = AbstractC2975y.c();
        }
        return c(i10, i11, interfaceC2973w);
    }
}
