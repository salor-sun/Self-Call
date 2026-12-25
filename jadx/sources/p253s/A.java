package p253s;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC2976z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f42582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f42583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f42584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final K f42585d;

    public A(float f10, float f11, float f12) {
        this.f42582a = f10;
        this.f42583b = f11;
        this.f42584c = f12;
        K k10 = new K(1.0f);
        k10.c(f10);
        k10.e(f11);
        this.f42585d = k10;
    }

    @Override // p253s.InterfaceC2976z
    public float b(float f10, float f11, float f12) {
        return 0.0f;
    }

    @Override // p253s.InterfaceC2976z
    public float c(long j10, float f10, float f11, float f12) {
        this.f42585d.d(f11);
        return Float.intBitsToFloat((int) (this.f42585d.f(f10, f12, j10 / 1000000) >> 32));
    }

    @Override // p253s.InterfaceC2976z
    public float d(long j10, float f10, float f11, float f12) {
        this.f42585d.d(f11);
        return Float.intBitsToFloat((int) (this.f42585d.f(f10, f12, j10 / 1000000) & 4294967295L));
    }

    @Override // p253s.InterfaceC2976z
    public long e(float f10, float f11, float f12) {
        float fB = this.f42585d.b();
        float fA = this.f42585d.a();
        float f13 = f10 - f11;
        float f14 = this.f42584c;
        return J.b(fB, fA, f12 / f14, f13 / f14, 1.0f) * 1000000;
    }

    public /* synthetic */ A(float f10, float f11, float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? 0.01f : f12);
    }
}
