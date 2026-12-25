package p019b4;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26906d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p019b4.g f26903a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b4.g.J f26904b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26905c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26907e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f26908f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private StringBuilder f26909g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f26910h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private StringBuilder f26911i = null;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f26913b;

        static {
            int[] iArr = new int[g.values().length];
            f26913b = iArr;
            try {
                iArr[g.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26913b[g.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26913b[g.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26913b[g.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26913b[g.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26913b[g.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26913b[g.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26913b[g.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26913b[g.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26913b[g.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26913b[g.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26913b[g.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26913b[g.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26913b[g.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26913b[g.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26913b[g.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26913b[g.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26913b[g.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f26913b[g.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f26913b[g.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f26913b[g.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f26913b[g.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f26913b[g.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f26913b[g.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f26913b[g.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f26913b[g.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f26913b[g.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f26913b[g.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f26913b[g.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f26913b[g.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f26913b[g.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f26913b[g.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f26913b[g.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f26913b[g.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f26913b[g.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f26913b[g.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f26913b[g.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f26913b[g.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f26913b[g.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f26913b[g.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f26913b[g.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f26913b[g.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f26913b[g.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f26913b[g.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f26913b[g.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f26913b[g.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f26913b[g.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f26913b[g.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f26913b[g.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f26913b[g.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f26913b[g.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f26913b[g.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f26913b[g.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f26913b[g.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f26913b[g.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f26913b[g.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f26913b[g.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f26913b[g.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f26913b[g.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f26913b[g.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f26913b[g.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f26913b[g.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f26913b[g.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f26913b[g.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f26913b[g.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f26913b[g.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f26913b[g.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f26913b[g.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f26913b[g.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f26913b[g.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f26913b[g.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f26913b[g.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f26913b[g.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f26913b[g.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f26913b[g.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f26913b[g.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f26913b[g.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f26913b[g.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f26913b[g.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f26913b[g.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f26913b[g.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f26913b[g.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f26913b[g.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f26913b[g.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f26913b[g.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f26913b[g.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f26913b[g.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f26913b[g.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f26913b[g.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[h.values().length];
            f26912a = iArr2;
            try {
                iArr2[h.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f26912a[h.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f26912a[h.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f26912a[h.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f26912a[h.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f26912a[h.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f26912a[h.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f26912a[h.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f26912a[h.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f26912a[h.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f26912a[h.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f26912a[h.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f26912a[h.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f26912a[h.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f26912a[h.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f26912a[h.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f26912a[h.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f26912a[h.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f26912a[h.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f26912a[h.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f26912a[h.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f26912a[h.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f26912a[h.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f26912a[h.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f26912a[h.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f26912a[h.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f26912a[h.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f26912a[h.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f26912a[h.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f26912a[h.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f26912a[h.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map f26914a;

        static {
            HashMap map = new HashMap(10);
            f26914a = map;
            map.put("none", b4.e.a.none);
            map.put("xMinYMin", b4.e.a.xMinYMin);
            map.put("xMidYMin", b4.e.a.xMidYMin);
            map.put("xMaxYMin", b4.e.a.xMaxYMin);
            map.put("xMinYMid", b4.e.a.xMinYMid);
            map.put("xMidYMid", b4.e.a.xMidYMid);
            map.put("xMaxYMid", b4.e.a.xMaxYMid);
            map.put("xMinYMax", b4.e.a.xMinYMax);
            map.put("xMidYMax", b4.e.a.xMidYMax);
            map.put("xMaxYMax", b4.e.a.xMaxYMax);
        }

        static b4.e.a a(String str) {
            return (b4.e.a) f26914a.get(str);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map f26915a;

        static {
            HashMap map = new HashMap(47);
            f26915a = map;
            map.put("aliceblue", -984833);
            map.put("antiquewhite", -332841);
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            map.put("azure", -983041);
            map.put("beige", -657956);
            map.put("bisque", -6972);
            map.put("black", -16777216);
            map.put("blanchedalmond", -5171);
            map.put("blue", -16776961);
            map.put("blueviolet", -7722014);
            map.put("brown", -5952982);
            map.put("burlywood", -2180985);
            map.put("cadetblue", -10510688);
            map.put("chartreuse", -8388864);
            map.put("chocolate", -2987746);
            map.put("coral", -32944);
            map.put("cornflowerblue", -10185235);
            map.put("cornsilk", -1828);
            map.put("crimson", -2354116);
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            map.put("darkcyan", -16741493);
            map.put("darkgoldenrod", -4684277);
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            map.put("darkmagenta", -7667573);
            map.put("darkolivegreen", -11179217);
            map.put("darkorange", -29696);
            map.put("darkorchid", -6737204);
            map.put("darkred", -7667712);
            map.put("darksalmon", -1468806);
            map.put("darkseagreen", -7357297);
            map.put("darkslateblue", -12042869);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            map.put("deeppink", -60269);
            map.put("deepskyblue", -16728065);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            map.put("floralwhite", -1296);
            map.put("forestgreen", -14513374);
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            map.put("ghostwhite", -460545);
            map.put("gold", -10496);
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            map.put("green", -16744448);
            map.put("greenyellow", -5374161);
            map.put("grey", -8355712);
            map.put("honeydew", -983056);
            map.put("hotpink", -38476);
            map.put("indianred", -3318692);
            map.put("indigo", -11861886);
            map.put("ivory", -16);
            map.put("khaki", -989556);
            map.put("lavender", -1644806);
            map.put("lavenderblush", -3851);
            map.put("lawngreen", -8586240);
            map.put("lemonchiffon", -1331);
            map.put("lightblue", -5383962);
            map.put("lightcoral", -1015680);
            map.put("lightcyan", -2031617);
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            map.put("lightpink", -18751);
            map.put("lightsalmon", -24454);
            map.put("lightseagreen", -14634326);
            map.put("lightskyblue", -7876870);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            map.put("lime", -16711936);
            map.put("limegreen", -13447886);
            map.put("linen", -331546);
            map.put("magenta", -65281);
            map.put("maroon", -8388608);
            map.put("mediumaquamarine", -10039894);
            map.put("mediumblue", -16777011);
            map.put("mediumorchid", -4565549);
            map.put("mediumpurple", -7114533);
            map.put("mediumseagreen", -12799119);
            map.put("mediumslateblue", -8689426);
            map.put("mediumspringgreen", -16713062);
            map.put("mediumturquoise", -12004916);
            map.put("mediumvioletred", -3730043);
            map.put("midnightblue", -15132304);
            map.put("mintcream", -655366);
            map.put("mistyrose", -6943);
            map.put("moccasin", -6987);
            map.put("navajowhite", -8531);
            map.put("navy", -16777088);
            map.put("oldlace", -133658);
            map.put("olive", -8355840);
            map.put("olivedrab", -9728477);
            map.put("orange", -23296);
            map.put("orangered", -47872);
            map.put("orchid", -2461482);
            map.put("palegoldenrod", -1120086);
            map.put("palegreen", -6751336);
            map.put("paleturquoise", -5247250);
            map.put("palevioletred", -2396013);
            map.put("papayawhip", -4139);
            map.put("peachpuff", -9543);
            map.put("peru", -3308225);
            map.put("pink", -16181);
            map.put("plum", -2252579);
            map.put("powderblue", -5185306);
            map.put("purple", -8388480);
            map.put("rebeccapurple", -10079335);
            map.put("red", -65536);
            map.put("rosybrown", -4419697);
            map.put("royalblue", -12490271);
            map.put("saddlebrown", -7650029);
            map.put("salmon", -360334);
            map.put("sandybrown", -744352);
            map.put("seagreen", -13726889);
            map.put("seashell", -2578);
            map.put("sienna", -6270419);
            map.put("silver", -4144960);
            map.put("skyblue", -7876885);
            map.put("slateblue", -9807155);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            map.put("steelblue", -12156236);
            map.put("tan", -2968436);
            map.put("teal", -16744320);
            map.put("thistle", -2572328);
            map.put("tomato", -40121);
            map.put("turquoise", -12525360);
            map.put("violet", -1146130);
            map.put("wheat", -663885);
            map.put("white", -1);
            map.put("whitesmoke", -657931);
            map.put("yellow", -256);
            map.put("yellowgreen", -6632142);
            map.put("transparent", 0);
        }

        static Integer a(String str) {
            return (Integer) f26915a.get(str);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map f26916a;

        static {
            HashMap map = new HashMap(9);
            f26916a = map;
            b4.g.d0 d0Var = b4.g.d0.pt;
            map.put("xx-small", new p019b4.g.C1907p(0.694f, d0Var));
            map.put("x-small", new p019b4.g.C1907p(0.833f, d0Var));
            map.put("small", new p019b4.g.C1907p(10.0f, d0Var));
            map.put("medium", new p019b4.g.C1907p(12.0f, d0Var));
            map.put("large", new p019b4.g.C1907p(14.4f, d0Var));
            map.put("x-large", new p019b4.g.C1907p(17.3f, d0Var));
            map.put("xx-large", new p019b4.g.C1907p(20.7f, d0Var));
            b4.g.d0 d0Var2 = b4.g.d0.percent;
            map.put("smaller", new p019b4.g.C1907p(83.33f, d0Var2));
            map.put("larger", new p019b4.g.C1907p(120.0f, d0Var2));
        }

        static p019b4.g.C1907p a(String str) {
            return (p019b4.g.C1907p) f26916a.get(str);
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map f26917a;

        static {
            HashMap map = new HashMap(13);
            f26917a = map;
            map.put("normal", 400);
            map.put("bold", 700);
            map.put("bolder", 1);
            map.put("lighter", -1);
            map.put("100", 100);
            map.put("200", 200);
            map.put("300", 300);
            map.put("400", 400);
            map.put("500", 500);
            map.put("600", 600);
            map.put("700", 700);
            map.put("800", 800);
            map.put("900", 900);
        }

        static Integer a(String str) {
            return (Integer) f26917a.get(str);
        }
    }

    private class f extends DefaultHandler2 {
        private f() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i10, int i11) {
            k.this.c1(new String(cArr, i10, i11));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() {
            k.this.o();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            k.this.p(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
            k.this.r(str, k.this.x0(new i(str2)));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() {
            k.this.W0();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws p019b4.j {
            k.this.X0(str, str2, str3, attributes);
        }

        /* synthetic */ f(k kVar, a aVar) {
            this();
        }
    }

    private enum g {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;


        /* JADX INFO: renamed from: e1, reason: collision with root package name */
        private static final Map f26980e1 = new HashMap();

        static {
            for (g gVar : values()) {
                if (gVar == CLASS) {
                    f26980e1.put("class", gVar);
                } else if (gVar != UNSUPPORTED) {
                    f26980e1.put(gVar.name().replace('_', '-'), gVar);
                }
            }
        }

        public static g a(String str) {
            g gVar = (g) f26980e1.get(str);
            return gVar != null ? gVar : UNSUPPORTED;
        }
    }

    private enum h {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;


        /* JADX INFO: renamed from: W, reason: collision with root package name */
        private static final Map f27035W = new HashMap();

        static {
            for (h hVar : values()) {
                if (hVar == SWITCH) {
                    f27035W.put("switch", hVar);
                } else if (hVar != UNSUPPORTED) {
                    f27035W.put(hVar.name(), hVar);
                }
            }
        }

        public static h a(String str) {
            h hVar = (h) f27035W.get(str);
            return hVar != null ? hVar : UNSUPPORTED;
        }
    }

    static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f27047a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f27049c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27048b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p019b4.d f27050d = new p019b4.d();

        i(String str) {
            this.f27049c = 0;
            String strTrim = str.trim();
            this.f27047a = strTrim;
            this.f27049c = strTrim.length();
        }

        void A() {
            while (true) {
                int i10 = this.f27048b;
                if (i10 >= this.f27049c || !k(this.f27047a.charAt(i10))) {
                    return;
                } else {
                    this.f27048b++;
                }
            }
        }

        int a() {
            int i10 = this.f27048b;
            int i11 = this.f27049c;
            if (i10 == i11) {
                return -1;
            }
            int i12 = i10 + 1;
            this.f27048b = i12;
            if (i12 < i11) {
                return this.f27047a.charAt(i12);
            }
            return -1;
        }

        String b() {
            int i10 = this.f27048b;
            while (!h() && !k(this.f27047a.charAt(this.f27048b))) {
                this.f27048b++;
            }
            String strSubstring = this.f27047a.substring(i10, this.f27048b);
            this.f27048b = i10;
            return strSubstring;
        }

        Boolean c(Object obj) {
            if (obj == null) {
                return null;
            }
            z();
            return m();
        }

        float d(float f10) {
            if (Float.isNaN(f10)) {
                return Float.NaN;
            }
            z();
            return n();
        }

        float e(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            z();
            return n();
        }

        boolean f(char c10) {
            int i10 = this.f27048b;
            boolean z10 = i10 < this.f27049c && this.f27047a.charAt(i10) == c10;
            if (z10) {
                this.f27048b++;
            }
            return z10;
        }

        boolean g(String str) {
            int length = str.length();
            int i10 = this.f27048b;
            boolean z10 = i10 <= this.f27049c - length && this.f27047a.substring(i10, i10 + length).equals(str);
            if (z10) {
                this.f27048b += length;
            }
            return z10;
        }

        boolean h() {
            return this.f27048b == this.f27049c;
        }

        boolean i() {
            int i10 = this.f27048b;
            if (i10 == this.f27049c) {
                return false;
            }
            char cCharAt = this.f27047a.charAt(i10);
            if (cCharAt < 'a' || cCharAt > 'z') {
                return cCharAt >= 'A' && cCharAt <= 'Z';
            }
            return true;
        }

        boolean j(int i10) {
            return i10 == 10 || i10 == 13;
        }

        boolean k(int i10) {
            return i10 == 32 || i10 == 10 || i10 == 13 || i10 == 9;
        }

        Integer l() {
            int i10 = this.f27048b;
            if (i10 == this.f27049c) {
                return null;
            }
            String str = this.f27047a;
            this.f27048b = i10 + 1;
            return Integer.valueOf(str.charAt(i10));
        }

        Boolean m() {
            int i10 = this.f27048b;
            if (i10 == this.f27049c) {
                return null;
            }
            char cCharAt = this.f27047a.charAt(i10);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.f27048b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        float n() {
            float fB = this.f27050d.b(this.f27047a, this.f27048b, this.f27049c);
            if (!Float.isNaN(fB)) {
                this.f27048b = this.f27050d.a();
            }
            return fB;
        }

        String o() {
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            int iCharAt = this.f27047a.charAt(i10);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = a();
            }
            int i11 = this.f27048b;
            while (k(iCharAt)) {
                iCharAt = a();
            }
            if (iCharAt == 40) {
                this.f27048b++;
                return this.f27047a.substring(i10, i11);
            }
            this.f27048b = i10;
            return null;
        }

        p019b4.g.C1907p p() {
            float fN = n();
            if (Float.isNaN(fN)) {
                return null;
            }
            b4.g.d0 d0VarV = v();
            return d0VarV == null ? new p019b4.g.C1907p(fN, b4.g.d0.px) : new p019b4.g.C1907p(fN, d0VarV);
        }

        String q() {
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            char cCharAt = this.f27047a.charAt(i10);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iA = a();
            while (iA != -1 && iA != cCharAt) {
                iA = a();
            }
            if (iA == -1) {
                this.f27048b = i10;
                return null;
            }
            int i11 = this.f27048b;
            this.f27048b = i11 + 1;
            return this.f27047a.substring(i10 + 1, i11);
        }

        String r() {
            return t(' ', false);
        }

        String s(char c10) {
            return t(c10, false);
        }

        String t(char c10, boolean z10) {
            if (h()) {
                return null;
            }
            char cCharAt = this.f27047a.charAt(this.f27048b);
            if ((!z10 && k(cCharAt)) || cCharAt == c10) {
                return null;
            }
            int i10 = this.f27048b;
            int iA = a();
            while (iA != -1 && iA != c10 && (z10 || !k(iA))) {
                iA = a();
            }
            return this.f27047a.substring(i10, this.f27048b);
        }

        String u(char c10) {
            return t(c10, true);
        }

        b4.g.d0 v() {
            if (h()) {
                return null;
            }
            if (this.f27047a.charAt(this.f27048b) == '%') {
                this.f27048b++;
                return b4.g.d0.percent;
            }
            int i10 = this.f27048b;
            if (i10 > this.f27049c - 2) {
                return null;
            }
            try {
                b4.g.d0 d0VarValueOf = b4.g.d0.valueOf(this.f27047a.substring(i10, i10 + 2).toLowerCase(Locale.US));
                this.f27048b += 2;
                return d0VarValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        String w() {
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            char cCharAt = this.f27047a.charAt(i10);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                this.f27048b = i10;
                return null;
            }
            int iA = a();
            while (true) {
                if ((iA < 65 || iA > 90) && (iA < 97 || iA > 122)) {
                    break;
                }
                iA = a();
            }
            return this.f27047a.substring(i10, this.f27048b);
        }

        float x() {
            z();
            float fB = this.f27050d.b(this.f27047a, this.f27048b, this.f27049c);
            if (!Float.isNaN(fB)) {
                this.f27048b = this.f27050d.a();
            }
            return fB;
        }

        String y() {
            if (h()) {
                return null;
            }
            int i10 = this.f27048b;
            this.f27048b = this.f27049c;
            return this.f27047a.substring(i10);
        }

        boolean z() {
            A();
            int i10 = this.f27048b;
            if (i10 == this.f27049c || this.f27047a.charAt(i10) != ',') {
                return false;
            }
            this.f27048b++;
            A();
            return true;
        }
    }

    private class j implements Attributes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private XmlPullParser f27051a;

        public j(XmlPullParser xmlPullParser) {
            this.f27051a = xmlPullParser;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.f27051a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i10) {
            return this.f27051a.getAttributeName(i10);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i10) {
            String attributeName = this.f27051a.getAttributeName(i10);
            if (this.f27051a.getAttributePrefix(i10) == null) {
                return attributeName;
            }
            return this.f27051a.getAttributePrefix(i10) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i10) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i10) {
            return this.f27051a.getAttributeNamespace(i10);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i10) {
            return this.f27051a.getAttributeValue(i10);
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }
    }

    k() {
    }

    private void A(p019b4.g.C1896d c1896d, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()]) {
                case 12:
                    c1896d.f26768o = o0(strTrim);
                    break;
                case 13:
                    c1896d.f26769p = o0(strTrim);
                    break;
                case 14:
                    p019b4.g.C1907p c1907pO0 = o0(strTrim);
                    c1896d.f26770q = c1907pO0;
                    if (c1907pO0.i()) {
                        throw new p019b4.j("Invalid <circle> element. r cannot be negative");
                    }
                    break;
                    break;
            }
        }
    }

    private static Set A0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            hashSet.add(iVar.r());
            iVar.A();
        }
        return hashSet;
    }

    private void B(p019b4.g.C1897e c1897e, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    c1897e.f26781p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new p019b4.j("Invalid value for attribute clipPathUnits");
                    }
                    c1897e.f26781p = Boolean.TRUE;
                }
            }
        }
    }

    private static p019b4.g.C1907p[] B0(String str) {
        p019b4.g.C1907p c1907pP;
        i iVar = new i(str);
        iVar.A();
        if (iVar.h() || (c1907pP = iVar.p()) == null || c1907pP.i()) {
            return null;
        }
        float fC = c1907pP.c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(c1907pP);
        while (!iVar.h()) {
            iVar.z();
            p019b4.g.C1907p c1907pP2 = iVar.p();
            if (c1907pP2 == null || c1907pP2.i()) {
                return null;
            }
            arrayList.add(c1907pP2);
            fC += c1907pP2.c();
        }
        if (fC == 0.0f) {
            return null;
        }
        return (p019b4.g.C1907p[]) arrayList.toArray(new p019b4.g.C1907p[arrayList.size()]);
    }

    private void C(b4.g.G g10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()]) {
                case 21:
                    g10.f(z0(strTrim));
                    break;
                case 22:
                    g10.k(strTrim);
                    break;
                case 23:
                    g10.h(F0(strTrim));
                    break;
                case 24:
                    g10.i(A0(strTrim));
                    break;
                case 25:
                    List listI0 = i0(strTrim);
                    g10.c(listI0 != null ? new HashSet(listI0) : new HashSet(0));
                    break;
            }
        }
    }

    private static b4.g.E.c C0(String str) {
        if ("butt".equals(str)) {
            return b4.g.E.c.Butt;
        }
        if ("round".equals(str)) {
            return b4.g.E.c.Round;
        }
        if ("square".equals(str)) {
            return b4.g.E.c.Square;
        }
        return null;
    }

    private void D(b4.g.L l10, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String qName = attributes.getQName(i10);
            if (qName.equals("id") || qName.equals("xml:id")) {
                l10.f26728c = attributes.getValue(i10).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i10).trim();
                if ("default".equals(strTrim)) {
                    l10.f26729d = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        l10.f26729d = Boolean.TRUE;
                        return;
                    }
                    throw new p019b4.j("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    private static b4.g.E.d D0(String str) {
        if ("miter".equals(str)) {
            return b4.g.E.d.Miter;
        }
        if ("round".equals(str)) {
            return b4.g.E.d.Round;
        }
        if ("bevel".equals(str)) {
            return b4.g.E.d.Bevel;
        }
        return null;
    }

    private void E(p019b4.g.C1900i c1900i, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()]) {
                case 10:
                    p019b4.g.C1907p c1907pO0 = o0(strTrim);
                    c1900i.f26793q = c1907pO0;
                    if (c1907pO0.i()) {
                        throw new p019b4.j("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                    break;
                case 11:
                    p019b4.g.C1907p c1907pO1 = o0(strTrim);
                    c1900i.f26794r = c1907pO1;
                    if (c1907pO1.i()) {
                        throw new p019b4.j("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                    break;
                case 12:
                    c1900i.f26791o = o0(strTrim);
                    break;
                case 13:
                    c1900i.f26792p = o0(strTrim);
                    break;
            }
        }
    }

    private static void E0(b4.g.L l10, String str) {
        i iVar = new i(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strS = iVar.s(':');
            iVar.A();
            if (!iVar.f(':')) {
                return;
            }
            iVar.A();
            String strU = iVar.u(';');
            if (strU == null) {
                return;
            }
            iVar.A();
            if (iVar.h() || iVar.f(';')) {
                if (l10.f26731f == null) {
                    l10.f26731f = new b4.g.E();
                }
                S0(l10.f26731f, strS, strU);
                iVar.A();
            }
        }
    }

    private void F(p019b4.g.AbstractC1901j abstractC1901j, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 != 6) {
                switch (i11) {
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new p019b4.j("Invalid value for attribute gradientUnits");
                            }
                            abstractC1901j.f26796i = Boolean.TRUE;
                        } else {
                            abstractC1901j.f26796i = Boolean.FALSE;
                        }
                        break;
                    case 33:
                        abstractC1901j.f26797j = J0(strTrim);
                        break;
                    case 34:
                        try {
                            abstractC1901j.f26798k = p019b4.g.EnumC1902k.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new p019b4.j("Invalid spreadMethod attribute. \"" + strTrim + "\" is not a valid value.");
                        }
                        break;
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                abstractC1901j.f26799l = strTrim;
            }
        }
    }

    private static Set F0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            String strR = iVar.r();
            int iIndexOf = strR.indexOf(45);
            if (iIndexOf != -1) {
                strR = strR.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strR, "", "").getLanguage());
            iVar.A();
        }
        return hashSet;
    }

    private void G(p019b4.g.C1906o c1906o, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                c1906o.f26807q = o0(strTrim);
            } else if (i11 == 2) {
                c1906o.f26808r = o0(strTrim);
            } else if (i11 == 3) {
                p019b4.g.C1907p c1907pO0 = o0(strTrim);
                c1906o.f26809s = c1907pO0;
                if (c1907pO0.i()) {
                    throw new p019b4.j("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p019b4.g.C1907p c1907pO1 = o0(strTrim);
                c1906o.f26810t = c1907pO1;
                if (c1907pO1.i()) {
                    throw new p019b4.j("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                if (i11 == 7) {
                    w0(c1906o, strTrim);
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                c1906o.f26806p = strTrim;
            }
        }
    }

    private static b4.g.E.f G0(String str) {
        str.getClass();
        switch (str) {
            case "middle":
                return b4.g.E.f.Middle;
            case "end":
                return b4.g.E.f.End;
            case "start":
                return b4.g.E.f.Start;
            default:
                return null;
        }
    }

    private void H(p019b4.g.C1908q c1908q, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()]) {
                case 15:
                    c1908q.f26814o = o0(strTrim);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    c1908q.f26815p = o0(strTrim);
                    break;
                case 17:
                    c1908q.f26816q = o0(strTrim);
                    break;
                case 18:
                    c1908q.f26817r = o0(strTrim);
                    break;
            }
        }
    }

    private static b4.g.E.EnumC0361g H0(String str) {
        str.getClass();
        switch (str) {
            case "line-through":
                return b4.g.E.EnumC0361g.LineThrough;
            case "underline":
                return b4.g.E.EnumC0361g.Underline;
            case "none":
                return b4.g.E.EnumC0361g.None;
            case "blink":
                return b4.g.E.EnumC0361g.Blink;
            case "overline":
                return b4.g.E.EnumC0361g.Overline;
            default:
                return null;
        }
    }

    private void I(b4.g.M m10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()]) {
                case 15:
                    m10.f26733m = o0(strTrim);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    m10.f26734n = o0(strTrim);
                    break;
                case 17:
                    m10.f26735o = o0(strTrim);
                    break;
                case 18:
                    m10.f26736p = o0(strTrim);
                    break;
            }
        }
    }

    private static b4.g.E.h I0(String str) {
        str.getClass();
        if (str.equals("ltr")) {
            return b4.g.E.h.LTR;
        }
        if (str.equals("rtl")) {
            return b4.g.E.h.RTL;
        }
        return null;
    }

    private void J(p019b4.g.C1909r c1909r, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()]) {
                case 26:
                    c1909r.f26819r = o0(strTrim);
                    break;
                case 27:
                    c1909r.f26820s = o0(strTrim);
                    break;
                case 28:
                    p019b4.g.C1907p c1907pO0 = o0(strTrim);
                    c1909r.f26821t = c1907pO0;
                    if (c1907pO0.i()) {
                        throw new p019b4.j("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                    break;
                case 29:
                    p019b4.g.C1907p c1907pO1 = o0(strTrim);
                    c1909r.f26822u = c1907pO1;
                    if (c1907pO1.i()) {
                        throw new p019b4.j("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                    break;
                case 30:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new p019b4.j("Invalid value for attribute markerUnits");
                        }
                        c1909r.f26818q = true;
                    } else {
                        c1909r.f26818q = false;
                    }
                    break;
                case 31:
                    if ("auto".equals(strTrim)) {
                        c1909r.f26823v = Float.valueOf(Float.NaN);
                    } else {
                        c1909r.f26823v = Float.valueOf(f0(strTrim));
                    }
                    break;
            }
        }
    }

    private Matrix J0(String str) throws p019b4.j {
        Matrix matrix = new Matrix();
        i iVar = new i(str);
        iVar.A();
        while (!iVar.h()) {
            String strO = iVar.o();
            if (strO == null) {
                throw new p019b4.j("Bad transform function encountered in transform list: " + str);
            }
            switch (strO) {
                case "matrix":
                    iVar.A();
                    float fN = iVar.n();
                    iVar.z();
                    float fN2 = iVar.n();
                    iVar.z();
                    float fN3 = iVar.n();
                    iVar.z();
                    float fN4 = iVar.n();
                    iVar.z();
                    float fN5 = iVar.n();
                    iVar.z();
                    float fN6 = iVar.n();
                    iVar.A();
                    if (Float.isNaN(fN6) || !iVar.f(')')) {
                        throw new p019b4.j("Invalid transform list: " + str);
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fN, fN3, fN5, fN2, fN4, fN6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    iVar.A();
                    float fN7 = iVar.n();
                    float fX = iVar.x();
                    float fX2 = iVar.x();
                    iVar.A();
                    if (Float.isNaN(fN7) || !iVar.f(')')) {
                        throw new p019b4.j("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(fX)) {
                        matrix.preRotate(fN7);
                    } else {
                        if (Float.isNaN(fX2)) {
                            throw new p019b4.j("Invalid transform list: " + str);
                        }
                        matrix.preRotate(fN7, fX, fX2);
                    }
                    break;
                    break;
                case "scale":
                    iVar.A();
                    float fN8 = iVar.n();
                    float fX3 = iVar.x();
                    iVar.A();
                    if (Float.isNaN(fN8) || !iVar.f(')')) {
                        throw new p019b4.j("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fX3)) {
                        matrix.preScale(fN8, fX3);
                    } else {
                        matrix.preScale(fN8, fN8);
                    }
                    break;
                    break;
                case "skewX":
                    iVar.A();
                    float fN9 = iVar.n();
                    iVar.A();
                    if (Float.isNaN(fN9) || !iVar.f(')')) {
                        throw new p019b4.j("Invalid transform list: " + str);
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fN9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    iVar.A();
                    float fN10 = iVar.n();
                    iVar.A();
                    if (Float.isNaN(fN10) || !iVar.f(')')) {
                        throw new p019b4.j("Invalid transform list: " + str);
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fN10)));
                    break;
                    break;
                case "translate":
                    iVar.A();
                    float fN11 = iVar.n();
                    float fX4 = iVar.x();
                    iVar.A();
                    if (Float.isNaN(fN11) || !iVar.f(')')) {
                        throw new p019b4.j("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fX4)) {
                        matrix.preTranslate(fN11, fX4);
                    } else {
                        matrix.preTranslate(fN11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new p019b4.j("Invalid transform list fn: " + strO + ")");
            }
            if (iVar.h()) {
                return matrix;
            }
            iVar.z();
        }
        return matrix;
    }

    private void K(p019b4.g.C1910s c1910s, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                c1910s.f26826q = o0(strTrim);
            } else if (i11 == 2) {
                c1910s.f26827r = o0(strTrim);
            } else if (i11 == 3) {
                p019b4.g.C1907p c1907pO0 = o0(strTrim);
                c1910s.f26828s = c1907pO0;
                if (c1907pO0.i()) {
                    throw new p019b4.j("Invalid <mask> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p019b4.g.C1907p c1907pO1 = o0(strTrim);
                c1910s.f26829t = c1907pO1;
                if (c1907pO1.i()) {
                    throw new p019b4.j("Invalid <mask> element. height cannot be negative");
                }
            } else if (i11 != 43) {
                if (i11 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    c1910s.f26825p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new p019b4.j("Invalid value for attribute maskContentUnits");
                    }
                    c1910s.f26825p = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                c1910s.f26824o = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new p019b4.j("Invalid value for attribute maskUnits");
                }
                c1910s.f26824o = Boolean.TRUE;
            }
        }
    }

    private void K0(InputStream inputStream) throws p019b4.j {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            f fVar = new f(this, null);
            xMLReader.setContentHandler(fVar);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", fVar);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e10) {
            throw new p019b4.j("Stream error", e10);
        } catch (ParserConfigurationException e11) {
            throw new p019b4.j("XML parser problem", e11);
        } catch (SAXException e12) {
            throw new p019b4.j("SVG parse error", e12);
        }
    }

    private void L(p019b4.g.C1913v c1913v, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 8) {
                c1913v.f26832o = u0(strTrim);
            } else if (i11 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(f0(strTrim));
                c1913v.f26833p = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new p019b4.j("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    private void L0(InputStream inputStream, boolean z10) throws p019b4.j {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                j jVar = new j(xmlPullParserNewPullParser);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        W0();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        i iVar = new i(xmlPullParserNewPullParser.getText());
                        r(iVar.r(), x0(iVar));
                    } else if (eventType == 10) {
                        if (z10 && this.f26903a.m() == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                K0(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        X0(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, jVar);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        p(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        e1(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        c1(xmlPullParserNewPullParser.getText());
                    }
                }
                o();
            } catch (IOException e10) {
                throw new p019b4.j("Stream error", e10);
            }
        } catch (XmlPullParserException e11) {
            throw new p019b4.j("XML parser problem", e11);
        }
    }

    private void M(p019b4.g.C1916y c1916y, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                c1916y.f26841t = o0(strTrim);
            } else if (i11 == 2) {
                c1916y.f26842u = o0(strTrim);
            } else if (i11 == 3) {
                p019b4.g.C1907p c1907pO0 = o0(strTrim);
                c1916y.f26843v = c1907pO0;
                if (c1907pO0.i()) {
                    throw new p019b4.j("Invalid <pattern> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p019b4.g.C1907p c1907pO1 = o0(strTrim);
                c1916y.f26844w = c1907pO1;
                if (c1907pO1.i()) {
                    throw new p019b4.j("Invalid <pattern> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                switch (i11) {
                    case 40:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new p019b4.j("Invalid value for attribute patternUnits");
                            }
                            c1916y.f26838q = Boolean.TRUE;
                        } else {
                            c1916y.f26838q = Boolean.FALSE;
                        }
                        break;
                    case 41:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new p019b4.j("Invalid value for attribute patternContentUnits");
                            }
                            c1916y.f26839r = Boolean.TRUE;
                        } else {
                            c1916y.f26839r = Boolean.FALSE;
                        }
                        break;
                    case 42:
                        c1916y.f26840s = J0(strTrim);
                        break;
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                c1916y.f26845x = strTrim;
            }
        }
    }

    private static b4.g.E.i M0(String str) {
        str.getClass();
        if (str.equals("none")) {
            return b4.g.E.i.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return b4.g.E.i.NonScalingStroke;
        }
        return null;
    }

    private void N(p019b4.g.C1917z c1917z, Attributes attributes, String str) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            if (g.a(attributes.getLocalName(i10)) == g.points) {
                i iVar = new i(attributes.getValue(i10));
                ArrayList arrayList = new ArrayList();
                iVar.A();
                while (!iVar.h()) {
                    float fN = iVar.n();
                    if (Float.isNaN(fN)) {
                        throw new p019b4.j("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    iVar.z();
                    float fN2 = iVar.n();
                    if (Float.isNaN(fN2)) {
                        throw new p019b4.j("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    iVar.z();
                    arrayList.add(Float.valueOf(fN));
                    arrayList.add(Float.valueOf(fN2));
                }
                c1917z.f26846o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    c1917z.f26846o[i11] = ((Float) it.next()).floatValue();
                    i11++;
                }
            }
        }
    }

    private static p019b4.g.C1894b N0(String str) throws p019b4.j {
        i iVar = new i(str);
        iVar.A();
        float fN = iVar.n();
        iVar.z();
        float fN2 = iVar.n();
        iVar.z();
        float fN3 = iVar.n();
        iVar.z();
        float fN4 = iVar.n();
        if (Float.isNaN(fN) || Float.isNaN(fN2) || Float.isNaN(fN3) || Float.isNaN(fN4)) {
            throw new p019b4.j("Invalid viewBox definition - should have four numbers");
        }
        if (fN3 < 0.0f) {
            throw new p019b4.j("Invalid viewBox. width cannot be negative");
        }
        if (fN4 >= 0.0f) {
            return new p019b4.g.C1894b(fN, fN2, fN3, fN4);
        }
        throw new p019b4.j("Invalid viewBox. height cannot be negative");
    }

    private void O(b4.g.Q q10, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 35) {
                q10.f26743p = o0(strTrim);
            } else if (i11 != 36) {
                switch (i11) {
                    case 12:
                        q10.f26740m = o0(strTrim);
                        break;
                    case 13:
                        q10.f26741n = o0(strTrim);
                        break;
                    case 14:
                        p019b4.g.C1907p c1907pO0 = o0(strTrim);
                        q10.f26742o = c1907pO0;
                        if (c1907pO0.i()) {
                            throw new p019b4.j("Invalid <radialGradient> element. r cannot be negative");
                        }
                        break;
                        break;
                }
            } else {
                q10.f26744q = o0(strTrim);
            }
        }
    }

    private void O0(Attributes attributes) throws p019b4.j {
        l("<path>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1913v c1913v = new p019b4.g.C1913v();
        c1913v.f26737a = this.f26903a;
        c1913v.f26738b = this.f26904b;
        D(c1913v, attributes);
        S(c1913v, attributes);
        W(c1913v, attributes);
        C(c1913v, attributes);
        L(c1913v, attributes);
        this.f26904b.j(c1913v);
    }

    private void P(b4.g.B b10, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                b10.f26630o = o0(strTrim);
            } else if (i11 == 2) {
                b10.f26631p = o0(strTrim);
            } else if (i11 == 3) {
                p019b4.g.C1907p c1907pO0 = o0(strTrim);
                b10.f26632q = c1907pO0;
                if (c1907pO0.i()) {
                    throw new p019b4.j("Invalid <rect> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p019b4.g.C1907p c1907pO1 = o0(strTrim);
                b10.f26633r = c1907pO1;
                if (c1907pO1.i()) {
                    throw new p019b4.j("Invalid <rect> element. height cannot be negative");
                }
            } else if (i11 == 10) {
                p019b4.g.C1907p c1907pO2 = o0(strTrim);
                b10.f26634s = c1907pO2;
                if (c1907pO2.i()) {
                    throw new p019b4.j("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i11 != 11) {
                continue;
            } else {
                p019b4.g.C1907p c1907pO3 = o0(strTrim);
                b10.f26635t = c1907pO3;
                if (c1907pO3.i()) {
                    throw new p019b4.j("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    private void P0(Attributes attributes) throws p019b4.j {
        l("<pattern>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1916y c1916y = new p019b4.g.C1916y();
        c1916y.f26737a = this.f26903a;
        c1916y.f26738b = this.f26904b;
        D(c1916y, attributes);
        S(c1916y, attributes);
        C(c1916y, attributes);
        Y(c1916y, attributes);
        M(c1916y, attributes);
        this.f26904b.j(c1916y);
        this.f26904b = c1916y;
    }

    private void Q(b4.g.F f10, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                f10.f26711q = o0(strTrim);
            } else if (i11 == 2) {
                f10.f26712r = o0(strTrim);
            } else if (i11 == 3) {
                p019b4.g.C1907p c1907pO0 = o0(strTrim);
                f10.f26713s = c1907pO0;
                if (c1907pO0.i()) {
                    throw new p019b4.j("Invalid <svg> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p019b4.g.C1907p c1907pO1 = o0(strTrim);
                f10.f26714t = c1907pO1;
                if (c1907pO1.i()) {
                    throw new p019b4.j("Invalid <svg> element. height cannot be negative");
                }
            } else if (i11 == 5) {
                f10.f26715u = strTrim;
            }
        }
    }

    private void Q0(Attributes attributes) throws p019b4.j {
        l("<polygon>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1917z a10 = new b4.g.A();
        a10.f26737a = this.f26903a;
        a10.f26738b = this.f26904b;
        D(a10, attributes);
        S(a10, attributes);
        W(a10, attributes);
        C(a10, attributes);
        N(a10, attributes, "polygon");
        this.f26904b.j(a10);
    }

    private void R(b4.g.D d10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()] == 37) {
                d10.f26636h = n0(strTrim);
            }
        }
    }

    private void R0(Attributes attributes) throws p019b4.j {
        l("<polyline>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1917z c1917z = new p019b4.g.C1917z();
        c1917z.f26737a = this.f26903a;
        c1917z.f26738b = this.f26904b;
        D(c1917z, attributes);
        S(c1917z, attributes);
        W(c1917z, attributes);
        C(c1917z, attributes);
        N(c1917z, attributes, "polyline");
        this.f26904b.j(c1917z);
    }

    private void S(b4.g.L l10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (strTrim.length() != 0) {
                int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
                if (i11 == 45) {
                    E0(l10, strTrim);
                } else if (i11 != 46) {
                    if (l10.f26730e == null) {
                        l10.f26730e = new b4.g.E();
                    }
                    S0(l10.f26730e, attributes.getLocalName(i10), attributes.getValue(i10).trim());
                } else {
                    l10.f26732g = p019b4.b.f(strTrim);
                }
            }
        }
    }

    static void S0(b4.g.E e10, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (a.f26913b[g.a(str).ordinal()]) {
                case 47:
                    b4.g.O oT0 = t0(str2);
                    e10.f26667r = oT0;
                    if (oT0 != null) {
                        e10.f26666q |= 1;
                    }
                    break;
                case 48:
                    b4.g.E.a aVarE0 = e0(str2);
                    e10.f26668s = aVarE0;
                    if (aVarE0 != null) {
                        e10.f26666q |= 2;
                    }
                    break;
                case 49:
                    Float fR0 = r0(str2);
                    e10.f26669t = fR0;
                    if (fR0 != null) {
                        e10.f26666q |= 4;
                    }
                    break;
                case 50:
                    b4.g.O oT1 = t0(str2);
                    e10.f26670u = oT1;
                    if (oT1 != null) {
                        e10.f26666q |= 8;
                    }
                    break;
                case 51:
                    Float fR1 = r0(str2);
                    e10.f26671v = fR1;
                    if (fR1 != null) {
                        e10.f26666q |= 16;
                    }
                    break;
                case 52:
                    e10.f26672w = o0(str2);
                    e10.f26666q |= 32;
                    break;
                case 53:
                    b4.g.E.c cVarC0 = C0(str2);
                    e10.f26673x = cVarC0;
                    if (cVarC0 != null) {
                        e10.f26666q |= 64;
                    }
                    break;
                case 54:
                    b4.g.E.d dVarD0 = D0(str2);
                    e10.f26674y = dVarD0;
                    if (dVarD0 != null) {
                        e10.f26666q |= 128;
                    }
                    break;
                case 55:
                    e10.f26675z = Float.valueOf(f0(str2));
                    e10.f26666q |= 256;
                    break;
                case 56:
                    if (!"none".equals(str2)) {
                        p019b4.g.C1907p[] c1907pArrB0 = B0(str2);
                        e10.f26637A = c1907pArrB0;
                        if (c1907pArrB0 != null) {
                            e10.f26666q |= 512;
                        }
                    } else {
                        e10.f26637A = null;
                        e10.f26666q |= 512;
                    }
                    break;
                case 57:
                    e10.f26638B = o0(str2);
                    e10.f26666q |= 1024;
                    break;
                case 58:
                    e10.f26639C = r0(str2);
                    e10.f26666q |= 2048;
                    break;
                case 59:
                    e10.f26640D = b0(str2);
                    e10.f26666q |= 4096;
                    break;
                case 60:
                    h0(e10, str2);
                    break;
                case 61:
                    List listI0 = i0(str2);
                    e10.f26641E = listI0;
                    if (listI0 != null) {
                        e10.f26666q |= 8192;
                    }
                    break;
                case 62:
                    p019b4.g.C1907p c1907pJ0 = j0(str2);
                    e10.f26642F = c1907pJ0;
                    if (c1907pJ0 != null) {
                        e10.f26666q |= 16384;
                    }
                    break;
                case 63:
                    Integer numL0 = l0(str2);
                    e10.f26643G = numL0;
                    if (numL0 != null) {
                        e10.f26666q |= 32768;
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    b4.g.E.b bVarK0 = k0(str2);
                    e10.f26644H = bVarK0;
                    if (bVarK0 != null) {
                        e10.f26666q |= 65536;
                    }
                    break;
                case 65:
                    b4.g.E.EnumC0361g enumC0361gH0 = H0(str2);
                    e10.f26645I = enumC0361gH0;
                    if (enumC0361gH0 != null) {
                        e10.f26666q |= 131072;
                    }
                    break;
                case 66:
                    b4.g.E.h hVarI0 = I0(str2);
                    e10.f26646J = hVarI0;
                    if (hVarI0 != null) {
                        e10.f26666q |= 68719476736L;
                    }
                    break;
                case 67:
                    b4.g.E.f fVarG0 = G0(str2);
                    e10.f26647K = fVarG0;
                    if (fVarG0 != null) {
                        e10.f26666q |= 262144;
                    }
                    break;
                case 68:
                    Boolean boolS0 = s0(str2);
                    e10.f26648L = boolS0;
                    if (boolS0 != null) {
                        e10.f26666q |= 524288;
                    }
                    break;
                case 69:
                    String strM0 = m0(str2, str);
                    e10.f26650N = strM0;
                    e10.f26651O = strM0;
                    e10.f26652P = strM0;
                    e10.f26666q |= 14680064;
                    break;
                case 70:
                    e10.f26650N = m0(str2, str);
                    e10.f26666q |= 2097152;
                    break;
                case 71:
                    e10.f26651O = m0(str2, str);
                    e10.f26666q |= 4194304;
                    break;
                case 72:
                    e10.f26652P = m0(str2, str);
                    e10.f26666q |= 8388608;
                    break;
                case 73:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            e10.f26653Q = Boolean.valueOf(!str2.equals("none"));
                            e10.f26666q |= 16777216;
                            break;
                        }
                    }
                    break;
                case 74:
                    if (str2.indexOf(124) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            e10.f26654R = Boolean.valueOf(str2.equals("visible"));
                            e10.f26666q |= 33554432;
                            break;
                        }
                    }
                    break;
                case 75:
                    if (str2.equals("currentColor")) {
                        e10.f26655S = p019b4.g.C0362g.c();
                    } else {
                        try {
                            e10.f26655S = b0(str2);
                        } catch (p019b4.j e11) {
                            Log.w("SVGParser", e11.getMessage());
                            return;
                        }
                    }
                    e10.f26666q |= 67108864;
                    break;
                case 76:
                    e10.f26656T = r0(str2);
                    e10.f26666q |= 134217728;
                    break;
                case 77:
                    p019b4.g.C1895c c1895cA0 = a0(str2);
                    e10.f26649M = c1895cA0;
                    if (c1895cA0 != null) {
                        e10.f26666q |= 1048576;
                    }
                    break;
                case 78:
                    e10.f26657U = m0(str2, str);
                    e10.f26666q |= 268435456;
                    break;
                case 79:
                    e10.f26658V = e0(str2);
                    e10.f26666q |= 536870912;
                    break;
                case 80:
                    e10.f26659W = m0(str2, str);
                    e10.f26666q |= 1073741824;
                    break;
                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                    if (str2.equals("currentColor")) {
                        e10.f26660X = p019b4.g.C0362g.c();
                    } else {
                        try {
                            e10.f26660X = b0(str2);
                        } catch (p019b4.j e12) {
                            Log.w("SVGParser", e12.getMessage());
                            return;
                        }
                    }
                    e10.f26666q |= 2147483648L;
                    break;
                case 82:
                    e10.f26661Y = r0(str2);
                    e10.f26666q |= 4294967296L;
                    break;
                case 83:
                    if (str2.equals("currentColor")) {
                        e10.f26662Z = p019b4.g.C0362g.c();
                    } else {
                        try {
                            e10.f26662Z = b0(str2);
                        } catch (p019b4.j e13) {
                            Log.w("SVGParser", e13.getMessage());
                            return;
                        }
                    }
                    e10.f26666q |= 8589934592L;
                    break;
                case 84:
                    e10.f26663a0 = r0(str2);
                    e10.f26666q |= 17179869184L;
                    break;
                case 85:
                    b4.g.E.i iVarM0 = M0(str2);
                    e10.f26664b0 = iVarM0;
                    if (iVarM0 != null) {
                        e10.f26666q |= 34359738368L;
                    }
                    break;
                case 86:
                    b4.g.E.e eVarY0 = y0(str2);
                    e10.f26665c0 = eVarY0;
                    if (eVarY0 != null) {
                        e10.f26666q |= 137438953472L;
                    }
                    break;
            }
        } catch (p019b4.j unused) {
        }
    }

    private void T(b4.g.U u10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()] == 6 && ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10)))) {
                u10.f26746o = strTrim;
            }
        }
    }

    private void T0(Attributes attributes) throws p019b4.j {
        l("<radialGradient>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.Q q10 = new b4.g.Q();
        q10.f26737a = this.f26903a;
        q10.f26738b = this.f26904b;
        D(q10, attributes);
        S(q10, attributes);
        F(q10, attributes);
        O(q10, attributes);
        this.f26904b.j(q10);
        this.f26904b = q10;
    }

    private void U(b4.g.Z z10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 != 6) {
                if (i11 == 39) {
                    z10.f26751p = o0(strTrim);
                }
            } else if ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                z10.f26750o = strTrim;
            }
        }
    }

    private void U0(Attributes attributes) throws p019b4.j {
        l("<rect>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.B b10 = new b4.g.B();
        b10.f26737a = this.f26903a;
        b10.f26738b = this.f26904b;
        D(b10, attributes);
        S(b10, attributes);
        W(b10, attributes);
        C(b10, attributes);
        P(b10, attributes);
        this.f26904b.j(b10);
    }

    private void V(b4.g.a0 a0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                a0Var.f26754o = p0(strTrim);
            } else if (i11 == 2) {
                a0Var.f26755p = p0(strTrim);
            } else if (i11 == 19) {
                a0Var.f26756q = p0(strTrim);
            } else if (i11 == 20) {
                a0Var.f26757r = p0(strTrim);
            }
        }
    }

    private void V0(Attributes attributes) throws p019b4.j {
        l("<solidColor>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.C c10 = new b4.g.C();
        c10.f26737a = this.f26903a;
        c10.f26738b = this.f26904b;
        D(c10, attributes);
        S(c10, attributes);
        this.f26904b.j(c10);
        this.f26904b = c10;
    }

    private void W(p019b4.g.InterfaceC1905n interfaceC1905n, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            if (g.a(attributes.getLocalName(i10)) == g.transform) {
                interfaceC1905n.l(J0(attributes.getValue(i10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0() {
        this.f26903a = new p019b4.g();
    }

    private void X(b4.g.e0 e0Var, Attributes attributes) throws p019b4.j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                e0Var.f26783q = o0(strTrim);
            } else if (i11 == 2) {
                e0Var.f26784r = o0(strTrim);
            } else if (i11 == 3) {
                p019b4.g.C1907p c1907pO0 = o0(strTrim);
                e0Var.f26785s = c1907pO0;
                if (c1907pO0.i()) {
                    throw new p019b4.j("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                p019b4.g.C1907p c1907pO1 = o0(strTrim);
                e0Var.f26786t = c1907pO1;
                if (c1907pO1.i()) {
                    throw new p019b4.j("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 == 6 && ("".equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10)))) {
                e0Var.f26782p = strTrim;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(String str, String str2, String str3, Attributes attributes) throws p019b4.j {
        if (this.f26905c) {
            this.f26906d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            h hVarA = h.a(str2);
            switch (a.f26912a[hVarA.ordinal()]) {
                case 1:
                    a1(attributes);
                    break;
                case 2:
                case 3:
                    q(attributes);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    m(attributes);
                    break;
                case 5:
                    i1(attributes);
                    break;
                case 6:
                    O0(attributes);
                    break;
                case 7:
                    U0(attributes);
                    break;
                case 8:
                    i(attributes);
                    break;
                case 9:
                    n(attributes);
                    break;
                case 10:
                    v(attributes);
                    break;
                case 11:
                    R0(attributes);
                    break;
                case 12:
                    Q0(attributes);
                    break;
                case 13:
                    d1(attributes);
                    break;
                case 14:
                    h1(attributes);
                    break;
                case 15:
                    g1(attributes);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    k1(attributes);
                    break;
                case 17:
                    b1(attributes);
                    break;
                case 18:
                    x(attributes);
                    break;
                case 19:
                    w(attributes);
                    break;
                case 20:
                    T0(attributes);
                    break;
                case 21:
                    Y0(attributes);
                    break;
                case 22:
                case 23:
                    this.f26907e = true;
                    this.f26908f = hVarA;
                    break;
                case 24:
                    k(attributes);
                    break;
                case 25:
                    f1(attributes);
                    break;
                case 26:
                    P0(attributes);
                    break;
                case 27:
                    u(attributes);
                    break;
                case 28:
                    j1(attributes);
                    break;
                case 29:
                    y(attributes);
                    break;
                case 30:
                    Z0(attributes);
                    break;
                case 31:
                    V0(attributes);
                    break;
                default:
                    this.f26905c = true;
                    this.f26906d = 1;
                    break;
            }
        }
    }

    private void Y(b4.g.R r10, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 7) {
                w0(r10, strTrim);
            } else if (i11 == 87) {
                r10.f26745p = N0(strTrim);
            }
        }
    }

    private void Y0(Attributes attributes) throws p019b4.j {
        l("<stop>", new Object[0]);
        b4.g.J j10 = this.f26904b;
        if (j10 == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        if (!(j10 instanceof p019b4.g.AbstractC1901j)) {
            throw new p019b4.j("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        b4.g.D d10 = new b4.g.D();
        d10.f26737a = this.f26903a;
        d10.f26738b = this.f26904b;
        D(d10, attributes);
        S(d10, attributes);
        R(d10, attributes);
        this.f26904b.j(d10);
        this.f26904b = d10;
    }

    private void Z(String str) {
        this.f26903a.a(new p019b4.b(b4.b.f.screen, b4.b.u.Document).d(str));
    }

    private void Z0(Attributes attributes) throws p019b4.j {
        l("<style>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean zEquals = true;
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f26913b[g.a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 88) {
                zEquals = strTrim.equals("text/css");
            } else if (i11 == 89) {
                str = strTrim;
            }
        }
        if (zEquals && p019b4.b.b(str, b4.b.f.screen)) {
            this.f26910h = true;
        } else {
            this.f26905c = true;
            this.f26906d = 1;
        }
    }

    private static p019b4.g.C1895c a0(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        i iVar = new i(str.substring(5));
        iVar.A();
        p019b4.g.C1907p c1907pQ0 = q0(iVar);
        iVar.z();
        p019b4.g.C1907p c1907pQ1 = q0(iVar);
        iVar.z();
        p019b4.g.C1907p c1907pQ2 = q0(iVar);
        iVar.z();
        p019b4.g.C1907p c1907pQ3 = q0(iVar);
        iVar.A();
        if (iVar.f(')') || iVar.h()) {
            return new p019b4.g.C1895c(c1907pQ0, c1907pQ1, c1907pQ2, c1907pQ3);
        }
        return null;
    }

    private void a1(Attributes attributes) throws p019b4.j {
        l("<svg>", new Object[0]);
        b4.g.F f10 = new b4.g.F();
        f10.f26737a = this.f26903a;
        f10.f26738b = this.f26904b;
        D(f10, attributes);
        S(f10, attributes);
        C(f10, attributes);
        Y(f10, attributes);
        Q(f10, attributes);
        b4.g.J j10 = this.f26904b;
        if (j10 == null) {
            this.f26903a.z(f10);
        } else {
            j10.j(f10);
        }
        this.f26904b = f10;
    }

    private static p019b4.g.C1898f b0(String str) throws p019b4.j {
        if (str.charAt(0) == '#') {
            p019b4.c cVarB = p019b4.c.b(str, 1, str.length());
            if (cVarB == null) {
                throw new p019b4.j("Bad hex colour value: " + str);
            }
            int iA = cVarB.a();
            if (iA == 4) {
                int iD = cVarB.d();
                int i10 = iD & 3840;
                int i11 = iD & 240;
                int i12 = iD & 15;
                return new p019b4.g.C1898f(i12 | (i10 << 8) | (-16777216) | (i10 << 12) | (i11 << 8) | (i11 << 4) | (i12 << 4));
            }
            if (iA == 5) {
                int iD2 = cVarB.d();
                int i13 = 61440 & iD2;
                int i14 = iD2 & 3840;
                int i15 = iD2 & 240;
                int i16 = iD2 & 15;
                return new p019b4.g.C1898f((i16 << 24) | (i16 << 28) | (i13 << 8) | (i13 << 4) | (i14 << 4) | i14 | i15 | (i15 >> 4));
            }
            if (iA == 7) {
                return new p019b4.g.C1898f(cVarB.d() | (-16777216));
            }
            if (iA == 9) {
                return new p019b4.g.C1898f((cVarB.d() >>> 8) | (cVarB.d() << 24));
            }
            throw new p019b4.j("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return c0(lowerCase);
            }
            i iVar = new i(str.substring(zStartsWith2 ? 5 : 4));
            iVar.A();
            float fN = iVar.n();
            float fD = iVar.d(fN);
            if (!Float.isNaN(fD)) {
                iVar.f('%');
            }
            float fD2 = iVar.d(fD);
            if (!Float.isNaN(fD2)) {
                iVar.f('%');
            }
            if (!zStartsWith2) {
                iVar.A();
                if (!Float.isNaN(fD2) && iVar.f(')')) {
                    return new p019b4.g.C1898f(s(fN, fD, fD2) | (-16777216));
                }
                throw new p019b4.j("Bad hsl() colour value: " + str);
            }
            float fD3 = iVar.d(fD2);
            iVar.A();
            if (!Float.isNaN(fD3) && iVar.f(')')) {
                return new p019b4.g.C1898f((j(fD3 * 256.0f) << 24) | s(fN, fD, fD2));
            }
            throw new p019b4.j("Bad hsla() colour value: " + str);
        }
        i iVar2 = new i(str.substring(zStartsWith ? 5 : 4));
        iVar2.A();
        float fN2 = iVar2.n();
        if (!Float.isNaN(fN2) && iVar2.f('%')) {
            fN2 = (fN2 * 256.0f) / 100.0f;
        }
        float fD4 = iVar2.d(fN2);
        if (!Float.isNaN(fD4) && iVar2.f('%')) {
            fD4 = (fD4 * 256.0f) / 100.0f;
        }
        float fD5 = iVar2.d(fD4);
        if (!Float.isNaN(fD5) && iVar2.f('%')) {
            fD5 = (fD5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            iVar2.A();
            if (!Float.isNaN(fD5) && iVar2.f(')')) {
                return new p019b4.g.C1898f((j(fN2) << 16) | (-16777216) | (j(fD4) << 8) | j(fD5));
            }
            throw new p019b4.j("Bad rgb() colour value: " + str);
        }
        float fD6 = iVar2.d(fD5);
        iVar2.A();
        if (!Float.isNaN(fD6) && iVar2.f(')')) {
            return new p019b4.g.C1898f((j(fD6 * 256.0f) << 24) | (j(fN2) << 16) | (j(fD4) << 8) | j(fD5));
        }
        throw new p019b4.j("Bad rgba() colour value: " + str);
    }

    private void b1(Attributes attributes) throws p019b4.j {
        l("<symbol>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.R t10 = new b4.g.T();
        t10.f26737a = this.f26903a;
        t10.f26738b = this.f26904b;
        D(t10, attributes);
        S(t10, attributes);
        C(t10, attributes);
        Y(t10, attributes);
        this.f26904b.j(t10);
        this.f26904b = t10;
    }

    private static p019b4.g.C1898f c0(String str) throws p019b4.j {
        Integer numA = c.a(str);
        if (numA != null) {
            return new p019b4.g.C1898f(numA.intValue());
        }
        throw new p019b4.j("Invalid colour keyword: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1(String str) {
        if (this.f26905c) {
            return;
        }
        if (this.f26907e) {
            if (this.f26909g == null) {
                this.f26909g = new StringBuilder(str.length());
            }
            this.f26909g.append(str);
        } else if (this.f26910h) {
            if (this.f26911i == null) {
                this.f26911i = new StringBuilder(str.length());
            }
            this.f26911i.append(str);
        } else if (this.f26904b instanceof b4.g.Y) {
            h(str);
        }
    }

    private static b4.g.O d0(String str) {
        str.getClass();
        if (str.equals("none")) {
            return p019b4.g.C1898f.f26788s;
        }
        if (str.equals("currentColor")) {
            return p019b4.g.C0362g.c();
        }
        try {
            return b0(str);
        } catch (p019b4.j unused) {
            return null;
        }
    }

    private void d1(Attributes attributes) throws p019b4.j {
        l("<text>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.W w10 = new b4.g.W();
        w10.f26737a = this.f26903a;
        w10.f26738b = this.f26904b;
        D(w10, attributes);
        S(w10, attributes);
        W(w10, attributes);
        C(w10, attributes);
        V(w10, attributes);
        this.f26904b.j(w10);
        this.f26904b = w10;
    }

    private static b4.g.E.a e0(String str) {
        if ("nonzero".equals(str)) {
            return b4.g.E.a.NonZero;
        }
        if ("evenodd".equals(str)) {
            return b4.g.E.a.EvenOdd;
        }
        return null;
    }

    private void e1(char[] cArr, int i10, int i11) {
        if (this.f26905c) {
            return;
        }
        if (this.f26907e) {
            if (this.f26909g == null) {
                this.f26909g = new StringBuilder(i11);
            }
            this.f26909g.append(cArr, i10, i11);
        } else if (this.f26910h) {
            if (this.f26911i == null) {
                this.f26911i = new StringBuilder(i11);
            }
            this.f26911i.append(cArr, i10, i11);
        } else if (this.f26904b instanceof b4.g.Y) {
            h(new String(cArr, i10, i11));
        }
    }

    private static float f0(String str) throws p019b4.j {
        int length = str.length();
        if (length != 0) {
            return g0(str, 0, length);
        }
        throw new p019b4.j("Invalid float value (empty string)");
    }

    private void f1(Attributes attributes) throws p019b4.j {
        l("<textPath>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.Z z10 = new b4.g.Z();
        z10.f26737a = this.f26903a;
        z10.f26738b = this.f26904b;
        D(z10, attributes);
        S(z10, attributes);
        C(z10, attributes);
        U(z10, attributes);
        this.f26904b.j(z10);
        this.f26904b = z10;
        b4.g.J j10 = z10.f26738b;
        if (j10 instanceof b4.g.b0) {
            z10.p((b4.g.b0) j10);
        } else {
            z10.p(((b4.g.X) j10).d());
        }
    }

    private static float g0(String str, int i10, int i11) throws p019b4.j {
        float fB = new p019b4.d().b(str, i10, i11);
        if (!Float.isNaN(fB)) {
            return fB;
        }
        throw new p019b4.j("Invalid float value: " + str);
    }

    private void g1(Attributes attributes) throws p019b4.j {
        l("<tref>", new Object[0]);
        b4.g.J j10 = this.f26904b;
        if (j10 == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        if (!(j10 instanceof b4.g.Y)) {
            throw new p019b4.j("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        b4.g.U u10 = new b4.g.U();
        u10.f26737a = this.f26903a;
        u10.f26738b = this.f26904b;
        D(u10, attributes);
        S(u10, attributes);
        C(u10, attributes);
        T(u10, attributes);
        this.f26904b.j(u10);
        b4.g.J j11 = u10.f26738b;
        if (j11 instanceof b4.g.b0) {
            u10.p((b4.g.b0) j11);
        } else {
            u10.p(((b4.g.X) j11).d());
        }
    }

    private void h(String str) {
        b4.g.H h10 = (b4.g.H) this.f26904b;
        int size = h10.f26716i.size();
        b4.g.N n10 = size == 0 ? null : (b4.g.N) h10.f26716i.get(size - 1);
        if (!(n10 instanceof b4.g.c0)) {
            this.f26904b.j(new b4.g.c0(str));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        b4.g.c0 c0Var = (b4.g.c0) n10;
        sb2.append(c0Var.f26766c);
        sb2.append(str);
        c0Var.f26766c = sb2.toString();
    }

    private static void h0(b4.g.E e10, String str) {
        String strS;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            i iVar = new i(str);
            Integer numA = null;
            b4.g.E.b bVarK0 = null;
            String str2 = null;
            while (true) {
                strS = iVar.s('/');
                iVar.A();
                if (strS != null) {
                    if (numA != null && bVarK0 != null) {
                        break;
                    }
                    if (!strS.equals("normal") && (numA != null || (numA = e.a(strS)) == null)) {
                        if (bVarK0 != null || (bVarK0 = k0(strS)) == null) {
                            if (str2 != null || !strS.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strS;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            p019b4.g.C1907p c1907pJ0 = j0(strS);
            if (iVar.f('/')) {
                iVar.A();
                String strR = iVar.r();
                if (strR != null) {
                    try {
                        o0(strR);
                    } catch (p019b4.j unused) {
                        return;
                    }
                }
                iVar.A();
            }
            e10.f26641E = i0(iVar.y());
            e10.f26642F = c1907pJ0;
            e10.f26643G = Integer.valueOf(numA == null ? 400 : numA.intValue());
            if (bVarK0 == null) {
                bVarK0 = b4.g.E.b.Normal;
            }
            e10.f26644H = bVarK0;
            e10.f26666q |= 122880;
        }
    }

    private void h1(Attributes attributes) throws p019b4.j {
        l("<tspan>", new Object[0]);
        b4.g.J j10 = this.f26904b;
        if (j10 == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        if (!(j10 instanceof b4.g.Y)) {
            throw new p019b4.j("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        b4.g.V v10 = new b4.g.V();
        v10.f26737a = this.f26903a;
        v10.f26738b = this.f26904b;
        D(v10, attributes);
        S(v10, attributes);
        C(v10, attributes);
        V(v10, attributes);
        this.f26904b.j(v10);
        this.f26904b = v10;
        b4.g.J j11 = v10.f26738b;
        if (j11 instanceof b4.g.b0) {
            v10.p((b4.g.b0) j11);
        } else {
            v10.p(((b4.g.X) j11).d());
        }
    }

    private void i(Attributes attributes) throws p019b4.j {
        l("<circle>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1896d c1896d = new p019b4.g.C1896d();
        c1896d.f26737a = this.f26903a;
        c1896d.f26738b = this.f26904b;
        D(c1896d, attributes);
        S(c1896d, attributes);
        W(c1896d, attributes);
        C(c1896d, attributes);
        A(c1896d, attributes);
        this.f26904b.j(c1896d);
    }

    private static List i0(String str) {
        i iVar = new i(str);
        ArrayList arrayList = null;
        do {
            String strQ = iVar.q();
            if (strQ == null) {
                strQ = iVar.u(',');
            }
            if (strQ == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strQ);
            iVar.z();
        } while (!iVar.h());
        return arrayList;
    }

    private void i1(Attributes attributes) throws p019b4.j {
        l("<use>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.e0 e0Var = new b4.g.e0();
        e0Var.f26737a = this.f26903a;
        e0Var.f26738b = this.f26904b;
        D(e0Var, attributes);
        S(e0Var, attributes);
        W(e0Var, attributes);
        C(e0Var, attributes);
        X(e0Var, attributes);
        this.f26904b.j(e0Var);
        this.f26904b = e0Var;
    }

    private static int j(float f10) {
        if (f10 < 0.0f) {
            return 0;
        }
        if (f10 > 255.0f) {
            return 255;
        }
        return Math.round(f10);
    }

    private static p019b4.g.C1907p j0(String str) {
        try {
            p019b4.g.C1907p c1907pA = d.a(str);
            return c1907pA == null ? o0(str) : c1907pA;
        } catch (p019b4.j unused) {
            return null;
        }
    }

    private void j1(Attributes attributes) throws p019b4.j {
        l("<view>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.R f0Var = new b4.g.f0();
        f0Var.f26737a = this.f26903a;
        f0Var.f26738b = this.f26904b;
        D(f0Var, attributes);
        C(f0Var, attributes);
        Y(f0Var, attributes);
        this.f26904b.j(f0Var);
        this.f26904b = f0Var;
    }

    private void k(Attributes attributes) throws p019b4.j {
        l("<clipPath>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1897e c1897e = new p019b4.g.C1897e();
        c1897e.f26737a = this.f26903a;
        c1897e.f26738b = this.f26904b;
        D(c1897e, attributes);
        S(c1897e, attributes);
        W(c1897e, attributes);
        C(c1897e, attributes);
        B(c1897e, attributes);
        this.f26904b.j(c1897e);
        this.f26904b = c1897e;
    }

    private static b4.g.E.b k0(String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                return b4.g.E.b.Oblique;
            case "italic":
                return b4.g.E.b.Italic;
            case "normal":
                return b4.g.E.b.Normal;
            default:
                return null;
        }
    }

    private void k1(Attributes attributes) throws p019b4.j {
        l("<switch>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.S s10 = new b4.g.S();
        s10.f26737a = this.f26903a;
        s10.f26738b = this.f26904b;
        D(s10, attributes);
        S(s10, attributes);
        W(s10, attributes);
        C(s10, attributes);
        this.f26904b.j(s10);
        this.f26904b = s10;
    }

    private static Integer l0(String str) {
        return e.a(str);
    }

    private void m(Attributes attributes) throws p019b4.j {
        l("<defs>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1899h c1899h = new p019b4.g.C1899h();
        c1899h.f26737a = this.f26903a;
        c1899h.f26738b = this.f26904b;
        D(c1899h, attributes);
        S(c1899h, attributes);
        W(c1899h, attributes);
        this.f26904b.j(c1899h);
        this.f26904b = c1899h;
    }

    private static String m0(String str, String str2) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    private void n(Attributes attributes) throws p019b4.j {
        l("<ellipse>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1900i c1900i = new p019b4.g.C1900i();
        c1900i.f26737a = this.f26903a;
        c1900i.f26738b = this.f26904b;
        D(c1900i, attributes);
        S(c1900i, attributes);
        W(c1900i, attributes);
        C(c1900i, attributes);
        E(c1900i, attributes);
        this.f26904b.j(c1900i);
    }

    private Float n0(String str) throws p019b4.j {
        if (str.length() == 0) {
            throw new p019b4.j("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z10 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z10 = false;
        }
        try {
            float fG0 = g0(str, 0, length);
            float f10 = 100.0f;
            if (z10) {
                fG0 /= 100.0f;
            }
            if (fG0 < 0.0f) {
                f10 = 0.0f;
            } else if (fG0 <= 100.0f) {
                f10 = fG0;
            }
            return Float.valueOf(f10);
        } catch (NumberFormatException e10) {
            throw new p019b4.j("Invalid offset value in <stop>: " + str, e10);
        }
    }

    static p019b4.g.C1907p o0(String str) throws p019b4.j {
        if (str.length() == 0) {
            throw new p019b4.j("Invalid length value (empty string)");
        }
        int length = str.length();
        b4.g.d0 d0VarValueOf = b4.g.d0.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            d0VarValueOf = b4.g.d0.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                d0VarValueOf = b4.g.d0.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new p019b4.j("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new p019b4.g.C1907p(g0(str, 0, length), d0VarValueOf);
        } catch (NumberFormatException e10) {
            throw new p019b4.j("Invalid length value: " + str, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2, String str3) {
        if (this.f26905c) {
            int i10 = this.f26906d - 1;
            this.f26906d = i10;
            if (i10 == 0) {
                this.f26905c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i11 = a.f26912a[h.a(str2).ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 4 && i11 != 5 && i11 != 13 && i11 != 14) {
                switch (i11) {
                    case 22:
                    case 23:
                        this.f26907e = false;
                        StringBuilder sb2 = this.f26909g;
                        if (sb2 != null) {
                            h hVar = this.f26908f;
                            if (hVar == h.title) {
                                this.f26903a.A(sb2.toString());
                            } else if (hVar == h.desc) {
                                this.f26903a.t(sb2.toString());
                            }
                            this.f26909g.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb3 = this.f26911i;
                        if (sb3 != null) {
                            this.f26910h = false;
                            Z(sb3.toString());
                            this.f26911i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.f26904b = ((b4.g.N) this.f26904b).f26738b;
        }
    }

    private static List p0(String str) throws p019b4.j {
        if (str.length() == 0) {
            throw new p019b4.j("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        i iVar = new i(str);
        iVar.A();
        while (!iVar.h()) {
            float fN = iVar.n();
            if (Float.isNaN(fN)) {
                throw new p019b4.j("Invalid length list value: " + iVar.b());
            }
            b4.g.d0 d0VarV = iVar.v();
            if (d0VarV == null) {
                d0VarV = b4.g.d0.px;
            }
            arrayList.add(new p019b4.g.C1907p(fN, d0VarV));
            iVar.z();
        }
        return arrayList;
    }

    private void q(Attributes attributes) throws p019b4.j {
        l("<g>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1904m c1904m = new p019b4.g.C1904m();
        c1904m.f26737a = this.f26903a;
        c1904m.f26738b = this.f26904b;
        D(c1904m, attributes);
        S(c1904m, attributes);
        W(c1904m, attributes);
        C(c1904m, attributes);
        this.f26904b.j(c1904m);
        this.f26904b = c1904m;
    }

    private static p019b4.g.C1907p q0(i iVar) {
        return iVar.g("auto") ? new p019b4.g.C1907p(0.0f) : iVar.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str, Map map) {
        if (str.equals("xml-stylesheet")) {
            p019b4.g.k();
        }
    }

    private static Float r0(String str) {
        try {
            float fF0 = f0(str);
            float f10 = 0.0f;
            if (fF0 < 0.0f) {
                fF0 = f10;
            } else {
                f10 = 1.0f;
                if (fF0 > 1.0f) {
                    fF0 = f10;
                }
            }
            return Float.valueOf(fF0);
        } catch (p019b4.j unused) {
            return null;
        }
    }

    private static int s(float f10, float f11, float f12) {
        float f13 = 0.0f;
        float f14 = f10 % 360.0f;
        if (f10 < 0.0f) {
            f14 += 360.0f;
        }
        float f15 = f14 / 60.0f;
        float f16 = f11 / 100.0f;
        float f17 = f12 / 100.0f;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 >= 0.0f) {
            f13 = f17 > 1.0f ? 1.0f : f17;
        }
        float f18 = f13 <= 0.5f ? (f16 + 1.0f) * f13 : (f13 + f16) - (f16 * f13);
        float f19 = (f13 * 2.0f) - f18;
        return j(t(f19, f18, f15 - 2.0f) * 256.0f) | (j(t(f19, f18, f15 + 2.0f) * 256.0f) << 16) | (j(t(f19, f18, f15) * 256.0f) << 8);
    }

    private static Boolean s0(String str) {
        str.getClass();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    private static float t(float f10, float f11, float f12) {
        float f13;
        if (f12 < 0.0f) {
            f12 += 6.0f;
        }
        if (f12 >= 6.0f) {
            f12 -= 6.0f;
        }
        if (f12 < 1.0f) {
            f13 = (f11 - f10) * f12;
        } else {
            if (f12 < 3.0f) {
                return f11;
            }
            if (f12 >= 4.0f) {
                return f10;
            }
            f13 = (f11 - f10) * (4.0f - f12);
        }
        return f13 + f10;
    }

    private static b4.g.O t0(String str) {
        if (!str.startsWith("url(")) {
            return d0(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new p019b4.g.C1912u(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new p019b4.g.C1912u(strTrim, strTrim2.length() > 0 ? d0(strTrim2) : null);
    }

    private void u(Attributes attributes) throws p019b4.j {
        l("<image>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1906o c1906o = new p019b4.g.C1906o();
        c1906o.f26737a = this.f26903a;
        c1906o.f26738b = this.f26904b;
        D(c1906o, attributes);
        S(c1906o, attributes);
        W(c1906o, attributes);
        C(c1906o, attributes);
        G(c1906o, attributes);
        this.f26904b.j(c1906o);
        this.f26904b = c1906o;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0281  */
    /* JADX WARN: Code duplicated, block: B:102:0x0287  */
    /* JADX WARN: Code duplicated, block: B:118:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x028f A[SYNTHETIC] */
    private static p019b4.g.C1914w u0(String str) {
        float f10;
        float f11;
        float f12;
        i iVar = new i(str);
        p019b4.g.C1914w c1914w = new p019b4.g.C1914w();
        if (!iVar.h()) {
            int iIntValue = iVar.l().intValue();
            int i10 = 109;
            if (iIntValue == 77 || iIntValue == 109) {
                int iIntValue2 = iIntValue;
                float f13 = 0.0f;
                float fN = 0.0f;
                float f14 = 0.0f;
                float fD = 0.0f;
                float f15 = 0.0f;
                float f16 = 0.0f;
                while (true) {
                    iVar.A();
                    switch (iIntValue2) {
                        case 65:
                        case 97:
                            float f17 = f13;
                            float fN2 = iVar.n();
                            float fD2 = iVar.d(fN2);
                            float f18 = f14;
                            float fD3 = iVar.d(fD2);
                            Boolean boolC = iVar.c(Float.valueOf(fD3));
                            Boolean boolC2 = iVar.c(boolC);
                            float fE = iVar.e(boolC2);
                            float fD4 = iVar.d(fE);
                            if (!Float.isNaN(fD4) && fN2 >= 0.0f && fD2 >= 0.0f) {
                                if (iIntValue2 == 97) {
                                    fE += f17;
                                    fD4 += f18;
                                }
                                float f19 = fD4;
                                boolean zBooleanValue = boolC.booleanValue();
                                boolean zBooleanValue2 = boolC2.booleanValue();
                                float f20 = fE;
                                c1914w.d(fN2, fD2, fD3, zBooleanValue, zBooleanValue2, f20, f19);
                                f13 = f20;
                                fN = f13;
                                f14 = f19;
                                fD = f14;
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 67:
                        case 99:
                            float fN3 = iVar.n();
                            float fD5 = iVar.d(fN3);
                            float fD6 = iVar.d(fD5);
                            float fD7 = iVar.d(fD6);
                            float fD8 = iVar.d(fD7);
                            float fD9 = iVar.d(fD8);
                            if (!Float.isNaN(fD9)) {
                                if (iIntValue2 == 99) {
                                    fD8 += f13;
                                    fD9 += f14;
                                    fN3 += f13;
                                    fD5 += f14;
                                    fD6 += f13;
                                    fD7 += f14;
                                }
                                float f21 = fN3;
                                float f22 = fD5;
                                f10 = fD6;
                                fD = fD7;
                                f11 = fD8;
                                f12 = fD9;
                                c1914w.c(f21, f22, f10, fD, f11, f12);
                                fN = f10;
                                f13 = f11;
                                f14 = f12;
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 72:
                        case 104:
                            float fN4 = iVar.n();
                            if (!Float.isNaN(fN4)) {
                                if (iIntValue2 == 104) {
                                    fN4 += f13;
                                }
                                f13 = fN4;
                                c1914w.e(f13, f14);
                                fN = f13;
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 76:
                        case 108:
                            float fN5 = iVar.n();
                            float fD10 = iVar.d(fN5);
                            if (!Float.isNaN(fD10)) {
                                if (iIntValue2 == 108) {
                                    fN5 += f13;
                                    fD10 += f14;
                                }
                                f13 = fN5;
                                f14 = fD10;
                                c1914w.e(f13, f14);
                                fN = f13;
                                fD = f14;
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 77:
                        case 109:
                            float fN6 = iVar.n();
                            float fD11 = iVar.d(fN6);
                            if (!Float.isNaN(fD11)) {
                                if (iIntValue2 == i10 && !c1914w.i()) {
                                    fN6 += f13;
                                    fD11 += f14;
                                }
                                f13 = fN6;
                                f14 = fD11;
                                c1914w.b(f13, f14);
                                fN = f13;
                                f15 = fN;
                                fD = f14;
                                f16 = fD;
                                iIntValue2 = iIntValue2 != i10 ? 76 : 108;
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                        case 113:
                            fN = iVar.n();
                            fD = iVar.d(fN);
                            float fD12 = iVar.d(fD);
                            float fD13 = iVar.d(fD12);
                            if (!Float.isNaN(fD13)) {
                                if (iIntValue2 == 113) {
                                    fD12 += f13;
                                    fD13 += f14;
                                    fN += f13;
                                    fD += f14;
                                }
                                f13 = fD12;
                                f14 = fD13;
                                c1914w.a(fN, fD, f13, f14);
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 83:
                        case 115:
                            float f23 = (f13 * 2.0f) - fN;
                            float f24 = (2.0f * f14) - fD;
                            float fN7 = iVar.n();
                            float fD14 = iVar.d(fN7);
                            float fD15 = iVar.d(fD14);
                            float fD16 = iVar.d(fD15);
                            if (!Float.isNaN(fD16)) {
                                if (iIntValue2 == 115) {
                                    fD15 += f13;
                                    fD16 += f14;
                                    fN7 += f13;
                                    fD14 += f14;
                                }
                                f10 = fN7;
                                fD = fD14;
                                f11 = fD15;
                                f12 = fD16;
                                c1914w.c(f23, f24, f10, fD, f11, f12);
                                fN = f10;
                                f13 = f11;
                                f14 = f12;
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 84:
                        case 116:
                            fN = (f13 * 2.0f) - fN;
                            fD = (2.0f * f14) - fD;
                            float fN8 = iVar.n();
                            float fD17 = iVar.d(fN8);
                            if (!Float.isNaN(fD17)) {
                                if (iIntValue2 == 116) {
                                    fN8 += f13;
                                    fD17 += f14;
                                }
                                f13 = fN8;
                                f14 = fD17;
                                c1914w.a(fN, fD, f13, f14);
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 86:
                        case 118:
                            float fN9 = iVar.n();
                            if (!Float.isNaN(fN9)) {
                                if (iIntValue2 == 118) {
                                    fN9 += f14;
                                }
                                f14 = fN9;
                                c1914w.e(f13, f14);
                                fD = f14;
                                iVar.z();
                                if (iVar.h()) {
                                    if (iVar.i()) {
                                        iIntValue2 = iVar.l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 90:
                        case 122:
                            c1914w.close();
                            f13 = f15;
                            fN = f13;
                            f14 = f16;
                            fD = f14;
                            iVar.z();
                            if (iVar.h()) {
                                if (iVar.i()) {
                                    iIntValue2 = iVar.l().intValue();
                                }
                                i10 = 109;
                            }
                            break;
                        default:
                            break;
                    }
                    return c1914w;
                }
            }
        }
        return c1914w;
    }

    private void v(Attributes attributes) throws p019b4.j {
        l("<line>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1908q c1908q = new p019b4.g.C1908q();
        c1908q.f26737a = this.f26903a;
        c1908q.f26738b = this.f26904b;
        D(c1908q, attributes);
        S(c1908q, attributes);
        W(c1908q, attributes);
        C(c1908q, attributes);
        H(c1908q, attributes);
        this.f26904b.j(c1908q);
    }

    static p019b4.e v0(String str) throws p019b4.j {
        b4.e.b bVar;
        i iVar = new i(str);
        iVar.A();
        String strR = iVar.r();
        if ("defer".equals(strR)) {
            iVar.A();
            strR = iVar.r();
        }
        b4.e.a aVarA = b.a(strR);
        iVar.A();
        if (iVar.h()) {
            bVar = null;
        } else {
            String strR2 = iVar.r();
            strR2.getClass();
            if (strR2.equals("meet")) {
                bVar = b4.e.b.meet;
            } else {
                if (!strR2.equals("slice")) {
                    throw new p019b4.j("Invalid preserveAspectRatio definition: " + str);
                }
                bVar = b4.e.b.slice;
            }
        }
        return new p019b4.e(aVarA, bVar);
    }

    private void w(Attributes attributes) throws p019b4.j {
        l("<linearGradient>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        b4.g.M m10 = new b4.g.M();
        m10.f26737a = this.f26903a;
        m10.f26738b = this.f26904b;
        D(m10, attributes);
        S(m10, attributes);
        F(m10, attributes);
        I(m10, attributes);
        this.f26904b.j(m10);
        this.f26904b = m10;
    }

    private static void w0(b4.g.P p10, String str) {
        p10.f26739o = v0(str);
    }

    private void x(Attributes attributes) throws p019b4.j {
        l("<marker>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1909r c1909r = new p019b4.g.C1909r();
        c1909r.f26737a = this.f26903a;
        c1909r.f26738b = this.f26904b;
        D(c1909r, attributes);
        S(c1909r, attributes);
        C(c1909r, attributes);
        Y(c1909r, attributes);
        J(c1909r, attributes);
        this.f26904b.j(c1909r);
        this.f26904b = c1909r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map x0(i iVar) {
        HashMap map = new HashMap();
        iVar.A();
        String strS = iVar.s('=');
        while (strS != null) {
            iVar.f('=');
            map.put(strS, iVar.q());
            iVar.A();
            strS = iVar.s('=');
        }
        return map;
    }

    private void y(Attributes attributes) throws p019b4.j {
        l("<mask>", new Object[0]);
        if (this.f26904b == null) {
            throw new p019b4.j("Invalid document. Root element must be <svg>");
        }
        p019b4.g.C1910s c1910s = new p019b4.g.C1910s();
        c1910s.f26737a = this.f26903a;
        c1910s.f26738b = this.f26904b;
        D(c1910s, attributes);
        S(c1910s, attributes);
        C(c1910s, attributes);
        K(c1910s, attributes);
        this.f26904b.j(c1910s);
        this.f26904b = c1910s;
    }

    private static b4.g.E.e y0(String str) {
        str.getClass();
        switch (str) {
            case "optimizeQuality":
                return b4.g.E.e.optimizeQuality;
            case "auto":
                return b4.g.E.e.auto;
            case "optimizeSpeed":
                return b4.g.E.e.optimizeSpeed;
            default:
                return null;
        }
    }

    private static Set z0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            String strR = iVar.r();
            if (strR.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strR.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            iVar.A();
        }
        return hashSet;
    }

    p019b4.g z(InputStream inputStream, boolean z10) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i10 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i10 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            L0(inputStream, z10);
            return this.f26903a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
    }

    private void l(String str, Object... objArr) {
    }
}
