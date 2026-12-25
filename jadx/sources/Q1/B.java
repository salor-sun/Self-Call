package Q1;

import android.os.Build;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class B implements K1.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f13494d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f13495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f13496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13497c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        f13494d = z10;
    }

    public B(UUID uuid, byte[] bArr) {
        this(uuid, bArr, false);
    }

    public B(UUID uuid, byte[] bArr, boolean z10) {
        this.f13495a = uuid;
        this.f13496b = bArr;
        this.f13497c = z10;
    }
}
