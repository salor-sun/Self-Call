package p278ta;

import Ma.D;
import Ma.r;
import Qa.e;
import Ra.b;
import Sa.m;
import Xa.c;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.io.IOException;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ String[] f43284A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ String f43285B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        final /* synthetic */ Function2 f43286C;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43287u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f43288v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f43289w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ ContentResolver f43290x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Uri f43291y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ String f43292z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ContentResolver contentResolver, Uri uri, String str2, String[] strArr, String str3, Function2 function2, e eVar) {
            super(2, eVar);
            this.f43289w = str;
            this.f43290x = contentResolver;
            this.f43291y = uri;
            this.f43292z = str2;
            this.f43284A = strArr;
            this.f43285B = str3;
            this.f43286C = function2;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = new a(this.f43289w, this.f43290x, this.f43291y, this.f43292z, this.f43284A, this.f43285B, this.f43286C, eVar);
            aVar.f43288v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws IOException {
            b.e();
            if (this.f43287u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f43288v;
            Cursor cursorQuery = this.f43290x.query(this.f43291y, new String[]{this.f43289w}, this.f43292z, this.f43284A, this.f43285B);
            if (cursorQuery == null) {
                return null;
            }
            String str = this.f43289w;
            Function2 function2 = this.f43286C;
            try {
                O.f(n10);
                Object objW = cursorQuery.moveToFirst() ? function2.w(cursorQuery, Sa.b.c(cursorQuery.getColumnIndexOrThrow(str))) : null;
                c.a(cursorQuery, null);
                return objW;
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
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final Object a(ContentResolver contentResolver, Uri uri, String str, Function2 function2, String str2, String[] strArr, String str3, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(str, contentResolver, uri, str2, strArr, str3, function2, null), eVar);
    }

    public static /* synthetic */ Object b(ContentResolver contentResolver, Uri uri, String str, Function2 function2, String str2, String[] strArr, String str3, e eVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            strArr = null;
        }
        if ((i10 & 32) != 0) {
            str3 = null;
        }
        return a(contentResolver, uri, str, function2, str2, strArr, str3, eVar);
    }
}
