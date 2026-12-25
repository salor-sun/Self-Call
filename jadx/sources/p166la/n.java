package p166la;

import L9.s;
import Ma.j;
import Ma.r;
import N9.f;
import Na.AbstractC1199u;
import Qa.e;
import Ra.b;
import Sa.m;
import T9.k;
import W9.c;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.medialibrary.AssetsOptions;
import expo.modules.medialibrary.GranularPermission;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p012ab.a;
import p012ab.o;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.a0;
import p125ib.p;
import p180ma.d;
import p180ma.h;
import p180ma.i;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ(\u0010!\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010 \u001a\u00020\u0004H\u0082@¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u001c\u0010,\u001a\b\u0018\u00010*R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010+R\u001c\u0010.\u001a\b\u0018\u00010*R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\"\u00103\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00040/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\"\u00106\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00040/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00102R\u001b\u0010:\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u001aR!\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00108\u001a\u0004\b<\u0010=R\u0014\u0010\u0010\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u001aR\u0014\u0010D\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u001a¨\u0006F"}, d2 = {"Lla/n;", "LW9/c;", "<init>", "()V", "", "writeOnly", "", "Lexpo/modules/medialibrary/GranularPermission;", "granularPermissions", "", "", "H", "(ZLjava/util/List;)[Ljava/lang/String;", "shouldIncludeGranular", "F", "Landroid/content/Context;", "context", "LMa/D;", "C", "(Landroid/content/Context;Ljava/util/List;)V", "G", "(Landroid/content/Context;Ljava/util/List;)Ljava/util/List;", "isWritePermissionRequired", "S", "(Z)V", "I", "()Z", "permissions", "P", "(Ljava/util/List;)V", "K", "assetIds", "needsDeletePermission", "Q", "([Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;", "Landroid/net/Uri;", "uri", "J", "(Landroid/net/Uri;)Z", "LW9/e;", "d", "()LW9/e;", "Lla/n$a;", "Lla/n$a;", "imagesObserver", "e", "videosObserver", "LN9/f;", "Lpa/c;", "f", "LN9/f;", "deleteLauncher", "Lpa/f;", "g", "writeLauncher", "h", "Lkotlin/Lazy;", "L", "isExpoGo", "i", "D", "()Ljava/util/List;", "allowedPermissionsList", "E", "()Landroid/content/Context;", "N", "isMissingPermissions", "O", "isMissingWritePermission", "a", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class n extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private C2586a imagesObserver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private C2586a videosObserver;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private f deleteLauncher;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private f writeLauncher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Lazy isExpoGo = j.b(new a() { // from class: la.l
        @Override // p012ab.a
        public final Object invoke() {
            return Boolean.valueOf(n.M(this.f38783q));
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Lazy allowedPermissionsList = j.b(new a() { // from class: la.m
        @Override // p012ab.a
        public final Object invoke() {
            return n.B(this.f38784q);
        }
    });

    public static final class A implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final A f38791q = new A();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class B implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final B f38792q = new B();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    public static final class C implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C f38793q = new C();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Boolean.TYPE);
        }
    }

    public static final class D implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final D f38794q = new D();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Uri.class);
        }
    }

    public static final class E extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38795u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38796v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38797w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f38798x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f38799y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f38800z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E(e eVar, n nVar) {
            super(3, eVar);
            this.f38797w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s, b {
            boolean z10;
            Uri uri;
            String str;
            String str2;
            Object objE = b.e();
            int i10 = this.f38795u;
            if (i10 == 0) {
                r.b(obj);
                Object[] objArr = (Object[]) this.f38796v;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Uri uri2 = (Uri) objArr[3];
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                n.T(this.f38797w, false, 1, null);
                String[] strArr = (zBooleanValue || str3 == null) ? new String[0] : new String[]{str3};
                n nVar = this.f38797w;
                this.f38796v = uri2;
                this.f38798x = str3;
                this.f38799y = str4;
                this.f38800z = zBooleanValue;
                this.f38795u = 1;
                if (n.R(nVar, strArr, false, this, 2, null) != objE) {
                    z10 = zBooleanValue;
                    uri = uri2;
                    str = str3;
                    str2 = str4;
                }
                return objE;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    r.b(obj);
                    return obj;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            z10 = this.f38800z;
            str2 = (String) this.f38799y;
            str = (String) this.f38798x;
            uri = (Uri) this.f38796v;
            r.b(obj);
            if (str != null) {
                Context contextE = this.f38797w.E();
                this.f38796v = null;
                this.f38798x = null;
                this.f38799y = null;
                this.f38795u = 2;
                Object objA = h.a(contextE, str2, str, z10, this);
                if (objA != objE) {
                    return objA;
                }
            } else {
                if (uri == null) {
                    throw new b("Could not create the album");
                }
                Context contextE2 = this.f38797w.E();
                this.f38796v = null;
                this.f38798x = null;
                this.f38799y = null;
                this.f38795u = 3;
                Object objB = h.b(contextE2, str2, uri, this);
                if (objB != objE) {
                    return objB;
                }
            }
            return objE;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            E e10 = new E(eVar, this.f38797w);
            e10.f38796v = objArr;
            return e10.t(Ma.D.f10906a);
        }
    }

    public static final class F implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final F f38801q = new F();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.n(String[].class, p.f37749c.d(p026bb.E.m(String.class)));
        }
    }

    public static final class G extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38802u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38803v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38804w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public G(e eVar, n nVar) {
            super(3, eVar);
            this.f38804w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s {
            G g10;
            String[] strArr;
            Object objE = b.e();
            int i10 = this.f38802u;
            if (i10 == 0) {
                r.b(obj);
                String[] strArr2 = (String[]) ((Object[]) this.f38803v)[0];
                n.T(this.f38804w, false, 1, null);
                String[] strArr3 = (String[]) d.d(this.f38804w.E(), (String[]) Arrays.copyOf(strArr2, strArr2.length)).toArray(new String[0]);
                n nVar = this.f38804w;
                this.f38803v = strArr2;
                this.f38802u = 1;
                g10 = this;
                if (n.R(nVar, strArr3, false, g10, 2, null) != objE) {
                    strArr = strArr2;
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            strArr = (String[]) this.f38803v;
            r.b(obj);
            g10 = this;
            Context contextE = g10.f38804w.E();
            g10.f38803v = null;
            g10.f38802u = 2;
            Object objA = i.a(contextE, strArr, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            G g10 = new G(eVar, this.f38804w);
            g10.f38803v = objArr;
            return g10.t(Ma.D.f10906a);
        }
    }

    public static final class H implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final H f38805q = new H();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(AssetsOptions.class);
        }
    }

    public static final class I extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38806u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38807v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38808w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I(e eVar, n nVar) {
            super(3, eVar);
            this.f38808w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s {
            Object objE = b.e();
            int i10 = this.f38806u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            String str = (String) ((Object[]) this.f38807v)[0];
            n.T(this.f38808w, false, 1, null);
            Context contextE = this.f38808w.E();
            this.f38806u = 1;
            Object objB = p208oa.b.b(contextE, str, false, null, this, 8, null);
            return objB == objE ? objE : objB;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            I i10 = new I(eVar, this.f38808w);
            i10.f38807v = objArr;
            return i10.t(Ma.D.f10906a);
        }
    }

    public static final class J extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38809u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38810v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38811w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J(e eVar, n nVar) {
            super(3, eVar);
            this.f38811w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws Exception {
            Object objE = b.e();
            int i10 = this.f38809u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            AssetsOptions assetsOptions = (AssetsOptions) ((Object[]) this.f38810v)[0];
            this.f38811w.S(false);
            Context contextE = this.f38811w.E();
            this.f38809u = 1;
            Object objA = p208oa.f.a(contextE, assetsOptions, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            J j10 = new J(eVar, this.f38811w);
            j10.f38810v = objArr;
            return j10.t(Ma.D.f10906a);
        }
    }

    public static final class K implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final K f38812q = new K();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class L extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38813u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38814v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38815w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f38816x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L(e eVar, n nVar) {
            super(3, eVar);
            this.f38815w = nVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0142, code lost:
        
            if (p194na.c.a(r13, r4, r1, r12) == r0) goto L49;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r13) throws p166la.i, T9.k, p166la.d, java.io.IOException {
            /*
                Method dump skipped, instruction units count: 342
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: la.n.L.t(java.lang.Object):java.lang.Object");
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            L l10 = new L(eVar, this.f38815w);
            l10.f38814v = objArr;
            return l10.t(Ma.D.f10906a);
        }
    }

    public static final class M implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final M f38817q = new M();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class N extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38818u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38819v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38820w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N(e eVar, n nVar) {
            super(3, eVar);
            this.f38820w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s, c {
            Object objE = b.e();
            int i10 = this.f38818u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            String str = (String) ((Object[]) this.f38819v)[0];
            this.f38820w.S(false);
            if (Build.VERSION.SDK_INT < 30) {
                return Sa.b.a(false);
            }
            Context contextE = this.f38820w.E();
            this.f38818u = 1;
            Object objA = p194na.a.a(contextE, str, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            N n11 = new N(eVar, this.f38820w);
            n11.f38819v = objArr;
            return n11.t(Ma.D.f10906a);
        }
    }

    public static final class O implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final O f38821q = new O();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class P implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final P f38822q = new P();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    public static final class Q extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38823u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38824v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38825w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q(e eVar, n nVar) {
            super(3, eVar);
            this.f38825w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws Throwable {
            Object objE = b.e();
            int i10 = this.f38823u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Object[] objArr = (Object[]) this.f38824v;
            Object obj2 = objArr[0];
            String str = (String) objArr[1];
            n.T(this.f38825w, false, 1, null);
            Context contextE = this.f38825w.E();
            this.f38823u = 1;
            Object objA = p208oa.b.a(contextE, (String) obj2, true, str, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            Q q10 = new Q(eVar, this.f38825w);
            q10.f38824v = objArr;
            return q10.t(Ma.D.f10906a);
        }
    }

    public static final class R implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final R f38826q = new R();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.n(String[].class, p.f37749c.d(p026bb.E.m(String.class)));
        }
    }

    public static final class S implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final S f38827q = new S();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class T implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final T f38828q = new T();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Boolean.TYPE);
        }
    }

    public static final class U extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38829u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38830v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38831w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f38832x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f38833y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U(e eVar, n nVar) {
            super(3, eVar);
            this.f38831w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s {
            U u10;
            boolean z10;
            String[] strArr;
            String str;
            Object objE = b.e();
            int i10 = this.f38829u;
            if (i10 == 0) {
                r.b(obj);
                Object[] objArr = (Object[]) this.f38830v;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                String str2 = (String) obj3;
                String[] strArr2 = (String[]) obj2;
                n.T(this.f38831w, false, 1, null);
                n nVar = this.f38831w;
                String[] strArr3 = zBooleanValue ? new String[0] : strArr2;
                this.f38830v = str2;
                this.f38833y = strArr2;
                this.f38832x = zBooleanValue;
                this.f38829u = 1;
                u10 = this;
                if (n.R(nVar, strArr3, false, u10, 2, null) != objE) {
                    z10 = zBooleanValue;
                    strArr = strArr2;
                    str = str2;
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            z10 = this.f38832x;
            strArr = (String[]) this.f38833y;
            str = (String) this.f38830v;
            r.b(obj);
            u10 = this;
            Context contextE = u10.f38831w.E();
            u10.f38830v = null;
            u10.f38833y = null;
            u10.f38829u = 2;
            Object objA = p180ma.b.a(contextE, strArr, str, z10, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            U u10 = new U(eVar, this.f38831w);
            u10.f38830v = objArr;
            return u10.t(Ma.D.f10906a);
        }
    }

    static final class V extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f38834t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f38836v;

        V(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f38834t = obj;
            this.f38836v |= Integer.MIN_VALUE;
            return n.this.Q(null, false, this);
        }
    }

    /* JADX INFO: renamed from: la.n$a, reason: case insensitive filesystem */
    private final class C2586a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f38837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f38838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n f38839c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2586a(n nVar, Handler handler, int i10) {
            super(handler);
            p026bb.n.g(handler, "handler");
            this.f38839c = nVar;
            this.f38837a = i10;
            this.f38838b = a(i10);
        }

        private final int a(int i10) throws IOException {
            int count = 0;
            Cursor cursorQuery = this.f38839c.E().getContentResolver().query(j.c(), new String[0], "media_type == " + i10, null, null);
            if (cursorQuery != null) {
                try {
                    count = cursorQuery.getCount();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            Xa.c.a(cursorQuery, null);
            return count;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) throws IOException {
            onChange(z10, null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10, Uri uri) throws IOException {
            int iA = a(this.f38837a);
            if (this.f38838b != iA) {
                this.f38838b = iA;
                this.f38839c.i("mediaLibraryDidChange", new Bundle());
            }
        }
    }

    /* JADX INFO: renamed from: la.n$b, reason: case insensitive filesystem */
    static final class C2587b implements a {
        C2587b() {
        }

        public final void a() {
            if (n.this.imagesObserver != null) {
                return;
            }
            Handler handler = new Handler(Looper.getMainLooper());
            ContentResolver contentResolver = n.this.E().getContentResolver();
            n nVar = n.this;
            C2586a c2586a = new C2586a(n.this, handler, 1);
            contentResolver.registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, c2586a);
            nVar.imagesObserver = c2586a;
            n nVar2 = n.this;
            C2586a c2586a2 = new C2586a(n.this, handler, 3);
            contentResolver.registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, c2586a2);
            nVar2.videosObserver = c2586a2;
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: la.n$c, reason: case insensitive filesystem */
    static final class C2588c implements a {
        C2588c() {
        }

        public final void a() {
            ContentResolver contentResolver = n.this.E().getContentResolver();
            C2586a c2586a = n.this.imagesObserver;
            if (c2586a != null) {
                n nVar = n.this;
                contentResolver.unregisterContentObserver(c2586a);
                nVar.imagesObserver = null;
            }
            C2586a c2586a2 = n.this.videosObserver;
            if (c2586a2 != null) {
                n nVar2 = n.this;
                contentResolver.unregisterContentObserver(c2586a2);
                nVar2.videosObserver = null;
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: la.n$d, reason: case insensitive filesystem */
    static final class C2589d extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f38842u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f38843v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f38844w;

        C2589d(e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            C2589d c2589d = n.this.new C2589d(eVar);
            c2589d.f38844w = obj;
            return c2589d;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            n nVar;
            C2589d c2589d;
            N9.c cVar;
            n nVar2;
            Object objE = b.e();
            int i10 = this.f38843v;
            if (i10 != 0) {
                if (i10 == 1) {
                    nVar = (n) this.f38842u;
                    N9.c cVar2 = (N9.c) this.f38844w;
                    r.b(obj);
                    c2589d = this;
                    cVar = cVar2;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    nVar2 = (n) this.f38844w;
                    r.b(obj);
                }
                nVar2.writeLauncher = (f) obj;
                return Ma.D.f10906a;
            }
            r.b(obj);
            N9.c cVar3 = (N9.c) this.f38844w;
            nVar = n.this;
            p222pa.b bVar = new p222pa.b(nVar);
            this.f38844w = cVar3;
            this.f38842u = nVar;
            this.f38843v = 1;
            c2589d = this;
            obj = N9.c.a.b(cVar3, bVar, null, c2589d, 2, null);
            if (obj != objE) {
                cVar = cVar3;
            }
            return objE;
            nVar.deleteLauncher = (f) obj;
            n nVar3 = n.this;
            p222pa.e eVar = new p222pa.e(nVar3);
            c2589d.f38844w = nVar3;
            c2589d.f38842u = null;
            c2589d.f38843v = 2;
            Object objB = N9.c.a.b(cVar, eVar, null, this, 2, null);
            if (objB != objE) {
                nVar2 = nVar3;
                obj = objB;
                nVar2.writeLauncher = (f) obj;
                return Ma.D.f10906a;
            }
            return objE;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N9.c cVar, e eVar) {
            return ((C2589d) m(cVar, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: la.n$e, reason: case insensitive filesystem */
    public static final class C2590e implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2590e f38846q = new C2590e();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Boolean.TYPE);
        }
    }

    /* JADX INFO: renamed from: la.n$f, reason: case insensitive filesystem */
    public static final class C2591f implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2591f f38847q = new C2591f();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.f(List.class, p.f37749c.d(p026bb.E.m(GranularPermission.class)));
        }
    }

    /* JADX INFO: renamed from: la.n$g, reason: case insensitive filesystem */
    public static final class C2592g implements Function2 {
        public C2592g() {
        }

        public final void a(Object[] objArr, s sVar) throws s {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            List listD = (List) objArr[1];
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (listD == null) {
                listD = n.this.D();
            }
            n.this.P(listD);
            I9.a aVarW = n.this.a().w();
            o oVar = new o(listD, sVar, new WeakReference(n.this.E()));
            String[] strArrH = n.this.H(zBooleanValue, listD);
            I9.a.i(aVarW, oVar, (String[]) Arrays.copyOf(strArrH, strArrH.length));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws s {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: la.n$h, reason: case insensitive filesystem */
    public static final class C2593h implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2593h f38849q = new C2593h();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Boolean.TYPE);
        }
    }

    /* JADX INFO: renamed from: la.n$i, reason: case insensitive filesystem */
    public static final class C2594i implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2594i f38850q = new C2594i();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.f(List.class, p.f37749c.d(p026bb.E.m(GranularPermission.class)));
        }
    }

    /* JADX INFO: renamed from: la.n$j, reason: case insensitive filesystem */
    public static final class C2595j implements Function2 {
        public C2595j() {
        }

        public final void a(Object[] objArr, s sVar) throws s {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            List listD = (List) objArr[1];
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (listD == null) {
                listD = n.this.D();
            }
            n.this.P(listD);
            I9.a aVarW = n.this.a().w();
            o oVar = new o(listD, sVar, new WeakReference(n.this.E()));
            String[] strArrH = n.this.H(zBooleanValue, listD);
            I9.a.j(aVarW, oVar, (String[]) Arrays.copyOf(strArrH, strArrH.length));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws s {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: la.n$k, reason: case insensitive filesystem */
    public static final class C2596k implements a {
        @Override // p012ab.a
        public final Object invoke() {
            return r.f38889s.b();
        }
    }

    /* JADX INFO: renamed from: la.n$l, reason: case insensitive filesystem */
    public static final class C2597l implements a {
        @Override // p012ab.a
        public final Object invoke() {
            return u.f38902s.b();
        }
    }

    /* JADX INFO: renamed from: la.n$m, reason: case insensitive filesystem */
    public static final class C2598m implements a {
        @Override // p012ab.a
        public final Object invoke() {
            return "mediaLibraryDidChange";
        }
    }

    /* JADX INFO: renamed from: la.n$n, reason: collision with other inner class name */
    public static final class C0509n implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0509n f38852q = new C0509n();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.n(String[].class, p.f37749c.d(p026bb.E.m(String.class)));
        }
    }

    /* JADX INFO: renamed from: la.n$o, reason: case insensitive filesystem */
    public static final class C2599o implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2599o f38853q = new C2599o();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    /* JADX INFO: renamed from: la.n$p, reason: case insensitive filesystem */
    public static final class C2600p extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38854u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38855v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38856w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f38857x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2600p(e eVar, n nVar) {
            super(3, eVar);
            this.f38856w = nVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
        
            if (p180ma.l.a(r13, r1, r4, r12) == r0) goto L16;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r13) throws T9.k, p166la.s {
            /*
                r12 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r12.f38854u
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L29
                if (r1 == r4) goto L1c
                if (r1 != r2) goto L14
                Ma.r.b(r13)
                r9 = r12
                goto L67
            L14:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1c:
                java.lang.Object r1 = r12.f38857x
                java.lang.String[] r1 = (java.lang.String[]) r1
                java.lang.Object r4 = r12.f38855v
                java.lang.String r4 = (java.lang.String) r4
                Ma.r.b(r13)
                r9 = r12
                goto L54
            L29:
                Ma.r.b(r13)
                java.lang.Object r13 = r12.f38855v
                java.lang.Object[] r13 = (java.lang.Object[]) r13
                r1 = 0
                r5 = r13[r1]
                r13 = r13[r4]
                java.lang.String r13 = (java.lang.String) r13
                r7 = r5
                java.lang.String[] r7 = (java.lang.String[]) r7
                la.n r5 = r12.f38856w
                p166la.n.T(r5, r1, r4, r3)
                la.n r6 = r12.f38856w
                r12.f38855v = r13
                r12.f38857x = r7
                r12.f38854u = r4
                r8 = 0
                r10 = 2
                r11 = 0
                r9 = r12
                java.lang.Object r1 = p166la.n.R(r6, r7, r8, r9, r10, r11)
                if (r1 != r0) goto L52
                goto L66
            L52:
                r4 = r13
                r1 = r7
            L54:
                la.n r13 = r9.f38856w
                android.content.Context r13 = p166la.n.q(r13)
                r9.f38855v = r3
                r9.f38857x = r3
                r9.f38854u = r2
                java.lang.Object r13 = p180ma.l.a(r13, r1, r4, r12)
                if (r13 != r0) goto L67
            L66:
                return r0
            L67:
                Ma.D r13 = Ma.D.f10906a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: p166la.n.C2600p.t(java.lang.Object):java.lang.Object");
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            C2600p c2600p = new C2600p(eVar, this.f38856w);
            c2600p.f38855v = objArr;
            return c2600p.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: la.n$q, reason: case insensitive filesystem */
    public static final class C2601q implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2601q f38858q = new C2601q();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.n(String[].class, p.f37749c.d(p026bb.E.m(String.class)));
        }
    }

    /* JADX INFO: renamed from: la.n$r, reason: case insensitive filesystem */
    public static final class C2602r extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38859u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38860v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38861w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2602r(e eVar, n nVar) {
            super(3, eVar);
            this.f38861w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s {
            String[] strArr;
            Object objE = b.e();
            int i10 = this.f38859u;
            if (i10 == 0) {
                r.b(obj);
                String[] strArr2 = (String[]) ((Object[]) this.f38860v)[0];
                n.T(this.f38861w, false, 1, null);
                n nVar = this.f38861w;
                this.f38860v = strArr2;
                this.f38859u = 1;
                if (nVar.Q(strArr2, true, this) != objE) {
                    strArr = strArr2;
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            strArr = (String[]) this.f38860v;
            r.b(obj);
            Context contextE = this.f38861w.E();
            this.f38860v = null;
            this.f38859u = 2;
            Object objA = p208oa.d.a(contextE, strArr, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            C2602r c2602r = new C2602r(eVar, this.f38861w);
            c2602r.f38860v = objArr;
            return c2602r.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: la.n$s, reason: case insensitive filesystem */
    public static final class C2603s implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2603s f38862q = new C2603s();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    /* JADX INFO: renamed from: la.n$t, reason: case insensitive filesystem */
    public static final class C2604t implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2604t f38863q = new C2604t();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.g(Map.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.e(Object.class)));
        }
    }

    /* JADX INFO: renamed from: la.n$u, reason: case insensitive filesystem */
    public static final class C2605u extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38864u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38865v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38866w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2605u(e eVar, n nVar) {
            super(3, eVar);
            this.f38866w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s {
            Object objE = b.e();
            int i10 = this.f38864u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Object[] objArr = (Object[]) this.f38865v;
            Object obj2 = objArr[0];
            this.f38866w.S(false);
            Context contextE = this.f38866w.E();
            this.f38864u = 1;
            Object objA = p208oa.e.a(contextE, (String) obj2, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            C2605u c2605u = new C2605u(eVar, this.f38866w);
            c2605u.f38865v = objArr;
            return c2605u.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: la.n$v, reason: case insensitive filesystem */
    public static final class C2606v implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C2606v f38867q = new C2606v();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.g(Map.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.e(Object.class)));
        }
    }

    public static final class w extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38868u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38869v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38870w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(e eVar, n nVar) {
            super(3, eVar);
            this.f38870w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s {
            Object objE = b.e();
            int i10 = this.f38868u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            this.f38870w.S(false);
            Context contextE = this.f38870w.E();
            this.f38868u = 1;
            Object objA = p180ma.k.a(contextE, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            w wVar = new w(eVar, this.f38870w);
            wVar.f38869v = objArr;
            return wVar.t(Ma.D.f10906a);
        }
    }

    public static final class x implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final x f38871q = new x();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class y implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final y f38872q = new y();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class z extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38873u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f38874v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ n f38875w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(e eVar, n nVar) {
            super(3, eVar);
            this.f38875w = nVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws k, s {
            Object objE = b.e();
            int i10 = this.f38873u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            String str = (String) ((Object[]) this.f38874v)[0];
            this.f38875w.S(false);
            Context contextE = this.f38875w.E();
            this.f38873u = 1;
            Object objA = p180ma.j.a(contextE, str, this);
            return objA == objE ? objE : objA;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            z zVar = new z(eVar, this.f38875w);
            zVar.f38874v = objArr;
            return zVar.t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List B(n nVar) {
        return nVar.L() ? AbstractC1199u.e(GranularPermission.AUDIO) : nVar.G(nVar.E(), AbstractC1199u.o(GranularPermission.PHOTO, GranularPermission.VIDEO, GranularPermission.AUDIO));
    }

    private final void C(Context context, List granularPermissions) throws s {
        Iterator it = granularPermissions.iterator();
        while (it.hasNext()) {
            GranularPermission granularPermission = (GranularPermission) it.next();
            if (!p.f38880a.j(context, granularPermission.toManifestPermission())) {
                throw new s("You have requested the " + granularPermission + " permission, but it is not declared in AndroidManifest. Update expo-media-library config plugin to include the permission before requesting it.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List D() {
        return (List) this.allowedPermissionsList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context E() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    private final String[] F(boolean shouldIncludeGranular, List granularPermissions) throws s {
        if (!shouldIncludeGranular) {
            return new String[0];
        }
        C(E(), granularPermissions);
        return (String[]) AbstractC1199u.q(granularPermissions.contains(GranularPermission.PHOTO) ? "android.permission.READ_MEDIA_IMAGES" : null, granularPermissions.contains(GranularPermission.VIDEO) ? "android.permission.READ_MEDIA_VIDEO" : null, granularPermissions.contains(GranularPermission.AUDIO) ? "android.permission.READ_MEDIA_AUDIO" : null).toArray(new String[0]);
    }

    private final List G(Context context, List granularPermissions) {
        if (Build.VERSION.SDK_INT < 33) {
            return granularPermissions;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : granularPermissions) {
            if (p.f38880a.j(context, ((GranularPermission) obj).toManifestPermission())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] H(boolean writeOnly, List granularPermissions) {
        int i10 = Build.VERSION.SDK_INT;
        boolean z10 = i10 >= 29 && p.f38880a.j(E(), "android.permission.ACCESS_MEDIA_LOCATION") && !(i10 >= 33 && granularPermissions.size() == 1 && granularPermissions.contains(GranularPermission.AUDIO));
        boolean z11 = i10 < 33 && p.f38880a.j(E(), "android.permission.WRITE_EXTERNAL_STORAGE");
        boolean z12 = i10 >= 33;
        boolean z13 = z12 && !writeOnly;
        p026bb.H h10 = new p026bb.H(4);
        h10.a(z11 ? "android.permission.WRITE_EXTERNAL_STORAGE" : null);
        h10.a((writeOnly || z12) ? null : "android.permission.READ_EXTERNAL_STORAGE");
        h10.a(z10 ? "android.permission.ACCESS_MEDIA_LOCATION" : null);
        h10.b(F(z13, granularPermissions));
        return (String[]) AbstractC1199u.q(h10.d(new String[h10.c()])).toArray(new String[0]);
    }

    private final boolean I() {
        if (Build.VERSION.SDK_INT < 33) {
            String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
            I9.a aVarW = a().w();
            if (aVarW != null) {
                return !aVarW.a((String[]) Arrays.copyOf(strArr, 2));
            }
            return false;
        }
        List listD = D();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(((GranularPermission) it.next()).toManifestPermission());
        }
        List<String> listW0 = AbstractC1199u.W0(arrayList);
        if (Build.VERSION.SDK_INT >= 34) {
            listW0.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listW0, 10));
        for (String str : listW0) {
            I9.a aVarW2 = a().w();
            arrayList2.add(Boolean.valueOf(aVarW2 != null ? aVarW2.a(str) : false));
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (((Boolean) it2.next()).booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean J(Uri uri) {
        return E().checkUriPermission(uri, Binder.getCallingPid(), Binder.getCallingUid(), 2) == 0;
    }

    private final boolean K() {
        I9.a aVarW;
        if (Build.VERSION.SDK_INT < 33 && (aVarW = a().w()) != null) {
            return !aVarW.a("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        return false;
    }

    private final boolean L() {
        return ((Boolean) this.isExpoGo.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M(n nVar) {
        return Boolean.parseBoolean(nVar.E().getResources().getString(t.f38899a));
    }

    private final boolean N() {
        return I();
    }

    private final boolean O() {
        return K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(List permissions) throws s {
        if (L()) {
            if (permissions.contains(GranularPermission.PHOTO) || permissions.contains(GranularPermission.VIDEO)) {
                throw new s("Due to changes in Androids permission requirements, Expo Go can no longer provide full access to the media library. To test the full functionality of this module, you can create a development build");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
    
        if (r9 == r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        if (r9 == r1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(java.lang.String[] r7, boolean r8, Qa.e r9) throws p166la.s, java.io.IOException {
        /*
            r6 = this;
            boolean r0 = r9 instanceof la.n.V
            if (r0 == 0) goto L13
            r0 = r9
            la.n$V r0 = (la.n.V) r0
            int r1 = r0.f38836v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38836v = r1
            goto L18
        L13:
            la.n$V r0 = new la.n$V
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f38834t
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f38836v
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            Ma.r.b(r9)
            goto Lb4
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            Ma.r.b(r9)
            goto L94
        L39:
            Ma.r.b(r9)
            int r9 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r9 >= r2) goto L45
            Ma.D r7 = Ma.D.f10906a
            return r7
        L45:
            la.p r9 = p166la.p.f38880a
            android.content.Context r2 = r6.E()
            java.util.List r7 = r9.c(r2, r7)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r7 = r7.iterator()
        L58:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r7.next()
            r5 = r2
            android.net.Uri r5 = (android.net.Uri) r5
            boolean r5 = r6.J(r5)
            if (r5 != 0) goto L58
            r9.add(r2)
            goto L58
        L6f:
            boolean r7 = r9.isEmpty()
            if (r7 == 0) goto L78
            Ma.D r7 = Ma.D.f10906a
            return r7
        L78:
            r7 = 0
            if (r8 == 0) goto L9b
            N9.f r8 = r6.deleteLauncher
            if (r8 != 0) goto L85
            java.lang.String r8 = "deleteLauncher"
            p026bb.n.t(r8)
            goto L86
        L85:
            r7 = r8
        L86:
            pa.c r8 = new pa.c
            r8.<init>(r9)
            r0.f38836v = r4
            java.lang.Object r9 = r7.a(r8, r0)
            if (r9 != r1) goto L94
            goto Lb3
        L94:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
            goto Lba
        L9b:
            N9.f r8 = r6.writeLauncher
            if (r8 != 0) goto La5
            java.lang.String r8 = "writeLauncher"
            p026bb.n.t(r8)
            goto La6
        La5:
            r7 = r8
        La6:
            pa.f r8 = new pa.f
            r8.<init>(r9)
            r0.f38836v = r3
            java.lang.Object r9 = r7.a(r8, r0)
            if (r9 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
        Lba:
            if (r7 == 0) goto Lbf
            Ma.D r7 = Ma.D.f10906a
            return r7
        Lbf:
            la.s r7 = new la.s
            java.lang.String r8 = "User didn't grant write permission to requested files."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p166la.n.Q(java.lang.String[], boolean, Qa.e):java.lang.Object");
    }

    static /* synthetic */ Object R(n nVar, String[] strArr, boolean z10, e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return nVar.Q(strArr, z10, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(boolean isWritePermissionRequired) throws s {
        if (isWritePermissionRequired ? O() : N()) {
            throw new s(isWritePermissionRequired ? "Missing MEDIA_LIBRARY write permission." : "Missing MEDIA_LIBRARY permissions.");
        }
    }

    static /* synthetic */ void T(n nVar, boolean z10, int i10, Object obj) throws s {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        nVar.S(z10);
    }

    @Override // W9.c
    public W9.e d() {
        Class cls;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoMediaLibrary");
            X9.c cVar = new X9.c("MediaType");
            cVar.b(new C2596k());
            dVar.o().put("MediaType", cVar);
            X9.c cVar2 = new X9.c("SortBy");
            cVar2.b(new C2597l());
            dVar.o().put("SortBy", cVar2);
            X9.c cVar3 = new X9.c("CHANGE_LISTENER_NAME");
            cVar3.b(new C2598m());
            dVar.o().put("CHANGE_LISTENER_NAME", cVar3);
            dVar.g("mediaLibraryDidChange");
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = p026bb.E.b(Boolean.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new p039ca.P(p026bb.E.b(Boolean.class), false, C2590e.f38846q), a0VarP);
            }
            p125ib.d dVarB2 = p026bb.E.b(List.class);
            Boolean bool2 = Boolean.TRUE;
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(dVarB2, bool2));
            if (c1967b2 == null) {
                cls = List.class;
                c1967b2 = new C1967b(new p039ca.P(p026bb.E.b(cls), true, C2591f.f38847q), a0VarP);
            } else {
                cls = List.class;
            }
            dVar.n().put("requestPermissionsAsync", new U9.f("requestPermissionsAsync", new C1967b[]{c1967b, c1967b2}, new C2592g()));
            a0 a0VarP2 = dVar.p();
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Boolean.class), bool));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new p039ca.P(p026bb.E.b(Boolean.class), false, C2593h.f38849q), a0VarP2);
            }
            C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool2));
            if (c1967b4 == null) {
                c1967b4 = new C1967b(new p039ca.P(p026bb.E.b(cls), true, C2594i.f38850q), a0VarP2);
            }
            dVar.n().put("getPermissionsAsync", new U9.f("getPermissionsAsync", new C1967b[]{c1967b3, c1967b4}, new C2595j()));
            U9.b bVarC = dVar.c("saveToLibraryAsync");
            String strC = bVarC.c();
            a0 a0VarB = bVarC.b();
            C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b5 == null) {
                c1967b5 = new C1967b(new p039ca.P(p026bb.E.b(String.class), false, x.f38871q), a0VarB);
            }
            bVarC.d(new U9.p(strC, new C1967b[]{c1967b5}, new I(null, this)));
            U9.b bVarC2 = dVar.c("createAssetAsync");
            String strC2 = bVarC2.c();
            a0 a0VarB2 = bVarC2.b();
            C1967b c1967b6 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b6 == null) {
                c1967b6 = new C1967b(new p039ca.P(p026bb.E.b(String.class), false, O.f38821q), a0VarB2);
            }
            C1967b c1967b7 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool2));
            if (c1967b7 == null) {
                c1967b7 = new C1967b(new p039ca.P(p026bb.E.b(String.class), true, P.f38822q), a0VarB2);
            }
            bVarC2.d(new U9.p(strC2, new C1967b[]{c1967b6, c1967b7}, new Q(null, this)));
            U9.b bVarC3 = dVar.c("addAssetsToAlbumAsync");
            String strC3 = bVarC3.c();
            a0 a0VarB3 = bVarC3.b();
            C1967b c1967b8 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r5), bool));
            if (c1967b8 == null) {
                c1967b8 = new C1967b(new p039ca.P(p026bb.E.b(String[].class), false, R.f38826q), a0VarB3);
            }
            C1967b c1967b9 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b9 == null) {
                c1967b9 = new C1967b(new p039ca.P(p026bb.E.b(String.class), false, S.f38827q), a0VarB3);
            }
            C1967b c1967b10 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r6), bool));
            if (c1967b10 == null) {
                c1967b10 = new C1967b(new p039ca.P(p026bb.E.b(Boolean.class), false, T.f38828q), a0VarB3);
            }
            bVarC3.d(new U9.p(strC3, new C1967b[]{c1967b8, c1967b9, c1967b10}, new U(null, this)));
            U9.b bVarC4 = dVar.c("removeAssetsFromAlbumAsync");
            String strC4 = bVarC4.c();
            a0 a0VarB4 = bVarC4.b();
            C1967b c1967b11 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r5), bool));
            if (c1967b11 == null) {
                c1967b11 = new C1967b(new p039ca.P(p026bb.E.b(r5), false, C0509n.f38852q), a0VarB4);
            }
            C1967b c1967b12 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r7), bool));
            if (c1967b12 == null) {
                c1967b12 = new C1967b(new p039ca.P(p026bb.E.b(String.class), false, C2599o.f38853q), a0VarB4);
            }
            bVarC4.d(new U9.p(strC4, new C1967b[]{c1967b11, c1967b12}, new C2600p(null, this)));
            U9.b bVarC5 = dVar.c("deleteAssetsAsync");
            String strC5 = bVarC5.c();
            a0 a0VarB5 = bVarC5.b();
            C1967b c1967b13 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r5), bool));
            if (c1967b13 == null) {
                c1967b13 = new C1967b(new p039ca.P(p026bb.E.b(r5), false, C2601q.f38858q), a0VarB5);
            }
            bVarC5.d(new U9.p(strC5, new C1967b[]{c1967b13}, new C2602r(null, this)));
            U9.b bVarC6 = dVar.c("getAssetInfoAsync");
            String strC6 = bVarC6.c();
            a0 a0VarB6 = bVarC6.b();
            C1967b c1967b14 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r7), bool));
            if (c1967b14 == null) {
                c1967b14 = new C1967b(new p039ca.P(p026bb.E.b(r7), false, C2603s.f38862q), a0VarB6);
            }
            C1967b c1967b15 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r3), bool2));
            if (c1967b15 == null) {
                c1967b15 = new C1967b(new p039ca.P(p026bb.E.b(Map.class), true, C2604t.f38863q), a0VarB6);
            }
            bVarC6.d(new U9.p(strC6, new C1967b[]{c1967b14, c1967b15}, new C2605u(null, this)));
            U9.b bVarC7 = dVar.c("getAlbumsAsync");
            String strC7 = bVarC7.c();
            a0 a0VarB7 = bVarC7.b();
            C1967b c1967b16 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r3), bool2));
            if (c1967b16 == null) {
                c1967b16 = new C1967b(new p039ca.P(p026bb.E.b(r3), true, C2606v.f38867q), a0VarB7);
            }
            bVarC7.d(new U9.p(strC7, new C1967b[]{c1967b16}, new w(null, this)));
            U9.b bVarC8 = dVar.c("getAlbumAsync");
            String strC8 = bVarC8.c();
            a0 a0VarB8 = bVarC8.b();
            C1967b c1967b17 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r7), bool));
            if (c1967b17 == null) {
                c1967b17 = new C1967b(new p039ca.P(p026bb.E.b(r7), false, y.f38872q), a0VarB8);
            }
            bVarC8.d(new U9.p(strC8, new C1967b[]{c1967b17}, new z(null, this)));
            U9.b bVarC9 = dVar.c("createAlbumAsync");
            String strC9 = bVarC9.c();
            a0 a0VarB9 = bVarC9.b();
            C1967b c1967b18 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r7), bool));
            if (c1967b18 == null) {
                c1967b18 = new C1967b(new p039ca.P(p026bb.E.b(r7), false, A.f38791q), a0VarB9);
            }
            C1967b c1967b19 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r7), bool2));
            if (c1967b19 == null) {
                c1967b19 = new C1967b(new p039ca.P(p026bb.E.b(r7), true, B.f38792q), a0VarB9);
            }
            C1967b c1967b20 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r6), bool));
            if (c1967b20 == null) {
                c1967b20 = new C1967b(new p039ca.P(p026bb.E.b(r6), false, C.f38793q), a0VarB9);
            }
            C1967b c1967b21 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r2), bool2));
            if (c1967b21 == null) {
                c1967b21 = new C1967b(new p039ca.P(p026bb.E.b(Uri.class), true, D.f38794q), a0VarB9);
            }
            bVarC9.d(new U9.p(strC9, new C1967b[]{c1967b18, c1967b19, c1967b20, c1967b21}, new E(null, this)));
            U9.b bVarC10 = dVar.c("deleteAlbumsAsync");
            String strC10 = bVarC10.c();
            a0 a0VarB10 = bVarC10.b();
            C1967b c1967b22 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r5), bool));
            if (c1967b22 == null) {
                c1967b22 = new C1967b(new p039ca.P(p026bb.E.b(r5), false, F.f38801q), a0VarB10);
            }
            bVarC10.d(new U9.p(strC10, new C1967b[]{c1967b22}, new G(null, this)));
            U9.b bVarC11 = dVar.c("getAssetsAsync");
            String strC11 = bVarC11.c();
            a0 a0VarB11 = bVarC11.b();
            C1967b c1967b23 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r0), bool));
            if (c1967b23 == null) {
                c1967b23 = new C1967b(new p039ca.P(p026bb.E.b(AssetsOptions.class), false, H.f38805q), a0VarB11);
            }
            bVarC11.d(new U9.p(strC11, new C1967b[]{c1967b23}, new J(null, this)));
            U9.b bVarC12 = dVar.c("migrateAlbumIfNeededAsync");
            String strC12 = bVarC12.c();
            a0 a0VarB12 = bVarC12.b();
            C1967b c1967b24 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r7), bool));
            if (c1967b24 == null) {
                c1967b24 = new C1967b(new p039ca.P(p026bb.E.b(r7), false, K.f38812q), a0VarB12);
            }
            bVarC12.d(new U9.p(strC12, new C1967b[]{c1967b24}, new L(null, this)));
            U9.b bVarC13 = dVar.c("albumNeedsMigrationAsync");
            String strC13 = bVarC13.c();
            a0 a0VarB13 = bVarC13.b();
            C1967b c1967b25 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r7), bool));
            if (c1967b25 == null) {
                c1967b25 = new C1967b(new p039ca.P(p026bb.E.b(r7), false, M.f38817q), a0VarB13);
            }
            bVarC13.d(new U9.p(strC13, new C1967b[]{c1967b25}, new N(null, this)));
            dVar.h(new C2587b());
            dVar.j(new C2588c());
            dVar.v(new C2589d(null));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
