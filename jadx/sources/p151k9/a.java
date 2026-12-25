package p151k9;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0506a f38544b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f38543a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38545c = 8;

    /* JADX INFO: renamed from: k9.a$a, reason: collision with other inner class name */
    public static final class C0506a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f38547b;

        public C0506a(String str, String str2) {
            n.g(str, "appName");
            this.f38546a = str;
            this.f38547b = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0506a)) {
                return false;
            }
            C0506a c0506a = (C0506a) obj;
            return n.c(this.f38546a, c0506a.f38546a) && n.c(this.f38547b, c0506a.f38547b);
        }

        public int hashCode() {
            int iHashCode = this.f38546a.hashCode() * 31;
            String str = this.f38547b;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Native(appName=" + this.f38546a + ", appVersion=" + this.f38547b + ")";
        }
    }

    private a() {
    }

    private final C0506a a(Application application) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = application.getPackageManager();
        String packageName = application.getPackageName();
        String str = packageManager.getPackageInfo(packageName, 0).versionName;
        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        n.f(applicationInfo, "getApplicationInfo(...)");
        return new C0506a(packageManager.getApplicationLabel(applicationInfo).toString(), str);
    }

    public final void b(Application application) {
        n.g(application, "application");
        c(a(application));
    }

    public final void c(C0506a c0506a) {
        n.g(c0506a, "<set-?>");
        f38544b = c0506a;
    }
}
