package com.facebook.react.devsupport;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.AbstractC2082o;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.JavascriptException;
import com.facebook.react.modules.core.RCTNativeAppEventEmitter;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class O implements M5.e {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final a f29366E = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f29367A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f29368B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f29369C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final List f29370D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0 f29372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M5.b f29374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f29375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final E5.i f29376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private M5.c f29377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private M5.h f29378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ReactContext f29379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p007a6.a f29380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C2065t f29381k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f29382l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private M5.j[] f29383m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private M5.f f29384n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f29385o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final E5.f f29386p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final BroadcastReceiver f29387q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final LinkedHashMap f29388r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final File f29389s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final File f29390t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final DefaultJSExceptionHandler f29391u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private E5.h f29392v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AlertDialog f29393w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private C2059m f29394x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f29395y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f29396z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(Context context) {
            return context.getPackageName() + ".RELOAD_APP_ACTION";
        }

        private a() {
        }
    }

    public static final class b implements SharedPreferencesOnSharedPreferenceChangeListenerC2064s.b {
        b() {
        }

        @Override // com.facebook.react.devsupport.SharedPreferencesOnSharedPreferenceChangeListenerC2064s.b
        public void a() {
            O.this.q0();
        }
    }

    public static final class c implements C2065t.c {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(O o10) {
            o10.B();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(O o10) {
            o10.x();
        }

        @Override // com.facebook.react.devsupport.C2065t.c
        public void a() {
            O.this.f29369C = true;
        }

        @Override // com.facebook.react.devsupport.C2065t.c
        public void b() {
            final O o10 = O.this;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.Q
                @Override // java.lang.Runnable
                public final void run() {
                    O.c.h(o10);
                }
            });
        }

        @Override // com.facebook.react.devsupport.C2065t.c
        public void c() {
            if (!InspectorFlags.getFuseboxEnabled()) {
                O.this.f0().m();
            }
            final O o10 = O.this;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.P
                @Override // java.lang.Runnable
                public final void run() {
                    O.c.i(o10);
                }
            });
        }

        @Override // com.facebook.react.devsupport.C2065t.c
        public void d() {
            O.this.f29369C = false;
        }

        @Override // com.facebook.react.devsupport.C2065t.c
        public Map e() {
            return O.this.f29375e;
        }
    }

    public static final class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            p026bb.n.g(context, "context");
            p026bb.n.g(intent, "intent");
            if (p026bb.n.c(O.f29366E.b(context), intent.getAction())) {
                O.this.x();
            }
        }
    }

    public static final class e implements M5.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2048b.a f29401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ M5.a f29402c;

        e(C2048b.a aVar, M5.a aVar2) {
            this.f29401b = aVar;
            this.f29402c = aVar2;
        }

        @Override // M5.b
        public void a() {
            O.this.k0();
            M5.b bVar = O.this.f29374d;
            if (bVar != null) {
                bVar.a();
            }
            ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_END, this.f29401b.c());
            this.f29402c.a();
        }

        @Override // M5.b
        public void b(Exception exc) {
            p026bb.n.g(exc, "cause");
            O.this.k0();
            M5.b bVar = O.this.f29374d;
            if (bVar != null) {
                bVar.b(exc);
            }
            p146k4.a.n("ReactNative", "Unable to download JS bundle", exc);
            O.this.s0(exc);
            this.f29402c.b(exc);
        }

        @Override // M5.b
        public void c(String str, Integer num, Integer num2) {
            M5.c cVarE0 = O.this.e0();
            if (cVarE0 != null) {
                cVarE0.b(str, num, num2);
            }
            M5.b bVar = O.this.f29374d;
            if (bVar != null) {
                bVar.c(str, num, num2);
            }
        }
    }

    public static final class f extends ArrayAdapter {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Set f29403q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Activity activity, Set set, String[] strArr) {
            super(activity, R.layout.simple_list_item_1, strArr);
            this.f29403q = set;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            p026bb.n.g(viewGroup, "parent");
            View view2 = super.getView(i10, view, viewGroup);
            p026bb.n.f(view2, "getView(...)");
            view2.setEnabled(isEnabled(i10));
            return view2;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return !this.f29403q.contains(getItem(i10));
        }
    }

    public O(Context context, l0 l0Var, String str, boolean z10, M5.i iVar, M5.b bVar, int i10, Map map, E5.i iVar2, M5.c cVar, M5.h hVar) {
        p026bb.n.g(context, "applicationContext");
        p026bb.n.g(l0Var, "reactInstanceDevHelper");
        this.f29371a = context;
        this.f29372b = l0Var;
        this.f29373c = str;
        this.f29374d = bVar;
        this.f29375e = map;
        this.f29376f = iVar2;
        this.f29377g = cVar;
        this.f29378h = hVar;
        SharedPreferencesOnSharedPreferenceChangeListenerC2064s sharedPreferencesOnSharedPreferenceChangeListenerC2064s = new SharedPreferencesOnSharedPreferenceChangeListenerC2064s(context, new b());
        this.f29380j = sharedPreferencesOnSharedPreferenceChangeListenerC2064s;
        this.f29381k = new C2065t(sharedPreferencesOnSharedPreferenceChangeListenerC2064s, context, sharedPreferencesOnSharedPreferenceChangeListenerC2064s.i());
        this.f29386p = new E5.f(new E5.f.a() { // from class: com.facebook.react.devsupport.x
            @Override // E5.f.a
            public final void a() {
                O.x0(this.f29568a);
            }
        }, i10);
        this.f29387q = new d();
        this.f29388r = new LinkedHashMap();
        this.f29391u = new DefaultJSExceptionHandler();
        this.f29370D = new ArrayList();
        String strJ0 = j0();
        this.f29389s = new File(context.getFilesDir(), strJ0 + "ReactNativeDevBundle.js");
        String lowerCase = strJ0.toLowerCase(Locale.ROOT);
        p026bb.n.f(lowerCase, "toLowerCase(...)");
        File dir = context.getDir(lowerCase + "_dev_js_split_bundles", 0);
        p026bb.n.f(dir, "getDir(...)");
        this.f29390t = dir;
        q(z10);
        if (this.f29377g == null) {
            this.f29377g = new C2063q(l0Var);
        }
        if (this.f29378h == null) {
            this.f29378h = new j0(new p073f1.i() { // from class: com.facebook.react.devsupport.y
                @Override // p073f1.i
                public final Object get() {
                    return O.Y(this.f29569a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(O o10, String str) {
        p026bb.n.g(str, "host");
        o10.f29380j.i().d(str);
        o10.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(O o10) {
        p007a6.a aVar = o10.f29380j;
        aVar.b(!aVar.a());
        o10.f29372b.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(O o10) {
        boolean zE = o10.f29380j.e();
        o10.f29380j.c(!zE);
        ReactContext reactContext = o10.f29379i;
        if (reactContext != null) {
            if (zE) {
                HMRClient hMRClient = (HMRClient) reactContext.getJSModule(HMRClient.class);
                if (hMRClient != null) {
                    hMRClient.disable();
                }
            } else {
                HMRClient hMRClient2 = (HMRClient) reactContext.getJSModule(HMRClient.class);
                if (hMRClient2 != null) {
                    hMRClient2.enable();
                }
            }
        }
        if (zE || o10.f29380j.h()) {
            return;
        }
        Context context = o10.f29371a;
        Toast.makeText(context, context.getString(AbstractC2082o.f29815n), 1).show();
        o10.f29380j.k(true);
        o10.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(O o10) {
        if (!o10.f29380j.d()) {
            Activity activityA = o10.f29372b.a();
            if (activityA == null) {
                p146k4.a.m("ReactNative", "Unable to get reference to react activity");
            } else {
                C2059m.f29475d.d(activityA);
            }
        }
        p007a6.a aVar = o10.f29380j;
        aVar.j(!aVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(O o10) {
        Intent intent = new Intent(o10.f29371a, (Class<?>) AbstractC2066u.class);
        intent.setFlags(268435456);
        o10.f29371a.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(M5.d[] dVarArr, O o10, DialogInterface dialogInterface, int i10) {
        dVarArr[i10].a();
        o10.f29393w = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(O o10, DialogInterface dialogInterface) {
        o10.f29393w = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(O o10) {
        if (!o10.f29380j.h() && o10.f29380j.e()) {
            Context context = o10.f29371a;
            Toast.makeText(context, context.getString(AbstractC2082o.f29814m), 1).show();
            o10.f29380j.c(false);
        }
        o10.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(O o10) {
        o10.D();
    }

    private final void J0(final String str, final M5.j[] jVarArr, final int i10, final M5.f fVar) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.v
            @Override // java.lang.Runnable
            public final void run() {
                O.K0(this.f29559q, str, jVarArr, i10, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(O o10, String str, M5.j[] jVarArr, int i10, M5.f fVar) {
        E5.h hVar;
        o10.N0(str, jVarArr, i10, fVar);
        if (o10.f29392v == null) {
            E5.h hVarD = o10.d(NativeRedBoxSpec.NAME);
            if (hVarD == null) {
                hVarD = new r0(o10);
                hVarD.e(NativeRedBoxSpec.NAME);
            }
            o10.f29392v = hVarD;
        }
        E5.h hVar2 = o10.f29392v;
        if ((hVar2 == null || !hVar2.a()) && (hVar = o10.f29392v) != null) {
            hVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(O o10) {
        p007a6.a aVar = o10.f29380j;
        aVar.b(!aVar.a());
        o10.f29372b.g();
    }

    private final void N0(String str, M5.j[] jVarArr, int i10, M5.f fVar) {
        this.f29382l = str;
        this.f29383m = jVarArr;
        this.f29385o = i10;
        this.f29384n = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context Y(O o10) {
        Activity activityA = o10.f29372b.a();
        if (activityA == null || activityA.isFinishing()) {
            return null;
        }
        return activityA;
    }

    private final void d0(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, boolean z10) {
        if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
            context.registerReceiver(broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, z10 ? 2 : 4);
        }
    }

    private final String h0() {
        try {
            return this.f29372b.c().toString();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    private final void l0() {
        AlertDialog alertDialog = this.f29393w;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.f29393w = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(O o10, M5.g gVar) {
        o10.f29381k.v(gVar);
    }

    private final void n0(Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            message = "Exception in native call from JS";
        }
        StringBuilder sb2 = new StringBuilder(message);
        for (Throwable cause = exc.getCause(); cause != null; cause = cause.getCause()) {
            sb2.append("\n\n");
            sb2.append(cause.getMessage());
        }
        if (!(exc instanceof JavascriptException)) {
            L0(sb2.toString(), exc);
        } else {
            p146k4.a.n("ReactNative", "Exception in native call from JS", exc);
            J0(exc.getMessage(), new M5.j[0], -1, M5.f.JS);
        }
    }

    private final void o0() {
        M5.c cVar;
        UiThreadUtil.assertOnUiThread();
        if (!this.f29368B) {
            C2059m c2059m = this.f29394x;
            if (c2059m != null) {
                c2059m.b(false);
            }
            if (this.f29367A) {
                this.f29386p.f();
                this.f29367A = false;
            }
            if (this.f29396z) {
                this.f29371a.unregisterReceiver(this.f29387q);
                this.f29396z = false;
            }
            o();
            l0();
            M5.c cVar2 = this.f29377g;
            if (cVar2 != null) {
                cVar2.c();
            }
            this.f29381k.j();
            return;
        }
        C2059m c2059m2 = this.f29394x;
        if (c2059m2 != null) {
            c2059m2.b(this.f29380j.d());
        }
        if (!this.f29367A) {
            Object systemService = this.f29371a.getSystemService("sensor");
            p026bb.n.e(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            this.f29386p.e((SensorManager) systemService);
            this.f29367A = true;
        }
        if (!this.f29396z) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(f29366E.b(this.f29371a));
            d0(this.f29371a, this.f29387q, intentFilter, true);
            this.f29396z = true;
        }
        if (this.f29395y && (cVar = this.f29377g) != null) {
            cVar.a("Reloading...");
        }
        this.f29381k.y(getClass().getSimpleName(), new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(O o10) {
        o10.o0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(final Exception exc) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.E
            @Override // java.lang.Runnable
            public final void run() {
                O.t0(exc, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(Exception exc, O o10) {
        if (exc instanceof E5.c) {
            o10.L0(exc.getMessage(), exc);
        } else {
            o10.L0(o10.f29371a.getString(AbstractC2082o.f29823v), exc);
        }
    }

    private final void u0(ReactContext reactContext) {
        if (this.f29379i == reactContext) {
            return;
        }
        this.f29379i = reactContext;
        C2059m c2059m = this.f29394x;
        if (c2059m != null) {
            c2059m.b(false);
        }
        if (reactContext != null) {
            this.f29394x = new C2059m(reactContext);
        }
        if (reactContext != null) {
            try {
                URL url = new URL(s());
                String path = url.getPath();
                if (path != null) {
                    path = path.substring(1);
                    p026bb.n.f(path, "substring(...)");
                }
                ((HMRClient) reactContext.getJSModule(HMRClient.class)).setup("android", path, url.getHost(), url.getPort() != -1 ? url.getPort() : url.getDefaultPort(), this.f29380j.e(), url.getProtocol());
            } catch (MalformedURLException e10) {
                L0(e10.getMessage(), e10);
            }
        }
        q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(O o10, boolean z10) {
        o10.f29380j.j(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(O o10, boolean z10) {
        o10.f29380j.c(z10);
        o10.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(O o10) {
        o10.B();
    }

    private final void y0(String str) {
        try {
            URL url = new URL(str);
            int port = url.getPort() != -1 ? url.getPort() : url.getDefaultPort();
            M5.c cVar = this.f29377g;
            if (cVar != null) {
                String string = this.f29371a.getString(AbstractC2082o.f29818q, url.getHost() + ":" + port);
                p026bb.n.f(string, "getString(...)");
                cVar.a(string);
            }
            this.f29395y = true;
        } catch (MalformedURLException e10) {
            p146k4.a.m("ReactNative", "Bundle url format is invalid. \n\n" + e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(final O o10) {
        Activity activityA = o10.f29372b.a();
        if (activityA == null || activityA.isFinishing()) {
            p146k4.a.m("ReactNative", "Unable to launch change bundle location because react activity is not available");
        } else {
            C2053g.f29457a.e(activityA, o10.f29380j, new C2053g.a() { // from class: com.facebook.react.devsupport.D
                @Override // com.facebook.react.devsupport.C2053g.a
                public final void a(String str) {
                    O.A0(this.f29352a, str);
                }
            });
        }
    }

    @Override // M5.e
    public boolean A() {
        if (this.f29368B && this.f29389s.exists()) {
            try {
                String packageName = this.f29371a.getPackageName();
                PackageManager packageManager = this.f29371a.getPackageManager();
                if (packageManager != null) {
                    if (this.f29389s.lastModified() > packageManager.getPackageInfo(packageName, 0).lastUpdateTime) {
                        p026bb.I i10 = p026bb.I.f27321a;
                        String str = String.format(Locale.US, "/data/local/tmp/exopackage/%s//secondary-dex", Arrays.copyOf(new Object[]{packageName}, 1));
                        p026bb.n.f(str, "format(...)");
                        File file = new File(str);
                        return !file.exists() || this.f29389s.lastModified() > file.lastModified();
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                p146k4.a.m("ReactNative", "DevSupport is unable to get current app info");
            }
        }
        return false;
    }

    @Override // M5.e
    public void B() {
        RCTNativeAppEventEmitter rCTNativeAppEventEmitter;
        if (this.f29393w == null && this.f29368B && !ActivityManager.isUserAMonkey()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashSet hashSet = new HashSet();
            linkedHashMap.put(this.f29371a.getString(AbstractC2082o.f29822u), new M5.d() { // from class: com.facebook.react.devsupport.F
                @Override // M5.d
                public final void a() {
                    O.H0(this.f29355a);
                }
            });
            if (this.f29380j.f()) {
                boolean z10 = this.f29369C;
                String string = this.f29371a.getString(z10 ? AbstractC2082o.f29809h : AbstractC2082o.f29810i);
                p026bb.n.f(string, "getString(...)");
                if (!z10) {
                    hashSet.add(string);
                }
                linkedHashMap.put(string, new M5.d() { // from class: com.facebook.react.devsupport.G
                    @Override // M5.d
                    public final void a() {
                        O.I0(this.f29356a);
                    }
                });
            }
            linkedHashMap.put(this.f29371a.getString(AbstractC2082o.f29803b), new M5.d() { // from class: com.facebook.react.devsupport.H
                @Override // M5.d
                public final void a() {
                    O.z0(this.f29357a);
                }
            });
            linkedHashMap.put(this.f29371a.getString(AbstractC2082o.f29817p), new M5.d() { // from class: com.facebook.react.devsupport.I
                @Override // M5.d
                public final void a() {
                    O.B0(this.f29358a);
                }
            });
            String string2 = this.f29380j.e() ? this.f29371a.getString(AbstractC2082o.f29816o) : this.f29371a.getString(AbstractC2082o.f29813l);
            p026bb.n.d(string2);
            linkedHashMap.put(string2, new M5.d() { // from class: com.facebook.react.devsupport.J
                @Override // M5.d
                public final void a() {
                    O.C0(this.f29360a);
                }
            });
            String string3 = this.f29380j.d() ? this.f29371a.getString(AbstractC2082o.f29821t) : this.f29371a.getString(AbstractC2082o.f29820s);
            p026bb.n.d(string3);
            linkedHashMap.put(string3, new M5.d() { // from class: com.facebook.react.devsupport.K
                @Override // M5.d
                public final void a() {
                    O.D0(this.f29361a);
                }
            });
            linkedHashMap.put(this.f29371a.getString(AbstractC2082o.f29824w), new M5.d() { // from class: com.facebook.react.devsupport.L
                @Override // M5.d
                public final void a() {
                    O.E0(this.f29362a);
                }
            });
            if (!this.f29388r.isEmpty()) {
                linkedHashMap.putAll(this.f29388r);
            }
            Collection collectionValues = linkedHashMap.values();
            p026bb.n.f(collectionValues, "<get-values>(...)");
            final M5.d[] dVarArr = (M5.d[]) collectionValues.toArray(new M5.d[0]);
            Activity activityA = this.f29372b.a();
            if (activityA == null || activityA.isFinishing()) {
                p146k4.a.m("ReactNative", "Unable to launch dev options menu because react activity isn't available");
                return;
            }
            LinearLayout linearLayout = new LinearLayout(activityA);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(activityA);
            textView.setText(activityA.getString(AbstractC2082o.f29811j, j0()));
            textView.setPadding(0, 50, 0, 0);
            textView.setGravity(17);
            textView.setTextSize(16.0f);
            textView.setTypeface(textView.getTypeface(), 1);
            linearLayout.addView(textView);
            String strH0 = h0();
            if (strH0 != null) {
                TextView textView2 = new TextView(activityA);
                textView2.setText(activityA.getString(AbstractC2082o.f29812k, strH0));
                textView2.setPadding(0, 20, 0, 0);
                textView2.setGravity(17);
                textView2.setTextSize(14.0f);
                linearLayout.addView(textView2);
            }
            Set setKeySet = linkedHashMap.keySet();
            p026bb.n.f(setKeySet, "<get-keys>(...)");
            AlertDialog alertDialogCreate = new AlertDialog.Builder(activityA).setCustomTitle(linearLayout).setAdapter(new f(activityA, hashSet, (String[]) setKeySet.toArray(new String[0])), new DialogInterface.OnClickListener() { // from class: com.facebook.react.devsupport.M
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    O.F0(dVarArr, this, dialogInterface, i10);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.react.devsupport.N
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    O.G0(this.f29365q, dialogInterface);
                }
            }).create();
            this.f29393w = alertDialogCreate;
            if (alertDialogCreate != null) {
                alertDialogCreate.show();
            }
            ReactContext reactContext = this.f29379i;
            if (reactContext == null || (rCTNativeAppEventEmitter = (RCTNativeAppEventEmitter) reactContext.getJSModule(RCTNativeAppEventEmitter.class)) == null) {
                return;
            }
            rCTNativeAppEventEmitter.emit("RCTDevMenuShown", null);
        }
    }

    @Override // M5.e
    public void C(ReactContext reactContext) {
        p026bb.n.g(reactContext, "reactContext");
        if (reactContext == this.f29379i) {
            u0(null);
        }
        System.gc();
    }

    @Override // M5.e
    public void D() {
        this.f29381k.w(this.f29379i, this.f29371a.getString(AbstractC2082o.f29819r));
    }

    @Override // M5.e
    public void E(String str, M5.d dVar) {
        p026bb.n.g(str, "optionName");
        p026bb.n.g(dVar, "optionHandler");
        this.f29388r.put(str, dVar);
    }

    public void L0(String str, Throwable th) {
        p026bb.n.g(th, "e");
        p146k4.a.n("ReactNative", "Exception in native call", th);
        J0(str, u0.a(th), -1, M5.f.NATIVE);
    }

    @Override // M5.e
    public Activity a() {
        return this.f29372b.a();
    }

    @Override // M5.e
    public View b(String str) {
        p026bb.n.g(str, "appKey");
        return this.f29372b.b(str);
    }

    @Override // M5.e
    public void c(final boolean z10) {
        if (this.f29368B) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.A
                @Override // java.lang.Runnable
                public final void run() {
                    O.w0(this.f29341q, z10);
                }
            });
        }
    }

    @Override // M5.e
    public E5.h d(String str) {
        p026bb.n.g(str, "moduleName");
        E5.i iVar = this.f29376f;
        if (iVar != null) {
            return iVar.d(str);
        }
        return null;
    }

    @Override // M5.e
    public void e(View view) {
        if (view != null) {
            this.f29372b.e(view);
        }
    }

    public final M5.c e0() {
        return this.f29377g;
    }

    @Override // M5.e
    public void f() {
        M5.h hVar = this.f29378h;
        if (hVar != null) {
            hVar.f();
        }
    }

    public final C2065t f0() {
        return this.f29381k;
    }

    @Override // M5.e
    public void g() {
        if (this.f29368B) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.B
                @Override // java.lang.Runnable
                public final void run() {
                    O.M0(this.f29343q);
                }
            });
        }
    }

    public final String g0() {
        return this.f29373c;
    }

    @Override // M5.e
    public void h(String str, M5.e.a aVar) {
        p026bb.n.g(str, "message");
        p026bb.n.g(aVar, "listener");
        M5.h hVar = this.f29378h;
        if (hVar != null) {
            hVar.h(str, aVar);
        }
    }

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception exc) {
        p026bb.n.g(exc, "e");
        if (this.f29368B) {
            n0(exc);
        } else {
            this.f29391u.handleException(exc);
        }
    }

    @Override // M5.e
    public final ReactContext i() {
        return this.f29379i;
    }

    public final l0 i0() {
        return this.f29372b;
    }

    @Override // M5.e
    public void j(final boolean z10) {
        if (this.f29368B) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.w
                @Override // java.lang.Runnable
                public final void run() {
                    O.v0(this.f29566q, z10);
                }
            });
        }
    }

    protected abstract String j0();

    @Override // M5.e
    public String k() {
        String absolutePath = this.f29389s.getAbsolutePath();
        p026bb.n.f(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    protected final void k0() {
        M5.c cVar = this.f29377g;
        if (cVar != null) {
            cVar.c();
        }
        this.f29395y = false;
    }

    @Override // M5.e
    public final String l() {
        return this.f29382l;
    }

    @Override // M5.e
    public void m() {
        this.f29381k.i();
    }

    @Override // M5.e
    public final boolean n() {
        return this.f29368B;
    }

    @Override // M5.e
    public void o() {
        E5.h hVar = this.f29392v;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // M5.e
    public Pair p(Pair pair) {
        p026bb.n.g(pair, "errorInfo");
        Iterator it = this.f29370D.iterator();
        if (!it.hasNext()) {
            return pair;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    public void p0(String str, M5.a aVar) {
        p026bb.n.g(str, "bundleURL");
        p026bb.n.g(aVar, "callback");
        ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_START);
        y0(str);
        C2048b.a aVar2 = new C2048b.a();
        C2065t.o(this.f29381k, new e(aVar2, aVar), this.f29389s, str, aVar2, null, 16, null);
    }

    @Override // M5.e
    public final void q(boolean z10) {
        this.f29368B = z10;
        q0();
    }

    public void q0() {
        if (UiThreadUtil.isOnUiThread()) {
            o0();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.C
                @Override // java.lang.Runnable
                public final void run() {
                    O.r0(this.f29344q);
                }
            });
        }
    }

    @Override // M5.e
    public final M5.f r() {
        return this.f29384n;
    }

    @Override // M5.e
    public String s() {
        String strU;
        String str = this.f29373c;
        return (str == null || (strU = this.f29381k.u(str)) == null) ? "" : strU;
    }

    @Override // M5.e
    public M5.i t() {
        return null;
    }

    @Override // M5.e
    public void u() {
        if (this.f29368B) {
            this.f29381k.x();
        }
    }

    @Override // M5.e
    public final M5.j[] v() {
        return this.f29383m;
    }

    @Override // M5.e
    public void w(ReactContext reactContext) {
        p026bb.n.g(reactContext, "reactContext");
        u0(reactContext);
    }

    @Override // M5.e
    public void y(final M5.g gVar) {
        p026bb.n.g(gVar, "callback");
        new Runnable() { // from class: com.facebook.react.devsupport.z
            @Override // java.lang.Runnable
            public final void run() {
                O.m0(this.f29570q, gVar);
            }
        }.run();
    }

    @Override // M5.e
    public final p007a6.a z() {
        return this.f29380j;
    }
}
