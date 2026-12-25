package p050d6;

import Hc.B;
import Hc.C0920d;
import Hc.t;
import Hc.z;
import Na.O;
import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.producers.X;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p026bb.n;
import p077f5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34300a;

        static {
            int[] iArr = new int[p050d6.a.values().length];
            try {
                iArr[p050d6.a.RELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p050d6.a.FORCE_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p050d6.a.ONLY_IF_CACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p050d6.a.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f34300a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(z zVar) {
        super(zVar);
        n.g(zVar, "okHttpClient");
    }

    private final Map p(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        HashMap map = new HashMap();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            String string = readableMap.getString(strNextKey);
            if (string != null) {
                map.put(strNextKey, string);
            }
        }
        return map;
    }

    @Override // p077f5.b, com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: j */
    public void a(b.C0467b c0467b, X.a aVar) {
        Map mapI;
        n.g(c0467b, "fetchState");
        n.g(aVar, "callback");
        c0467b.f35498f = SystemClock.elapsedRealtime();
        Uri uriG = c0467b.g();
        n.f(uriG, "getUri(...)");
        C0920d.a aVar2 = new C0920d.a();
        if (c0467b.b().E() instanceof b) {
            p287u5.b bVarE = c0467b.b().E();
            n.e(bVarE, "null cannot be cast to non-null type com.facebook.react.modules.fresco.ReactNetworkImageRequest");
            b bVar = (b) bVarE;
            mapI = p(bVar.B());
            int i10 = a.f34300a[bVar.A().ordinal()];
            if (i10 == 1) {
                aVar2.e().d();
            } else if (i10 == 2) {
                aVar2.c(Integer.MAX_VALUE, TimeUnit.SECONDS);
            } else if (i10 == 3) {
                aVar2.f().c(Integer.MAX_VALUE, TimeUnit.SECONDS);
            } else {
                if (i10 != 4) {
                    throw new Ma.n();
                }
                aVar2.e();
            }
        } else {
            aVar2.e();
            mapI = null;
        }
        t.b bVar2 = t.f7113r;
        if (mapI == null) {
            mapI = O.i();
        }
        B.a aVarC = new B.a().f(bVar2.a(mapI)).c(aVar2.a());
        String string = uriG.toString();
        n.f(string, "toString(...)");
        k(c0467b, aVar, aVarC.m(string).d().b());
    }
}
