package Ea;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p067e9.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f4628d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f4629a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4631c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void h() {
        if (this.f4630b) {
            Log.d("ExpoAppIcon", "Icon change already in progress; skipping");
            return;
        }
        this.f4630b = true;
        q qVar = q.f4636a;
        String strB = qVar.b();
        if (strB.length() == 0) {
            this.f4630b = false;
            return;
        }
        PackageManager packageManagerD = qVar.d();
        if (packageManagerD == null) {
            Log.e("ExpoAppIcon", "PackageManager is null; cannot change icon.");
            this.f4630b = false;
            return;
        }
        ComponentName componentName = new ComponentName(qVar.c(), strB);
        if (!i(componentName, packageManagerD)) {
            Log.e("ExpoAppIcon", "Component not found in the manifest: " + strB + ". Skipping icon change.");
            this.f4630b = false;
            return;
        }
        for (String str : qVar.a()) {
            if (!p026bb.n.c(str, strB)) {
                try {
                    packageManagerD.setComponentEnabledSetting(new ComponentName(q.f4636a.c(), str), 2, 1);
                } catch (Exception e10) {
                    Log.e("ExpoAppIcon", "Error disabling component: " + str, e10);
                }
            }
        }
        q.f4636a.a().clear();
        try {
            try {
                packageManagerD.setComponentEnabledSetting(componentName, 1, 1);
                Log.d("ExpoAppIcon", "Successfully changed app icon to: " + strB);
            } catch (Exception e11) {
                Log.e("ExpoAppIcon", "Error enabling component: " + strB, e11);
            }
        } finally {
            this.f4630b = false;
        }
    }

    private final boolean i(ComponentName componentName, PackageManager packageManager) {
        try {
            ActivityInfo[] activityInfoArr = packageManager.getPackageInfo(q.f4636a.c(), 513).activities;
            if (activityInfoArr != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    if (p026bb.n.c(activityInfo.name, componentName.getClassName())) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e10) {
            Log.e("ExpoAppIcon", "Error checking component existence", e10);
            return false;
        }
    }

    private final boolean j(Activity activity) {
        Object systemService = activity.getSystemService("activity");
        p026bb.n.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null || runningAppProcesses.isEmpty()) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (p026bb.n.c(runningAppProcessInfo.processName, activity.getPackageName()) && runningAppProcessInfo.importance >= 400) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(c cVar, Activity activity) {
        if (!cVar.f4631c || !cVar.j(activity)) {
            Log.d("ExpoAppIcon", "App did not transition to background; skipping icon change");
        } else {
            Log.d("ExpoAppIcon", "App is in the background; applying icon change");
            cVar.h();
        }
    }

    @Override // p067e9.i
    public void c(Activity activity) {
        p026bb.n.g(activity, "activity");
        Log.d("ExpoAppIcon", "onResume triggered for " + activity.getLocalClassName());
        this.f4631c = false;
    }

    @Override // p067e9.i
    public void f(final Activity activity) {
        p026bb.n.g(activity, "activity");
        Log.d("ExpoAppIcon", "onPause triggered for " + activity.getLocalClassName());
        this.f4631c = true;
        this.f4629a.postDelayed(new Runnable() { // from class: Ea.b
            @Override // java.lang.Runnable
            public final void run() {
                c.k(this.f4626q, activity);
            }
        }, 500L);
    }
}
