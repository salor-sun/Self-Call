package p290u8;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.telecom.PhoneAccount;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.util.Log;
import com.lalstef.p042selfcall.callengine.CallConnectionService;
import p308vc.o;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f43559a = new n();

    private n() {
    }

    private final SharedPreferences a(Context context) {
        return context.getApplicationContext().getSharedPreferences("selfcall-account-state", 0);
    }

    private final String b(Context context) {
        String string;
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            if (i10 == 0) {
                CharSequence charSequence = applicationInfo.nonLocalizedLabel;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = context.getPackageName();
                }
            } else {
                string = context.getString(i10);
            }
            p026bb.n.d(string);
            return string;
        } catch (Throwable unused) {
            String packageName = context.getPackageName();
            p026bb.n.d(packageName);
            return packageName;
        }
    }

    private final boolean d(Context context) {
        return r(context) != null;
    }

    private final void n(Context context, TelecomManager telecomManager) {
        SharedPreferences sharedPreferencesA = a(context);
        if (sharedPreferencesA.getBoolean("legacyAccountRetired", false)) {
            return;
        }
        try {
            telecomManager.unregisterPhoneAccount(new PhoneAccountHandle(new ComponentName(context.getPackageName(), "io.wazo.callkeep.VoiceConnectionService"), b(context)));
            sharedPreferencesA.edit().remove("verifiedEnabled").putBoolean("legacyAccountRetired", true).commit();
            Log.d("CallEngine", "legacy callkeep phone account retired");
        } catch (Throwable th) {
            Log.w("CallEngine", "legacy phone account cleanup failed: " + th);
        }
    }

    private final TelecomManager r(Context context) {
        Object systemService = context.getSystemService("telecom");
        if (systemService instanceof TelecomManager) {
            return (TelecomManager) systemService;
        }
        return null;
    }

    public final void c(Context context) {
        p026bb.n.g(context, "context");
        try {
            a(context).edit().remove("rejectedAt").commit();
        } catch (Throwable th) {
            Log.w("CallEngine", "clearRejectedCallMarker failed: " + th);
        }
    }

    public final String e(Context context) {
        p026bb.n.g(context, "context");
        return b(context);
    }

    public final boolean f(Context context) {
        p026bb.n.g(context, "context");
        TelecomManager telecomManagerR = r(context);
        if (telecomManagerR == null) {
            return false;
        }
        if (!d(context)) {
            Log.w("CallEngine", "no ConnectionService support on this device");
            return false;
        }
        n(context, telecomManagerR);
        try {
            String strJ = j(context);
            telecomManagerR.registerPhoneAccount(new PhoneAccount.Builder(g(context), strJ).setCapabilities(2).setAddress(Uri.fromParts("tel", "account@selfcall", null)).addSupportedUriScheme("tel").setShortDescription(strJ).setIcon(Icon.createWithResource(context, o.f43561b)).build());
            return true;
        } catch (Throwable th) {
            Log.e("CallEngine", "phone account registration failed", th);
            return false;
        }
    }

    public final PhoneAccountHandle g(Context context) {
        p026bb.n.g(context, "context");
        return new PhoneAccountHandle(new ComponentName(context, (Class<?>) CallConnectionService.class), b(context));
    }

    public final boolean h(Context context) {
        p026bb.n.g(context, "context");
        Boolean boolK = k(context);
        if (boolK != null) {
            return boolK.booleanValue();
        }
        try {
            return a(context).getBoolean("verifiedEnabled", false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void i(Context context) {
        p026bb.n.g(context, "context");
        if (k(context) != null) {
            return;
        }
        try {
            a(context).edit().remove("verifiedEnabled").commit();
        } catch (Throwable th) {
            Log.w("CallEngine", "invalidateVerification failed: " + th);
        }
    }

    public final String j(Context context) {
        p026bb.n.g(context, "context");
        String string = a(context).getString("accountLabel", null);
        if (string != null) {
            String str = q.i0(string) ? null : string;
            if (str != null) {
                return str;
            }
        }
        return e(context);
    }

    public final Boolean k(Context context) {
        p026bb.n.g(context, "context");
        TelecomManager telecomManagerR = r(context);
        if (telecomManagerR == null) {
            return Boolean.FALSE;
        }
        if (!d(context)) {
            return Boolean.FALSE;
        }
        try {
            PhoneAccount phoneAccount = telecomManagerR.getPhoneAccount(g(context));
            return Boolean.valueOf(phoneAccount != null && phoneAccount.isEnabled());
        } catch (SecurityException unused) {
            return null;
        } catch (Throwable th) {
            Log.w("CallEngine", "phone account read failed: " + th);
            return null;
        }
    }

    public final void l(Context context, boolean z10) {
        p026bb.n.g(context, "context");
        try {
            SharedPreferences.Editor editorPutBoolean = a(context).edit().putBoolean("verifiedEnabled", z10);
            if (z10) {
                editorPutBoolean.remove("rejectedAt");
            } else {
                editorPutBoolean.putLong("rejectedAt", System.currentTimeMillis());
            }
            editorPutBoolean.commit();
        } catch (Throwable th) {
            Log.w("CallEngine", "recordVerified failed: " + th);
        }
    }

    public final long m(Context context) {
        p026bb.n.g(context, "context");
        try {
            return a(context).getLong("rejectedAt", 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public final boolean o(Context context, String str) {
        p026bb.n.g(context, "context");
        p026bb.n.g(str, "label");
        String strM1 = q.m1(new o("\\s+").e(q.f1(str).toString(), " "), 30);
        try {
            SharedPreferences.Editor editorEdit = a(context).edit();
            if (strM1.length() == 0 || p026bb.n.c(strM1, e(context))) {
                editorEdit.remove("accountLabel");
            } else {
                editorEdit.putString("accountLabel", strM1);
            }
            editorEdit.commit();
        } catch (Throwable th) {
            Log.w("CallEngine", "setLabel failed: " + th);
        }
        return f(context);
    }

    public final String p(Context context) {
        p026bb.n.g(context, "context");
        Boolean boolK = k(context);
        if (boolK != null) {
            return boolK.booleanValue() ? "enabled" : "disabled";
        }
        try {
            SharedPreferences sharedPreferencesA = a(context);
            if (sharedPreferencesA.contains("verifiedEnabled")) {
                return sharedPreferencesA.getBoolean("verifiedEnabled", false) ? "enabled" : "rejected";
            }
        } catch (Throwable unused) {
        }
        return "unverified";
    }

    public final String q(Context context) {
        p026bb.n.g(context, "context");
        try {
            String string = context.getString(p.f43564c);
            p026bb.n.d(string);
            return string;
        } catch (Throwable unused) {
            return "Mobile";
        }
    }
}
