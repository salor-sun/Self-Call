package p177m7;

import U0.n;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.j;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.util.e;
import p163l7.a;
import p163l7.b;
import p205o7.E;
import p205o7.F;
import p205o7.InterfaceC2725h;
import p219p7.A;
import p219p7.AbstractC2807n;
import p219p7.AbstractC2816x;
import p303v7.f;
import p303v7.g;

/* JADX INFO: loaded from: classes2.dex */
public class i extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f39373c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f39371e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i f39372f = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f39370d = j.f39374a;

    public static i k() {
        return f39372f;
    }

    @Override // p177m7.j
    public Intent a(Context context, int i10, String str) {
        return super.a(context, i10, str);
    }

    @Override // p177m7.j
    public PendingIntent b(Context context, int i10, int i11) {
        return super.b(context, i10, i11);
    }

    @Override // p177m7.j
    public final String d(int i10) {
        return super.d(i10);
    }

    @Override // p177m7.j
    public int e(Context context) {
        return super.e(context);
    }

    @Override // p177m7.j
    public int f(Context context, int i10) {
        return super.f(context, i10);
    }

    @Override // p177m7.j
    public final boolean h(int i10) {
        return super.h(i10);
    }

    public Dialog i(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        return n(activity, i10, A.b(activity, a(activity, i10, "d"), i11), onCancelListener, null);
    }

    public PendingIntent j(Context context, C2661a c2661a) {
        return c2661a.e() ? c2661a.d() : b(context, c2661a.b(), 0);
    }

    public boolean l(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogI = i(activity, i10, i11, onCancelListener);
        if (dialogI == null) {
            return false;
        }
        q(activity, dialogI, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void m(Context context, int i10) {
        r(context, i10, null, c(context, i10, 0, "n"));
    }

    final Dialog n(Context context, int i10, A a10, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(AbstractC2816x.c(context, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strB = AbstractC2816x.b(context, i10);
        DialogInterface.OnClickListener onClickListener2 = a10;
        if (strB != null) {
            if (a10 == null) {
                onClickListener2 = onClickListener;
            }
            builder.setPositiveButton(strB, onClickListener2);
        }
        String strF = AbstractC2816x.f(context, i10);
        if (strF != null) {
            builder.setTitle(strF);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i10)), new IllegalArgumentException());
        return builder.create();
    }

    public final Dialog o(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(AbstractC2816x.c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        q(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final F p(Context context, E e10) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        F f10 = new F(e10);
        f.n(context, f10, intentFilter);
        f10.a(context);
        if (g(context, "com.google.android.gms")) {
            return f10;
        }
        e10.a();
        f10.b();
        return null;
    }

    final void q(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof j) {
                r.n2(dialog, onCancelListener).m2(((j) activity).h0(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        DialogFragmentC2662b.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    final void r(Context context, int i10, String str, PendingIntent pendingIntent) {
        int i11;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i10), null), new IllegalArgumentException());
        if (i10 == 18) {
            s(context);
            return;
        }
        if (pendingIntent == null) {
            if (i10 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = AbstractC2816x.e(context, i10);
        String strD = AbstractC2816x.d(context, i10);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) AbstractC2807n.f(context.getSystemService("notification"));
        n.d dVarQ = new n.d(context).m(true).e(true).j(strE).q(new n.b().h(strD));
        if (e.b(context)) {
            AbstractC2807n.h(com.google.android.gms.common.util.f.a());
            dVarQ.p(context.getApplicationInfo().icon).o(2);
            if (e.c(context)) {
                dVarQ.a(a.f38756a, resources.getString(b.f38771o), pendingIntent);
            } else {
                dVarQ.h(pendingIntent);
            }
        } else {
            dVarQ.p(R.drawable.stat_sys_warning).s(resources.getString(b.f38764h)).t(System.currentTimeMillis()).h(pendingIntent).i(strD);
        }
        if (com.google.android.gms.common.util.f.c()) {
            AbstractC2807n.h(com.google.android.gms.common.util.f.c());
            synchronized (f39371e) {
                str2 = this.f39373c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(b.f38763g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(h.a("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            dVarQ.g(str2);
        }
        Notification notificationB = dVarQ.b();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            l.f39378b.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationB);
    }

    final void s(Context context) {
        new s(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean t(Activity activity, InterfaceC2725h interfaceC2725h, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogN = n(activity, i10, A.c(interfaceC2725h, a(activity, i10, "d"), 2), onCancelListener, null);
        if (dialogN == null) {
            return false;
        }
        q(activity, dialogN, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean u(Context context, C2661a c2661a, int i10) {
        PendingIntent pendingIntentJ;
        if (p275t7.b.a(context) || (pendingIntentJ = j(context, c2661a)) == null) {
            return false;
        }
        r(context, c2661a.b(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentJ, i10, true), g.f44615a | 134217728));
        return true;
    }
}
