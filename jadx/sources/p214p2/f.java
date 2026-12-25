package p214p2;

import D1.J;
import G1.AbstractC0899v;
import G1.Z;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f41049a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f41050b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f41051c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static c a(String str) {
        try {
            return b(str);
        } catch (J | NumberFormatException | XmlPullParserException unused) {
            AbstractC0899v.i("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static c b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!Z.f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw J.a("Couldn't find xmp metadata", null);
        }
        AbstractC1937u abstractC1937uF = AbstractC1937u.F();
        long jE = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (Z.f(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jE = e(xmlPullParserNewPullParser);
                abstractC1937uF = c(xmlPullParserNewPullParser);
            } else if (Z.f(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC1937uF = f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (Z.f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC1937uF = f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!Z.d(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC1937uF.isEmpty()) {
            return null;
        }
        return new c(jE, abstractC1937uF);
    }

    private static AbstractC1937u c(XmlPullParser xmlPullParser) {
        for (String str : f41051c) {
            String strA = Z.a(xmlPullParser, str);
            if (strA != null) {
                return AbstractC1937u.H(new c.a("image/jpeg", "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return AbstractC1937u.F();
    }

    private static boolean d(XmlPullParser xmlPullParser) {
        for (String str : f41049a) {
            String strA = Z.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long e(XmlPullParser xmlPullParser) {
        for (String str : f41050b) {
            String strA = Z.a(xmlPullParser, str);
            if (strA != null) {
                long j10 = Long.parseLong(strA);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    private static AbstractC1937u f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (Z.f(xmlPullParser, str3)) {
                String strA = Z.a(xmlPullParser, str2 + ":Mime");
                String strA2 = Z.a(xmlPullParser, str2 + ":Semantic");
                String strA3 = Z.a(xmlPullParser, str2 + ":Length");
                String strA4 = Z.a(xmlPullParser, str2 + ":Padding");
                if (strA == null || strA2 == null) {
                    return AbstractC1937u.F();
                }
                aVarS.a(new c.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!Z.d(xmlPullParser, str4));
        return aVarS.k();
    }
}
