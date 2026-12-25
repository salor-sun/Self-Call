package L8;

import androidx.fragment.app.x;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.rnscreens.AbstractC2319p;
import com.swmansion.rnscreens.C2321s;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8588a;

        static {
            int[] iArr = new int[C2321s.d.values().length];
            try {
                iArr[C2321s.d.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2321s.d.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2321s.d.FADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2321s.d.SLIDE_FROM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C2321s.d.SLIDE_FROM_LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C2321s.d.SLIDE_FROM_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C2321s.d.FADE_FROM_BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C2321s.d.IOS_FROM_RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C2321s.d.IOS_FROM_LEFT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f8588a = iArr;
        }
    }

    public static final void a(x xVar, C2321s.d dVar, boolean z10) {
        n.g(xVar, "<this>");
        n.g(dVar, "stackAnimation");
        if (z10) {
            switch (a.f8588a[dVar.ordinal()]) {
                case 1:
                    xVar.q(AbstractC2319p.f33689a, AbstractC2319p.f33690b);
                    return;
                case 2:
                    int i10 = AbstractC2319p.f33705q;
                    xVar.q(i10, i10);
                    return;
                case 3:
                    xVar.q(AbstractC2319p.f33694f, AbstractC2319p.f33695g);
                    return;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    xVar.q(AbstractC2319p.f33711w, AbstractC2319p.f33713y);
                    return;
                case 5:
                    xVar.q(AbstractC2319p.f33710v, AbstractC2319p.f33714z);
                    return;
                case 6:
                    xVar.q(AbstractC2319p.f33709u, AbstractC2319p.f33708t);
                    return;
                case 7:
                    xVar.q(AbstractC2319p.f33693e, AbstractC2319p.f33707s);
                    return;
                case 8:
                    xVar.q(AbstractC2319p.f33704p, AbstractC2319p.f33702n);
                    return;
                case 9:
                    xVar.q(AbstractC2319p.f33700l, AbstractC2319p.f33698j);
                    return;
                default:
                    throw new Ma.n();
            }
        }
        switch (a.f8588a[dVar.ordinal()]) {
            case 1:
                xVar.q(AbstractC2319p.f33691c, AbstractC2319p.f33692d);
                return;
            case 2:
                int i11 = AbstractC2319p.f33705q;
                xVar.q(i11, i11);
                return;
            case 3:
                xVar.q(AbstractC2319p.f33694f, AbstractC2319p.f33695g);
                return;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                xVar.q(AbstractC2319p.f33710v, AbstractC2319p.f33714z);
                return;
            case 5:
                xVar.q(AbstractC2319p.f33711w, AbstractC2319p.f33713y);
                return;
            case 6:
                xVar.q(AbstractC2319p.f33708t, AbstractC2319p.f33712x);
                return;
            case 7:
                xVar.q(AbstractC2319p.f33706r, AbstractC2319p.f33696h);
                return;
            case 8:
                xVar.q(AbstractC2319p.f33701m, AbstractC2319p.f33703o);
                return;
            case 9:
                xVar.q(AbstractC2319p.f33697i, AbstractC2319p.f33699k);
                return;
            default:
                throw new Ma.n();
        }
    }
}
