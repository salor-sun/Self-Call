package p219p7;

import android.os.Bundle;

/* JADX INFO: renamed from: p7.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2812t implements n7.a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2812t f41347b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41348a;

    /* JADX INFO: renamed from: p7.t$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f41349a;

        /* synthetic */ a(AbstractC2814v abstractC2814v) {
        }

        public C2812t a() {
            return new C2812t(this.f41349a, null);
        }
    }

    /* synthetic */ C2812t(String str, AbstractC2815w abstractC2815w) {
        this.f41348a = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f41348a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2812t) {
            return AbstractC2806m.a(this.f41348a, ((C2812t) obj).f41348a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2806m.b(this.f41348a);
    }
}
