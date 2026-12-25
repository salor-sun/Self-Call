package G;

/* JADX INFO: renamed from: G.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0868w0 extends InterfaceC0809c0, InterfaceC0877z0 {
    @Override // G.InterfaceC0809c0
    float a();

    default void i(float f10) {
        j(f10);
    }

    void j(float f10);

    @Override // G.InterfaceC0877z0
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    @Override // G.c2
    default Float getValue() {
        return Float.valueOf(a());
    }
}
