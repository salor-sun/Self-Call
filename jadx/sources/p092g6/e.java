package p092g6;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f35837e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f35838f = e.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f35839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f35840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f35841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f35842d;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public e(Context context) {
        n.g(context, "appContext");
        this.f35839a = context;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        n.f(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.f35840b = defaultSharedPreferences;
        String packageName = context.getPackageName();
        n.f(packageName, "getPackageName(...)");
        this.f35841c = packageName;
        this.f35842d = new LinkedHashMap();
    }

    public final Map a() {
        return this.f35842d;
    }

    public String b() {
        String string = this.f35840b.getString("debug_http_host", null);
        if (string != null && string.length() != 0) {
            return string;
        }
        String strI = com.facebook.react.modules.systeminfo.a.i(this.f35839a);
        if (n.c(strI, "localhost")) {
            p146k4.a.I(f35838f, "You seem to be running on device. Run '" + com.facebook.react.modules.systeminfo.a.b(this.f35839a) + "' to forward the debug server's port to the device.");
        }
        return strI;
    }

    public final String c() {
        return this.f35841c;
    }

    public void d(String str) {
        n.g(str, "host");
        if (str.length() == 0) {
            this.f35840b.edit().remove("debug_http_host").apply();
        } else {
            this.f35840b.edit().putString("debug_http_host", str).apply();
        }
    }
}
