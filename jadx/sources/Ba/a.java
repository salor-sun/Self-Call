package Ba;

import L9.s;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.facebook.react.bridge.BaseJavaModule;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.medialibrary.next.permissions.enums.GranularPermission;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0020a f2116d = new C0020a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f2117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f2118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f2119c;

    /* JADX INFO: renamed from: Ba.a$a, reason: collision with other inner class name */
    public static final class C0020a {
        public /* synthetic */ C0020a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0020a() {
        }
    }

    public a(List list, s sVar, WeakReference weakReference) {
        n.g(list, "granularPermissions");
        n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        n.g(weakReference, "contextHolder");
        this.f2117a = list;
        this.f2118b = sVar;
        this.f2119c = weakReference;
    }

    private final Bundle i(Bundle bundle, List list) {
        Context context = (Context) this.f2119c.get();
        if (context == null) {
            return bundle;
        }
        boolean z10 = bundle.getBoolean("granted");
        if (Build.VERSION.SDK_INT < 34) {
            bundle.putString("accessPrivileges", (z10 ? Da.a.ALL : Da.a.NONE).f());
            return bundle;
        }
        if (z10) {
            bundle.putString("accessPrivileges", Da.a.ALL.f());
            return bundle;
        }
        boolean zContains = list.contains(GranularPermission.AUDIO);
        boolean z11 = V0.b.a(context, "android.permission.READ_MEDIA_AUDIO") == 0;
        boolean z12 = V0.b.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0;
        if ((zContains && !z11) || !z12) {
            bundle.putString("accessPrivileges", Da.a.NONE.f());
            return bundle;
        }
        bundle.putBoolean("granted", true);
        bundle.putBoolean("canAskAgain", true);
        bundle.putString("status", I9.d.GRANTED.f());
        bundle.putString("accessPrivileges", Da.a.LIMITED.f());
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
        this.f2118b.reject(str, str2, th);
    }

    @Override // L9.s
    public void resolve(String str) {
        s.a.f(this, str);
    }

    @Override // L9.s
    public void resolve(Object obj) {
        if (obj instanceof Bundle) {
            this.f2118b.resolve(i((Bundle) obj, this.f2117a));
        } else {
            this.f2118b.resolve(obj);
        }
    }
}
