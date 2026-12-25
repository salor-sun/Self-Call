package U8;

import Ma.D;
import Ma.r;
import Na.AbstractC1193n;
import Qa.i;
import Sa.m;
import U9.p;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.swmansion.reanimated.BuildConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.E;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;
import p053d9.g;
import p125ib.n;
import p308vc.C3086d;
import p308vc.q;
import p336xc.AbstractC3145i;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LU8/b;", "LW9/c;", "<init>", "()V", "Ljava/net/URI;", "uri", "", "t", "(Ljava/net/URI;)Ljava/lang/String;", "LL9/c;", "appContext", "Ljava/io/File;", "localUrl", "Landroid/net/Uri;", "r", "(LL9/c;Ljava/net/URI;Ljava/io/File;LQa/e;)Ljava/lang/Object;", "LW9/e;", "d", "()LW9/e;", "Landroid/content/Context;", "s", "()Landroid/content/Context;", "context", "expo-asset_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class b extends W9.c {

    public static final class a implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f17414q = new a();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(URI.class);
        }
    }

    /* JADX INFO: renamed from: U8.b$b, reason: collision with other inner class name */
    public static final class C0248b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0248b f17415q = new C0248b();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.e(String.class);
        }
    }

    public static final class c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f17416q = new c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke() {
            return E.m(String.class);
        }
    }

    public static final class d extends m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17417u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f17418v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ b f17419w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Qa.e eVar, b bVar) {
            super(3, eVar);
            this.f17419w = bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws g, U8.f {
            Object objE = Ra.b.e();
            int i10 = this.f17417u;
            if (i10 != 0) {
                if (i10 == 1) {
                    r.b(obj);
                    return obj;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            Object[] objArr = (Object[]) this.f17418v;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            String str = (String) objArr[2];
            String str2 = (String) obj3;
            URI uri = (URI) obj2;
            if (p026bb.n.c(uri.getScheme(), "file")) {
                String string = uri.toString();
                p026bb.n.f(string, "toString(...)");
                if (!q.N(string, "file:///android_res/", false, 2, null)) {
                    return uri;
                }
            }
            String strT = str2 == null ? this.f17419w.t(uri) : str2;
            File file = new File(this.f17419w.a().m() + "/ExponentAsset-" + strT + "." + str);
            if (!file.exists()) {
                b bVar = this.f17419w;
                L9.c cVarA = bVar.a();
                this.f17417u = 1;
                Object objR = bVar.r(cVarA, uri, file, this);
                if (objR != objE) {
                    return objR;
                }
            } else {
                if (str2 == null || p026bb.n.c(str2, U8.d.b(file))) {
                    return Uri.fromFile(file);
                }
                b bVar2 = this.f17419w;
                L9.c cVarA2 = bVar2.a();
                this.f17417u = 2;
                Object objR2 = bVar2.r(cVarA2, uri, file, this);
                if (objR2 != objE) {
                    return objR2;
                }
            }
            return objE;
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(N n10, Object[] objArr, Qa.e eVar) {
            d dVar = new d(eVar, this.f17419w);
            dVar.f17418v = objArr;
            return dVar.t(D.f10906a);
        }
    }

    static final class e extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f17420t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f17422v;

        e(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f17420t = obj;
            this.f17422v |= Integer.MIN_VALUE;
            return b.this.r(null, null, null, this);
        }
    }

    static final class f extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17423u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ URI f17424v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ b f17425w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ File f17426x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(URI uri, b bVar, File file, Qa.e eVar) {
            super(2, eVar);
            this.f17424v = uri;
            this.f17425w = bVar;
            this.f17426x = file;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new f(this.f17424v, this.f17425w, this.f17426x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws U8.f {
            InputStream inputStreamOpenStream;
            Ra.b.e();
            if (this.f17423u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            try {
                String string = this.f17424v.toString();
                p026bb.n.f(string, "toString(...)");
                if (q.T(string, ":", false, 2, null)) {
                    String string2 = this.f17424v.toString();
                    p026bb.n.f(string2, "toString(...)");
                    if (q.N(string2, "file:///android_res/", false, 2, null)) {
                        Context contextS = this.f17425w.s();
                        String string3 = this.f17424v.toString();
                        p026bb.n.f(string3, "toString(...)");
                        inputStreamOpenStream = U8.e.c(contextS, string3);
                    } else {
                        inputStreamOpenStream = this.f17424v.toURL().openStream();
                    }
                } else {
                    Context contextS2 = this.f17425w.s();
                    String string4 = this.f17424v.toString();
                    p026bb.n.f(string4, "toString(...)");
                    inputStreamOpenStream = U8.e.d(contextS2, string4);
                }
                File file = this.f17426x;
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        p026bb.n.d(inputStreamOpenStream);
                        if (Xa.b.b(inputStreamOpenStream, fileOutputStream, 0, 2, null) == 0) {
                            Log.w("ExpoAsset", "Asset downloaded to " + file + " is empty. It might be conflicting with another asset, or corrupted.");
                        }
                        D d10 = D.f10906a;
                        Xa.c.a(fileOutputStream, null);
                        Xa.c.a(inputStreamOpenStream, null);
                        return Uri.fromFile(this.f17426x);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Xa.c.a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        Xa.c.a(inputStreamOpenStream, th3);
                        throw th4;
                    }
                }
            } catch (Exception unused) {
                String string5 = this.f17424v.toString();
                p026bb.n.f(string5, "toString(...)");
                throw new U8.f(string5);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((f) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(L9.c cVar, URI uri, File file, Qa.e eVar) throws U8.f {
        e eVar2;
        EnumSet enumSetA;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i10 = eVar2.f17422v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar2.f17422v = i10 - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(eVar);
            }
        } else {
            eVar2 = new e(eVar);
        }
        Object objF = eVar2.f17420t;
        Object objE = Ra.b.e();
        int i11 = eVar2.f17422v;
        if (i11 == 0) {
            r.b(objF);
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.exists()) {
                file.mkdirs();
            }
            H9.b bVarQ = cVar.q();
            if (bVarQ == null || (enumSetA = bVarQ.a(cVar.y(), file.getParent())) == null || !enumSetA.contains(H9.c.WRITE)) {
                String string = uri.toString();
                p026bb.n.f(string, "toString(...)");
                throw new U8.f(string);
            }
            i coroutineContext = cVar.l().getCoroutineContext();
            f fVar = new f(uri, this, file, null);
            eVar2.f17422v = 1;
            objF = AbstractC3145i.f(coroutineContext, fVar, eVar2);
            if (objF == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objF);
        }
        p026bb.n.f(objF, "withContext(...)");
        return objF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context s() throws T9.e {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new T9.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String t(URI uri) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        String string = uri.toString();
        p026bb.n.f(string, "toString(...)");
        byte[] bytes = string.getBytes(C3086d.f44783b);
        p026bb.n.f(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        p026bb.n.f(bArrDigest, "digest(...)");
        return AbstractC1193n.l0(bArrDigest, "", null, null, 0, null, new Function1() { // from class: U8.a
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return b.u(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence u(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        p026bb.n.f(str, "format(...)");
        return str;
    }

    @Override // W9.c
    public W9.e d() {
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoAsset");
            U9.b bVarC = dVar.c("downloadAsync");
            String strC = bVarC.c();
            a0 a0VarB = bVarC.b();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = E.b(URI.class);
            Boolean bool = Boolean.FALSE;
            C1967b c1967b = (C1967b) c1969d.a().get(new Pair(dVarB, bool));
            if (c1967b == null) {
                c1967b = new C1967b(new P(E.b(URI.class), false, a.f17414q), a0VarB);
            }
            C1967b c1967b2 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), Boolean.TRUE));
            if (c1967b2 == null) {
                c1967b2 = new C1967b(new P(E.b(String.class), true, C0248b.f17415q), a0VarB);
            }
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(E.b(String.class), bool));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new P(E.b(String.class), false, c.f17416q), a0VarB);
            }
            bVarC.d(new p(strC, new C1967b[]{c1967b, c1967b2, c1967b3}, new d(null, this)));
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
