package G;

/* JADX INFO: renamed from: G.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0871x0 extends c2, InterfaceC0877z0 {
    int d();

    void f(int i10);

    default void h(int i10) {
        f(i10);
    }

    @Override // G.InterfaceC0877z0
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        h(((Number) obj).intValue());
    }

    @Override // G.c2
    default Integer getValue() {
        return Integer.valueOf(d());
    }
}
