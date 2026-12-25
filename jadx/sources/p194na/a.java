package p194na;

import Ma.D;
import Ma.r;
import Qa.e;
import Sa.d;
import Sa.m;
import Xa.c;
import android.content.Context;
import android.database.Cursor;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function2;
import p166la.j;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: na.a$a, reason: collision with other inner class name */
    static final class C0532a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f39903t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39904u;

        C0532a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f39903t = obj;
            this.f39904u |= Integer.MIN_VALUE;
            return a.a(null, null, this);
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39905u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f39906v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f39907w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Context f39908x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Context context, e eVar) {
            super(2, eVar);
            this.f39907w = str;
            this.f39908x = context;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            b bVar = new b(this.f39907w, this.f39908x, eVar);
            bVar.f39906v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws IOException {
            Ra.b.e();
            if (this.f39905u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f39906v;
            String[] strArr = {this.f39907w};
            Cursor cursorQuery = this.f39908x.getContentResolver().query(j.c(), new String[]{"_data"}, "media_type != 0 AND bucket_id=?", strArr, null);
            try {
                AbstractC3179z0.i(n10.getCoroutineContext());
                if (cursorQuery != null && cursorQuery.moveToNext()) {
                    File file = new File(cursorQuery.getString(cursorQuery.getColumnIndex("_data")));
                    if (file.isFile()) {
                        String parent = file.getParent();
                        if (parent == null) {
                            c.a(cursorQuery, null);
                            return null;
                        }
                        File file2 = new File(parent);
                        c.a(cursorQuery, null);
                        return file2;
                    }
                }
                D d10 = D.f10906a;
                c.a(cursorQuery, null);
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(cursorQuery, th);
                    throw th2;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Context context, String str, e eVar) throws p166la.c {
        C0532a c0532a;
        if (eVar instanceof C0532a) {
            c0532a = (C0532a) eVar;
            int i10 = c0532a.f39904u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0532a.f39904u = i10 - Integer.MIN_VALUE;
            } else {
                c0532a = new C0532a(eVar);
            }
        } else {
            c0532a = new C0532a(eVar);
        }
        Object objB = c0532a.f39903t;
        Object objE = Ra.b.e();
        int i11 = c0532a.f39904u;
        if (i11 == 0) {
            r.b(objB);
            c0532a.f39904u = 1;
            objB = b(context, str, c0532a);
            if (objB == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objB);
        }
        File file = (File) objB;
        if (file != null) {
            return Sa.b.a(!file.canWrite());
        }
        throw new p166la.c();
    }

    private static final Object b(Context context, String str, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new b(str, context, null), eVar);
    }
}
