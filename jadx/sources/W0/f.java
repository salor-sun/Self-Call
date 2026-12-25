package W0;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
abstract class f {
    private static a a(a aVar, int i10, int i11, boolean z10, int i12) {
        if (aVar != null) {
            return aVar;
        }
        return z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayI = k.i(resources, theme, attributeSet, T0.d.f16586B);
        float f10 = k.f(typedArrayI, xmlPullParser, "startX", T0.d.f16595K, 0.0f);
        float f11 = k.f(typedArrayI, xmlPullParser, "startY", T0.d.f16596L, 0.0f);
        float f12 = k.f(typedArrayI, xmlPullParser, "endX", T0.d.f16597M, 0.0f);
        float f13 = k.f(typedArrayI, xmlPullParser, "endY", T0.d.f16598N, 0.0f);
        float f14 = k.f(typedArrayI, xmlPullParser, "centerX", T0.d.f16590F, 0.0f);
        float f15 = k.f(typedArrayI, xmlPullParser, "centerY", T0.d.f16591G, 0.0f);
        int iG = k.g(typedArrayI, xmlPullParser, "type", T0.d.f16589E, 0);
        int iB = k.b(typedArrayI, xmlPullParser, "startColor", T0.d.f16587C, 0);
        boolean zH = k.h(xmlPullParser, "centerColor");
        int iB2 = k.b(typedArrayI, xmlPullParser, "centerColor", T0.d.f16594J, 0);
        int iB3 = k.b(typedArrayI, xmlPullParser, "endColor", T0.d.f16588D, 0);
        int iG2 = k.g(typedArrayI, xmlPullParser, "tileMode", T0.d.f16593I, 0);
        float f16 = k.f(typedArrayI, xmlPullParser, "gradientRadius", T0.d.f16592H, 0.0f);
        typedArrayI.recycle();
        a aVarA = a(c(resources, xmlPullParser, attributeSet, theme), iB, iB3, zH, iB2);
        if (iG != 1) {
            return iG != 2 ? new LinearGradient(f10, f11, f12, f13, aVarA.f18166a, aVarA.f18167b, d(iG2)) : new SweepGradient(f14, f15, aVarA.f18166a, aVarA.f18167b);
        }
        if (f16 > 0.0f) {
            return new RadialGradient(f14, f15, f16, aVarA.f18166a, aVarA.f18167b, d(iG2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    private static a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayI = k.i(resources, theme, attributeSet, T0.d.f16599O);
                boolean zHasValue = typedArrayI.hasValue(T0.d.f16600P);
                boolean zHasValue2 = typedArrayI.hasValue(T0.d.f16601Q);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayI.getColor(T0.d.f16600P, 0);
                float f10 = typedArrayI.getFloat(T0.d.f16601Q, 0.0f);
                typedArrayI.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    private static Shader.TileMode d(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f18166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float[] f18167b;

        a(List list, List list2) {
            int size = list.size();
            this.f18166a = new int[size];
            this.f18167b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f18166a[i10] = ((Integer) list.get(i10)).intValue();
                this.f18167b[i10] = ((Float) list2.get(i10)).floatValue();
            }
        }

        a(int i10, int i11) {
            this.f18166a = new int[]{i10, i11};
            this.f18167b = new float[]{0.0f, 1.0f};
        }

        a(int i10, int i11, int i12) {
            this.f18166a = new int[]{i10, i11, i12};
            this.f18167b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
