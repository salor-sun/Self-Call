package p253s;

/* JADX INFO: renamed from: s.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2976z extends InterfaceC2960i {
    default float b(float f10, float f11, float f12) {
        return d(e(f10, f11, f12), f10, f11, f12);
    }

    float c(long j10, float f10, float f11, float f12);

    float d(long j10, float f10, float f11, float f12);

    long e(float f10, float f11, float f12);

    @Override // p253s.InterfaceC2960i
    default u0 a(V v10) {
        return new u0(this);
    }
}
