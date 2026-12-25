package U0;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f17078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f17079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v[] f17080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v[] f17081d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f17082e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f17083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f17084g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f17085h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f17086i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f17087j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f17088k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f17089l;

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.c(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f17088k;
        }

        public boolean b() {
            return this.f17082e;
        }

        public Bundle c() {
            return this.f17078a;
        }

        public IconCompat d() {
            int i10;
            if (this.f17079b == null && (i10 = this.f17086i) != 0) {
                this.f17079b = IconCompat.c(null, "", i10);
            }
            return this.f17079b;
        }

        public v[] e() {
            return this.f17080c;
        }

        public int f() {
            return this.f17084g;
        }

        public boolean g() {
            return this.f17083f;
        }

        public CharSequence h() {
            return this.f17087j;
        }

        public boolean i() {
            return this.f17089l;
        }

        public boolean j() {
            return this.f17085h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, v[] vVarArr, v[] vVarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f17083f = true;
            this.f17079b = iconCompat;
            if (iconCompat != null && iconCompat.f() == 2) {
                this.f17086i = iconCompat.d();
            }
            this.f17087j = d.d(charSequence);
            this.f17088k = pendingIntent;
            this.f17078a = bundle == null ? new Bundle() : bundle;
            this.f17080c = vVarArr;
            this.f17081d = vVarArr2;
            this.f17082e = z10;
            this.f17084g = i10;
            this.f17083f = z11;
            this.f17085h = z12;
            this.f17089l = z13;
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f17090e;

        @Override // U0.n.e
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // U0.n.e
        public void b(m mVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(mVar.a()).setBigContentTitle(this.f17139b).bigText(this.f17090e);
            if (this.f17141d) {
                bigTextStyleBigText.setSummaryText(this.f17140c);
            }
        }

        @Override // U0.n.e
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public b h(CharSequence charSequence) {
            this.f17090e = d.d(charSequence);
            return this;
        }
    }

    public static final class c {
        public static Notification.BubbleMetadata a(c cVar) {
            return null;
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected d f17138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f17139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f17140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f17141d = false;

        public void a(Bundle bundle) {
            if (this.f17141d) {
                bundle.putCharSequence("android.summaryText", this.f17140c);
            }
            CharSequence charSequence = this.f17139b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strC = c();
            if (strC != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strC);
            }
        }

        public abstract void b(m mVar);

        protected String c() {
            return null;
        }

        public RemoteViews d(m mVar) {
            return null;
        }

        public RemoteViews e(m mVar) {
            return null;
        }

        public RemoteViews f(m mVar) {
            return null;
        }

        public void g(d dVar) {
            if (this.f17138a != dVar) {
                this.f17138a = dVar;
                if (dVar != null) {
                    dVar.q(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static Bitmap b(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(T0.b.f16538b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(T0.b.f16537a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    public static class d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        boolean f17091A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        boolean f17092B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        String f17093C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        Bundle f17094D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        int f17095E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        int f17096F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        Notification f17097G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        RemoteViews f17098H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        RemoteViews f17099I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        RemoteViews f17100J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        String f17101K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        int f17102L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        String f17103M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        long f17104N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        int f17105O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        int f17106P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        boolean f17107Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        Notification f17108R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        boolean f17109S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        Object f17110T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public ArrayList f17111U;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f17112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f17113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f17114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList f17115d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f17116e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f17117f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f17118g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f17119h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        RemoteViews f17120i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        IconCompat f17121j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f17122k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f17123l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f17124m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f17125n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f17126o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        e f17127p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        CharSequence f17128q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f17129r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence[] f17130s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17131t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17132u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f17133v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f17134w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f17135x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f17136y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f17137z;

        public d(Context context, String str) {
            this.f17113b = new ArrayList();
            this.f17114c = new ArrayList();
            this.f17115d = new ArrayList();
            this.f17125n = true;
            this.f17137z = false;
            this.f17095E = 0;
            this.f17096F = 0;
            this.f17102L = 0;
            this.f17105O = 0;
            this.f17106P = 0;
            Notification notification = new Notification();
            this.f17108R = notification;
            this.f17112a = context;
            this.f17101K = str;
            notification.when = System.currentTimeMillis();
            this.f17108R.audioStreamType = -1;
            this.f17124m = 0;
            this.f17111U = new ArrayList();
            this.f17107Q = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void k(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.f17108R;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.f17108R;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        public d a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f17113b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new o(this).c();
        }

        public Bundle c() {
            if (this.f17094D == null) {
                this.f17094D = new Bundle();
            }
            return this.f17094D;
        }

        public d e(boolean z10) {
            k(16, z10);
            return this;
        }

        public d f(String str) {
            this.f17093C = str;
            return this;
        }

        public d g(String str) {
            this.f17101K = str;
            return this;
        }

        public d h(PendingIntent pendingIntent) {
            this.f17118g = pendingIntent;
            return this;
        }

        public d i(CharSequence charSequence) {
            this.f17117f = d(charSequence);
            return this;
        }

        public d j(CharSequence charSequence) {
            this.f17116e = d(charSequence);
            return this;
        }

        public d l(Bitmap bitmap) {
            this.f17121j = bitmap == null ? null : IconCompat.b(n.b(this.f17112a, bitmap));
            return this;
        }

        public d m(boolean z10) {
            this.f17137z = z10;
            return this;
        }

        public d n(boolean z10) {
            k(2, z10);
            return this;
        }

        public d o(int i10) {
            this.f17124m = i10;
            return this;
        }

        public d p(int i10) {
            this.f17108R.icon = i10;
            return this;
        }

        public d q(e eVar) {
            if (this.f17127p != eVar) {
                this.f17127p = eVar;
                if (eVar != null) {
                    eVar.g(this);
                }
            }
            return this;
        }

        public d r(CharSequence charSequence) {
            this.f17128q = d(charSequence);
            return this;
        }

        public d s(CharSequence charSequence) {
            this.f17108R.tickerText = d(charSequence);
            return this;
        }

        public d t(long j10) {
            this.f17108R.when = j10;
            return this;
        }

        public d(Context context) {
            this(context, null);
        }
    }
}
