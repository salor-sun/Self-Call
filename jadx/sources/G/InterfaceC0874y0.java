package G;

/* JADX INFO: renamed from: G.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0874y0 extends c2, InterfaceC0877z0 {
    long b();

    default void g(long j10) {
        k(j10);
    }

    void k(long j10);

    @Override // G.InterfaceC0877z0
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        g(((Number) obj).longValue());
    }

    @Override // G.c2
    default Long getValue() {
        return Long.valueOf(b());
    }
}
