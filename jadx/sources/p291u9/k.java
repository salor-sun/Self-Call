package p291u9;

import M8.T;
import Ma.r;
import Qa.e;
import Ra.b;
import Sa.d;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f43794t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f43795u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f43796v;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43795u = obj;
            this.f43796v |= Integer.MIN_VALUE;
            return k.b(null, null, this);
        }
    }

    public static final String a(Exception exc) {
        String strD;
        n.g(exc, "error");
        T t10 = exc instanceof T ? (T) exc : null;
        return (t10 == null || (strD = t10.d()) == null) ? T.x.f10071z.a() : strD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(Function1 function1, p012ab.a aVar, e eVar) {
        a aVar2;
        if (eVar instanceof a) {
            aVar2 = (a) eVar;
            int i10 = aVar2.f43796v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f43796v = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(eVar);
            }
        } else {
            aVar2 = new a(eVar);
        }
        Object objC = aVar2.f43795u;
        Object objE = b.e();
        int i11 = aVar2.f43796v;
        try {
            if (i11 == 0) {
                r.b(objC);
                aVar2.f43794t = aVar;
                aVar2.f43796v = 1;
                objC = function1.c(aVar2);
                if (objC == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (p012ab.a) aVar2.f43794t;
                r.b(objC);
            }
            boolean zBooleanValue = ((Boolean) objC).booleanValue();
            aVar.invoke();
            return Sa.b.a(zBooleanValue);
        } catch (Throwable th) {
            aVar.invoke();
            throw th;
        }
    }
}
