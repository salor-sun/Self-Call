package U0;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p225q.C2857b;

/* JADX INFO: loaded from: classes.dex */
class o implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f17143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n.d f17144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f17145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RemoteViews f17146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f17147f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f17148g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RemoteViews f17150i;

    static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static String e(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder g(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        static Notification.Builder i(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        static Notification.Builder d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    static class f {
        static Notification.Action.Builder a(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }
    }

    static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    o(n.d dVar) {
        int i10;
        this.f17144c = dVar;
        Context context = dVar.f17112a;
        this.f17142a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f17143b = e.a(context, dVar.f17101K);
        } else {
            this.f17143b = new Notification.Builder(dVar.f17112a);
        }
        Notification notification = dVar.f17108R;
        this.f17143b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, dVar.f17120i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(dVar.f17116e).setContentText(dVar.f17117f).setContentInfo(dVar.f17122k).setContentIntent(dVar.f17118g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(dVar.f17119h, (notification.flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0).setNumber(dVar.f17123l).setProgress(dVar.f17131t, dVar.f17132u, dVar.f17133v);
        Notification.Builder builder = this.f17143b;
        IconCompat iconCompat = dVar.f17121j;
        c.b(builder, iconCompat == null ? null : iconCompat.l(context));
        this.f17143b.setSubText(dVar.f17128q).setUsesChronometer(dVar.f17126o).setPriority(dVar.f17124m);
        Iterator it = dVar.f17113b.iterator();
        while (it.hasNext()) {
            b((n.a) it.next());
        }
        Bundle bundle = dVar.f17094D;
        if (bundle != null) {
            this.f17148g.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.f17145d = dVar.f17098H;
        this.f17146e = dVar.f17099I;
        this.f17143b.setShowWhen(dVar.f17125n);
        a.h(this.f17143b, dVar.f17137z);
        a.f(this.f17143b, dVar.f17134w);
        a.i(this.f17143b, dVar.f17136y);
        a.g(this.f17143b, dVar.f17135x);
        this.f17149h = dVar.f17105O;
        b.b(this.f17143b, dVar.f17093C);
        b.c(this.f17143b, dVar.f17095E);
        b.f(this.f17143b, dVar.f17096F);
        b.d(this.f17143b, dVar.f17097G);
        b.e(this.f17143b, notification.sound, notification.audioAttributes);
        List listE = i11 < 28 ? e(f(dVar.f17114c), dVar.f17111U) : dVar.f17111U;
        if (listE != null && !listE.isEmpty()) {
            Iterator it2 = listE.iterator();
            while (it2.hasNext()) {
                b.a(this.f17143b, (String) it2.next());
            }
        }
        this.f17150i = dVar.f17100J;
        if (dVar.f17115d.size() > 0) {
            Bundle bundle2 = dVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < dVar.f17115d.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), p.a((n.a) dVar.f17115d.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            dVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f17148g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        Object obj = dVar.f17110T;
        if (obj != null) {
            c.c(this.f17143b, obj);
        }
        this.f17143b.setExtras(dVar.f17094D);
        d.e(this.f17143b, dVar.f17130s);
        RemoteViews remoteViews = dVar.f17098H;
        if (remoteViews != null) {
            d.c(this.f17143b, remoteViews);
        }
        RemoteViews remoteViews2 = dVar.f17099I;
        if (remoteViews2 != null) {
            d.b(this.f17143b, remoteViews2);
        }
        RemoteViews remoteViews3 = dVar.f17100J;
        if (remoteViews3 != null) {
            d.d(this.f17143b, remoteViews3);
        }
        if (i13 >= 26) {
            e.b(this.f17143b, dVar.f17102L);
            e.e(this.f17143b, dVar.f17129r);
            e.f(this.f17143b, dVar.f17103M);
            e.g(this.f17143b, dVar.f17104N);
            e.d(this.f17143b, dVar.f17105O);
            if (dVar.f17092B) {
                e.c(this.f17143b, dVar.f17091A);
            }
            if (!TextUtils.isEmpty(dVar.f17101K)) {
                this.f17143b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i13 >= 28) {
            Iterator it3 = dVar.f17114c.iterator();
            if (it3.hasNext()) {
                android.support.v4.media.session.b.a(it3.next());
                throw null;
            }
        }
        if (i13 >= 29) {
            g.a(this.f17143b, dVar.f17107Q);
            g.b(this.f17143b, n.c.a(null));
        }
        if (i13 >= 31 && (i10 = dVar.f17106P) != 0) {
            h.b(this.f17143b, i10);
        }
        if (dVar.f17109S) {
            if (this.f17144c.f17135x) {
                this.f17149h = 2;
            } else {
                this.f17149h = 1;
            }
            this.f17143b.setVibrate(null);
            this.f17143b.setSound(null);
            int i14 = notification.defaults & (-4);
            notification.defaults = i14;
            this.f17143b.setDefaults(i14);
            if (i13 >= 26) {
                if (TextUtils.isEmpty(this.f17144c.f17134w)) {
                    a.f(this.f17143b, "silent");
                }
                e.d(this.f17143b, this.f17149h);
            }
        }
    }

    private void b(n.a aVar) {
        IconCompat iconCompatD = aVar.d();
        Notification.Action.Builder builderA = c.a(iconCompatD != null ? iconCompatD.k() : null, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : v.b(aVar.e())) {
                a.c(builderA, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i10 = Build.VERSION.SDK_INT;
        d.a(builderA, aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i10 >= 28) {
            f.a(builderA, aVar.f());
        }
        if (i10 >= 29) {
            g.c(builderA, aVar.j());
        }
        if (i10 >= 31) {
            h.a(builderA, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(builderA, bundle);
        a.a(this.f17143b, a.d(builderA));
    }

    private static List e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C2857b c2857b = new C2857b(list.size() + list2.size());
        c2857b.addAll(list);
        c2857b.addAll(list2);
        return new ArrayList(c2857b);
    }

    private static List f(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    private void g(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // U0.m
    public Notification.Builder a() {
        return this.f17143b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsF;
        RemoteViews remoteViewsD;
        n.e eVar = this.f17144c.f17127p;
        if (eVar != null) {
            eVar.b(this);
        }
        RemoteViews remoteViewsE = eVar != null ? eVar.e(this) : null;
        Notification notificationD = d();
        if (remoteViewsE != null) {
            notificationD.contentView = remoteViewsE;
        } else {
            RemoteViews remoteViews = this.f17144c.f17098H;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (eVar != null && (remoteViewsD = eVar.d(this)) != null) {
            notificationD.bigContentView = remoteViewsD;
        }
        if (eVar != null && (remoteViewsF = this.f17144c.f17127p.f(this)) != null) {
            notificationD.headsUpContentView = remoteViewsF;
        }
        if (eVar != null && (bundleA = n.a(notificationD)) != null) {
            eVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f17143b.build();
        }
        Notification notificationBuild = this.f17143b.build();
        if (this.f17149h != 0) {
            if (a.e(notificationBuild) != null && (notificationBuild.flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 && this.f17149h == 2) {
                g(notificationBuild);
            }
            if (a.e(notificationBuild) != null && (notificationBuild.flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) == 0 && this.f17149h == 1) {
                g(notificationBuild);
            }
        }
        return notificationBuild;
    }
}
