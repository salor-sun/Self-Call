package p039ca;

import L9.c;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import android.graphics.Color;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.util.ArrayList;
import java.util.List;
import p026bb.E;
import p026bb.n;

/* JADX INFO: renamed from: ca.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1977l extends AbstractC1988x {

    /* JADX INFO: renamed from: ca.l$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27907a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27907a = iArr;
        }
    }

    private final Color g(double[] dArr) {
        Double dY = AbstractC1193n.Y(dArr, 3);
        Color colorValueOf = Color.valueOf((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) (dY != null ? dY.doubleValue() : 1.0d));
        n.f(colorValueOf, "valueOf(...)");
        return colorValueOf;
    }

    private final Color h(int i10) {
        Color colorValueOf = Color.valueOf(i10);
        n.f(colorValueOf, "valueOf(...)");
        return colorValueOf;
    }

    private final Color i(String str) {
        List list = (List) AbstractC1978m.f27908a.get(str);
        if (list != null) {
            Color colorValueOf = Color.valueOf(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue(), ((Number) list.get(3)).floatValue());
            n.f(colorValueOf, "valueOf(...)");
            return colorValueOf;
        }
        Color colorValueOf2 = Color.valueOf(Color.parseColor(str));
        n.f(colorValueOf2, "valueOf(...)");
        return colorValueOf2;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(new SingleType(V9.a.f17992u, null, 2, null), new SingleType(V9.a.f17996y, null, 2, null), new SingleType(V9.a.f17978F, new ExpectedType[]{new ExpectedType(V9.a.f17991t)}));
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Color e(Object obj, c cVar, boolean z10) throws UnexpectedException {
        n.g(obj, "value");
        if (obj instanceof Integer) {
            return h(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            return i((String) obj);
        }
        if (obj instanceof double[]) {
            return g((double[]) obj);
        }
        throw new UnexpectedException("Unknown argument type: " + E.b(obj.getClass()));
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Color f(Dynamic dynamic, c cVar, boolean z10) throws DynamicCastException, UnexpectedException {
        n.g(dynamic, "value");
        int i10 = a.f27907a[dynamic.getType().ordinal()];
        if (i10 == 1) {
            return h((int) dynamic.asDouble());
        }
        if (i10 == 2) {
            String strAsString = dynamic.asString();
            if (strAsString != null) {
                return i(strAsString);
            }
            throw new DynamicCastException(E.b(String.class));
        }
        if (i10 != 3) {
            throw new UnexpectedException("Unknown argument type: " + dynamic.getType());
        }
        ReadableArray readableArrayAsArray = dynamic.asArray();
        if (readableArrayAsArray == null) {
            throw new DynamicCastException(E.b(ReadableArray.class));
        }
        ArrayList<Object> arrayList = readableArrayAsArray.toArrayList();
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
        for (Object obj : arrayList) {
            n.e(obj, "null cannot be cast to non-null type kotlin.Double");
            Double d10 = (Double) obj;
            d10.doubleValue();
            arrayList2.add(d10);
        }
        return g(AbstractC1199u.R0(arrayList2));
    }
}
