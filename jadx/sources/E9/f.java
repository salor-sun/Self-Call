package E9;

import L9.s;
import Ma.D;
import Na.O;
import S9.k;
import U9.j;
import U9.l;
import U9.r;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.intentlauncher.IntentLauncherParams;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\r\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LE9/f;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "LL9/s;", "LL9/s;", "pendingPromise", "Landroid/content/Context;", "q", "()Landroid/content/Context;", "context", "expo-intent-launcher_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class f extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private s pendingPromise;

    public static final class a implements Function2 {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) throws F9.b {
            Bitmap bitmap;
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            String str = (String) sVar;
            PackageManager packageManager = f.this.q().getPackageManager();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                n.d(applicationInfo);
                Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
                n.f(applicationIcon, "getApplicationIcon(...)");
                if (applicationIcon instanceof BitmapDrawable) {
                    bitmap = ((BitmapDrawable) applicationIcon).getBitmap();
                } else if (E9.a.a(applicationIcon)) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(E9.b.a(applicationIcon).getIntrinsicWidth(), E9.b.a(applicationIcon).getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    n.f(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    E9.b.a(applicationIcon).draw(canvas);
                    bitmap = bitmapCreateBitmap;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("data:image/png;base64,");
                    sb2.append(strEncodeToString);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                throw new F9.b(str);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws F9.b {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f4614q = new b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class c implements Function1 {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws F9.b {
            Bitmap bitmap;
            n.g(objArr, "<destruct>");
            String str = (String) objArr[0];
            PackageManager packageManager = f.this.q().getPackageManager();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                n.d(applicationInfo);
                Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
                n.f(applicationIcon, "getApplicationIcon(...)");
                if (applicationIcon instanceof BitmapDrawable) {
                    bitmap = ((BitmapDrawable) applicationIcon).getBitmap();
                } else if (E9.a.a(applicationIcon)) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(E9.b.a(applicationIcon).getIntrinsicWidth(), E9.b.a(applicationIcon).getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    n.f(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    E9.b.a(applicationIcon).draw(canvas);
                    bitmap = bitmapCreateBitmap;
                } else {
                    bitmap = null;
                }
                if (bitmap == null) {
                    return "";
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                String str2 = "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                return str2 == null ? "" : str2;
            } catch (PackageManager.NameNotFoundException unused) {
                throw new F9.b(str);
            }
        }
    }

    public static final class d implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f4616q = new d();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class e implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f4617q = new e();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(IntentLauncherParams.class);
        }
    }

    /* JADX INFO: renamed from: E9.f$f, reason: collision with other inner class name */
    public static final class C0058f implements Function2 {
        public C0058f() {
        }

        public final void a(Object[] objArr, s sVar) throws F9.a {
            CodedException unexpectedException;
            CodedException codedException;
            n.g(objArr, "<destruct>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            IntentLauncherParams intentLauncherParams = (IntentLauncherParams) objArr[1];
            String str = (String) obj;
            if (f.this.pendingPromise != null) {
                throw new F9.a();
            }
            Intent intent = new Intent(str);
            if (intentLauncherParams.getClassName() != null) {
                intent.setComponent(intentLauncherParams.getPackageName() != null ? new ComponentName(intentLauncherParams.getPackageName(), intentLauncherParams.getClassName()) : new ComponentName(f.this.q(), intentLauncherParams.getClassName()));
            }
            if (intentLauncherParams.getData() != null && intentLauncherParams.getType() != null) {
                intent.setDataAndType(Uri.parse(intentLauncherParams.getData()), intentLauncherParams.getType());
            } else if (intentLauncherParams.getData() != null) {
                intent.setData(Uri.parse(intentLauncherParams.getData()));
            } else if (intentLauncherParams.getType() != null) {
                intent.setType(intentLauncherParams.getType());
            }
            Map<String, Object> extra = intentLauncherParams.getExtra();
            if (extra != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(O.e(extra.size()));
                Iterator<T> it = extra.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof Double) {
                        value = Integer.valueOf((int) ((Number) value).doubleValue());
                    }
                    linkedHashMap.put(key, value);
                }
                intent.putExtras(E9.g.b(linkedHashMap));
            }
            Integer flags = intentLauncherParams.getFlags();
            if (flags != null) {
                intent.addFlags(flags.intValue());
            }
            String category = intentLauncherParams.getCategory();
            if (category != null) {
                intent.addCategory(category);
            }
            try {
                f.this.a().A().startActivityForResult(intent, 12);
                f.this.pendingPromise = sVar;
            } catch (Throwable th) {
                if (th instanceof CodedException) {
                    codedException = (CodedException) th;
                } else {
                    if (th instanceof p053d9.a) {
                        p053d9.a aVar = (p053d9.a) th;
                        String strA = aVar.a();
                        n.f(strA, "getCode(...)");
                        unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    codedException = unexpectedException;
                }
                sVar.h(codedException);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws F9.a {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class g implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final g f4619q = new g();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    public static final class h implements Function1 {
        public h() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws F9.b {
            n.g(objArr, "<destruct>");
            String str = (String) objArr[0];
            Intent launchIntentForPackage = f.this.q().getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                throw new F9.b(str);
            }
            f.this.a().A().startActivity(launchIntentForPackage);
            return D.f10906a;
        }
    }

    public static final class i implements Function2 {
        public i() {
        }

        public final void a(Activity activity, k kVar) {
            Bundle extras;
            n.g(activity, "sender");
            n.g(kVar, "payload");
            if (kVar.e() != 12) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("resultCode", kVar.f());
            if (kVar.d() != null) {
                Intent intentD = kVar.d();
                if (intentD != null) {
                    bundle.putString("data", intentD.toString());
                }
                Intent intentD2 = kVar.d();
                if (intentD2 != null && (extras = intentD2.getExtras()) != null) {
                    bundle.putBundle("extra", extras);
                }
            }
            s sVar = f.this.pendingPromise;
            if (sVar != null) {
                sVar.resolve(bundle);
            }
            f.this.pendingPromise = null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Activity) obj, (k) obj2);
            return D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context q() throws T9.k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new T9.k();
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a fVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoIntentLauncher");
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(String.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(String.class), false, d.f4616q), a0VarP);
            }
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(IntentLauncherParams.class), bool));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(E.b(IntentLauncherParams.class), false, e.f4617q), a0VarP);
            }
            dVar.n().put("startActivity", new U9.f("startActivity", new C1967b[]{c1967b, c1967b2}, new C0058f()));
            a0 a0VarP2 = dVar.p();
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new P(E.b(String.class), false, g.f4619q), a0VarP2);
            }
            C1967b[] c1967bArr = {c1967b3};
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(D.class));
            if (x10 == null) {
                x10 = new X(E.b(D.class));
                y10.a().put(E.b(D.class), x10);
            }
            dVar.s().put("openApplication", new r("openApplication", c1967bArr, x10, new h()));
            if (n.c(String.class, s.class)) {
                fVar = new U9.f("getApplicationIcon", new C1967b[0], new a());
            } else {
                a0 a0VarP3 = dVar.p();
                C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
                if (c1967b4 == null) {
                    c1967b4 = new C1967b(new P(E.b(String.class), false, b.f4614q), a0VarP3);
                }
                C1967b[] c1967bArr2 = {c1967b4};
                c cVar = new c();
                if (n.c(String.class, Integer.TYPE)) {
                    nVar = new l("getApplicationIcon", c1967bArr2, cVar);
                } else if (n.c(String.class, Boolean.TYPE)) {
                    nVar = new U9.h("getApplicationIcon", c1967bArr2, cVar);
                } else if (n.c(String.class, Double.TYPE)) {
                    nVar = new U9.i("getApplicationIcon", c1967bArr2, cVar);
                } else if (n.c(String.class, Float.TYPE)) {
                    nVar = new j("getApplicationIcon", c1967bArr2, cVar);
                } else {
                    nVar = n.c(String.class, String.class) ? new U9.n("getApplicationIcon", c1967bArr2, cVar) : new U9.s("getApplicationIcon", c1967bArr2, cVar);
                }
                fVar = nVar;
            }
            dVar.n().put("getApplicationIcon", fVar);
            Map mapY = dVar.y();
            S9.f fVar2 = S9.f.ON_ACTIVITY_RESULT;
            mapY.put(fVar2, new S9.e(fVar2, new i()));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
