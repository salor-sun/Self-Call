package p334xa;

import Ma.D;
import Ma.r;
import Qa.e;
import Ra.b;
import Sa.m;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import expo.modules.medialibrary.next.objects.asset.Asset;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p250ra.f;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p334xa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f45200a;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f45201u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f45202v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Uri f45204x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f45205y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Uri uri, String str, e eVar) {
            super(2, eVar);
            this.f45204x = uri;
            this.f45205y = str;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = c.this.new a(this.f45204x, this.f45205y, eVar);
            aVar.f45202v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws f, IOException {
            N n10;
            Object objE = b.e();
            int i10 = this.f45201u;
            if (i10 == 0) {
                r.b(obj);
                N n11 = (N) this.f45202v;
                String type = c.this.d().getType(this.f45204x);
                String strB = type != null ? Aa.a.b(type) : Aa.a.f473b.a(this.f45204x);
                String lastPathSegment = this.f45204x.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = "";
                }
                String strB2 = this.f45205y;
                if (strB2 == null) {
                    strB2 = Aa.b.a.b(Aa.b.f475b, strB, null, 2, null);
                }
                ContentResolver contentResolverD = c.this.d();
                this.f45202v = n11;
                this.f45201u = 1;
                Object objB = p278ta.b.b(contentResolverD, lastPathSegment, strB, strB2, this);
                if (objB == objE) {
                    return objE;
                }
                n10 = n11;
                obj = objB;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n10 = (N) this.f45202v;
                r.b(obj);
            }
            Uri uri = (Uri) obj;
            O.f(n10);
            p278ta.e.a(c.this.d(), this.f45204x, uri);
            O.f(n10);
            p278ta.b.c(c.this.d(), uri);
            return new Asset(uri, p264sa.c.a(c.this.f45200a));
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public c(Context context) {
        n.g(context, "context");
        this.f45200a = new WeakReference(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentResolver d() throws f {
        ContentResolver contentResolver = p264sa.c.a(this.f45200a).getContentResolver();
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
