package Y8;

import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import bd.e;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p067e9.d;

/* JADX INFO: loaded from: classes2.dex */
public class b implements d, G9.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19018d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19021c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(float f10, Context context) {
            return (int) (f10 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Y8.b$b, reason: collision with other inner class name */
    public enum EnumC0279b {
        BARE("bare"),
        STANDALONE("standalone"),
        STORE_CLIENT("storeClient");


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f19026v = Ta.a.a(a());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f19027q;

        EnumC0279b(String str) {
            this.f19027q = str;
        }

        public final String f() {
            return this.f19027q;
        }
    }

    public b(Context context) {
        n.g(context, "context");
        this.f19019a = context;
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        numValueOf = numValueOf.intValue() <= 0 ? null : numValueOf;
        this.f19020b = numValueOf != null ? f19018d.b(context.getResources().getDimensionPixelSize(numValueOf.intValue()), context) : 0;
        String string = UUID.randomUUID().toString();
        n.f(string, "toString(...)");
        this.f19021c = string;
    }

    private final String a() {
        try {
            InputStream inputStreamOpen = this.f19019a.getAssets().open("app.config");
            try {
                String strJ = e.j(inputStreamOpen, StandardCharsets.UTF_8);
                Xa.c.a(inputStreamOpen, null);
                return strJ;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException unused) {
            return null;
        } catch (Exception e10) {
            Log.e(c.f19028a, "Error reading embedded app config", e10);
            return null;
        }
    }

    public String b() {
        String str = Build.MODEL;
        n.f(str, "MODEL");
        return str;
    }

    @Override // p067e9.d
    public List e() {
        return AbstractC1199u.e(G9.a.class);
    }

    public List f() {
        return AbstractC1199u.o("normal", "notoserif", "sans-serif", "sans-serif-light", "sans-serif-thin", "sans-serif-condensed", "sans-serif-medium", "serif", "Roboto", "monospace");
    }

    public String g() {
        String str = Build.VERSION.RELEASE;
        n.f(str, "RELEASE");
        return str;
    }

    @Override // G9.a
    public Map getConstants() {
        return O.m(v.a("sessionId", this.f19021c), v.a("executionEnvironment", EnumC0279b.BARE.f()), v.a("statusBarHeight", Integer.valueOf(this.f19020b)), v.a("deviceName", b()), v.a("systemFonts", f()), v.a("systemVersion", g()), v.a("manifest", a()), v.a("platform", O.f(v.a("android", O.i()))));
    }
}
