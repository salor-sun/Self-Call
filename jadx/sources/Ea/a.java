package Ea;

import Ma.v;
import U9.r;
import U9.s;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p026bb.E;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"LEa/a;", "LW9/c;", "<init>", "()V", "", "alias", "LMa/D;", "t", "(Ljava/lang/String;)V", "s", "u", "()Ljava/lang/String;", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "v", "()Landroid/content/Context;", "context", "Landroid/content/pm/PackageManager;", "w", "()Landroid/content/pm/PackageManager;", "packageManager", "a", "expo-quick-actions_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class a extends W9.c {

    public static final class b implements Function1 {
        public b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            String strU = a.this.u();
            if (strU == null) {
                strU = a.this.v().getPackageName() + ".MainActivity";
            }
            String strQ0 = p308vc.q.Q0(strU, ".MainActivity", "Default");
            return p308vc.q.i0(strQ0) ? "Default" : p308vc.q.z0(strQ0, "expo_ic_");
        }
    }

    public static final class c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f4624q = new c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.e(String.class);
        }
    }

    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            String str = (String) objArr[0];
            String str2 = a.this.v().getPackageName() + ".MainActivity";
            q qVar = q.f4636a;
            String strB = qVar.b().length() > 0 ? qVar.b() : str2;
            try {
                if (str == null) {
                    a.this.s(strB);
                    a.this.t(str2);
                    qVar.e("");
                    return null;
                }
                String str3 = str2 + "expo_ic_" + str;
                String packageName = a.this.v().getPackageName();
                p026bb.n.f(packageName, "getPackageName(...)");
                qVar.f(packageName);
                qVar.g(a.this.w());
                a.this.t(str3);
                a.this.s(strB);
                qVar.a().add(strB);
                qVar.e(str3);
                return str;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(String alias) {
        w().setComponentEnabledSetting(new ComponentName(v().getPackageName(), alias), 2, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(String alias) {
        w().setComponentEnabledSetting(new ComponentName(v().getPackageName(), alias), 1, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x003e A[Catch: Exception -> 0x0039, TRY_LEAVE, TryCatch #0 {Exception -> 0x0039, blocks: (B:3:0x0001, B:5:0x0016, B:7:0x001a, B:15:0x003e, B:10:0x0036), top: B:19:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public final String u() {
        try {
            ActivityInfo[] activityInfoArr = w().getPackageInfo(v().getPackageName(), 1).activities;
            if (activityInfoArr == null) {
                return null;
            }
            for (ActivityInfo activityInfo : activityInfoArr) {
                if (w().getComponentEnabledSetting(new ComponentName(v().getPackageName(), activityInfo.name)) == 1) {
                    if (activityInfo != null) {
                        return activityInfo.name;
                    }
                    return null;
                }
            }
            activityInfo = null;
            if (activityInfo != null) {
                return activityInfo.name;
            }
            return null;
        } catch (Exception e10) {
            Log.e("ExpoAppIcon", "Error getting current icon", e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context v() {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new IllegalArgumentException("React Application Context is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackageManager w() {
        PackageManager packageManager = v().getPackageManager();
        if (packageManager != null) {
            return packageManager;
        }
        throw new IllegalArgumentException("Package Manager is null");
    }

    @Override // W9.c
    public W9.e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoAppIcon");
            Boolean bool = Boolean.TRUE;
            dVar.e(v.a("isSupported", bool));
            a0 a0VarP = dVar.p();
            C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(String.class), bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(String.class), true, c.f4624q), a0VarP);
            }
            C1967b[] c1967bArr = {c1967b};
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(Object.class));
            if (x10 == null) {
                x10 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x10);
            }
            dVar.s().put("setIcon", new r("setIcon", c1967bArr, x10, new d()));
            dVar.n().put("getIcon", new s("getIcon", new C1967b[0], new b()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
