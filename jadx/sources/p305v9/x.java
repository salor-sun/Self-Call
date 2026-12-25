package p305v9;

import M3.l;
import Ma.j;
import android.os.Build;
import expo.modules.image.records.DecodeFormat;
import java.lang.reflect.Method;
import kotlin.Lazy;
import p012ab.a;
import p026bb.n;
import p111hb.g;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC3055c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final DecodeFormat f44762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Lazy f44763k;

    public x(DecodeFormat decodeFormat) {
        n.g(decodeFormat, "decodeFormat");
        this.f44762j = decodeFormat;
        this.f44763k = j.b(new a() { // from class: v9.w
            @Override // p012ab.a
            public final Object invoke() {
                return Integer.valueOf(x.e());
            }
        });
    }

    private final int d() {
        return ((Number) this.f44763k.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e() {
        if (Build.VERSION.SDK_INT < 29) {
            return -1;
        }
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, "ro.hwui.max_texture_allocation_size", 104857600);
            n.e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            return g.e(((Integer) objInvoke).intValue(), 104857600);
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // M3.l
    public l.g a(int i10, int i11, int i12, int i13) {
        return l.g.MEMORY;
    }

    @Override // M3.l
    public float b(int i10, int i11, int i12, int i13) {
        if (d() <= 0 || i10 * i11 * this.f44762j.toBytes() <= d()) {
            return 1.0f;
        }
        return (float) (((double) ((int) Math.floor(Math.sqrt(((double) (d() / this.f44762j.toBytes())) / (((double) Math.min(i10, i11)) / ((double) Math.max(i10, i11))))))) / ((double) Math.max(i10, i11)));
    }

    @Override // p305v9.AbstractC3055c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f44762j == ((x) obj).f44762j;
    }

    @Override // p305v9.AbstractC3055c
    public int hashCode() {
        return (super.hashCode() * 31) + this.f44762j.hashCode();
    }
}
