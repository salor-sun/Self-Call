package E5;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import android.net.Uri;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p026bb.n;
import p308vc.o;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends RuntimeException {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f4576r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f4577s = "\n\nTry the following to fix the issue:\n\\u2022 Ensure that Metro is running\n\\u2022 Ensure that your device/emulator is connected to your machine and has USB debugging enabled - run 'adb devices' to see a list of connected devices\n\\u2022 Ensure Airplane Mode is disabled\n\\u2022 If you're on a physical device connected to the same machine, run 'adb reverse tcp:<PORT> tcp:<PORT> to forward requests from your device\n\\u2022 If your device is on the same Wi-Fi network, set 'Debug server host & port for device' in 'Dev settings' to your machine's IP address and the port of the local dev server - e.g. 10.0.1.1:<PORT>\n\n";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f4578q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String d(String str) {
            List listL;
            List listF = new o("/").f(str, 0);
            if (listF.isEmpty()) {
                listL = AbstractC1199u.l();
            } else {
                ListIterator listIterator = listF.listIterator(listF.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listL = AbstractC1199u.O0(listF, listIterator.nextIndex() + 1);
                    }
                }
                listL = AbstractC1199u.l();
            }
            return (String) AbstractC1193n.o0((String[]) listL.toArray(new String[0]));
        }

        public final c a(String str, String str2, String str3, Throwable th) {
            n.g(str, "url");
            n.g(str2, "reason");
            n.g(str3, "extra");
            return new c(str2 + q.H(c.f4577s, "<PORT>", String.valueOf(Uri.parse(str).getPort()), false, 4, null) + str3, th);
        }

        public final c b(String str, String str2, Throwable th) {
            n.g(str, "url");
            n.g(str2, "reason");
            return a(str, str2, "", th);
        }

        public final c c(String str, String str2) {
            if (str2 != null && str2.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("filename");
                    String string2 = jSONObject.getString("message");
                    n.f(string2, "getString(...)");
                    n.d(string);
                    return new c(string2, d(string), jSONObject.getInt("lineNumber"), jSONObject.getInt("column"), null);
                } catch (JSONException e10) {
                    p146k4.a.J("ReactNative", "Could not parse DebugServerException from: " + str2, e10);
                }
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ c(String str, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i10, i11);
    }

    private c(String str, String str2, int i10, int i11) {
        super(str + "\n  at " + str2 + ":" + i10 + ":" + i11);
        this.f4578q = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str) {
        super(str);
        n.g(str, "description");
        this.f4578q = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, Throwable th) {
        super(str, th);
        n.g(str, "detailMessage");
        this.f4578q = str;
    }
}
