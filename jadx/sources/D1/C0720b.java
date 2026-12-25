package D1;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: renamed from: D1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0720b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0720b f3188h = new e().a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f3189i = G1.Y.G0(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3190j = G1.Y.G0(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f3191k = G1.Y.G0(2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f3192l = G1.Y.G0(3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f3193m = G1.Y.G0(4);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f3194n = G1.Y.G0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f3201g;

    /* JADX INFO: renamed from: D1.b$b, reason: collision with other inner class name */
    private static final class C0031b {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    /* JADX INFO: renamed from: D1.b$c */
    private static final class c {
        public static void a(AudioAttributes.Builder builder, boolean z10) {
            builder.setIsContentSpatialized(z10);
        }

        public static void b(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    /* JADX INFO: renamed from: D1.b$d */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributes f3202a;

        private d(C0720b c0720b) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c0720b.f3195a).setFlags(c0720b.f3196b).setUsage(c0720b.f3197c);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                C0031b.a(usage, c0720b.f3198d);
            }
            if (i10 >= 32) {
                c.b(usage, c0720b.f3199e);
                c.a(usage, c0720b.f3200f);
            }
            this.f3202a = usage.build();
        }
    }

    /* JADX INFO: renamed from: D1.b$e */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3203a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3204b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3205c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3206d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3207e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3208f = false;

        public C0720b a() {
            return new C0720b(this.f3203a, this.f3204b, this.f3205c, this.f3206d, this.f3207e, this.f3208f);
        }

        public e b(int i10) {
            this.f3206d = i10;
            return this;
        }

        public e c(int i10) {
            this.f3203a = i10;
            return this;
        }

        public e d(int i10) {
            this.f3204b = i10;
            return this;
        }

        public e e(boolean z10) {
            this.f3208f = z10;
            return this;
        }

        public e f(int i10) {
            this.f3207e = i10;
            return this;
        }

        public e g(int i10) {
            this.f3205c = i10;
            return this;
        }
    }

    public static C0720b a(Bundle bundle) {
        e eVar = new e();
        String str = f3189i;
        if (bundle.containsKey(str)) {
            eVar.c(bundle.getInt(str));
        }
        String str2 = f3190j;
        if (bundle.containsKey(str2)) {
            eVar.d(bundle.getInt(str2));
        }
        String str3 = f3191k;
        if (bundle.containsKey(str3)) {
            eVar.g(bundle.getInt(str3));
        }
        String str4 = f3192l;
        if (bundle.containsKey(str4)) {
            eVar.b(bundle.getInt(str4));
        }
        String str5 = f3193m;
        if (bundle.containsKey(str5)) {
            eVar.f(bundle.getInt(str5));
        }
        String str6 = f3194n;
        if (bundle.containsKey(str6)) {
            eVar.e(bundle.getBoolean(str6));
        }
        return eVar.a();
    }

    public d b() {
        if (this.f3201g == null) {
            this.f3201g = new d();
        }
        return this.f3201g;
    }

    public int c() {
        if ((this.f3196b & 1) == 1) {
            return 1;
        }
        switch (this.f3197c) {
            case 2:
                return 0;
            case 3:
                return 8;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putInt(f3189i, this.f3195a);
        bundle.putInt(f3190j, this.f3196b);
        bundle.putInt(f3191k, this.f3197c);
        bundle.putInt(f3192l, this.f3198d);
        bundle.putInt(f3193m, this.f3199e);
        bundle.putBoolean(f3194n, this.f3200f);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0720b.class == obj.getClass()) {
            C0720b c0720b = (C0720b) obj;
            if (this.f3195a == c0720b.f3195a && this.f3196b == c0720b.f3196b && this.f3197c == c0720b.f3197c && this.f3198d == c0720b.f3198d && this.f3199e == c0720b.f3199e && this.f3200f == c0720b.f3200f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((527 + this.f3195a) * 31) + this.f3196b) * 31) + this.f3197c) * 31) + this.f3198d) * 31) + this.f3199e) * 31) + (this.f3200f ? 1 : 0);
    }

    private C0720b(int i10, int i11, int i12, int i13, int i14, boolean z10) {
        this.f3195a = i10;
        this.f3196b = i11;
        this.f3197c = i12;
        this.f3198d = i13;
        this.f3199e = i14;
        this.f3200f = z10;
    }
}
