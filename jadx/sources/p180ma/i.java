package p180ma;

import Ma.r;
import Qa.e;
import Ra.b;
import Sa.d;
import android.content.Context;
import p166la.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f39508t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f39509u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f39510v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f39511w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f39512x;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f39511w = obj;
            this.f39512x |= Integer.MIN_VALUE;
            return i.a(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Context context, String[] strArr, e eVar) {
        a aVar;
        String str;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f39512x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f39512x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object objA = aVar.f39511w;
        Object objE = b.e();
        int i11 = aVar.f39512x;
        if (i11 == 0) {
            r.b(objA);
            p pVar = p.f38880a;
            String str2 = "bucket_id IN (" + pVar.l(strArr) + ")";
            str = "bucket_id IN (" + pVar.l(strArr) + ")";
            aVar.f39508t = context;
            aVar.f39509u = strArr;
            aVar.f39510v = str;
            aVar.f39512x = 1;
            objA = pVar.a(context, str2, strArr, aVar);
            if (objA != objE) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
            return objA;
        }
        String str3 = (String) aVar.f39510v;
        strArr = (String[]) aVar.f39509u;
        Context context2 = (Context) aVar.f39508t;
        r.b(objA);
        str = str3;
        context = context2;
        if (!((Boolean) objA).booleanValue()) {
            return Sa.b.a(false);
        }
        p pVar2 = p.f38880a;
        aVar.f39508t = null;
        aVar.f39509u = null;
        aVar.f39510v = null;
        aVar.f39512x = 2;
        Object objA2 = pVar2.a(context, str, strArr, aVar);
        return objA2 == objE ? objE : objA2;
    }
}
