package K0;

/* JADX INFO: loaded from: classes.dex */
public interface d extends l {
    default float L0(int i10) {
        return h.j(i10 / getDensity());
    }

    default float M0(float f10) {
        return h.j(f10 / getDensity());
    }

    default float S0(float f10) {
        return f10 * getDensity();
    }

    default long T(float f10) {
        return M(M0(f10));
    }

    default long Z0(long j10) {
        if (j10 == 9205357640488583168L) {
            return Z.k.f19070b.a();
        }
        float fS0 = S0(k.d(j10));
        return Z.k.d((((long) Float.floatToRawIntBits(S0(k.c(j10)))) & 4294967295L) | (Float.floatToRawIntBits(fS0) << 32));
    }

    float getDensity();

    default int i0(float f10) {
        float fS0 = S0(f10);
        if (Float.isInfinite(fS0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fS0);
    }

    default float m0(long j10) {
        if (!x.g(v.g(j10), x.f8109b.b())) {
            m.b("Only Sp can convert to Px");
        }
        return S0(O(j10));
    }
}
