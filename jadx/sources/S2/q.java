package S2;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f16079b = Log.isLoggable("MediaSessionManager", 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f16080c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile q f16081d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f16082a;

    private static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final boolean f16083c = q.f16079b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f16084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ContentResolver f16085b;

        a(Context context) {
            this.f16084a = context;
            this.f16085b = context.getContentResolver();
        }

        private boolean a(c cVar) {
            return this.f16084a.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", cVar.c(), cVar.b()) == 0;
        }

        private boolean c(c cVar, String str) {
            if (cVar.c() < 0) {
                return this.f16084a.getPackageManager().checkPermission(str, cVar.a()) == 0;
            }
            return this.f16084a.checkPermission(str, cVar.c(), cVar.b()) == 0;
        }

        boolean b(c cVar) {
            String string = Settings.Secure.getString(this.f16085b, "enabled_notification_listeners");
            if (string != null) {
                for (String str : string.split(":")) {
                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                    if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(cVar.a())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean d(c cVar) {
            if (a(cVar)) {
                return true;
            }
            try {
                if (this.f16084a.getPackageManager().getApplicationInfo(cVar.a(), 0) == null) {
                    return false;
                }
                return c(cVar, "android.permission.STATUS_BAR_SERVICE") || c(cVar, "android.permission.MEDIA_CONTENT_CONTROL") || cVar.b() == 1000 || b(cVar);
            } catch (PackageManager.NameNotFoundException unused) {
                if (f16083c) {
                    Log.d("MediaSessionManager", "Package " + cVar.a() + " doesn't exist");
                }
                return false;
            }
        }
    }

    interface c {
        String a();

        int b();

        int c();
    }

    private static final class d extends e {
        d(String str, int i10, int i11) {
            super(str, i10, i11);
        }

        static String d(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            return remoteUserInfo.getPackageName();
        }

        d(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
        }
    }

    private static class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16089c;

        e(String str, int i10, int i11) {
            this.f16087a = str;
            this.f16088b = i10;
            this.f16089c = i11;
        }

        @Override // S2.q.c
        public String a() {
            return this.f16087a;
        }

        @Override // S2.q.c
        public int b() {
            return this.f16089c;
        }

        @Override // S2.q.c
        public int c() {
            return this.f16088b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f16088b < 0 || eVar.f16088b < 0) {
                return TextUtils.equals(this.f16087a, eVar.f16087a) && this.f16089c == eVar.f16089c;
            }
            return TextUtils.equals(this.f16087a, eVar.f16087a) && this.f16088b == eVar.f16088b && this.f16089c == eVar.f16089c;
        }

        public int hashCode() {
            return p073f1.c.b(this.f16087a, Integer.valueOf(this.f16089c));
        }
    }

    private q(Context context) {
        this.f16082a = new a(context);
    }

    public static q a(Context context) {
        q qVar;
        synchronized (f16080c) {
            try {
                if (f16081d == null) {
                    f16081d = new q(context.getApplicationContext());
                }
                qVar = f16081d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public boolean b(b bVar) {
        return this.f16082a.d(bVar.f16086a);
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f16086a;

        public b(String str, int i10, int i11) {
            if (str == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.f16086a = new d(str, i10, i11);
            } else {
                this.f16086a = new e(str, i10, i11);
            }
        }

        public String a() {
            return this.f16086a.a();
        }

        public int b() {
            return this.f16086a.c();
        }

        public int c() {
            return this.f16086a.b();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f16086a.equals(((b) obj).f16086a);
            }
            return false;
        }

        public int hashCode() {
            return this.f16086a.hashCode();
        }

        public b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            String strD = d.d(remoteUserInfo);
            if (strD != null) {
                if (!TextUtils.isEmpty(strD)) {
                    this.f16086a = new d(remoteUserInfo);
                    return;
                }
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            throw new NullPointerException("package shouldn't be null");
        }
    }
}
