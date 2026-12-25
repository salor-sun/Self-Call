package A9;

import C9.c;
import F3.q;
import Ma.D;
import Ma.r;
import Sa.m;
import V3.e;
import W3.d;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.records.ImageErrorEvent;
import expo.modules.image.records.ImageLoadEvent;
import expo.modules.image.records.ImageSource;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference f464q;

    /* JADX INFO: renamed from: A9.a$a, reason: collision with other inner class name */
    static final class C0003a extends m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ Drawable f465A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f466u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ExpoImageViewWrapper f467v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ D3.a f468w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Object f469x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ int f470y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ int f471z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0003a(ExpoImageViewWrapper expoImageViewWrapper, D3.a aVar, Object obj, int i10, int i11, Drawable drawable, Qa.e eVar) {
            super(2, eVar);
            this.f467v = expoImageViewWrapper;
            this.f468w = aVar;
            this.f469x = obj;
            this.f470y = i10;
            this.f471z = i11;
            this.f465A = drawable;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new C0003a(this.f467v, this.f468w, this.f469x, this.f470y, this.f471z, this.f465A, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f466u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            p110ha.b onLoad$expo_image_release = this.f467v.getOnLoad$expo_image_release();
            String strName = p361z9.a.f46084r.a(this.f468w).name();
            Locale locale = Locale.getDefault();
            n.f(locale, "getDefault(...)");
            String lowerCase = strName.toLowerCase(locale);
            n.f(lowerCase, "toLowerCase(...)");
            onLoad$expo_image_release.c(new ImageLoadEvent(lowerCase, new ImageSource(this.f469x.toString(), this.f470y, this.f471z, null, this.f465A instanceof Animatable)));
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((C0003a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public a(WeakReference weakReference) {
        n.g(weakReference, "expoImageViewWrapper");
        this.f464q = weakReference;
    }

    @Override // V3.e
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean n(Drawable drawable, Object obj, d dVar, D3.a aVar, boolean z10) {
        n.g(drawable, "resource");
        n.g(obj, "model");
        n.g(dVar, "target");
        n.g(aVar, "dataSource");
        boolean z11 = drawable instanceof c;
        c cVar = z11 ? (c) drawable : null;
        int iB = cVar != null ? cVar.b() : drawable.getIntrinsicWidth();
        c cVar2 = z11 ? (c) drawable : null;
        int iA = cVar2 != null ? cVar2.a() : drawable.getIntrinsicHeight();
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.f464q.get();
        if (expoImageViewWrapper == null) {
            return false;
        }
        AbstractC3149k.d(expoImageViewWrapper.getAppContext().u(), null, null, new C0003a(expoImageViewWrapper, aVar, obj, iB, iA, drawable, null), 3, null);
        return false;
    }

    @Override // V3.e
    public boolean i(q qVar, Object obj, d dVar, boolean z10) {
        String strA0;
        p110ha.b onError$expo_image_release;
        String message;
        n.g(dVar, "target");
        if (qVar == null || (message = qVar.getMessage()) == null || (strA0 = p308vc.q.A0(message, "\n call GlideException#logRootCauses(String) for more detail")) == null) {
            strA0 = "Unknown error";
        }
        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) this.f464q.get();
        if (expoImageViewWrapper != null && (onError$expo_image_release = expoImageViewWrapper.getOnError$expo_image_release()) != null) {
            onError$expo_image_release.c(new ImageErrorEvent(strA0));
        }
        Log.e("ExpoImage", strA0);
        if (qVar == null) {
            return false;
        }
        qVar.g("ExpoImage");
        return false;
    }
}
