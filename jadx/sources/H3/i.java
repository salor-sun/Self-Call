package H3;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f6693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6694d;

    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f6695i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f6696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f6697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f6698c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f6700e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f6699d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f6701f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f6702g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f6703h = 4194304;

        static {
            f6695i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f6700e = f6695i;
            this.f6696a = context;
            this.f6697b = (ActivityManager) context.getSystemService("activity");
            this.f6698c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !i.e(this.f6697b)) {
                return;
            }
            this.f6700e = 0.0f;
        }

        public i a() {
            return new i(this);
        }
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f6704a;

        b(DisplayMetrics displayMetrics) {
            this.f6704a = displayMetrics;
        }

        @Override // H3.i.c
        public int a() {
            return this.f6704a.heightPixels;
        }

        @Override // H3.i.c
        public int b() {
            return this.f6704a.widthPixels;
        }
    }

    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f6693c = aVar.f6696a;
        int i10 = e(aVar.f6697b) ? aVar.f6703h / 2 : aVar.f6703h;
        this.f6694d = i10;
        int iC = c(aVar.f6697b, aVar.f6701f, aVar.f6702g);
        float fB = aVar.f6698c.b() * aVar.f6698c.a() * 4;
        int iRound = Math.round(aVar.f6700e * fB);
        int iRound2 = Math.round(fB * aVar.f6699d);
        int i11 = iC - i10;
        int i12 = iRound2 + iRound;
        if (i12 <= i11) {
            this.f6692b = iRound2;
            this.f6691a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f6700e;
            float f12 = aVar.f6699d;
            float f13 = f10 / (f11 + f12);
            this.f6692b = Math.round(f12 * f13);
            this.f6691a = Math.round(f13 * aVar.f6700e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f6692b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f6691a));
            sb2.append(", byte array size: ");
            sb2.append(f(i10));
            sb2.append(", memory class limited? ");
            sb2.append(i12 > iC);
            sb2.append(", max size: ");
            sb2.append(f(iC));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f6697b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f6697b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f6693c, i10);
    }

    public int a() {
        return this.f6694d;
    }

    public int b() {
        return this.f6691a;
    }

    public int d() {
        return this.f6692b;
    }
}
