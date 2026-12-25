package S2;

import G1.AbstractC0879a;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends Service {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final boolean f15910y = Log.isLoggable("MBServiceCompat", 3);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InterfaceC0229g f15911q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    f f15916v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    S2.n.j f15918x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n f15912r = new n();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final f f15913s = new f("android.media.session.MediaController", -1, -1, null, null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final ArrayList f15914t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final C2856a f15915u = new C2856a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final q f15917w = new q(this);

    class a extends l {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f f15919f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f15920g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Bundle f15921h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f15922i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, f fVar, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f15919f = fVar;
            this.f15920g = str;
            this.f15921h = bundle;
            this.f15922i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // S2.g.l
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(List list) {
            if (g.this.f15915u.get(((o) AbstractC0879a.e(this.f15919f.f15937f)).asBinder()) != this.f15919f) {
                if (g.f15910y) {
                    Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + this.f15919f.f15932a + " id=" + this.f15920g);
                    return;
                }
                return;
            }
            if ((a() & 1) != 0) {
                list = g.this.b(list, this.f15921h);
            }
            try {
                this.f15919f.f15937f.a(this.f15920g, list, this.f15921h, this.f15922i);
            } catch (RemoteException unused) {
                Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + this.f15920g + " package=" + this.f15919f.f15932a);
            }
        }
    }

    class b extends l {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p014b.b f15924f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj, p014b.b bVar) {
            super(obj);
            this.f15924f = bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // S2.g.l
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(S2.e.h hVar) {
            if ((a() & 2) != 0) {
                this.f15924f.b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", S2.d.a(hVar, MediaBrowserCompat$MediaItem.CREATOR));
            this.f15924f.b(0, bundle);
        }
    }

    class c extends l {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p014b.b f15926f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Object obj, p014b.b bVar) {
            super(obj);
            this.f15926f = bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // S2.g.l
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(List list) {
            if ((a() & 4) != 0 || list == null) {
                this.f15926f.b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[]) S2.d.b(list, MediaBrowserCompat$MediaItem.CREATOR).toArray(new MediaBrowserCompat$MediaItem[0]));
            this.f15926f.b(0, bundle);
        }
    }

    class d extends l {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p014b.b f15928f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Object obj, p014b.b bVar) {
            super(obj);
            this.f15928f = bVar;
        }

        @Override // S2.g.l
        void c(Bundle bundle) {
            this.f15928f.b(-1, bundle);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // S2.g.l
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(Bundle bundle) {
            this.f15928f.b(0, bundle);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f15931b;

        public e(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.f15930a = str;
            this.f15931b = bundle;
        }

        public Bundle c() {
            return this.f15931b;
        }

        public String d() {
            return this.f15930a;
        }
    }

    private class f implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final S2.q.b f15935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f15936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final o f15937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final HashMap f15938g = new HashMap();

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                g.this.f15915u.remove(((o) AbstractC0879a.e(fVar.f15937f)).asBinder());
            }
        }

        f(String str, int i10, int i11, Bundle bundle, o oVar) {
            this.f15932a = str;
            this.f15933b = i10;
            this.f15934c = i11;
            this.f15935d = new S2.q.b(str, i10, i11);
            this.f15936e = bundle;
            this.f15937f = oVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            g.this.f15917w.post(new a());
        }
    }

    /* JADX INFO: renamed from: S2.g$g, reason: collision with other inner class name */
    interface InterfaceC0229g {
        void a();

        void b(S2.n.j jVar);

        S2.q.b c();

        IBinder d(Intent intent);
    }

    class h implements InterfaceC0229g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f15941a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        MediaBrowserService f15942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Messenger f15943c;

        class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ S2.n.j f15945q;

            a(S2.n.j jVar) {
                this.f15945q = jVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.g(this.f15945q);
            }
        }

        class b extends l {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ m f15947f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Object obj, m mVar) {
                super(obj);
                this.f15947f = mVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // S2.g.l
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void d(List list) {
                ArrayList arrayList;
                if (list == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        S2.e.h hVar = (S2.e.h) it.next();
                        Parcel parcelObtain = Parcel.obtain();
                        hVar.writeToParcel(parcelObtain, 0);
                        arrayList2.add(parcelObtain);
                    }
                    arrayList = arrayList2;
                }
                this.f15947f.b(arrayList);
            }
        }

        class c extends MediaBrowserService {
            c(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
                S2.n.a(bundle);
                e eVarE = h.this.e(str, i10, bundle == null ? null : new Bundle(bundle));
                if (eVarE == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(eVarE.f15930a, eVarE.f15931b);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result result) {
                h.this.f(str, new m(result));
            }
        }

        h() {
        }

        @Override // S2.g.InterfaceC0229g
        public void b(S2.n.j jVar) {
            g.this.f15917w.a(new a(jVar));
        }

        @Override // S2.g.InterfaceC0229g
        public S2.q.b c() {
            f fVar = g.this.f15916v;
            if (fVar != null) {
                return fVar.f15935d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // S2.g.InterfaceC0229g
        public IBinder d(Intent intent) {
            return ((MediaBrowserService) AbstractC0879a.e(this.f15942b)).onBind(intent);
        }

        public e e(String str, int i10, Bundle bundle) {
            Bundle bundle2;
            int i11 = -1;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundle2 = null;
            } else {
                bundle.remove("extra_client_version");
                this.f15943c = new Messenger(g.this.f15917w);
                bundle2 = new Bundle();
                bundle2.putInt("extra_service_version", 2);
                bundle2.putBinder("extra_messenger", this.f15943c.getBinder());
                S2.n.j jVar = g.this.f15918x;
                if (jVar != null) {
                    S2.c cVarC = jVar.c();
                    bundle2.putBinder("extra_session_binder", cVarC == null ? null : cVarC.asBinder());
                } else {
                    this.f15941a.add(bundle2);
                }
                i11 = bundle.getInt("extra_calling_pid", -1);
                bundle.remove("extra_calling_pid");
            }
            f fVar = g.this.new f(str, i11, i10, bundle, null);
            g gVar = g.this;
            gVar.f15916v = fVar;
            e eVarG = gVar.g(str, i10, bundle);
            g gVar2 = g.this;
            gVar2.f15916v = null;
            if (eVarG == null) {
                return null;
            }
            if (this.f15943c != null) {
                gVar2.f15914t.add(fVar);
            }
            Bundle bundleC = eVarG.c();
            if (bundle2 == null) {
                bundle2 = bundleC;
            } else if (bundleC != null) {
                bundle2.putAll(bundleC);
            }
            return new e(eVarG.d(), bundle2);
        }

        public void f(String str, m mVar) {
            b bVar = new b(str, mVar);
            g gVar = g.this;
            gVar.f15916v = gVar.f15913s;
            gVar.h(str, bVar);
            g.this.f15916v = null;
        }

        void g(S2.n.j jVar) {
            if (!this.f15941a.isEmpty()) {
                S2.c cVarC = jVar.c();
                if (cVarC != null) {
                    Iterator it = this.f15941a.iterator();
                    while (it.hasNext()) {
                        ((Bundle) it.next()).putBinder("extra_session_binder", cVarC.asBinder());
                    }
                }
                this.f15941a.clear();
            }
            ((MediaBrowserService) AbstractC0879a.e(this.f15942b)).setSessionToken(jVar.e());
        }
    }

    class i extends h {

        class a extends l {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ m f15951f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, m mVar) {
                super(obj);
                this.f15951f = mVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // S2.g.l
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void d(S2.e.h hVar) {
                if (hVar == null) {
                    this.f15951f.b(null);
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                hVar.writeToParcel(parcelObtain, 0);
                this.f15951f.b(parcelObtain);
            }
        }

        class b extends h.c {
            b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result result) {
                i.this.h(str, new m(result));
            }
        }

        i() {
            super();
        }

        @Override // S2.g.InterfaceC0229g
        public void a() {
            b bVar = new b(g.this);
            this.f15942b = bVar;
            bVar.onCreate();
        }

        public void h(String str, m mVar) {
            a aVar = new a(str, mVar);
            g gVar = g.this;
            gVar.f15916v = gVar.f15913s;
            gVar.j(str, aVar);
            g.this.f15916v = null;
        }
    }

    class j extends i {

        class a extends l {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ m f15955f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Bundle f15956g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, m mVar, Bundle bundle) {
                super(obj);
                this.f15955f = mVar;
                this.f15956g = bundle;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // S2.g.l
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public void d(List list) {
                if (list == null) {
                    this.f15955f.b(null);
                    return;
                }
                if ((a() & 1) != 0) {
                    list = g.this.b(list, this.f15956g);
                }
                ArrayList arrayList = new ArrayList(list == null ? 0 : list.size());
                if (list != null) {
                    for (S2.e.h hVar : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        hVar.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                }
                this.f15955f.b(arrayList);
            }
        }

        class b extends i.b {
            b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
                S2.n.a(bundle);
                j jVar = j.this;
                g gVar = g.this;
                gVar.f15916v = gVar.f15913s;
                jVar.i(str, new m(result), bundle);
                g.this.f15916v = null;
            }
        }

        j() {
            super();
        }

        @Override // S2.g.i, S2.g.InterfaceC0229g
        public void a() {
            b bVar = new b(g.this);
            this.f15942b = bVar;
            bVar.onCreate();
        }

        public void i(String str, m mVar, Bundle bundle) {
            a aVar = new a(str, mVar, bundle);
            g gVar = g.this;
            gVar.f15916v = gVar.f15913s;
            gVar.i(str, aVar, bundle);
            g.this.f15916v = null;
        }
    }

    class k extends j {
        k() {
            super();
        }

        @Override // S2.g.h, S2.g.InterfaceC0229g
        public S2.q.b c() {
            g gVar = g.this;
            f fVar = gVar.f15916v;
            if (fVar != null) {
                return fVar == gVar.f15913s ? new S2.q.b(((MediaBrowserService) AbstractC0879a.e(this.f15942b)).getCurrentBrowserInfo()) : fVar.f15935d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
    }

    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f15960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f15961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f15962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f15963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f15964e;

        l(Object obj) {
            this.f15960a = obj;
        }

        int a() {
            return this.f15964e;
        }

        boolean b() {
            return this.f15961b || this.f15962c || this.f15963d;
        }

        void c(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f15960a);
        }

        abstract void d(Object obj);

        public void e(Bundle bundle) {
            if (!this.f15962c && !this.f15963d) {
                this.f15963d = true;
                c(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f15960a);
            }
        }

        public void f(Object obj) {
            if (!this.f15962c && !this.f15963d) {
                this.f15962c = true;
                d(obj);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f15960a);
            }
        }

        void g(int i10) {
            this.f15964e = i10;
        }
    }

    static class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        MediaBrowserService.Result f15965a;

        m(MediaBrowserService.Result result) {
            this.f15965a = result;
        }

        List a(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Parcel parcel = (Parcel) it.next();
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        public void b(Object obj) {
            if (obj instanceof List) {
                this.f15965a.sendResult(a((List) obj));
                return;
            }
            if (!(obj instanceof Parcel)) {
                this.f15965a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            this.f15965a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    private class n {

        class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f15967q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ String f15968r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ IBinder f15969s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ Bundle f15970t;

            a(o oVar, String str, IBinder iBinder, Bundle bundle) {
                this.f15967q = oVar;
                this.f15968r = str;
                this.f15969s = iBinder;
                this.f15970t = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) g.this.f15915u.get(this.f15967q.asBinder());
                if (fVar != null) {
                    g.this.a(this.f15968r, fVar, this.f15969s, this.f15970t);
                    return;
                }
                Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + this.f15968r);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f15972q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ String f15973r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ IBinder f15974s;

            b(o oVar, String str, IBinder iBinder) {
                this.f15972q = oVar;
                this.f15973r = str;
                this.f15974s = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) g.this.f15915u.get(this.f15972q.asBinder());
                if (fVar == null) {
                    Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + this.f15973r);
                    return;
                }
                if (g.this.r(this.f15973r, fVar, this.f15974s)) {
                    return;
                }
                Log.w("MBServiceCompat", "removeSubscription called for " + this.f15973r + " which is not subscribed");
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f15976q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ String f15977r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ p014b.b f15978s;

            c(o oVar, String str, p014b.b bVar) {
                this.f15976q = oVar;
                this.f15977r = str;
                this.f15978s = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) g.this.f15915u.get(this.f15976q.asBinder());
                if (fVar != null) {
                    g.this.p(this.f15977r, fVar, this.f15978s);
                    return;
                }
                Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + this.f15977r);
            }
        }

        class d implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f15980q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ int f15981r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ String f15982s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ int f15983t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Bundle f15984u;

            d(o oVar, int i10, String str, int i11, Bundle bundle) {
                this.f15980q = oVar;
                this.f15981r = i10;
                this.f15982s = str;
                this.f15983t = i11;
                this.f15984u = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar;
                IBinder iBinderAsBinder = this.f15980q.asBinder();
                g.this.f15915u.remove(iBinderAsBinder);
                Iterator it = g.this.f15914t.iterator();
                while (true) {
                    fVar = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    f fVar2 = (f) it.next();
                    if (fVar2.f15934c == this.f15981r) {
                        fVar = (TextUtils.isEmpty(this.f15982s) || this.f15983t <= 0) ? g.this.new f(fVar2.f15932a, fVar2.f15933b, fVar2.f15934c, this.f15984u, this.f15980q) : null;
                        it.remove();
                        break;
                    }
                }
                if (fVar == null) {
                    fVar = g.this.new f(this.f15982s, this.f15983t, this.f15981r, this.f15984u, this.f15980q);
                }
                g.this.f15915u.put(iBinderAsBinder, fVar);
                try {
                    iBinderAsBinder.linkToDeath(fVar, 0);
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "IBinder is already dead.");
                }
            }
        }

        class e implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f15986q;

            e(o oVar) {
                this.f15986q = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f15986q.asBinder();
                f fVar = (f) g.this.f15915u.remove(iBinderAsBinder);
                if (fVar != null) {
                    iBinderAsBinder.unlinkToDeath(fVar, 0);
                }
            }
        }

        class f implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f15988q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ String f15989r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Bundle f15990s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p014b.b f15991t;

            f(o oVar, String str, Bundle bundle, p014b.b bVar) {
                this.f15988q = oVar;
                this.f15989r = str;
                this.f15990s = bundle;
                this.f15991t = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) g.this.f15915u.get(this.f15988q.asBinder());
                if (fVar != null) {
                    g.this.q(this.f15989r, this.f15990s, fVar, this.f15991t);
                    return;
                }
                Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.f15989r);
            }
        }

        /* JADX INFO: renamed from: S2.g$n$g, reason: collision with other inner class name */
        class RunnableC0230g implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f15993q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ String f15994r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Bundle f15995s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p014b.b f15996t;

            RunnableC0230g(o oVar, String str, Bundle bundle, p014b.b bVar) {
                this.f15993q = oVar;
                this.f15994r = str;
                this.f15995s = bundle;
                this.f15996t = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) g.this.f15915u.get(this.f15993q.asBinder());
                if (fVar != null) {
                    g.this.n(this.f15994r, this.f15995s, fVar, this.f15996t);
                    return;
                }
                Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.f15994r + ", extras=" + this.f15995s);
            }
        }

        n() {
        }

        public void a(String str, IBinder iBinder, Bundle bundle, o oVar) {
            g.this.f15917w.a(new a(oVar, str, iBinder, bundle));
        }

        public void b(String str, p014b.b bVar, o oVar) {
            if (TextUtils.isEmpty(str) || bVar == null) {
                return;
            }
            g.this.f15917w.a(new c(oVar, str, bVar));
        }

        public void c(o oVar, String str, int i10, int i11, Bundle bundle) {
            g.this.f15917w.a(new d(oVar, i11, str, i10, bundle));
        }

        public void d(String str, IBinder iBinder, o oVar) {
            g.this.f15917w.a(new b(oVar, str, iBinder));
        }

        public void e(String str, Bundle bundle, p014b.b bVar, o oVar) {
            if (TextUtils.isEmpty(str) || bVar == null) {
                return;
            }
            g.this.f15917w.a(new f(oVar, str, bundle, bVar));
        }

        public void f(String str, Bundle bundle, p014b.b bVar, o oVar) {
            if (TextUtils.isEmpty(str) || bVar == null) {
                return;
            }
            g.this.f15917w.a(new RunnableC0230g(oVar, str, bundle, bVar));
        }

        public void g(o oVar) {
            g.this.f15917w.a(new e(oVar));
        }
    }

    private interface o {
        void a(String str, List list, Bundle bundle, Bundle bundle2);

        IBinder asBinder();
    }

    private static class p implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Messenger f15998a;

        p(Messenger messenger) {
            this.f15998a = messenger;
        }

        private void b(int i10, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 2;
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            this.f15998a.send(messageObtain);
        }

        @Override // S2.g.o
        public void a(String str, List list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", S2.d.b(list, MediaBrowserCompat$MediaItem.CREATOR));
            }
            b(3, bundle3);
        }

        @Override // S2.g.o
        public IBinder asBinder() {
            return this.f15998a.getBinder();
        }
    }

    private static final class q extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g f15999a;

        q(g gVar) {
            this.f15999a = gVar;
        }

        public void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        public void b() {
            this.f15999a = null;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            g gVar = this.f15999a;
            if (gVar != null) {
                gVar.e(message);
            } else {
                removeCallbacksAndMessages(null);
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            data.setClassLoader((ClassLoader) AbstractC0879a.e(S2.e.class.getClassLoader()));
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j10);
        }
    }

    void a(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<p073f1.d> arrayList = (List) fVar.f15938g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (p073f1.d dVar : arrayList) {
            if (iBinder == dVar.f35162a && S2.f.a(bundle, (Bundle) dVar.f35163b)) {
                return;
            }
        }
        arrayList.add(new p073f1.d(iBinder, bundle));
        fVar.f15938g.put(str, arrayList);
        o(str, fVar, bundle, null);
        this.f15916v = fVar;
        l(str, bundle);
        this.f15916v = null;
    }

    List b(List list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        if (bundle != null) {
            int i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
            int i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
            if (i10 != -1 || i11 != -1) {
                int i12 = i11 * i10;
                int size = i12 + i11;
                if (i10 < 0 || i11 < 1 || i12 >= list.size()) {
                    return Collections.EMPTY_LIST;
                }
                if (size > list.size()) {
                    size = list.size();
                }
                return list.subList(i12, size);
            }
        }
        return list;
    }

    public void c(Context context) {
        attachBaseContext(context);
    }

    public final S2.q.b d() {
        return ((InterfaceC0229g) AbstractC0879a.e(this.f15911q)).c();
    }

    void e(Message message) {
        Bundle data = message.getData();
        switch (message.what) {
            case 3:
                Bundle bundle = data.getBundle("data_options");
                S2.n.a(bundle);
                this.f15912r.a(data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundle, new p(message.replyTo));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                this.f15912r.d(data.getString("data_media_item_id"), data.getBinder("data_callback_token"), new p(message.replyTo));
                break;
            case 5:
                this.f15912r.b(data.getString("data_media_item_id"), (p014b.b) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                break;
            case 6:
                Bundle bundle2 = data.getBundle("data_root_hints");
                S2.n.a(bundle2);
                this.f15912r.c(new p(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle2);
                break;
            case 7:
                this.f15912r.g(new p(message.replyTo));
                break;
            case 8:
                Bundle bundle3 = data.getBundle("data_search_extras");
                S2.n.a(bundle3);
                this.f15912r.e(data.getString("data_search_query"), bundle3, (p014b.b) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                break;
            case 9:
                Bundle bundle4 = data.getBundle("data_custom_action_extras");
                S2.n.a(bundle4);
                this.f15912r.f(data.getString("data_custom_action"), bundle4, (p014b.b) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                break;
            default:
                Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                break;
        }
    }

    public void f(String str, Bundle bundle, l lVar) {
        lVar.e(null);
    }

    public abstract e g(String str, int i10, Bundle bundle);

    public abstract void h(String str, l lVar);

    public void i(String str, l lVar, Bundle bundle) {
        lVar.g(1);
        h(str, lVar);
    }

    public void j(String str, l lVar) {
        lVar.g(2);
        lVar.f(null);
    }

    public void k(String str, Bundle bundle, l lVar) {
        lVar.g(4);
        lVar.f(null);
    }

    void n(String str, Bundle bundle, f fVar, p014b.b bVar) {
        d dVar = new d(str, bVar);
        this.f15916v = fVar;
        f(str, bundle == null ? Bundle.EMPTY : bundle, dVar);
        this.f15916v = null;
        if (dVar.b()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    void o(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        this.f15916v = fVar;
        if (bundle == null) {
            h(str, aVar);
        } else {
            i(str, aVar, bundle);
        }
        this.f15916v = null;
        if (aVar.b()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + fVar.f15932a + " id=" + str);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return ((InterfaceC0229g) AbstractC0879a.e(this.f15911q)).d(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.f15911q = new k();
        } else if (i10 >= 26) {
            this.f15911q = new j();
        } else {
            this.f15911q = new i();
        }
        this.f15911q.a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f15917w.b();
    }

    void p(String str, f fVar, p014b.b bVar) {
        b bVar2 = new b(str, bVar);
        this.f15916v = fVar;
        j(str, bVar2);
        this.f15916v = null;
        if (bVar2.b()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    void q(String str, Bundle bundle, f fVar, p014b.b bVar) {
        c cVar = new c(str, bVar);
        this.f15916v = fVar;
        k(str, bundle, cVar);
        this.f15916v = null;
        if (cVar.b()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    boolean r(String str, f fVar, IBinder iBinder) {
        boolean z10 = false;
        try {
            if (iBinder != null) {
                List list = (List) fVar.f15938g.get(str);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (iBinder == ((p073f1.d) it.next()).f35162a) {
                            it.remove();
                            z10 = true;
                        }
                    }
                    if (list.isEmpty()) {
                        fVar.f15938g.remove(str);
                    }
                }
            } else if (fVar.f15938g.remove(str) != null) {
                z10 = true;
            }
            this.f15916v = fVar;
            m(str);
            this.f15916v = null;
            return z10;
        } catch (Throwable th) {
            this.f15916v = fVar;
            m(str);
            this.f15916v = null;
            throw th;
        }
    }

    public void s(S2.n.j jVar) {
        if (jVar == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.f15918x != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.f15918x = jVar;
        ((InterfaceC0229g) AbstractC0879a.e(this.f15911q)).b(jVar);
    }

    public void m(String str) {
    }

    public void l(String str, Bundle bundle) {
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
