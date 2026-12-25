package p249r9;

import Na.AbstractC1199u;
import T9.k;
import U9.h;
import U9.i;
import U9.j;
import U9.r;
import U9.s;
import W9.e;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.net.Uri;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.exception.CodedException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p026bb.D;
import p026bb.E;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;
import p125ib.n;
import p308vc.l;
import p308vc.o;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lr9/b;", "LW9/c;", "<init>", "()V", "", "", "p", "()Ljava/util/List;", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "context", "expo-font_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public class b extends W9.c {

    public static final class a implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f42476q = new a();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(String.class);
        }
    }

    /* JADX INFO: renamed from: r9.b$b, reason: collision with other inner class name */
    public static final class C0565b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0565b f42477q = new C0565b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(String.class);
        }
    }

    public static final class c implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D f42479r;

        public c(D d10) {
            this.f42479r = d10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws CodedException {
            Typeface typefaceCreateFromFile;
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            String str = (String) objArr[1];
            String str2 = (String) obj;
            Context contextY = b.this.a().y();
            if (contextY == null) {
                throw new k();
            }
            if (q.N(str, "asset://", false, 2, null)) {
                AssetManager assets = contextY.getAssets();
                String strSubstring = str.substring(9);
                p026bb.n.f(strSubstring, "substring(...)");
                typefaceCreateFromFile = Typeface.createFromAsset(assets, strSubstring);
                p026bb.n.d(typefaceCreateFromFile);
            } else {
                String path = Uri.parse(str).getPath();
                if (path == null) {
                    throw new p249r9.a(str);
                }
                File file = new File(path);
                if (file.length() == 0) {
                    throw new CodedException("Font file for " + str2 + " is empty. Make sure the local file path is correctly populated.", null, 2, null);
                }
                typefaceCreateFromFile = Typeface.createFromFile(file);
                p026bb.n.d(typefaceCreateFromFile);
            }
            H5.a.f6717c.c().g(str2, 0, typefaceCreateFromFile);
            D d10 = this.f42479r;
            Set setX0 = AbstractC1199u.X0((Iterable) d10.f27317q);
            setX0.add(str2);
            d10.f27317q = AbstractC1199u.U0(setX0);
            return Ma.D.f10906a;
        }
    }

    public static final class d implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ D f42480q;

        public d(D d10) {
            this.f42480q = d10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "it");
            return this.f42480q.f27317q;
        }
    }

    private final Context o() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List p() throws IOException {
        List listB;
        AssetManager assets = o().getAssets();
        o oVar = new o("^(.+?)(_bold|_italic|_bold_italic)?\\.(ttf|otf)$");
        String[] list = assets.list("fonts/");
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (String str : list) {
                p026bb.n.d(str);
                l lVarB = o.b(oVar, str, 0, 2, null);
                String str2 = (lVarB == null || (listB = lVarB.b()) == null) ? null : (String) listB.get(1);
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (!q.i0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList == null ? AbstractC1199u.l() : arrayList;
    }

    @Override // W9.c
    public e d() {
        U9.a nVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            D d10 = new D();
            d10.f27317q = p();
            dVar.u("ExpoFontLoader");
            C1967b[] c1967bArr = new C1967b[0];
            Y y10 = Y.f27864a;
            X x10 = (X) y10.a().get(E.b(Object.class));
            if (x10 == null) {
                x10 = new X(E.b(Object.class));
                y10.a().put(E.b(Object.class), x10);
            }
            dVar.s().put("getLoadedFonts", new r("getLoadedFonts", c1967bArr, x10, new d(d10)));
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(String.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(String.class), false, a.f42476q), a0VarP);
            }
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(E.b(String.class), false, C0565b.f42477q), a0VarP);
            }
            C1967b[] c1967bArr2 = {c1967b, c1967b2};
            c cVar = new c(d10);
            if (p026bb.n.c(Ma.D.class, Integer.TYPE)) {
                nVar = new U9.l("loadAsync", c1967bArr2, cVar);
            } else if (p026bb.n.c(Ma.D.class, Boolean.TYPE)) {
                nVar = new h("loadAsync", c1967bArr2, cVar);
            } else if (p026bb.n.c(Ma.D.class, Double.TYPE)) {
                nVar = new i("loadAsync", c1967bArr2, cVar);
            } else if (p026bb.n.c(Ma.D.class, Float.TYPE)) {
                nVar = new j("loadAsync", c1967bArr2, cVar);
            } else {
                nVar = p026bb.n.c(Ma.D.class, String.class) ? new U9.n("loadAsync", c1967bArr2, cVar) : new s("loadAsync", c1967bArr2, cVar);
            }
            dVar.n().put("loadAsync", nVar);
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
