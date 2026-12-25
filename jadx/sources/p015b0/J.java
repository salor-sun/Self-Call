package p015b0;

import p001a0.AbstractC1629b0;

/* JADX INFO: loaded from: classes.dex */
public final class J extends AbstractC1885c {
    public J(String str, int i10) {
        super(str, AbstractC1884b.f26383a.c(), i10, null);
    }

    @Override // p015b0.AbstractC1885c
    public float c(int i10) {
        return 2.0f;
    }

    @Override // p015b0.AbstractC1885c
    public float d(int i10) {
        return -2.0f;
    }

    @Override // p015b0.AbstractC1885c
    public long h(float f10, float f11, float f12) {
        if (f10 < -2.0f) {
            f10 = -2.0f;
        }
        if (f10 > 2.0f) {
            f10 = 2.0f;
        }
        if (f11 < -2.0f) {
            f11 = -2.0f;
        }
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11 <= 2.0f ? f11 : 2.0f)) & 4294967295L);
    }

    @Override // p015b0.AbstractC1885c
    public float i(float f10, float f11, float f12) {
        if (f12 < -2.0f) {
            f12 = -2.0f;
        }
        if (f12 > 2.0f) {
            return 2.0f;
        }
        return f12;
    }

    @Override // p015b0.AbstractC1885c
    public long j(float f10, float f11, float f12, float f13, AbstractC1885c abstractC1885c) {
        if (f10 < -2.0f) {
            f10 = -2.0f;
        }
        if (f10 > 2.0f) {
            f10 = 2.0f;
        }
        if (f11 < -2.0f) {
            f11 = -2.0f;
        }
        if (f11 > 2.0f) {
            f11 = 2.0f;
        }
        if (f12 < -2.0f) {
            f12 = -2.0f;
        }
        return AbstractC1629b0.a(f10, f11, f12 <= 2.0f ? f12 : 2.0f, f13, abstractC1885c);
    }
}
