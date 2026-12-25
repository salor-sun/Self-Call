package p180ma;

import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Qa.e;
import Sa.m;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;
import p166la.p;
import p166la.s;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3176y;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.InterfaceC3172w;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ String[] f39473A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f39474u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f39475v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f39476w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ boolean f39477x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Context f39478y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ String f39479z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, Context context, String str, String[] strArr, e eVar) {
            super(2, eVar);
            this.f39477x = z10;
            this.f39478y = context;
            this.f39479z = str;
            this.f39473A = strArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void C(AtomicInteger atomicInteger, InterfaceC3172w interfaceC3172w, String str, Uri uri) {
            if (atomicInteger.decrementAndGet() == 0) {
                interfaceC3172w.Y(Boolean.TRUE);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = new a(this.f39477x, this.f39478y, this.f39479z, this.f39473A, eVar);
            aVar.f39476w = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws s, IOException, p166la.b {
            N n10;
            g gVarD;
            Object objE = Ra.b.e();
            int i10 = this.f39475v;
            if (i10 == 0) {
                r.b(obj);
                n10 = (N) this.f39476w;
                gVarD = this.f39477x ? g.f39494a.d() : g.f39494a.e();
                Context context = this.f39478y;
                String str = this.f39479z;
                this.f39476w = n10;
                this.f39474u = gVarD;
                this.f39475v = 1;
                obj = d.b(context, str, this);
                if (obj != objE) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            gVarD = (g) this.f39474u;
            n10 = (N) this.f39476w;
            r.b(obj);
            File file = (File) obj;
            AbstractC3179z0.i(n10.getCoroutineContext());
            if (Build.VERSION.SDK_INT >= 30 && !file.canWrite()) {
                throw new s("The application doesn't have permission to write to the album's directory. For more information, check out https://expo.fyi/android-r.");
            }
            p pVar = p.f38880a;
            Context context2 = this.f39478y;
            String[] strArr = this.f39473A;
            List listB = pVar.b(context2, (String[]) Arrays.copyOf(strArr, strArr.length));
            AbstractC3179z0.i(n10.getCoroutineContext());
            Context context3 = this.f39478y;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(gVarD.a((p.a) it.next(), file, context3).getPath());
            }
            AbstractC3179z0.i(n10.getCoroutineContext());
            final InterfaceC3172w interfaceC3172wB = AbstractC3176y.b(null, 1, null);
            final AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
            MediaScannerConnection.scanFile(this.f39478y, (String[]) arrayList.toArray(new String[0]), null, new MediaScannerConnection.OnScanCompletedListener() { // from class: ma.a
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str2, Uri uri) {
                    b.a.C(atomicInteger, interfaceC3172wB, str2, uri);
                }
            });
            this.f39476w = null;
            this.f39474u = null;
            this.f39475v = 2;
            Object objV0 = interfaceC3172wB.v0(this);
            return objV0 == objE ? objE : objV0;
        }
    }

    public static final Object a(Context context, String[] strArr, String str, boolean z10, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(z10, context, str, strArr, null), eVar);
    }
}
