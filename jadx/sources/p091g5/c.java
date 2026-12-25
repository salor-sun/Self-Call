package p091g5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imagepipeline.memory.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p006a5.b;
import p026bb.n;
import p174m4.h;
import p203o5.k;
import p245r5.D;

/* JADX INFO: loaded from: classes.dex */
public final class c implements p258s4.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f35815c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f35816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f35817b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final BitmapFactory.Options b(int i10, Bitmap.Config config) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDither = true;
            options.inPreferredConfig = config;
            options.inPurgeable = true;
            options.inInputShareable = true;
            options.inSampleSize = i10;
            options.inMutable = true;
            return options;
        }

        private a() {
        }
    }

    public c(D d10) {
        n.g(d10, "poolFactory");
        this.f35816a = new b(d10.h());
        d dVarD = d10.d();
        n.f(dVarD, "getFlexByteArrayPool(...)");
        this.f35817b = dVarD;
    }

    @Override // p258s4.a
    public Bitmap a(int i10, int i11, Bitmap.Config config) throws Throwable {
        k kVar;
        n.g(config, "bitmapConfig");
        p188n4.a aVarA = this.f35816a.a((short) i10, (short) i11);
        n.f(aVarA, "generate(...)");
        try {
            kVar = new k(aVarA);
            try {
                kVar.G0(b.f19923b);
                BitmapFactory.Options optionsB = f35815c.b(kVar.J(), config);
                int size = ((h) aVarA.M()).size();
                Object objM = aVarA.M();
                n.f(objM, "get(...)");
                p188n4.a aVarA2 = this.f35817b.a(size + 2);
                Object objM2 = aVarA2.M();
                n.f(objM2, "get(...)");
                byte[] bArr = (byte[]) objM2;
                ((h) objM).h(0, bArr, 0, size);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, size, optionsB);
                if (bitmapDecodeByteArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                bitmapDecodeByteArray.setHasAlpha(true);
                bitmapDecodeByteArray.eraseColor(0);
                p188n4.a.E(aVarA2);
                k.e(kVar);
                p188n4.a.E(aVarA);
                return bitmapDecodeByteArray;
            } catch (Throwable th) {
                th = th;
                p188n4.a.E(null);
                k.e(kVar);
                p188n4.a.E(aVarA);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kVar = null;
        }
    }
}
