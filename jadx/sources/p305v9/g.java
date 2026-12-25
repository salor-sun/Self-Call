package p305v9;

import F3.j;
import F3.q;
import J3.h;
import J3.i;
import L9.s;
import Ma.r;
import Na.AbstractC1199u;
import Qa.e;
import S9.f;
import Sa.m;
import U9.l;
import V3.b;
import W3.d;
import W9.c;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import com.bumptech.glide.k;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.Image;
import expo.modules.image.enums.ContentFit;
import expo.modules.image.enums.Priority;
import expo.modules.image.records.CachePolicy;
import expo.modules.image.records.ContentPosition;
import expo.modules.image.records.DecodeFormat;
import expo.modules.image.records.ImageLoadOptions;
import expo.modules.image.records.ImageTransition;
import expo.modules.image.records.SourceMap;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfThree;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.a;
import p012ab.o;
import p026bb.n;
import p026bb.z;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.a0;
import p125ib.p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv9/g;", "LW9/c;", "<init>", "()V", "LW9/e;", "d", "()LW9/e;", "expo-image_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class g extends c {

    public static final class A implements Function1 {
        public A() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            String str = (String) objArr[0];
            Context contextY = g.this.a().y();
            if (contextY == null) {
                return null;
            }
            b bVarZ0 = ((k) com.bumptech.glide.c.v(contextY).o().w0(new h(str)).S(true)).z0();
            n.f(bVarZ0, "submit(...)");
            try {
                return ((File) bVarZ0.get()).getAbsolutePath();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static final class B implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final B f44646q = new B();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.n(List.class, p.f37749c.d(p026bb.E.m(String.class)));
        }
    }

    public static final class C implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C f44647q = new C();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(CachePolicy.class);
        }
    }

    public static final class D implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final D f44648q = new D();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.g(Map.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.m(String.class)));
        }
    }

    public static final class E implements Function2 {
        public E() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0062  */
        public final void a(Object[] objArr, s sVar) {
            i iVarC;
            n.g(objArr, "<destruct>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Map map = (Map) objArr[2];
            CachePolicy cachePolicy = (CachePolicy) obj2;
            List list = (List) obj;
            Context contextY = g.this.a().y();
            if (contextY == null) {
                return;
            }
            p026bb.B b10 = new p026bb.B();
            z zVar = new z();
            if (map != null) {
                J3.k.a aVar = new J3.k.a();
                for (Map.Entry entry : map.entrySet()) {
                    aVar.b((String) entry.getKey(), (String) entry.getValue());
                }
                iVarC = aVar.c();
                if (iVarC == null) {
                    iVarC = i.f7824b;
                }
            } else {
                iVarC = i.f7824b;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                V3.a aVarI = ((k) com.bumptech.glide.c.v(contextY).u(new h((String) it.next(), iVarC)).j(100)).i(s.f44756j);
                n.f(aVarI, "downsample(...)");
                j.b((k) aVarI, cachePolicy == CachePolicy.MEMORY, C3074r.f44700q).v0(new C3075s(zVar, sVar, b10, list)).z0();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class F implements Function1 {
        public F() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Activity activityA = g.this.a().a();
            if (activityA == null) {
                return Boolean.FALSE;
            }
            com.bumptech.glide.c.d(activityA).c();
            return Boolean.TRUE;
        }
    }

    public static final class G implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final G f44651q = new G();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(Image.class);
        }
    }

    public static final class H implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final H f44652q = new H();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(SourceMap.class);
        }
    }

    public static final class I implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final I f44653q = new I();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(ImageLoadOptions.class);
        }
    }

    public static final class J extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44654u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f44655v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ g f44656w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J(e eVar, g gVar) {
            super(3, eVar);
            this.f44656w = gVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws o, T9.k {
            Object objE = Ra.b.e();
            int i10 = this.f44654u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Object[] objArr = (Object[]) this.f44655v;
            Object obj2 = objArr[0];
            ImageLoadOptions imageLoadOptions = (ImageLoadOptions) objArr[1];
            SourceMap sourceMap = (SourceMap) obj2;
            L9.c cVarA = this.f44656w.a();
            if (imageLoadOptions == null) {
                imageLoadOptions = new ImageLoadOptions(0, 0, 3, null);
            }
            p pVar = new p(cVarA, sourceMap, imageLoadOptions);
            this.f44654u = 1;
            Object objB = pVar.b(this);
            return objB == objE ? objE : objB;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            J j10 = new J(eVar, this.f44656w);
            j10.f44655v = objArr;
            return j10.t(Ma.D.f10906a);
        }
    }

    public static final class K implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final K f44657q = new K();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.o(Either.class, aVar.d(p026bb.E.m(URL.class)), aVar.d(p026bb.E.m(Image.class)));
        }
    }

    public static final class L implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final L f44658q = new L();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            p.a aVar = p.f37749c;
            Class cls = Integer.TYPE;
            return p026bb.E.o(Pair.class, aVar.d(p026bb.E.m(cls)), aVar.d(p026bb.E.m(cls)));
        }
    }

    public static final class M extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44659u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f44660v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ g f44661w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(e eVar, g gVar) {
            super(3, eVar);
            this.f44661w = gVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws o, T9.k {
            Object objE = Ra.b.e();
            int i10 = this.f44659u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Object[] objArr = (Object[]) this.f44660v;
            Object obj2 = objArr[0];
            Pair pair = (Pair) objArr[1];
            g gVar = this.f44661w;
            C3076t c3076t = new C3076t(pair);
            this.f44659u = 1;
            Object objO = g.o(gVar, (Either) obj2, c3076t, this);
            return objO == objE ? objE : objO;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            M m10 = new M(eVar, this.f44661w);
            m10.f44660v = objArr;
            return m10.t(Ma.D.f10906a);
        }
    }

    public static final class N implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final N f44662q = new N();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.o(Either.class, aVar.d(p026bb.E.m(URL.class)), aVar.d(p026bb.E.m(Image.class)));
        }
    }

    public static final class O extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44663u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f44664v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ g f44665w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O(e eVar, g gVar) {
            super(3, eVar);
            this.f44665w = gVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws o, T9.k {
            Object objE = Ra.b.e();
            int i10 = this.f44663u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Either either = (Either) ((Object[]) this.f44664v)[0];
            g gVar = this.f44665w;
            C3077u c3077u = C3077u.f44709q;
            this.f44663u = 1;
            Object objO = g.o(gVar, either, c3077u, this);
            return objO == objE ? objE : objO;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, Object[] objArr, e eVar) {
            O o10 = new O(eVar, this.f44665w);
            o10.f44664v = objArr;
            return o10.t(Ma.D.f10906a);
        }
    }

    public static final class P implements a {
        public P() {
        }

        public final void a() {
            Context contextY = g.this.a().y();
            if (contextY != null) {
                contextY.registerComponentCallbacks(f.f44642q);
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final class Q implements a {
        public Q() {
        }

        public final void a() {
            Context contextY = g.this.a().y();
            if (contextY != null) {
                contextY.unregisterComponentCallbacks(f.f44642q);
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final class R implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final R f44668q = new R();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(ExpoImageViewWrapper.class);
        }
    }

    public static final class S implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Integer.valueOf(((Drawable) ((Image) objArr[0]).getRef()).getIntrinsicWidth());
        }
    }

    public static final class T implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Integer.valueOf(((Drawable) ((Image) objArr[0]).getRef()).getIntrinsicHeight());
        }
    }

    public static final class U implements Function1 {
        public U() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            Resources resources;
            DisplayMetrics displayMetrics;
            n.g(objArr, "it");
            Image image = (Image) objArr[0];
            Context contextY = g.this.a().y();
            float f10 = (contextY == null || (resources = contextY.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density;
            Bitmap bitmapD = Y0.b.d((Drawable) image.getRef(), 0, 0, null, 7, null);
            return Float.valueOf((bitmapD != null ? bitmapD.getDensity() : 1) / (f10 * 160.0f));
        }
    }

    public static final class V implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Image image = (Image) objArr[0];
            return Boolean.valueOf((image.getRef() instanceof O6.a) || (image.getRef() instanceof H6.a) || (image.getRef() instanceof T6.a));
        }
    }

    public static final class W implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return null;
        }
    }

    public static final class X implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final X f44670q = new X();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(ExpoImageViewWrapper.class);
        }
    }

    public static final class Y implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ((ExpoImageViewWrapper) objArr[0]).setLockResource$expo_image_release(false);
            return Ma.D.f10906a;
        }
    }

    public static final class Z implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Z f44671q = new Z();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(ExpoImageViewWrapper.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$a, reason: case insensitive filesystem */
    static final class C3057a implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3057a f44672q = new C3057a();

        C3057a() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, String str) {
            n.g(expoImageViewWrapper, "view");
            expoImageViewWrapper.setAccessibilityLabel$expo_image_release(str);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (String) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: v9.g$a0, reason: case insensitive filesystem */
    public static final class C3058a0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) objArr[0];
            expoImageViewWrapper.setShouldRerender$expo_image_release(true);
            ExpoImageViewWrapper.rerenderIfNeeded$expo_image_release$default(expoImageViewWrapper, false, true, 1, null);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: v9.g$b, reason: case insensitive filesystem */
    static final class C3059b implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3059b f44673q = new C3059b();

        C3059b() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, Boolean bool) {
            n.g(expoImageViewWrapper, "view");
            expoImageViewWrapper.setFocusableProp$expo_image_release(n.c(bool, Boolean.TRUE));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (Boolean) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class b0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b0 f44674q = new b0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(ExpoImageViewWrapper.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$c, reason: case insensitive filesystem */
    static final class C3060c implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3060c f44675q = new C3060c();

        C3060c() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, Priority priority) {
            n.g(expoImageViewWrapper, "view");
            if (priority == null) {
                priority = Priority.NORMAL;
            }
            expoImageViewWrapper.setPriority$expo_image_release(priority);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (Priority) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class c0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ((ExpoImageViewWrapper) objArr[0]).setIsAnimating(true);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: v9.g$d, reason: case insensitive filesystem */
    static final class C3061d implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3061d f44676q = new C3061d();

        C3061d() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, CachePolicy cachePolicy) {
            n.g(expoImageViewWrapper, "view");
            if (cachePolicy == null) {
                cachePolicy = CachePolicy.DISK;
            }
            expoImageViewWrapper.setCachePolicy$expo_image_release(cachePolicy);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (CachePolicy) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class d0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d0 f44677q = new d0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(ExpoImageViewWrapper.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$e, reason: case insensitive filesystem */
    static final class C3062e implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3062e f44678q = new C3062e();

        C3062e() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, String str) {
            n.g(expoImageViewWrapper, "view");
            expoImageViewWrapper.setRecyclingKey(str);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (String) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class e0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ((ExpoImageViewWrapper) objArr[0]).setIsAnimating(false);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: v9.g$f, reason: case insensitive filesystem */
    static final class C3063f implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3063f f44679q = new C3063f();

        C3063f() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, Boolean bool) {
            n.g(expoImageViewWrapper, "view");
            expoImageViewWrapper.setAllowDownscaling$expo_image_release(!n.c(bool, Boolean.FALSE));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (Boolean) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class f0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f0 f44680q = new f0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(ExpoImageViewWrapper.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$g, reason: collision with other inner class name */
    static final class C0606g implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0606g f44681q = new C0606g();

        C0606g() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, Boolean bool) {
            n.g(expoImageViewWrapper, "view");
            expoImageViewWrapper.setAutoplay$expo_image_release(!n.c(bool, Boolean.FALSE));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (Boolean) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class g0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "<destruct>");
            ((ExpoImageViewWrapper) objArr[0]).setLockResource$expo_image_release(true);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: v9.g$h, reason: case insensitive filesystem */
    static final class C3064h implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3064h f44682q = new C3064h();

        C3064h() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, DecodeFormat decodeFormat) {
            n.g(expoImageViewWrapper, "view");
            if (decodeFormat == null) {
                decodeFormat = DecodeFormat.ARGB_8888;
            }
            expoImageViewWrapper.setDecodeFormat$expo_image_release(decodeFormat);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (DecodeFormat) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class h0 implements Function1 {
        public final void a(View view) {
            n.g(view, "it");
            ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) view;
            if (expoImageViewWrapper.isAttachedToWindow()) {
                expoImageViewWrapper.addOnAttachStateChangeListener(new A0(expoImageViewWrapper, expoImageViewWrapper));
            } else {
                expoImageViewWrapper.onViewDestroys();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((View) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: v9.g$i, reason: case insensitive filesystem */
    static final class C3065i implements Function2 {
        C3065i() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, EitherOfThree eitherOfThree) throws T9.k {
            n.g(expoImageViewWrapper, "view");
            if (eitherOfThree == null) {
                expoImageViewWrapper.setSources$expo_image_release(AbstractC1199u.l());
                return;
            }
            if (eitherOfThree.e(p026bb.E.b(List.class))) {
                expoImageViewWrapper.setSources$expo_image_release((List) eitherOfThree.b(p026bb.E.b(List.class)));
                return;
            }
            if (eitherOfThree.f(p026bb.E.b(SharedRef.class))) {
                expoImageViewWrapper.setSources$expo_image_release(AbstractC1199u.e(new expo.modules.image.records.a((Drawable) ((SharedRef) eitherOfThree.c(p026bb.E.b(SharedRef.class))).getRef())));
                return;
            }
            Bitmap bitmap = (Bitmap) ((SharedRef) eitherOfThree.g(p026bb.E.b(SharedRef.class))).getRef();
            Context contextY = g.this.a().y();
            if (contextY == null) {
                throw new T9.k();
            }
            expoImageViewWrapper.setSources$expo_image_release(AbstractC1199u.e(new expo.modules.image.records.a(new BitmapDrawable(contextY.getResources(), bitmap))));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws T9.k {
            a((ExpoImageViewWrapper) obj, (EitherOfThree) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class i0 implements Function1 {
        public final void a(View view) {
            n.g(view, "it");
            ExpoImageViewWrapper.rerenderIfNeeded$expo_image_release$default((ExpoImageViewWrapper) view, false, false, 3, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((View) obj);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: v9.g$j, reason: case insensitive filesystem */
    static final class C3066j implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3066j f44684q = new C3066j();

        C3066j() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, ContentFit contentFit) {
            n.g(expoImageViewWrapper, "view");
            if (contentFit == null) {
                contentFit = ContentFit.Cover;
            }
            expoImageViewWrapper.setContentFit$expo_image_release(contentFit);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (ContentFit) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class j0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final j0 f44685q = new j0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$k, reason: case insensitive filesystem */
    static final class C3067k implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3067k f44686q = new C3067k();

        C3067k() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, ContentFit contentFit) {
            n.g(expoImageViewWrapper, "view");
            if (contentFit == null) {
                contentFit = ContentFit.ScaleDown;
            }
            expoImageViewWrapper.setPlaceholderContentFit$expo_image_release(contentFit);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (ContentFit) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class k0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final k0 f44687q = new k0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Boolean.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$l, reason: case insensitive filesystem */
    static final class C3068l implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3068l f44688q = new C3068l();

        C3068l() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, ContentPosition contentPosition) {
            n.g(expoImageViewWrapper, "view");
            if (contentPosition == null) {
                contentPosition = ContentPosition.INSTANCE.a();
            }
            expoImageViewWrapper.setContentPosition$expo_image_release(contentPosition);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (ContentPosition) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class l0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final l0 f44689q = new l0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Priority.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$m, reason: case insensitive filesystem */
    static final class C3069m implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3069m f44690q = new C3069m();

        C3069m() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, Integer num) {
            n.g(expoImageViewWrapper, "view");
            if (num == null || num.intValue() <= 0) {
                num = null;
            }
            expoImageViewWrapper.setBlurRadius$expo_image_release(num);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (Integer) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class m0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final m0 f44691q = new m0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(CachePolicy.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$n, reason: case insensitive filesystem */
    static final class C3070n implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3070n f44692q = new C3070n();

        C3070n() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, ImageTransition imageTransition) {
            n.g(expoImageViewWrapper, "view");
            expoImageViewWrapper.setTransition$expo_image_release(imageTransition);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (ImageTransition) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class n0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final n0 f44693q = new n0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$o, reason: case insensitive filesystem */
    static final class C3071o implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3071o f44694q = new C3071o();

        C3071o() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, Integer num) {
            n.g(expoImageViewWrapper, "view");
            expoImageViewWrapper.setTintColor$expo_image_release(num);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (Integer) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class o0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final o0 f44695q = new o0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Boolean.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$p, reason: case insensitive filesystem */
    static final class C3072p implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3072p f44696q = new C3072p();

        C3072p() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(ExpoImageViewWrapper expoImageViewWrapper, List list) {
            n.g(expoImageViewWrapper, "view");
            if (list == null) {
                list = AbstractC1199u.l();
            }
            expoImageViewWrapper.setPlaceholders$expo_image_release(list);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (List) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class p0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final p0 f44697q = new p0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Boolean.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$q, reason: case insensitive filesystem */
    static final class C3073q implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3073q f44698q = new C3073q();

        C3073q() {
        }

        public final void a(ExpoImageViewWrapper expoImageViewWrapper, Boolean bool) {
            n.g(expoImageViewWrapper, "view");
            expoImageViewWrapper.setAccessible$expo_image_release(n.c(bool, Boolean.TRUE));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((ExpoImageViewWrapper) obj, (Boolean) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class q0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final q0 f44699q = new q0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(DecodeFormat.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$r, reason: case insensitive filesystem */
    static final class C3074r implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3074r f44700q = new C3074r();

        C3074r() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k c(k kVar) {
            n.g(kVar, "$this$customize");
            V3.a aVarH = kVar.h(j.f5272b);
            n.f(aVarH, "diskCacheStrategy(...)");
            return (k) aVarH;
        }
    }

    public static final class r0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final r0 f44701q = new r0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            p.a aVar = p.f37749c;
            return p026bb.E.h(EitherOfThree.class, aVar.d(p026bb.E.n(List.class, aVar.d(p026bb.E.m(SourceMap.class)))), aVar.d(p026bb.E.n(SharedRef.class, aVar.d(p026bb.E.m(Drawable.class)))), aVar.d(p026bb.E.n(SharedRef.class, aVar.d(p026bb.E.m(Bitmap.class)))));
        }
    }

    /* JADX INFO: renamed from: v9.g$s, reason: case insensitive filesystem */
    public static final class C3075s implements V3.e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z f44702q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ s f44703r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p026bb.B f44704s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ List f44705t;

        C3075s(z zVar, s sVar, p026bb.B b10, List list) {
            this.f44702q = zVar;
            this.f44703r = sVar;
            this.f44704s = b10;
            this.f44705t = list;
        }

        @Override // V3.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean n(Drawable drawable, Object obj, d dVar, D3.a aVar, boolean z10) {
            n.g(drawable, "resource");
            n.g(obj, "model");
            n.g(dVar, "target");
            n.g(aVar, "dataSource");
            p026bb.B b10 = this.f44704s;
            int i10 = b10.f27315q + 1;
            b10.f27315q = i10;
            if (i10 == this.f44705t.size()) {
                this.f44703r.a(true);
            }
            return true;
        }

        @Override // V3.e
        public boolean i(q qVar, Object obj, d dVar, boolean z10) {
            n.g(dVar, "target");
            z zVar = this.f44702q;
            if (!zVar.f27359q) {
                zVar.f27359q = true;
                this.f44703r.a(false);
            }
            return true;
        }
    }

    public static final class s0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final s0 f44706q = new s0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(ContentFit.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$t, reason: case insensitive filesystem */
    static final class C3076t implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Pair f44707q;

        C3076t(Pair pair) {
            this.f44707q = pair;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c(Bitmap bitmap) {
            n.g(bitmap, "bitmap");
            return p319w9.d.f44985a.b(bitmap, this.f44707q);
        }
    }

    public static final class t0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final t0 f44708q = new t0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(ContentFit.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$u, reason: case insensitive filesystem */
    static final class C3077u implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3077u f44709q = new C3077u();

        C3077u() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c(Bitmap bitmap) {
            n.g(bitmap, "bitmap");
            String strEncodeToString = Base64.encodeToString(D9.c.f3730a.a(bitmap), 2);
            n.f(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }
    }

    public static final class u0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final u0 f44710q = new u0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(ContentPosition.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$v, reason: case insensitive filesystem */
    static final class C3078v extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f44711t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f44712u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f44713v;

        C3078v(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44712u = obj;
            this.f44713v |= Integer.MIN_VALUE;
            return g.o(null, null, null, this);
        }
    }

    public static final class v0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final v0 f44714q = new v0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Integer.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$w, reason: case insensitive filesystem */
    static final class C3079w extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44715u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function1 f44716v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Image f44717w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C3079w(Function1 function1, Image image, e eVar) {
            super(2, eVar);
            this.f44716v = function1;
            this.f44717w = image;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new C3079w(this.f44716v, this.f44717w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f44715u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return this.f44716v.c(Y0.b.b((Drawable) this.f44717w.getRef(), 0, 0, null, 7, null));
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, e eVar) {
            return ((C3079w) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    public static final class w0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final w0 f44718q = new w0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(ImageTransition.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$x, reason: case insensitive filesystem */
    public static final class C3080x implements Function1 {
        public C3080x() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            boolean z10;
            n.g(objArr, "it");
            Activity activityA = g.this.a().a();
            if (activityA == null) {
                z10 = false;
            } else {
                com.bumptech.glide.c.d(activityA).b();
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    public static final class x0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final x0 f44720q = new x0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Integer.class);
        }
    }

    /* JADX INFO: renamed from: v9.g$y, reason: case insensitive filesystem */
    public static final class C3081y implements Function2 {
        public C3081y() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, s sVar) {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            String str = (String) sVar;
            Context contextY = g.this.a().y();
            if (contextY == null) {
                return;
            }
            b bVarZ0 = ((k) com.bumptech.glide.c.v(contextY).o().w0(new h(str)).S(true)).z0();
            n.f(bVarZ0, "submit(...)");
            try {
                ((File) bVarZ0.get()).getAbsolutePath();
            } catch (Exception unused) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class y0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final y0 f44722q = new y0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.f(List.class, p.f37749c.d(p026bb.E.m(SourceMap.class)));
        }
    }

    /* JADX INFO: renamed from: v9.g$z, reason: case insensitive filesystem */
    public static final class C3082z implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C3082z f44723q = new C3082z();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(String.class);
        }
    }

    public static final class z0 implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final z0 f44724q = new z0();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(Boolean.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0096, code lost:
    
        if (r1 == r3) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object o(p305v9.g r18, expo.modules.kotlin.types.Either r19, kotlin.jvm.functions.Function1 r20, Qa.e r21) throws p305v9.o, T9.k {
        /*
            r0 = r19
            r1 = r21
            boolean r2 = r1 instanceof p305v9.g.C3078v
            if (r2 == 0) goto L17
            r2 = r1
            v9.g$v r2 = (p305v9.g.C3078v) r2
            int r3 = r2.f44713v
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f44713v = r3
            goto L1c
        L17:
            v9.g$v r2 = new v9.g$v
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f44712u
            java.lang.Object r3 = Ra.b.e()
            int r4 = r2.f44713v
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L41
            if (r4 == r6) goto L39
            if (r4 != r5) goto L31
            Ma.r.b(r1)
            return r1
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            java.lang.Object r0 = r2.f44711t
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            Ma.r.b(r1)
            goto L99
        L41:
            Ma.r.b(r1)
            java.lang.Class<expo.modules.image.Image> r1 = expo.modules.image.Image.class
            ib.d r4 = p026bb.E.b(r1)
            boolean r4 = r0.f(r4)
            if (r4 == 0) goto L5e
            ib.d r1 = p026bb.E.b(r1)
            java.lang.Object r0 = r0.c(r1)
            expo.modules.image.Image r0 = (expo.modules.image.Image) r0
            r1 = r0
            r0 = r20
            goto L9b
        L5e:
            v9.p r1 = new v9.p
            L9.c r4 = r18.a()
            expo.modules.image.records.SourceMap r8 = new expo.modules.image.records.SourceMap
            java.lang.Class<java.net.URL> r9 = java.net.URL.class
            ib.d r9 = p026bb.E.b(r9)
            java.lang.Object r0 = r0.b(r9)
            java.net.URL r0 = (java.net.URL) r0
            java.lang.String r9 = r0.toString()
            r16 = 62
            r17 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r8.<init>(r9, r10, r11, r12, r14, r15, r16, r17)
            expo.modules.image.records.ImageLoadOptions r0 = new expo.modules.image.records.ImageLoadOptions
            r9 = 3
            r0.<init>(r10, r10, r9, r7)
            r1.<init>(r4, r8, r0)
            r0 = r20
            r2.f44711t = r0
            r2.f44713v = r6
            java.lang.Object r1 = r1.b(r2)
            if (r1 != r3) goto L99
            goto Lae
        L99:
            expo.modules.image.Image r1 = (expo.modules.image.Image) r1
        L9b:
            xc.J r4 = p336xc.C3134c0.a()
            v9.g$w r6 = new v9.g$w
            r6.<init>(r0, r1, r7)
            r2.f44711t = r7
            r2.f44713v = r5
            java.lang.Object r0 = p336xc.AbstractC3145i.f(r4, r6, r2)
            if (r0 != r3) goto Laf
        Lae:
            return r3
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p305v9.g.o(v9.g, expo.modules.kotlin.types.Either, kotlin.jvm.functions.Function1, Qa.e):java.lang.Object");
    }

    @Override // W9.c
    public W9.e d() {
        Class cls;
        C1967b c1967b;
        U9.a nVar;
        U9.a sVar;
        U9.a nVar2;
        U9.a nVar3;
        U9.a nVar4;
        U9.a nVar5;
        U9.a nVar6;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoImage");
            Map mapY = dVar.y();
            f fVar = f.MODULE_CREATE;
            mapY.put(fVar, new S9.a(fVar, new P()));
            Map mapY2 = dVar.y();
            f fVar2 = f.MODULE_DESTROY;
            mapY2.put(fVar2, new S9.a(fVar2, new Q()));
            a0 a0VarP = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = p026bb.E.b(List.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b2 == null) {
                cls = List.class;
                c1967b2 = new C1967b(new p039ca.P(p026bb.E.b(cls), false, B.f44646q), a0VarP);
            } else {
                cls = List.class;
            }
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(CachePolicy.class), bool));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new p039ca.P(p026bb.E.b(CachePolicy.class), false, C.f44647q), a0VarP);
            }
            p125ib.d dVarB2 = p026bb.E.b(Map.class);
            Boolean bool2 = Boolean.TRUE;
            C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(dVarB2, bool2));
            if (c1967b4 == null) {
                c1967b4 = new C1967b(new p039ca.P(p026bb.E.b(Map.class), true, D.f44648q), a0VarP);
            }
            dVar.n().put("prefetch", new U9.f("prefetch", new C1967b[]{c1967b2, c1967b3, c1967b4}, new E()));
            U9.b bVarC = dVar.c("loadAsync");
            String strC = bVarC.c();
            a0 a0VarB = bVarC.b();
            C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(SourceMap.class), bool));
            if (c1967b5 == null) {
                c1967b5 = new C1967b(new p039ca.P(p026bb.E.b(SourceMap.class), false, H.f44652q), a0VarB);
            }
            C1967b c1967b6 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(ImageLoadOptions.class), bool2));
            if (c1967b6 == null) {
                c1967b6 = new C1967b(new p039ca.P(p026bb.E.b(ImageLoadOptions.class), true, I.f44653q), a0VarB);
            }
            bVarC.d(new U9.p(strC, new C1967b[]{c1967b5, c1967b6}, new J(null, this)));
            U9.b bVarC2 = dVar.c("generateBlurhashAsync");
            String strC2 = bVarC2.c();
            a0 a0VarB2 = bVarC2.b();
            C1967b c1967b7 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Either.class), bool));
            if (c1967b7 == null) {
                c1967b7 = new C1967b(new p039ca.P(p026bb.E.b(Either.class), false, K.f44657q), a0VarB2);
            }
            C1967b c1967b8 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Pair.class), bool));
            if (c1967b8 == null) {
                c1967b8 = new C1967b(new p039ca.P(p026bb.E.b(Pair.class), false, L.f44658q), a0VarB2);
            }
            bVarC2.d(new U9.p(strC2, new C1967b[]{c1967b7, c1967b8}, new M(null, this)));
            U9.b bVarC3 = dVar.c("generateThumbhashAsync");
            String strC3 = bVarC3.c();
            a0 a0VarB3 = bVarC3.b();
            C1967b c1967b9 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Either.class), bool));
            if (c1967b9 == null) {
                c1967b9 = new C1967b(new p039ca.P(p026bb.E.b(Either.class), false, N.f44662q), a0VarB3);
            }
            bVarC3.d(new U9.p(strC3, new C1967b[]{c1967b9}, new O(null, this)));
            p125ib.d dVarB3 = p026bb.E.b(Image.class);
            c cVarZ = dVar.z();
            if (cVarZ == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            L9.c cVarA = cVarZ.a();
            String simpleName = Za.a.b(dVarB3).getSimpleName();
            n.f(simpleName, "getSimpleName(...)");
            C1967b c1967b10 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Image.class), bool));
            if (c1967b10 == null) {
                c1967b = new C1967b(new p039ca.P(p026bb.E.b(Image.class), false, G.f44651q), null);
            } else {
                c1967b = c1967b10;
            }
            P9.c cVar = new P9.c(cVarA, simpleName, dVarB3, c1967b, dVar.p());
            X9.n nVar7 = new X9.n(cVar.z().g(), Snapshot.WIDTH);
            C1967b[] c1967bArr = {new C1967b(nVar7.d(), null, 2, null)};
            p039ca.Y y10 = p039ca.Y.f27864a;
            p039ca.X x10 = (p039ca.X) y10.a().get(p026bb.E.b(r12));
            if (x10 == null) {
                x10 = new p039ca.X(p026bb.E.b(r12));
                y10.a().put(p026bb.E.b(Integer.class), x10);
            }
            U9.r rVar = new U9.r("get", c1967bArr, x10, new S());
            rVar.l(nVar7.d());
            rVar.k(true);
            nVar7.b(rVar);
            cVar.r().put(Snapshot.WIDTH, nVar7);
            X9.n nVar8 = new X9.n(cVar.z().g(), Snapshot.HEIGHT);
            C1967b[] c1967bArr2 = {new C1967b(nVar8.d(), null, 2, null)};
            p039ca.X x11 = (p039ca.X) y10.a().get(p026bb.E.b(r12));
            if (x11 == null) {
                x11 = new p039ca.X(p026bb.E.b(r12));
                y10.a().put(p026bb.E.b(r12), x11);
            }
            U9.r rVar2 = new U9.r("get", c1967bArr2, x11, new T());
            rVar2.l(nVar8.d());
            rVar2.k(true);
            nVar8.b(rVar2);
            cVar.r().put(Snapshot.HEIGHT, nVar8);
            X9.n nVar9 = new X9.n(cVar.z().g(), "scale");
            C1967b[] c1967bArr3 = {new C1967b(nVar9.d(), null, 2, null)};
            p039ca.X x12 = (p039ca.X) y10.a().get(p026bb.E.b(Float.class));
            if (x12 == null) {
                x12 = new p039ca.X(p026bb.E.b(Float.class));
                y10.a().put(p026bb.E.b(Float.class), x12);
            }
            U9.r rVar3 = new U9.r("get", c1967bArr3, x12, new U());
            rVar3.l(nVar9.d());
            rVar3.k(true);
            nVar9.b(rVar3);
            cVar.r().put("scale", nVar9);
            X9.n nVar10 = new X9.n(cVar.z().g(), "isAnimated");
            C1967b[] c1967bArr4 = {new C1967b(nVar10.d(), null, 2, null)};
            p039ca.X x13 = (p039ca.X) y10.a().get(p026bb.E.b(r14));
            if (x13 == null) {
                x13 = new p039ca.X(p026bb.E.b(r14));
                y10.a().put(p026bb.E.b(Boolean.class), x13);
            }
            U9.r rVar4 = new U9.r("get", c1967bArr4, x13, new V());
            rVar4.l(nVar10.d());
            rVar4.k(true);
            nVar10.b(rVar4);
            cVar.r().put("isAnimated", nVar10);
            X9.m mVar = new X9.m("mediaType");
            C1967b[] c1967bArr5 = new C1967b[0];
            p039ca.X x14 = (p039ca.X) y10.a().get(p026bb.E.b(Object.class));
            if (x14 == null) {
                x14 = new p039ca.X(p026bb.E.b(Object.class));
                y10.a().put(p026bb.E.b(Object.class), x14);
            }
            mVar.b(new U9.r("get", c1967bArr5, x14, new W()));
            cVar.r().put("mediaType", mVar);
            dVar.x().add(cVar.w());
            U9.s sVar2 = new U9.s("clearMemoryCache", new C1967b[0], new F());
            dVar.n().put("clearMemoryCache", sVar2);
            sVar2.n(U9.m.MAIN);
            C1967b[] c1967bArr6 = new C1967b[0];
            C3080x c3080x = new C3080x();
            Class cls2 = Integer.TYPE;
            Class cls3 = r14;
            boolean zC = n.c(cls3, cls2);
            Class cls4 = Float.TYPE;
            Class cls5 = Double.TYPE;
            Class cls6 = Boolean.TYPE;
            if (zC) {
                nVar = new l("clearDiskCache", c1967bArr6, c3080x);
            } else if (n.c(cls3, cls6)) {
                nVar = new U9.h("clearDiskCache", c1967bArr6, c3080x);
            } else if (n.c(cls3, cls5)) {
                nVar = new U9.i("clearDiskCache", c1967bArr6, c3080x);
            } else if (n.c(cls3, cls4)) {
                nVar = new U9.j("clearDiskCache", c1967bArr6, c3080x);
            } else {
                nVar = n.c(cls3, String.class) ? new U9.n("clearDiskCache", c1967bArr6, c3080x) : new U9.s("clearDiskCache", c1967bArr6, c3080x);
            }
            dVar.n().put("clearDiskCache", nVar);
            if (n.c(String.class, s.class)) {
                sVar = new U9.f("getCachePathAsync", new C1967b[0], new C3081y());
                cls3 = cls3;
            } else {
                a0 a0VarP2 = dVar.p();
                C1967b c1967b11 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
                if (c1967b11 == null) {
                    c1967b11 = new C1967b(new p039ca.P(p026bb.E.b(String.class), false, C3082z.f44723q), a0VarP2);
                }
                sVar = new U9.s("getCachePathAsync", new C1967b[]{c1967b11}, new A());
            }
            dVar.n().put("getCachePathAsync", sVar);
            expo.modules.kotlin.views.p pVar = new expo.modules.kotlin.views.p(p026bb.E.b(r13), new p039ca.P(p026bb.E.b(r13), false, R.f44668q, 2, null), dVar.p());
            p124ia.b.g(pVar);
            pVar.b("onLoadStart", "onProgress", "onError", "onLoad", "onDisplay");
            C3065i c3065i = new C3065i();
            Map mapG = pVar.g();
            C1967b c1967b12 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(EitherOfThree.class), bool2));
            if (c1967b12 == null) {
                c1967b12 = new C1967b(new p039ca.P(p026bb.E.b(EitherOfThree.class), true, r0.f44701q), null);
            }
            mapG.put("source", new expo.modules.kotlin.views.c("source", c1967b12, c3065i));
            C3066j c3066j = C3066j.f44684q;
            Map mapG2 = pVar.g();
            C1967b c1967b13 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(ContentFit.class), bool2));
            if (c1967b13 == null) {
                c1967b13 = new C1967b(new p039ca.P(p026bb.E.b(ContentFit.class), true, s0.f44706q), null);
            }
            mapG2.put("contentFit", new expo.modules.kotlin.views.c("contentFit", c1967b13, c3066j));
            C3067k c3067k = C3067k.f44686q;
            Map mapG3 = pVar.g();
            C1967b c1967b14 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(ContentFit.class), bool2));
            if (c1967b14 == null) {
                c1967b14 = new C1967b(new p039ca.P(p026bb.E.b(ContentFit.class), true, t0.f44708q), null);
            }
            mapG3.put("placeholderContentFit", new expo.modules.kotlin.views.c("placeholderContentFit", c1967b14, c3067k));
            C3068l c3068l = C3068l.f44688q;
            Map mapG4 = pVar.g();
            C1967b c1967b15 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(ContentPosition.class), bool2));
            if (c1967b15 == null) {
                c1967b15 = new C1967b(new p039ca.P(p026bb.E.b(ContentPosition.class), true, u0.f44710q), null);
            }
            mapG4.put("contentPosition", new expo.modules.kotlin.views.c("contentPosition", c1967b15, c3068l));
            C3069m c3069m = C3069m.f44690q;
            Map mapG5 = pVar.g();
            C1967b c1967b16 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool2));
            if (c1967b16 == null) {
                c1967b16 = new C1967b(new p039ca.P(p026bb.E.b(r12), true, v0.f44714q), null);
            }
            mapG5.put("blurRadius", new expo.modules.kotlin.views.c("blurRadius", c1967b16, c3069m));
            C3070n c3070n = C3070n.f44692q;
            Map mapG6 = pVar.g();
            C1967b c1967b17 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(ImageTransition.class), bool2));
            if (c1967b17 == null) {
                c1967b17 = new C1967b(new p039ca.P(p026bb.E.b(ImageTransition.class), true, w0.f44718q), null);
            }
            mapG6.put("transition", new expo.modules.kotlin.views.c("transition", c1967b17, c3070n));
            C3071o c3071o = C3071o.f44694q;
            Map mapG7 = pVar.g();
            C1967b c1967b18 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r12), bool2));
            if (c1967b18 == null) {
                c1967b18 = new C1967b(new p039ca.P(p026bb.E.b(r12), true, x0.f44720q), null);
            }
            mapG7.put("tintColor", new expo.modules.kotlin.views.c("tintColor", c1967b18, c3071o));
            C3072p c3072p = C3072p.f44696q;
            Map mapG8 = pVar.g();
            C1967b c1967b19 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls), bool2));
            if (c1967b19 == null) {
                c1967b19 = new C1967b(new p039ca.P(p026bb.E.b(cls), true, y0.f44722q), null);
            }
            mapG8.put("placeholder", new expo.modules.kotlin.views.c("placeholder", c1967b19, c3072p));
            C3073q c3073q = C3073q.f44698q;
            Map mapG9 = pVar.g();
            C1967b c1967b20 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls3), bool2));
            if (c1967b20 == null) {
                c1967b20 = new C1967b(new p039ca.P(p026bb.E.b(cls3), true, z0.f44724q), null);
            }
            mapG9.put("accessible", new expo.modules.kotlin.views.c("accessible", c1967b20, c3073q));
            C3057a c3057a = C3057a.f44672q;
            Map mapG10 = pVar.g();
            C1967b c1967b21 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool2));
            if (c1967b21 == null) {
                c1967b21 = new C1967b(new p039ca.P(p026bb.E.b(String.class), true, j0.f44685q), null);
            }
            mapG10.put("accessibilityLabel", new expo.modules.kotlin.views.c("accessibilityLabel", c1967b21, c3057a));
            C3059b c3059b = C3059b.f44673q;
            Map mapG11 = pVar.g();
            C1967b c1967b22 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls3), bool2));
            if (c1967b22 == null) {
                c1967b22 = new C1967b(new p039ca.P(p026bb.E.b(cls3), true, k0.f44687q), null);
            }
            mapG11.put("focusable", new expo.modules.kotlin.views.c("focusable", c1967b22, c3059b));
            C3060c c3060c = C3060c.f44675q;
            Map mapG12 = pVar.g();
            C1967b c1967b23 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(Priority.class), bool2));
            if (c1967b23 == null) {
                c1967b23 = new C1967b(new p039ca.P(p026bb.E.b(Priority.class), true, l0.f44689q), null);
            }
            mapG12.put("priority", new expo.modules.kotlin.views.c("priority", c1967b23, c3060c));
            C3061d c3061d = C3061d.f44676q;
            Map mapG13 = pVar.g();
            C1967b c1967b24 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(CachePolicy.class), bool2));
            if (c1967b24 == null) {
                c1967b24 = new C1967b(new p039ca.P(p026bb.E.b(CachePolicy.class), true, m0.f44691q), null);
            }
            mapG13.put("cachePolicy", new expo.modules.kotlin.views.c("cachePolicy", c1967b24, c3061d));
            C3062e c3062e = C3062e.f44678q;
            Map mapG14 = pVar.g();
            C1967b c1967b25 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool2));
            if (c1967b25 == null) {
                c1967b25 = new C1967b(new p039ca.P(p026bb.E.b(String.class), true, n0.f44693q), null);
            }
            mapG14.put("recyclingKey", new expo.modules.kotlin.views.c("recyclingKey", c1967b25, c3062e));
            C3063f c3063f = C3063f.f44679q;
            Map mapG15 = pVar.g();
            C1967b c1967b26 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls3), bool2));
            if (c1967b26 == null) {
                c1967b26 = new C1967b(new p039ca.P(p026bb.E.b(cls3), true, o0.f44695q), null);
            }
            mapG15.put("allowDownscaling", new expo.modules.kotlin.views.c("allowDownscaling", c1967b26, c3063f));
            C0606g c0606g = C0606g.f44681q;
            Map mapG16 = pVar.g();
            C1967b c1967b27 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls3), bool2));
            if (c1967b27 == null) {
                c1967b27 = new C1967b(new p039ca.P(p026bb.E.b(cls3), true, p0.f44697q), null);
            }
            mapG16.put("autoplay", new expo.modules.kotlin.views.c("autoplay", c1967b27, c0606g));
            C3064h c3064h = C3064h.f44682q;
            Map mapG17 = pVar.g();
            C1967b c1967b28 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(DecodeFormat.class), bool2));
            if (c1967b28 == null) {
                c1967b28 = new C1967b(new p039ca.P(p026bb.E.b(DecodeFormat.class), true, q0.f44699q), null);
            }
            mapG17.put("decodeFormat", new expo.modules.kotlin.views.c("decodeFormat", c1967b28, c3064h));
            C1967b c1967b29 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b29 == null) {
                c1967b29 = new C1967b(new p039ca.P(p026bb.E.b(ExpoImageViewWrapper.class), false, b0.f44674q), null);
            }
            C1967b[] c1967bArr7 = {c1967b29};
            c0 c0Var = new c0();
            if (n.c(Ma.D.class, cls2)) {
                nVar2 = new l("startAnimating", c1967bArr7, c0Var);
            } else if (n.c(Ma.D.class, cls6)) {
                nVar2 = new U9.h("startAnimating", c1967bArr7, c0Var);
            } else if (n.c(Ma.D.class, cls5)) {
                nVar2 = new U9.i("startAnimating", c1967bArr7, c0Var);
            } else if (n.c(Ma.D.class, cls4)) {
                nVar2 = new U9.j("startAnimating", c1967bArr7, c0Var);
            } else {
                nVar2 = n.c(Ma.D.class, String.class) ? new U9.n("startAnimating", c1967bArr7, c0Var) : new U9.s("startAnimating", c1967bArr7, c0Var);
            }
            pVar.f().put("startAnimating", nVar2);
            C1967b c1967b30 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b30 == null) {
                c1967b30 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, d0.f44677q), null);
            }
            C1967b[] c1967bArr8 = {c1967b30};
            e0 e0Var = new e0();
            if (n.c(Ma.D.class, cls2)) {
                nVar3 = new l("stopAnimating", c1967bArr8, e0Var);
            } else if (n.c(Ma.D.class, cls6)) {
                nVar3 = new U9.h("stopAnimating", c1967bArr8, e0Var);
            } else if (n.c(Ma.D.class, cls5)) {
                nVar3 = new U9.i("stopAnimating", c1967bArr8, e0Var);
            } else if (n.c(Ma.D.class, cls4)) {
                nVar3 = new U9.j("stopAnimating", c1967bArr8, e0Var);
            } else {
                nVar3 = n.c(Ma.D.class, String.class) ? new U9.n("stopAnimating", c1967bArr8, e0Var) : new U9.s("stopAnimating", c1967bArr8, e0Var);
            }
            pVar.f().put("stopAnimating", nVar3);
            C1967b c1967b31 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b31 == null) {
                c1967b31 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, f0.f44680q), null);
            }
            C1967b[] c1967bArr9 = {c1967b31};
            g0 g0Var = new g0();
            if (n.c(Ma.D.class, cls2)) {
                nVar4 = new l("lockResourceAsync", c1967bArr9, g0Var);
            } else if (n.c(Ma.D.class, cls6)) {
                nVar4 = new U9.h("lockResourceAsync", c1967bArr9, g0Var);
            } else if (n.c(Ma.D.class, cls5)) {
                nVar4 = new U9.i("lockResourceAsync", c1967bArr9, g0Var);
            } else if (n.c(Ma.D.class, cls4)) {
                nVar4 = new U9.j("lockResourceAsync", c1967bArr9, g0Var);
            } else {
                nVar4 = n.c(Ma.D.class, String.class) ? new U9.n("lockResourceAsync", c1967bArr9, g0Var) : new U9.s("lockResourceAsync", c1967bArr9, g0Var);
            }
            pVar.f().put("lockResourceAsync", nVar4);
            C1967b c1967b32 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b32 == null) {
                c1967b32 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, X.f44670q), null);
            }
            C1967b[] c1967bArr10 = {c1967b32};
            Y y11 = new Y();
            if (n.c(Ma.D.class, cls2)) {
                nVar5 = new l("unlockResourceAsync", c1967bArr10, y11);
            } else if (n.c(Ma.D.class, cls6)) {
                nVar5 = new U9.h("unlockResourceAsync", c1967bArr10, y11);
            } else if (n.c(Ma.D.class, cls5)) {
                nVar5 = new U9.i("unlockResourceAsync", c1967bArr10, y11);
            } else if (n.c(Ma.D.class, cls4)) {
                nVar5 = new U9.j("unlockResourceAsync", c1967bArr10, y11);
            } else {
                nVar5 = n.c(Ma.D.class, String.class) ? new U9.n("unlockResourceAsync", c1967bArr10, y11) : new U9.s("unlockResourceAsync", c1967bArr10, y11);
            }
            pVar.f().put("unlockResourceAsync", nVar5);
            C1967b c1967b33 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r13), bool));
            if (c1967b33 == null) {
                c1967b33 = new C1967b(new p039ca.P(p026bb.E.b(r13), false, Z.f44671q), null);
            }
            C1967b[] c1967bArr11 = {c1967b33};
            C3058a0 c3058a0 = new C3058a0();
            if (n.c(Ma.D.class, cls2)) {
                nVar6 = new l("reloadAsync", c1967bArr11, c3058a0);
            } else if (n.c(Ma.D.class, cls6)) {
                nVar6 = new U9.h("reloadAsync", c1967bArr11, c3058a0);
            } else if (n.c(Ma.D.class, cls5)) {
                nVar6 = new U9.i("reloadAsync", c1967bArr11, c3058a0);
            } else if (n.c(Ma.D.class, cls4)) {
                nVar6 = new U9.j("reloadAsync", c1967bArr11, c3058a0);
            } else {
                nVar6 = n.c(Ma.D.class, String.class) ? new U9.n("reloadAsync", c1967bArr11, c3058a0) : new U9.s("reloadAsync", c1967bArr11, c3058a0);
            }
            pVar.f().put("reloadAsync", nVar6);
            pVar.j(new i0());
            pVar.i(new h0());
            dVar.A(pVar.c());
            W9.e eVarW = dVar.w();
            p018b3.a.f();
            return eVarW;
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }

    public static final class A0 implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f44644q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ ExpoImageViewWrapper f44645r;

        public A0(View view, ExpoImageViewWrapper expoImageViewWrapper) {
            this.f44644q = view;
            this.f44645r = expoImageViewWrapper;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f44644q.removeOnAttachStateChangeListener(this);
            this.f44645r.onViewDestroys();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
