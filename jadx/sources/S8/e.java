package S8;

import Ma.D;
import Ma.v;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Z5.g;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import com.facebook.react.bridge.BaseJavaModule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Pair;
import p026bb.n;
import p067e9.f;

/* JADX INFO: loaded from: classes2.dex */
public class e implements p067e9.d, I9.a, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p067e9.a f16222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private I9.c f16224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f16225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Queue f16226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private I9.c f16227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SharedPreferences f16228h;

    public e(Context context) {
        n.g(context, "context");
        this.f16221a = context;
        this.f16226f = new LinkedList();
    }

    private final int A(String str) {
        Activity activityA;
        p067e9.a aVar = this.f16222b;
        return (aVar == null || (activityA = aVar.a()) == null || !(activityA instanceof Z5.f)) ? B(str) : V0.b.a(activityA, str);
    }

    private final I9.b C(String str, int i10) {
        I9.d dVar;
        if (i10 == 0) {
            dVar = I9.d.GRANTED;
        } else {
            dVar = z(str) ? I9.d.DENIED : I9.d.UNDETERMINED;
        }
        return new I9.b(dVar, dVar == I9.d.DENIED ? v(str) : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(p024b9.d dVar, Map map) {
        boolean z10;
        boolean z11;
        String strF;
        n.g(map, "permissionsMap");
        boolean z12 = false;
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = true;
                    break;
                } else if (((I9.b) ((Map.Entry) it.next()).getValue()).b() != I9.d.GRANTED) {
                    z10 = false;
                    break;
                }
            }
        } else {
            z10 = true;
            break;
        }
        if (map.isEmpty()) {
            z11 = false;
        } else {
            if (!map.isEmpty()) {
                Iterator it2 = map.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((I9.b) ((Map.Entry) it2.next()).getValue()).b() != I9.d.DENIED) {
                            z11 = false;
                        }
                    }
                }
            }
            z11 = true;
        }
        if (!map.isEmpty()) {
            Iterator it3 = map.entrySet().iterator();
            do {
                if (!it3.hasNext()) {
                    z12 = true;
                    break;
                }
            } while (((I9.b) ((Map.Entry) it3.next()).getValue()).a());
        } else {
            z12 = true;
            break;
        }
        Bundle bundle = new Bundle();
        bundle.putString("expires", "never");
        if (z10) {
            strF = I9.d.GRANTED.f();
        } else {
            strF = z11 ? I9.d.DENIED.f() : I9.d.UNDETERMINED.f();
        }
        bundle.putString("status", strF);
        bundle.putBoolean("canAskAgain", z12);
        bundle.putBoolean("granted", z10);
        dVar.resolve(bundle);
    }

    private final boolean F() {
        return Settings.System.canWrite(this.f16221a.getApplicationContext());
    }

    private final boolean G(String str) {
        if (n.c(str, "android.permission.WRITE_SETTINGS")) {
            return F();
        }
        return A(str) == 0;
    }

    private final Map H(String[] strArr, int[] iArr) {
        HashMap map = new HashMap();
        for (Pair pair : AbstractC1193n.Y0(iArr, strArr)) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            String str = (String) pair.getSecond();
            map.put(str, C(str, iIntValue));
        }
        return map;
    }

    private final void p(String[] strArr) {
        SharedPreferences sharedPreferences = this.f16228h;
        if (sharedPreferences == null) {
            n.t("mAskedPermissionsCache");
            sharedPreferences = null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str : strArr) {
            editorEdit.putBoolean(str, true);
        }
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(e eVar, I9.c cVar, Map map) {
        int i10 = eVar.F() ? 0 : -1;
        n.d(map);
        map.put("android.permission.WRITE_SETTINGS", eVar.C("android.permission.WRITE_SETTINGS", i10));
        cVar.a(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(e eVar, p024b9.d dVar, String[] strArr, Map map) {
        eVar.h(dVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    private final void u() {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f16221a.getPackageName()));
        intent.addFlags(268435456);
        this.f16223c = true;
        this.f16221a.startActivity(intent);
    }

    private final boolean v(String str) {
        Activity activityA;
        p067e9.a aVar = this.f16222b;
        return (aVar == null || (activityA = aVar.a()) == null || !U0.b.r(activityA, str)) ? false : true;
    }

    private final g w() {
        return new g() { // from class: S8.a
            @Override // Z5.g
            public final boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
                return e.x(this.f16214q, i10, strArr, iArr);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(e eVar, int i10, String[] strArr, int[] iArr) {
        n.g(strArr, "receivePermissions");
        n.g(iArr, "grantResults");
        if (i10 != 13) {
            return false;
        }
        synchronized (eVar) {
            try {
                I9.c cVar = eVar.f16227g;
                if (cVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cVar.a(eVar.H(strArr, iArr));
                eVar.f16227g = null;
                Pair pair = (Pair) eVar.f16226f.poll();
                if (pair != null) {
                    p067e9.a aVar = eVar.f16222b;
                    Activity activityA = aVar != null ? aVar.a() : null;
                    Z5.f fVar = activityA instanceof Z5.f ? (Z5.f) activityA : null;
                    if (fVar != null) {
                        eVar.f16227g = (I9.c) pair.d();
                        fVar.w((String[]) pair.c(), 13, eVar.w());
                        return false;
                    }
                    I9.c cVar2 = (I9.c) pair.d();
                    String[] strArr2 = (String[]) pair.c();
                    int length = ((Object[]) pair.c()).length;
                    int[] iArr2 = new int[length];
                    for (int i11 = 0; i11 < length; i11++) {
                        iArr2[i11] = -1;
                    }
                    cVar2.a(eVar.H(strArr2, iArr2));
                    for (Pair pair2 : eVar.f16226f) {
                        I9.c cVar3 = (I9.c) pair2.d();
                        String[] strArr3 = (String[]) pair2.c();
                        int length2 = ((Object[]) pair2.c()).length;
                        int[] iArr3 = new int[length2];
                        for (int i12 = 0; i12 < length2; i12++) {
                            iArr3[i12] = -1;
                        }
                        cVar3.a(eVar.H(strArr3, iArr3));
                    }
                    eVar.f16226f.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean z(String str) {
        SharedPreferences sharedPreferences = this.f16228h;
        if (sharedPreferences == null) {
            n.t("mAskedPermissionsCache");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean(str, false);
    }

    protected int B(String str) {
        n.g(str, "permission");
        return V0.b.a(this.f16221a, str);
    }

    public void D(I9.c cVar, String... strArr) {
        n.g(cVar, "responseListener");
        n.g(strArr, "permissions");
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(Integer.valueOf(G(str) ? 0 : -1));
        }
        cVar.a(H(strArr, AbstractC1199u.T0(arrayList)));
    }

    @Override // I9.a
    public boolean a(String... strArr) {
        n.g(strArr, "permissions");
        for (String str : strArr) {
            if (!G(str)) {
                return false;
            }
        }
        return true;
    }

    @Override // I9.a
    public void b(final p024b9.d dVar, final String... strArr) {
        n.g(dVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        n.g(strArr, "permissions");
        r(new I9.c() { // from class: S8.b
            @Override // I9.c
            public final void a(Map map) {
                e.t(this.f16215a, dVar, strArr, map);
            }
        }, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p067e9.k
    public void c(p024b9.b bVar) {
        n.g(bVar, "moduleRegistry");
        p067e9.a aVar = (p067e9.a) bVar.b(p067e9.a.class);
        if (aVar == null) {
            throw new IllegalStateException("Couldn't find implementation for ActivityProvider.");
        }
        this.f16222b = aVar;
        ((p081f9.c) bVar.b(p081f9.c.class)).b(this);
        this.f16228h = this.f16221a.getApplicationContext().getSharedPreferences("expo.modules.permissions.asked", 0);
    }

    @Override // p067e9.d
    public List e() {
        return AbstractC1199u.e(I9.a.class);
    }

    @Override // I9.a
    public boolean f(String str) {
        n.g(str, "permission");
        try {
            PackageInfo packageInfo = this.f16221a.getPackageManager().getPackageInfo(this.f16221a.getPackageName(), 4096);
            if (packageInfo != null) {
                String[] strArr = packageInfo.requestedPermissions;
                n.d(strArr);
                return AbstractC1193n.M(strArr, str);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    @Override // I9.a
    public void h(final p024b9.d dVar, String... strArr) {
        n.g(dVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        n.g(strArr, "permissions");
        D(new I9.c() { // from class: S8.c
            @Override // I9.c
            public final void a(Map map) {
                e.E(dVar, map);
            }
        }, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p067e9.f
    public void onHostResume() {
        if (this.f16223c) {
            this.f16223c = false;
            I9.c cVar = this.f16224d;
            n.d(cVar);
            String[] strArr = this.f16225e;
            n.d(strArr);
            this.f16224d = null;
            this.f16225e = null;
            if (strArr.length == 0) {
                cVar.a(new LinkedHashMap());
            } else {
                q(strArr, cVar);
            }
        }
    }

    protected void q(String[] strArr, I9.c cVar) {
        n.g(strArr, "permissions");
        n.g(cVar, "listener");
        y((String[]) Arrays.copyOf(strArr, strArr.length), cVar);
    }

    public void r(final I9.c cVar, String... strArr) {
        n.g(cVar, "responseListener");
        n.g(strArr, "permissions");
        if (strArr.length == 0) {
            cVar.a(new LinkedHashMap());
            return;
        }
        if (!AbstractC1193n.M(strArr, "android.permission.WRITE_SETTINGS")) {
            q(strArr, cVar);
            return;
        }
        List listR0 = AbstractC1193n.R0(strArr);
        listR0.remove("android.permission.WRITE_SETTINGS");
        String[] strArr2 = (String[]) listR0.toArray(new String[0]);
        I9.c cVar2 = new I9.c() { // from class: S8.d
            @Override // I9.c
            public final void a(Map map) {
                e.s(this.f16219a, cVar, map);
            }
        };
        if (F()) {
            if (strArr2.length == 0) {
                cVar2.a(new LinkedHashMap());
                return;
            } else {
                q(strArr2, cVar2);
                return;
            }
        }
        if (this.f16224d != null) {
            throw new IllegalStateException("Another permissions request is in progress. Await the old request and then try again.");
        }
        this.f16224d = cVar2;
        this.f16225e = strArr2;
        p(new String[]{"android.permission.WRITE_SETTINGS"});
        u();
    }

    protected final void y(String[] strArr, I9.c cVar) {
        n.g(strArr, "permissions");
        n.g(cVar, "listener");
        p(strArr);
        p067e9.a aVar = this.f16222b;
        ComponentCallbacks2 componentCallbacks2A = aVar != null ? aVar.a() : null;
        if (!(componentCallbacks2A instanceof Z5.f)) {
            int length = strArr.length;
            int[] iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = -1;
            }
            cVar.a(H(strArr, iArr));
            return;
        }
        synchronized (this) {
            try {
                if (this.f16227g != null) {
                    this.f16226f.add(v.a(strArr, cVar));
                } else {
                    this.f16227g = cVar;
                    ((Z5.f) componentCallbacks2A).w(strArr, 13, w());
                    D d10 = D.f10906a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p067e9.f
    public void onHostDestroy() {
    }

    @Override // p067e9.f
    public void onHostPause() {
    }
}
