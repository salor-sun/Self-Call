package p194na;

import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Qa.e;
import Sa.m;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import p166la.b;
import p166la.p;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39909u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ List f39910v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f39911w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Context f39912x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List list, String str, Context context, e eVar) {
            super(2, eVar);
            this.f39910v = list;
            this.f39911w = str;
            this.f39912x = context;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new a(this.f39910v, this.f39911w, this.f39912x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws b {
            Ra.b.e();
            if (this.f39909u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            List list = this.f39910v;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(p.f38880a.i(((p.a) it.next()).f(), false));
            }
            Set setY0 = AbstractC1199u.Y0(arrayList);
            if (setY0.size() > 1) {
                throw new b("The album contains incompatible file types.");
            }
            String str = setY0.iterator().next() + File.separator + this.f39911w;
            ContentValues contentValues = new ContentValues();
            contentValues.put("relative_path", str);
            List<p.a> list2 = this.f39910v;
            Context context = this.f39912x;
            for (p.a aVar : list2) {
                context.getContentResolver().update(ContentUris.withAppendedId(p.f38880a.k(aVar.f()), Long.parseLong(aVar.a())), contentValues, null);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final Object a(Context context, List list, String str, e eVar) {
        Object objF = AbstractC3145i.f(C3134c0.b(), new a(list, str, context, null), eVar);
        return objF == Ra.b.e() ? objF : D.f10906a;
    }
}
