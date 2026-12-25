package L9;

import Ma.D;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import expo.modules.kotlin.jni.JavaCallback;
import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    public static final class a implements Promise {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f8640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f8641b;

        a(Function1 function1, s sVar) {
            this.f8640a = function1;
            this.f8641b = sVar;
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, String str2) {
            p026bb.n.g(str, "code");
            this.f8641b.reject(str, str2, null);
        }

        @Override // com.facebook.react.bridge.Promise
        public void resolve(Object obj) {
            this.f8640a.c(obj);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, Throwable th) {
            p026bb.n.g(str, "code");
            this.f8641b.reject(str, null, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, String str2, Throwable th) {
            p026bb.n.g(str, "code");
            this.f8641b.reject(str, str2, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(Throwable th) {
            p026bb.n.g(th, "throwable");
            this.f8641b.reject("UnknownCode", null, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(Throwable th, WritableMap writableMap) {
            p026bb.n.g(th, "throwable");
            p026bb.n.g(writableMap, "userInfo");
            this.f8641b.reject("UnknownCode", null, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, WritableMap writableMap) {
            p026bb.n.g(str, "code");
            p026bb.n.g(writableMap, "userInfo");
            this.f8641b.reject(str, null, null);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, Throwable th, WritableMap writableMap) {
            p026bb.n.g(str, "code");
            p026bb.n.g(writableMap, "userInfo");
            this.f8641b.reject(str, null, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, String str2, WritableMap writableMap) {
            p026bb.n.g(str, "code");
            p026bb.n.g(writableMap, "userInfo");
            this.f8641b.reject(str, str2, null);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, String str2, Throwable th, WritableMap writableMap) {
            s sVar = this.f8641b;
            if (str == null) {
                str = "UnknownCode";
            }
            sVar.reject(str, str2, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str) {
            p026bb.n.g(str, "message");
            this.f8641b.reject("UnknownCode", str, null);
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements Function1 {
        b(Object obj) {
            super(1, obj, JavaCallback.class, "invoke", "invoke(Ljava/lang/Object;)V", 0);
        }

        public final void J(Object obj) {
            ((JavaCallback) this.f27342r).f(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            J(obj);
            return D.f10906a;
        }
    }

    /* synthetic */ class c extends AbstractC1954l implements Function1 {
        c(Object obj) {
            super(1, obj, s.class, "resolve", "resolve(Ljava/lang/Object;)V", 0);
        }

        public final void J(Object obj) {
            ((s) this.f27342r).resolve(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            J(obj);
            return D.f10906a;
        }
    }

    public static final Promise a(s sVar) {
        p026bb.n.g(sVar, "<this>");
        return new a(sVar instanceof PromiseImpl ? new b(((PromiseImpl) sVar).getCallback()) : new c(sVar), sVar);
    }
}
