package Ba;

import L9.s;
import Ma.j;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.X;
import T9.k;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.react.bridge.BaseJavaModule;
import expo.modules.medialibrary.next.permissions.enums.GranularPermission;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import p026bb.H;
import p026bb.n;
import p166la.p;
import p166la.t;
import p250ra.g;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L9.c f2134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f2135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f2136c;

    public e(L9.c cVar) {
        n.g(cVar, "appContext");
        this.f2134a = cVar;
        this.f2135b = j.b(new p012ab.a() { // from class: Ba.c
            @Override // p012ab.a
            public final Object invoke() {
                return Boolean.valueOf(e.n(this.f2132q));
            }
        });
        this.f2136c = j.b(new p012ab.a() { // from class: Ba.d
            @Override // p012ab.a
            public final Object invoke() {
                return e.c(this.f2133q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(e eVar) {
        return eVar.m() ? AbstractC1199u.e(GranularPermission.AUDIO) : eVar.h(eVar.f(), AbstractC1199u.o(GranularPermission.PHOTO, GranularPermission.VIDEO, GranularPermission.AUDIO));
    }

    private final void d(Context context, List list) throws g {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GranularPermission granularPermission = (GranularPermission) it.next();
            if (!l(context, granularPermission.toManifestPermission())) {
                throw new g("You have requested the " + granularPermission + " permission, but it is not declared in AndroidManifest. Update expo-media-library config plugin to include the permission before requesting it.");
            }
        }
    }

    private final List e() {
        return (List) this.f2136c.getValue();
    }

    private final Context f() throws k {
        Context contextY = this.f2134a.y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    private final String[] g(boolean z10, List list) throws g {
        if (!z10) {
            return new String[0];
        }
        d(f(), list);
        return (String[]) AbstractC1199u.q(list.contains(GranularPermission.PHOTO) ? "android.permission.READ_MEDIA_IMAGES" : null, list.contains(GranularPermission.VIDEO) ? "android.permission.READ_MEDIA_VIDEO" : null, list.contains(GranularPermission.AUDIO) ? "android.permission.READ_MEDIA_AUDIO" : null).toArray(new String[0]);
    }

    private final List h(Context context, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (l(context, ((GranularPermission) obj).toManifestPermission())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final Set i(Context context) {
        Set setV0;
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null && (setV0 = AbstractC1193n.V0(strArr)) != null) {
                return setV0;
            }
            return X.d();
        } catch (PackageManager.NameNotFoundException unused) {
            return X.d();
        }
    }

    private final String[] j(boolean z10, List list) {
        int i10 = Build.VERSION.SDK_INT;
        boolean z11 = i10 >= 29 && p.f38880a.j(f(), "android.permission.ACCESS_MEDIA_LOCATION") && !(i10 >= 33 && list.size() == 1 && list.contains(GranularPermission.AUDIO));
        boolean z12 = i10 < 33 && p.f38880a.j(f(), "android.permission.WRITE_EXTERNAL_STORAGE");
        boolean z13 = i10 >= 33;
        boolean z14 = z13 && !z10;
        H h10 = new H(4);
        h10.a(z12 ? "android.permission.WRITE_EXTERNAL_STORAGE" : null);
        h10.a((z10 || z13) ? null : "android.permission.READ_EXTERNAL_STORAGE");
        h10.a(z11 ? "android.permission.ACCESS_MEDIA_LOCATION" : null);
        h10.b(g(z14, list));
        return (String[]) AbstractC1199u.q(h10.d(new String[h10.c()])).toArray(new String[0]);
    }

    private final boolean l(Context context, String str) {
        return i(context).contains(str);
    }

    private final boolean m() {
        return ((Boolean) this.f2135b.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(e eVar) {
        return Boolean.parseBoolean(eVar.f().getResources().getString(t.f38899a));
    }

    private final boolean o() {
        return Build.VERSION.SDK_INT >= 33;
    }

    private final boolean p() {
        return Build.VERSION.SDK_INT >= 34;
    }

    private final boolean q() {
        return Build.VERSION.SDK_INT <= 29;
    }

    private final void r(List list) throws g {
        if (m()) {
            if (list.contains(GranularPermission.PHOTO) || list.contains(GranularPermission.VIDEO)) {
                throw new g("Due to changes in Androids permission requirements, Expo Go can no longer provide full access to the media library. To test the full functionality of this module, you can create a development build");
            }
        }
    }

    public final void k(boolean z10, List list, s sVar) throws g {
        n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (list == null) {
            list = e();
        }
        r(list);
        I9.a aVarW = this.f2134a.w();
        a aVar = new a(list, sVar, new WeakReference(f()));
        String[] strArrJ = j(z10, list);
        I9.a.j(aVarW, aVar, (String[]) Arrays.copyOf(strArrJ, strArrJ.length));
    }

    public final void s(boolean z10, List list, s sVar) throws g {
        n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (list == null) {
            list = e();
        }
        r(list);
        I9.a aVarW = this.f2134a.w();
        a aVar = new a(list, sVar, new WeakReference(f()));
        String[] strArrJ = j(z10, list);
        I9.a.i(aVarW, aVar, (String[]) Arrays.copyOf(strArrJ, strArrJ.length));
    }

    public final void t(boolean z10) throws g {
        List<String> listE;
        if (q() && z10) {
            listE = AbstractC1199u.e("android.permission.WRITE_EXTERNAL_STORAGE");
        } else if (o()) {
            List listC = AbstractC1199u.c();
            List listE2 = e();
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listE2, 10));
            Iterator it = listE2.iterator();
            while (it.hasNext()) {
                arrayList.add(((GranularPermission) it.next()).toManifestPermission());
            }
            listC.addAll(arrayList);
            if (p()) {
                listC.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
            listE = AbstractC1199u.a(listC);
        } else {
            listE = AbstractC1199u.e("android.permission.READ_EXTERNAL_STORAGE");
        }
        if (listE == null || !listE.isEmpty()) {
            for (String str : listE) {
                I9.a aVarW = this.f2134a.w();
                boolean z11 = false;
                if (aVarW != null && aVarW.a(str)) {
                    z11 = true;
                }
                if (!z11) {
                    throw new g("Missing required system permissions");
                }
            }
        }
    }
}
