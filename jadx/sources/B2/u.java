package B2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import com.swmansion.reanimated.BuildConfig;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.a f1213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f1215e;

    public u(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        AbstractC0879a.a((bArr2 == null) ^ (i10 == 0));
        this.f1211a = z10;
        this.f1212b = str;
        this.f1214d = i10;
        this.f1215e = bArr2;
        this.f1213c = new O.a(a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(String str) {
        if (str == null) {
            return 1;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b10 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b10 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b10 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b10 = 3;
                }
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            case 1:
                return 2;
            default:
                AbstractC0899v.i("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
