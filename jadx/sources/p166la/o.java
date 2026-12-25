package p166la;

import I9.d;
import L9.s;
import V0.b;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.facebook.react.bridge.BaseJavaModule;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.medialibrary.GranularPermission;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f38876d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f38877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f38878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f38879c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public o(List list, s sVar, WeakReference weakReference) {
        n.g(list, "granularPermissions");
        n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        n.g(weakReference, "contextHolder");
        this.f38877a = list;
        this.f38878b = sVar;
        this.f38879c = weakReference;
    }

    private final Bundle i(Bundle bundle, List list) {
        Context context = (Context) this.f38879c.get();
        if (context == null) {
            return bundle;
        }
        boolean z10 = bundle.getBoolean("granted");
        if (Build.VERSION.SDK_INT < 34) {
            bundle.putString("accessPrivileges", (z10 ? p166la.a.ALL : p166la.a.NONE).f());
            return bundle;
        }
        if (z10) {
            bundle.putString("accessPrivileges", p166la.a.ALL.f());
            return bundle;
        }
        boolean zContains = list.contains(GranularPermission.AUDIO);
        boolean z11 = b.a(context, "android.permission.READ_MEDIA_AUDIO") == 0;
        boolean z12 = b.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0;
        if ((zContains && !z11) || !z12) {
            bundle.putString("accessPrivileges", p166la.a.NONE.f());
            return bundle;
        }
        bundle.putBoolean("granted", true);
        bundle.putBoolean("canAskAgain", true);
        bundle.putString("status", d.GRANTED.f());
        bundle.putString("accessPrivileges", p166la.a.LIMITED.f());
        return bundle;
    }

    @Override // L9.s
    public void a(boolean z10) {
        s.a.i(this, z10);
    }

    @Override // L9.s
    public void b() {
        s.a.b(this);
    }

    @Override // L9.s
    public void c(int i10) {
        s.a.e(this, i10);
    }

    @Override // L9.s
    public void d(double d10) {
        s.a.c(this, d10);
    }

    @Override // L9.s
    public void e(float f10) {
        s.a.d(this, f10);
    }

    @Override // L9.s
    public void f(Map map) {
        s.a.h(this, map);
    }

    @Override // L9.s
    public void g(Collection collection) {
        s.a.g(this, collection);
    }

    @Override // L9.s
    public void h(CodedException codedException) {
        s.a.a(this, codedException);
    }

    @Override // L9.s
    public void reject(String str, String str2, Throwable th) {
        n.g(str, "code");
        this.f38878b.reject(str, str2, th);
    }

    @Override // L9.s
    public void resolve(String str) {
        s.a.f(this, str);
    }

    @Override // L9.s
    public void resolve(Object obj) {
        if (obj instanceof Bundle) {
            this.f38878b.resolve(i((Bundle) obj, this.f38877a));
        } else {
            this.f38878b.resolve(obj);
        }
    }
}
