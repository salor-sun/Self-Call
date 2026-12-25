package expo.modules.medialibrary.next.objects.asset;

import Ma.D;
import Ma.j;
import Ma.r;
import Qa.e;
import Sa.m;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.medialibrary.next.objects.asset.Asset;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p320wa.g;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0012\u0010\nJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\nJ\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001d\u0010\nR\"\u0010\"\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00040\u00040\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lexpo/modules/medialibrary/next/objects/asset/Asset;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Landroid/net/Uri;", "contentUri", "Landroid/content/Context;", "context", "<init>", "(Landroid/net/Uri;Landroid/content/Context;)V", "", "o0", "(LQa/e;)Ljava/lang/Object;", "p0", "", "r0", "", "v0", "N0", "Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;", "x0", "G0", "M0", "LAa/a;", "B0", "LAa/b;", "relativePath", "LMa/D;", "Q0", "(Ljava/lang/String;LQa/e;)Ljava/lang/Object;", "W", "Y", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "s", "Ljava/lang/ref/WeakReference;", "contextRef", "Lwa/a;", "t", "Lkotlin/Lazy;", "a0", "()Lwa/a;", "assetDelegate", "b0", "()Landroid/net/Uri;", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class Asset extends SharedObject {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final WeakReference contextRef;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final Lazy assetDelegate;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f35090u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f35092w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, e eVar) {
            super(2, eVar);
            this.f35092w = str;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return Asset.this.new a(this.f35092w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f35090u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            p320wa.a aVarA0 = Asset.this.a0();
            String str = this.f35092w;
            this.f35090u = 1;
            Object objC = aVarA0.c(str, this);
            return objC == objE ? objE : objC;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f35093u;

        b(e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return Asset.this.new b(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f35093u;
            if (i10 == 0) {
                r.b(obj);
                p320wa.a aVarA0 = Asset.this.a0();
                this.f35093u = 1;
                if (aVarA0.f(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f35095t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f35097v;

        c(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f35095t = obj;
            this.f35097v |= Integer.MIN_VALUE;
            Object objB0 = Asset.this.B0(this);
            return objB0 == Ra.b.e() ? objB0 : Aa.a.a((String) objB0);
        }
    }

    static final class d extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f35098u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f35100w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, e eVar) {
            super(2, eVar);
            this.f35100w = str;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return Asset.this.new d(this.f35100w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f35098u;
            if (i10 == 0) {
                r.b(obj);
                p320wa.a aVarA0 = Asset.this.a0();
                String str = this.f35100w;
                this.f35098u = 1;
                if (aVarA0.j(str, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((d) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Asset(final Uri uri, Context context) {
        super(null, 1, null);
        n.g(uri, "contentUri");
        n.g(context, "context");
        this.contextRef = new WeakReference(context);
        this.assetDelegate = j.b(new p012ab.a() { // from class: va.a
            @Override // p012ab.a
            public final Object invoke() {
                return Asset.U(uri, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p320wa.a U(Uri uri, Asset asset) {
        return Build.VERSION.SDK_INT >= 29 ? new g(uri, p264sa.c.a(asset.contextRef)) : new p320wa.d(uri, p264sa.c.a(asset.contextRef));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B0(e eVar) {
        c cVar;
        Object objG;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f35097v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f35097v = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object obj = cVar.f35095t;
        Object objE = Ra.b.e();
        int i11 = cVar.f35097v;
        if (i11 == 0) {
            r.b(obj);
            p320wa.a aVarA0 = a0();
            cVar.f35097v = 1;
            objG = aVarA0.g(cVar);
            if (objG == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            objG = ((Aa.a) obj).m();
        }
        return (String) objG;
    }

    public final Object G0(e eVar) {
        return a0().k(eVar);
    }

    public final Object M0(e eVar) {
        return a0().e(eVar);
    }

    public final Object N0(e eVar) {
        return a0().l(eVar);
    }

    public final Object Q0(String str, e eVar) {
        Object objF = AbstractC3145i.f(C3134c0.b(), new d(str, null), eVar);
        return objF == Ra.b.e() ? objF : D.f10906a;
    }

    public final Object W(String str, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(str, null), eVar);
    }

    public final Object Y(e eVar) {
        Object objF = AbstractC3145i.f(C3134c0.b(), new b(null), eVar);
        return objF == Ra.b.e() ? objF : D.f10906a;
    }

    public final p320wa.a a0() {
        return (p320wa.a) this.assetDelegate.getValue();
    }

    public final Uri b0() {
        return a0().a();
    }

    public final Object o0(e eVar) {
        return a0().d(eVar);
    }

    public final Object p0(e eVar) {
        return a0().i(eVar);
    }

    public final Object r0(e eVar) {
        return a0().h(eVar);
    }

    public final Object v0(e eVar) {
        return a0().b(eVar);
    }

    public final Object x0(e eVar) {
        return a0().m(eVar);
    }
}
