package p334xa;

import Ma.D;
import Ma.r;
import Qa.e;
import Sa.m;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import expo.modules.medialibrary.next.objects.asset.Asset;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p166la.p;
import p250ra.d;
import p250ra.f;
import p264sa.c;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements p334xa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f45194a;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f45195u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f45196v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Uri f45198x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f45199y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Uri uri, String str, e eVar) {
            super(2, eVar);
            this.f45198x = uri;
            this.f45199y = str;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = b.this.new a(this.f45198x, this.f45199y, eVar);
            aVar.f45196v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws Throwable {
            N n10;
            Object objE = Ra.b.e();
            int i10 = this.f45195u;
            if (i10 == 0) {
                r.b(obj);
                N n11 = (N) this.f45196v;
                String type = b.this.d().getType(this.f45198x);
                String strB = type != null ? Aa.a.b(type) : Aa.a.f473b.a(this.f45198x);
                String lastPathSegment = this.f45198x.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = "";
                }
                File file = this.f45199y != null ? new File(Aa.b.e(this.f45199y)) : Aa.a.d(strB);
                file.mkdirs();
                File file2 = new File(file, lastPathSegment);
                p278ta.e.a(b.this.d(), this.f45198x, Uri.fromFile(file2));
                p pVar = p.f38880a;
                Context contextA = c.a(b.this.f45194a);
                String[] strArr = {file2.toString()};
                this.f45196v = n11;
                this.f45195u = 1;
                Object objO = pVar.o(contextA, strArr, null, this);
                if (objO == objE) {
                    return objE;
                }
                n10 = n11;
                obj = objO;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n10 = (N) this.f45196v;
                r.b(obj);
            }
            Uri uri = (Uri) ((Pair) obj).getSecond();
            AbstractC3179z0.i(n10.getCoroutineContext());
            if (uri != null) {
                return new Asset(uri, c.a(b.this.f45194a));
            }
            throw new d("Failed to create asset: could not add asset to MediaStore", null, 2, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public b(Context context) {
        n.g(context, "context");
        this.f45194a = new WeakReference(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentResolver d() throws f {
        ContentResolver contentResolver = c.a(this.f45194a).getContentResolver();
        if (contentResolver != null) {
            return contentResolver;
        }
        throw new f(null, 1, null);
    }

    @Override // p334xa.a
    public Object a(Uri uri, String str, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(uri, str, null), eVar);
    }
}
