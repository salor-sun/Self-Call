.class public final Lcom/facebook/react/views/text/t;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/text/t$a;,
        Lcom/facebook/react/views/text/t$b;,
        Lcom/facebook/react/views/text/t$c;
    }
.end annotation


# static fields
.field public static final a:Lcom/facebook/react/views/text/t;

.field private static final b:Ljava/lang/String;

.field private static final c:Ljava/lang/ThreadLocal;

.field private static final d:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/views/text/t;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/facebook/react/views/text/t;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    .line 7
    .line 8
    const-class v0, Lcom/facebook/react/views/text/t;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "getSimpleName(...)"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/facebook/react/views/text/t;->b:Ljava/lang/String;

    .line 20
    .line 21
    new-instance v0, Lcom/facebook/react/views/text/t$d;

    .line 22
    .line 23
    invoke-direct {v0}, Lcom/facebook/react/views/text/t$d;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/facebook/react/views/text/t;->c:Ljava/lang/ThreadLocal;

    .line 27
    .line 28
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lcom/facebook/react/views/text/t;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 34
    .line 35
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final B(Landroid/text/TextPaint;Lcom/facebook/react/views/text/r;Landroid/content/Context;)V
    .locals 5

    .line 1
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->e()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->e()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    int-to-float v0, v0

    .line 13
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->j()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->k()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->h()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_4

    .line 33
    .line 34
    :cond_1
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->j()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->k()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->h()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {p3}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    const-string v4, "getAssets(...)"

    .line 51
    .line 52
    invoke-static {p3, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-static {v4, v0, v2, v3, p3}, Lcom/facebook/react/views/text/p;->a(Landroid/graphics/Typeface;IILjava/lang/String;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->j()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eq v0, v1, :cond_4

    .line 68
    .line 69
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->j()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {p3}, Landroid/graphics/Typeface;->getStyle()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eq v0, v1, :cond_4

    .line 78
    .line 79
    invoke-virtual {p2}, Lcom/facebook/react/views/text/r;->j()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    invoke-virtual {p3}, Landroid/graphics/Typeface;->getStyle()I

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    not-int p3, p3

    .line 88
    and-int/2addr p2, p3

    .line 89
    and-int/lit8 p3, p2, 0x1

    .line 90
    .line 91
    if-eqz p3, :cond_2

    .line 92
    .line 93
    const/4 p3, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_2
    const/4 p3, 0x0

    .line 96
    :goto_0
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 97
    .line 98
    .line 99
    and-int/lit8 p2, p2, 0x2

    .line 100
    .line 101
    if-eqz p2, :cond_3

    .line 102
    .line 103
    const/high16 p2, -0x41800000    # -0.25f

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    const/4 p2, 0x0

    .line 107
    :goto_1
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setTextSkewX(F)V

    .line 108
    .line 109
    .line 110
    :cond_4
    return-void
.end method

.method public static final a(Landroid/text/Spannable;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;FIZIILandroid/text/Layout$Alignment;ILandroid/text/TextPaint;)V
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v13, p4

    move/from16 v14, p6

    move-object/from16 v12, p12

    const-string v0, "text"

    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "widthYogaMeasureMode"

    move-object/from16 v4, p2

    invoke-static {v4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "heightYogaMeasureMode"

    invoke-static {v13, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "alignment"

    move-object/from16 v8, p10

    invoke-static {v8, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "paint"

    invoke-static {v12, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    invoke-direct {v0, v1, v12}, Lcom/facebook/react/views/text/t;->s(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    move-result-object v2

    const/4 v10, 0x0

    const/4 v11, -0x1

    move/from16 v3, p1

    move/from16 v5, p7

    move/from16 v6, p8

    move/from16 v7, p9

    move/from16 v9, p11

    .line 2
    invoke-direct/range {v0 .. v12}, Lcom/facebook/react/views/text/t;->g(Landroid/text/Spannable;Landroid/text/BoringLayout$Metrics;FLcom/facebook/yoga/p;ZIILandroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;ILandroid/text/TextPaint;)Landroid/text/Layout;

    move-result-object v0

    .line 3
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-eqz v3, :cond_0

    sget-object v3, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    const/4 v4, 0x4

    invoke-virtual {v3, v4}, Lcom/facebook/react/uimanager/J;->c(I)F

    move-result v3

    goto :goto_0

    :cond_0
    move/from16 v3, p5

    :goto_0
    float-to-int v15, v3

    .line 4
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v3

    const/4 v4, 0x0

    const-class v5, LA6/d;

    invoke-interface {v1, v4, v3, v5}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [LA6/d;

    .line 5
    invoke-static {v3}, Lbb/c;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object v3

    move v6, v15

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LA6/d;

    .line 6
    invoke-virtual {v7}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    move-result v7

    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    move-result v6

    goto :goto_1

    :cond_1
    move v3, v6

    :goto_2
    if-le v3, v15, :cond_7

    const/4 v7, -0x1

    const/4 v8, 0x1

    if-eq v14, v7, :cond_2

    if-eqz v14, :cond_2

    .line 7
    invoke-virtual {v0}, Landroid/text/Layout;->getLineCount()I

    move-result v7

    if-gt v7, v14, :cond_4

    .line 8
    :cond_2
    sget-object v7, Lcom/facebook/yoga/p;->r:Lcom/facebook/yoga/p;

    if-eq v13, v7, :cond_3

    invoke-virtual {v0}, Landroid/text/Layout;->getHeight()I

    move-result v7

    int-to-float v7, v7

    cmpl-float v7, v7, p3

    if-gtz v7, :cond_4

    .line 9
    :cond_3
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    if-ne v7, v8, :cond_7

    invoke-virtual {v0, v4}, Landroid/text/Layout;->getLineWidth(I)F

    move-result v0

    cmpl-float v0, v0, p1

    if-lez v0, :cond_7

    .line 10
    :cond_4
    sget-object v0, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    invoke-virtual {v0, v8}, Lcom/facebook/react/uimanager/J;->c(I)F

    move-result v0

    float-to-int v0, v0

    invoke-static {v8, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    sub-int v0, v3, v0

    int-to-float v3, v0

    int-to-float v7, v6

    div-float/2addr v3, v7

    .line 11
    invoke-virtual {v12}, Landroid/graphics/Paint;->getTextSize()F

    move-result v7

    mul-float/2addr v7, v3

    float-to-int v7, v7

    invoke-static {v7, v15}, Ljava/lang/Math;->max(II)I

    move-result v7

    int-to-float v7, v7

    invoke-virtual {v12, v7}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 12
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    invoke-interface {v1, v4, v7, v5}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [LA6/d;

    .line 13
    invoke-static {v7}, Lbb/c;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object v7

    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_5

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LA6/d;

    .line 14
    new-instance v9, LA6/d;

    invoke-virtual {v8}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    move-result v10

    int-to-float v10, v10

    mul-float/2addr v10, v3

    float-to-int v10, v10

    invoke-static {v10, v15}, Ljava/lang/Math;->max(II)I

    move-result v10

    invoke-direct {v9, v10}, LA6/d;-><init>(I)V

    .line 15
    invoke-interface {v1, v8}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v10

    .line 16
    invoke-interface {v1, v8}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v11

    .line 17
    invoke-interface {v1, v8}, Landroid/text/Spanned;->getSpanFlags(Ljava/lang/Object;)I

    move-result v4

    .line 18
    invoke-interface {v1, v9, v10, v11, v4}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 19
    invoke-interface {v1, v8}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    const/4 v4, 0x0

    goto :goto_3

    :cond_5
    if-eqz v2, :cond_6

    .line 20
    sget-object v2, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    invoke-direct {v2, v1, v12}, Lcom/facebook/react/views/text/t;->s(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    move-result-object v2

    :cond_6
    move v3, v0

    .line 21
    sget-object v0, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    const/4 v10, 0x0

    const/4 v11, -0x1

    move-object/from16 v4, p2

    move/from16 v7, p9

    move-object/from16 v8, p10

    move/from16 v9, p11

    move/from16 v16, v3

    move-object/from16 v18, v5

    move/from16 v17, v6

    const/16 v19, 0x0

    move/from16 v3, p1

    move/from16 v5, p7

    move/from16 v6, p8

    invoke-direct/range {v0 .. v12}, Lcom/facebook/react/views/text/t;->g(Landroid/text/Spannable;Landroid/text/BoringLayout$Metrics;FLcom/facebook/yoga/p;ZIILandroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;ILandroid/text/TextPaint;)Landroid/text/Layout;

    move-result-object v0

    move-object/from16 v1, p0

    move-object/from16 v12, p12

    move/from16 v3, v16

    move/from16 v6, v17

    move-object/from16 v5, v18

    move/from16 v4, v19

    goto/16 :goto_2

    :cond_7
    return-void
.end method

.method private final b(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Landroid/text/SpannableStringBuilder;Ljava/util/List;)V
    .locals 19

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    invoke-interface/range {p2 .. p2}, Lcom/facebook/react/common/mapbuffer/a;->getCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v1, :cond_10

    .line 10
    .line 11
    move-object/from16 v4, p2

    .line 12
    .line 13
    invoke-interface {v4, v3}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    invoke-virtual/range {p3 .. p3}, Landroid/text/SpannableStringBuilder;->length()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    const/4 v7, 0x5

    .line 22
    invoke-interface {v5, v7}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    invoke-static {v7}, Lcom/facebook/react/views/text/r;->a(Lcom/facebook/react/common/mapbuffer/a;)Lcom/facebook/react/views/text/r;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    const-string v8, "fromMapBuffer(...)"

    .line 31
    .line 32
    invoke-static {v7, v8}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sget-object v8, Lcom/facebook/react/views/text/u;->q:Lcom/facebook/react/views/text/u$a;

    .line 36
    .line 37
    invoke-interface {v5, v2}, Lcom/facebook/react/common/mapbuffer/a;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    iget-object v10, v7, Lcom/facebook/react/views/text/r;->p:Lcom/facebook/react/views/text/u;

    .line 42
    .line 43
    invoke-virtual {v8, v9, v10}, Lcom/facebook/react/views/text/u$a;->a(Ljava/lang/String;Lcom/facebook/react/views/text/u;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    move-object/from16 v9, p3

    .line 48
    .line 49
    invoke-virtual {v9, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    const/4 v10, 0x1

    .line 57
    invoke-interface {v5, v10}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 58
    .line 59
    .line 60
    move-result v11

    .line 61
    const/4 v12, -0x1

    .line 62
    if-eqz v11, :cond_0

    .line 63
    .line 64
    invoke-interface {v5, v10}, Lcom/facebook/react/common/mapbuffer/a;->getInt(I)I

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    goto :goto_1

    .line 69
    :cond_0
    move v11, v12

    .line 70
    :goto_1
    const/4 v13, 0x2

    .line 71
    invoke-interface {v5, v13}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 72
    .line 73
    .line 74
    move-result v14

    .line 75
    if-eqz v14, :cond_2

    .line 76
    .line 77
    invoke-interface {v5, v13}, Lcom/facebook/react/common/mapbuffer/a;->getBoolean(I)Z

    .line 78
    .line 79
    .line 80
    move-result v13

    .line 81
    if-eqz v13, :cond_2

    .line 82
    .line 83
    const/4 v6, 0x3

    .line 84
    invoke-interface {v5, v6}, Lcom/facebook/react/common/mapbuffer/a;->getDouble(I)D

    .line 85
    .line 86
    .line 87
    move-result-wide v6

    .line 88
    invoke-static {v6, v7}, Lcom/facebook/react/uimanager/J;->j(D)F

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    const/4 v7, 0x4

    .line 93
    invoke-interface {v5, v7}, Lcom/facebook/react/common/mapbuffer/a;->getDouble(I)D

    .line 94
    .line 95
    .line 96
    move-result-wide v7

    .line 97
    invoke-static {v7, v8}, Lcom/facebook/react/uimanager/J;->j(D)F

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    new-instance v7, LA6/n;

    .line 102
    .line 103
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    sub-int/2addr v8, v10

    .line 108
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    new-instance v12, LA6/q;

    .line 113
    .line 114
    float-to-int v6, v6

    .line 115
    float-to-int v5, v5

    .line 116
    invoke-direct {v12, v11, v6, v5}, LA6/q;-><init>(III)V

    .line 117
    .line 118
    .line 119
    invoke-direct {v7, v8, v10, v12}, LA6/n;-><init>(IILA6/i;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    :cond_1
    move/from16 v18, v1

    .line 126
    .line 127
    goto/16 :goto_6

    .line 128
    .line 129
    :cond_2
    if-lt v8, v6, :cond_1

    .line 130
    .line 131
    iget-object v5, v7, Lcom/facebook/react/views/text/r;->y:Lcom/facebook/react/uimanager/L$e;

    .line 132
    .line 133
    if-eqz v5, :cond_3

    .line 134
    .line 135
    sget-object v10, Lcom/facebook/react/uimanager/L$e;->N:Lcom/facebook/react/uimanager/L$e;

    .line 136
    .line 137
    if-ne v5, v10, :cond_4

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_3
    iget-object v5, v7, Lcom/facebook/react/views/text/r;->x:Lcom/facebook/react/uimanager/L$d;

    .line 141
    .line 142
    sget-object v10, Lcom/facebook/react/uimanager/L$d;->u:Lcom/facebook/react/uimanager/L$d;

    .line 143
    .line 144
    if-ne v5, v10, :cond_4

    .line 145
    .line 146
    :goto_2
    new-instance v5, LA6/n;

    .line 147
    .line 148
    new-instance v10, LA6/f;

    .line 149
    .line 150
    invoke-direct {v10, v11}, LA6/f;-><init>(I)V

    .line 151
    .line 152
    .line 153
    invoke-direct {v5, v6, v8, v10}, LA6/n;-><init>(IILA6/i;)V

    .line 154
    .line 155
    .line 156
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    :cond_4
    iget-boolean v5, v7, Lcom/facebook/react/views/text/r;->b:Z

    .line 160
    .line 161
    if-eqz v5, :cond_5

    .line 162
    .line 163
    new-instance v5, LA6/n;

    .line 164
    .line 165
    new-instance v10, LA6/g;

    .line 166
    .line 167
    iget v13, v7, Lcom/facebook/react/views/text/r;->e:I

    .line 168
    .line 169
    invoke-direct {v10, v13}, LA6/g;-><init>(I)V

    .line 170
    .line 171
    .line 172
    invoke-direct {v5, v6, v8, v10}, LA6/n;-><init>(IILA6/i;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    :cond_5
    iget-boolean v5, v7, Lcom/facebook/react/views/text/r;->f:Z

    .line 179
    .line 180
    if-eqz v5, :cond_6

    .line 181
    .line 182
    new-instance v5, LA6/n;

    .line 183
    .line 184
    new-instance v10, LA6/e;

    .line 185
    .line 186
    iget v13, v7, Lcom/facebook/react/views/text/r;->g:I

    .line 187
    .line 188
    invoke-direct {v10, v13}, LA6/e;-><init>(I)V

    .line 189
    .line 190
    .line 191
    invoke-direct {v5, v6, v8, v10}, LA6/n;-><init>(IILA6/i;)V

    .line 192
    .line 193
    .line 194
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    :cond_6
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->p()F

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    if-nez v5, :cond_7

    .line 206
    .line 207
    new-instance v5, LA6/n;

    .line 208
    .line 209
    new-instance v10, LA6/h;

    .line 210
    .line 211
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->p()F

    .line 212
    .line 213
    .line 214
    move-result v13

    .line 215
    invoke-direct {v10, v13}, LA6/h;-><init>(F)V

    .line 216
    .line 217
    .line 218
    invoke-direct {v5, v6, v8, v10}, LA6/n;-><init>(IILA6/i;)V

    .line 219
    .line 220
    .line 221
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    :cond_7
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->o()F

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    if-nez v5, :cond_8

    .line 233
    .line 234
    new-instance v5, LA6/n;

    .line 235
    .line 236
    new-instance v10, LA6/a;

    .line 237
    .line 238
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->o()F

    .line 239
    .line 240
    .line 241
    move-result v13

    .line 242
    invoke-direct {v10, v13}, LA6/a;-><init>(F)V

    .line 243
    .line 244
    .line 245
    invoke-direct {v5, v6, v8, v10}, LA6/n;-><init>(IILA6/i;)V

    .line 246
    .line 247
    .line 248
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    :cond_8
    new-instance v5, LA6/n;

    .line 252
    .line 253
    new-instance v10, LA6/d;

    .line 254
    .line 255
    iget v13, v7, Lcom/facebook/react/views/text/r;->j:I

    .line 256
    .line 257
    invoke-direct {v10, v13}, LA6/d;-><init>(I)V

    .line 258
    .line 259
    .line 260
    invoke-direct {v5, v6, v8, v10}, LA6/n;-><init>(IILA6/i;)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    iget v5, v7, Lcom/facebook/react/views/text/r;->z:I

    .line 267
    .line 268
    if-ne v5, v12, :cond_a

    .line 269
    .line 270
    iget v5, v7, Lcom/facebook/react/views/text/r;->A:I

    .line 271
    .line 272
    if-ne v5, v12, :cond_a

    .line 273
    .line 274
    iget-object v5, v7, Lcom/facebook/react/views/text/r;->B:Ljava/lang/String;

    .line 275
    .line 276
    if-eqz v5, :cond_9

    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_9
    move/from16 v18, v1

    .line 280
    .line 281
    goto :goto_4

    .line 282
    :cond_a
    :goto_3
    new-instance v5, LA6/n;

    .line 283
    .line 284
    new-instance v12, LA6/c;

    .line 285
    .line 286
    iget v13, v7, Lcom/facebook/react/views/text/r;->z:I

    .line 287
    .line 288
    iget v14, v7, Lcom/facebook/react/views/text/r;->A:I

    .line 289
    .line 290
    iget-object v15, v7, Lcom/facebook/react/views/text/r;->C:Ljava/lang/String;

    .line 291
    .line 292
    iget-object v10, v7, Lcom/facebook/react/views/text/r;->B:Ljava/lang/String;

    .line 293
    .line 294
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    move/from16 v18, v1

    .line 299
    .line 300
    const-string v1, "getAssets(...)"

    .line 301
    .line 302
    invoke-static {v2, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    move-object/from16 v17, v2

    .line 306
    .line 307
    move-object/from16 v16, v10

    .line 308
    .line 309
    invoke-direct/range {v12 .. v17}, LA6/c;-><init>(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    .line 310
    .line 311
    .line 312
    invoke-direct {v5, v6, v8, v12}, LA6/n;-><init>(IILA6/i;)V

    .line 313
    .line 314
    .line 315
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    :goto_4
    iget-boolean v1, v7, Lcom/facebook/react/views/text/r;->u:Z

    .line 319
    .line 320
    if-eqz v1, :cond_b

    .line 321
    .line 322
    new-instance v1, LA6/n;

    .line 323
    .line 324
    new-instance v2, LA6/m;

    .line 325
    .line 326
    invoke-direct {v2}, LA6/m;-><init>()V

    .line 327
    .line 328
    .line 329
    invoke-direct {v1, v6, v8, v2}, LA6/n;-><init>(IILA6/i;)V

    .line 330
    .line 331
    .line 332
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    :cond_b
    iget-boolean v1, v7, Lcom/facebook/react/views/text/r;->v:Z

    .line 336
    .line 337
    if-eqz v1, :cond_c

    .line 338
    .line 339
    new-instance v1, LA6/n;

    .line 340
    .line 341
    new-instance v2, LA6/j;

    .line 342
    .line 343
    invoke-direct {v2}, LA6/j;-><init>()V

    .line 344
    .line 345
    .line 346
    invoke-direct {v1, v6, v8, v2}, LA6/n;-><init>(IILA6/i;)V

    .line 347
    .line 348
    .line 349
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    :cond_c
    iget v1, v7, Lcom/facebook/react/views/text/r;->q:F

    .line 353
    .line 354
    const/4 v2, 0x0

    .line 355
    cmpg-float v1, v1, v2

    .line 356
    .line 357
    if-nez v1, :cond_d

    .line 358
    .line 359
    iget v1, v7, Lcom/facebook/react/views/text/r;->r:F

    .line 360
    .line 361
    cmpg-float v1, v1, v2

    .line 362
    .line 363
    if-nez v1, :cond_d

    .line 364
    .line 365
    iget v1, v7, Lcom/facebook/react/views/text/r;->s:F

    .line 366
    .line 367
    cmpg-float v1, v1, v2

    .line 368
    .line 369
    if-nez v1, :cond_d

    .line 370
    .line 371
    goto :goto_5

    .line 372
    :cond_d
    iget v1, v7, Lcom/facebook/react/views/text/r;->t:I

    .line 373
    .line 374
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    if-eqz v1, :cond_e

    .line 379
    .line 380
    new-instance v1, LA6/n;

    .line 381
    .line 382
    new-instance v2, LA6/o;

    .line 383
    .line 384
    iget v5, v7, Lcom/facebook/react/views/text/r;->q:F

    .line 385
    .line 386
    iget v10, v7, Lcom/facebook/react/views/text/r;->r:F

    .line 387
    .line 388
    iget v12, v7, Lcom/facebook/react/views/text/r;->s:F

    .line 389
    .line 390
    iget v13, v7, Lcom/facebook/react/views/text/r;->t:I

    .line 391
    .line 392
    invoke-direct {v2, v5, v10, v12, v13}, LA6/o;-><init>(FFFI)V

    .line 393
    .line 394
    .line 395
    invoke-direct {v1, v6, v8, v2}, LA6/n;-><init>(IILA6/i;)V

    .line 396
    .line 397
    .line 398
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    :cond_e
    :goto_5
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->f()F

    .line 402
    .line 403
    .line 404
    move-result v1

    .line 405
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 406
    .line 407
    .line 408
    move-result v1

    .line 409
    if-nez v1, :cond_f

    .line 410
    .line 411
    new-instance v1, LA6/n;

    .line 412
    .line 413
    new-instance v2, LA6/b;

    .line 414
    .line 415
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->f()F

    .line 416
    .line 417
    .line 418
    move-result v5

    .line 419
    invoke-direct {v2, v5}, LA6/b;-><init>(F)V

    .line 420
    .line 421
    .line 422
    invoke-direct {v1, v6, v8, v2}, LA6/n;-><init>(IILA6/i;)V

    .line 423
    .line 424
    .line 425
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    :cond_f
    new-instance v1, LA6/n;

    .line 429
    .line 430
    new-instance v2, LA6/k;

    .line 431
    .line 432
    invoke-direct {v2, v11}, LA6/k;-><init>(I)V

    .line 433
    .line 434
    .line 435
    invoke-direct {v1, v6, v8, v2}, LA6/n;-><init>(IILA6/i;)V

    .line 436
    .line 437
    .line 438
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 442
    .line 443
    move/from16 v1, v18

    .line 444
    .line 445
    const/4 v2, 0x0

    .line 446
    goto/16 :goto_0

    .line 447
    .line 448
    :cond_10
    return-void
.end method

.method private final c(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;)Landroid/text/Spannable;
    .locals 20

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-interface/range {p2 .. p2}, Lcom/facebook/react/common/mapbuffer/a;->getCount()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-interface/range {p2 .. p2}, Lcom/facebook/react/common/mapbuffer/a;->getCount()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    move v4, v3

    .line 21
    :goto_0
    const/4 v5, -0x1

    .line 22
    if-ge v4, v2, :cond_4

    .line 23
    .line 24
    move-object/from16 v6, p2

    .line 25
    .line 26
    invoke-interface {v6, v4}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    const/4 v8, 0x5

    .line 31
    invoke-interface {v7, v8}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-static {v8}, Lcom/facebook/react/views/text/r;->a(Lcom/facebook/react/common/mapbuffer/a;)Lcom/facebook/react/views/text/r;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    const-string v8, "fromMapBuffer(...)"

    .line 40
    .line 41
    invoke-static {v10, v8}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget-object v8, Lcom/facebook/react/views/text/u;->q:Lcom/facebook/react/views/text/u$a;

    .line 45
    .line 46
    invoke-interface {v7, v3}, Lcom/facebook/react/common/mapbuffer/a;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    invoke-virtual {v10}, Lcom/facebook/react/views/text/r;->x()Lcom/facebook/react/views/text/u;

    .line 51
    .line 52
    .line 53
    move-result-object v11

    .line 54
    invoke-virtual {v8, v9, v11}, Lcom/facebook/react/views/text/u$a;->a(Ljava/lang/String;Lcom/facebook/react/views/text/u;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    new-instance v9, Lcom/facebook/react/views/text/t$b;

    .line 62
    .line 63
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v11

    .line 67
    const/4 v8, 0x1

    .line 68
    invoke-interface {v7, v8}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 69
    .line 70
    .line 71
    move-result v12

    .line 72
    if-eqz v12, :cond_0

    .line 73
    .line 74
    invoke-interface {v7, v8}, Lcom/facebook/react/common/mapbuffer/a;->getInt(I)I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    :cond_0
    move v12, v5

    .line 79
    const/4 v5, 0x2

    .line 80
    invoke-interface {v7, v5}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 81
    .line 82
    .line 83
    move-result v13

    .line 84
    if-eqz v13, :cond_1

    .line 85
    .line 86
    invoke-interface {v7, v5}, Lcom/facebook/react/common/mapbuffer/a;->getBoolean(I)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_1

    .line 91
    .line 92
    move v13, v8

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    move v13, v3

    .line 95
    :goto_1
    const/4 v5, 0x3

    .line 96
    invoke-interface {v7, v5}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    const-wide/high16 v14, 0x7ff8000000000000L    # Double.NaN

    .line 101
    .line 102
    if-eqz v8, :cond_2

    .line 103
    .line 104
    invoke-interface {v7, v5}, Lcom/facebook/react/common/mapbuffer/a;->getDouble(I)D

    .line 105
    .line 106
    .line 107
    move-result-wide v16

    .line 108
    goto :goto_2

    .line 109
    :cond_2
    move-wide/from16 v16, v14

    .line 110
    .line 111
    :goto_2
    const/4 v5, 0x4

    .line 112
    invoke-interface {v7, v5}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    if-eqz v8, :cond_3

    .line 117
    .line 118
    invoke-interface {v7, v5}, Lcom/facebook/react/common/mapbuffer/a;->getDouble(I)D

    .line 119
    .line 120
    .line 121
    move-result-wide v14

    .line 122
    :cond_3
    move-wide/from16 v18, v16

    .line 123
    .line 124
    move-wide/from16 v16, v14

    .line 125
    .line 126
    move-wide/from16 v14, v18

    .line 127
    .line 128
    invoke-direct/range {v9 .. v17}, Lcom/facebook/react/views/text/t$b;-><init>(Lcom/facebook/react/views/text/r;IIZDD)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    add-int/lit8 v4, v4, 0x1

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_4
    new-instance v2, Landroid/text/SpannableString;

    .line 138
    .line 139
    invoke-direct {v2, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const-string v1, "iterator(...)"

    .line 147
    .line 148
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_14

    .line 156
    .line 157
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    const-string v4, "next(...)"

    .line 162
    .line 163
    invoke-static {v1, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    check-cast v1, Lcom/facebook/react/views/text/t$b;

    .line 167
    .line 168
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->b()I

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    add-int/2addr v4, v3

    .line 173
    if-nez v3, :cond_5

    .line 174
    .line 175
    const/16 v6, 0x12

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_5
    const/16 v6, 0x22

    .line 179
    .line 180
    :goto_4
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->f()Z

    .line 181
    .line 182
    .line 183
    move-result v7

    .line 184
    if-eqz v7, :cond_6

    .line 185
    .line 186
    new-instance v7, LA6/q;

    .line 187
    .line 188
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->d()I

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->e()D

    .line 193
    .line 194
    .line 195
    move-result-wide v9

    .line 196
    invoke-static {v9, v10}, Lcom/facebook/react/uimanager/J;->j(D)F

    .line 197
    .line 198
    .line 199
    move-result v9

    .line 200
    float-to-int v9, v9

    .line 201
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->a()D

    .line 202
    .line 203
    .line 204
    move-result-wide v10

    .line 205
    invoke-static {v10, v11}, Lcom/facebook/react/uimanager/J;->j(D)F

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    float-to-int v1, v1

    .line 210
    invoke-direct {v7, v8, v9, v1}, LA6/q;-><init>(III)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_7

    .line 217
    .line 218
    :cond_6
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->q()Lcom/facebook/react/uimanager/L$e;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    if-eqz v7, :cond_7

    .line 227
    .line 228
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 229
    .line 230
    .line 231
    move-result-object v7

    .line 232
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->q()Lcom/facebook/react/uimanager/L$e;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    sget-object v8, Lcom/facebook/react/uimanager/L$e;->N:Lcom/facebook/react/uimanager/L$e;

    .line 237
    .line 238
    if-ne v7, v8, :cond_8

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_7
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 242
    .line 243
    .line 244
    move-result-object v7

    .line 245
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->b()Lcom/facebook/react/uimanager/L$d;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    sget-object v8, Lcom/facebook/react/uimanager/L$d;->u:Lcom/facebook/react/uimanager/L$d;

    .line 250
    .line 251
    if-ne v7, v8, :cond_8

    .line 252
    .line 253
    :goto_5
    new-instance v7, LA6/f;

    .line 254
    .line 255
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->d()I

    .line 256
    .line 257
    .line 258
    move-result v8

    .line 259
    invoke-direct {v7, v8}, LA6/f;-><init>(I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 263
    .line 264
    .line 265
    :cond_8
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->z()Z

    .line 270
    .line 271
    .line 272
    move-result v7

    .line 273
    if-eqz v7, :cond_9

    .line 274
    .line 275
    new-instance v7, LA6/g;

    .line 276
    .line 277
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 278
    .line 279
    .line 280
    move-result-object v8

    .line 281
    invoke-virtual {v8}, Lcom/facebook/react/views/text/r;->d()I

    .line 282
    .line 283
    .line 284
    move-result v8

    .line 285
    invoke-direct {v7, v8}, LA6/g;-><init>(I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 289
    .line 290
    .line 291
    :cond_9
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 292
    .line 293
    .line 294
    move-result-object v7

    .line 295
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->y()Z

    .line 296
    .line 297
    .line 298
    move-result v7

    .line 299
    if-eqz v7, :cond_a

    .line 300
    .line 301
    new-instance v7, LA6/e;

    .line 302
    .line 303
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    invoke-virtual {v8}, Lcom/facebook/react/views/text/r;->c()I

    .line 308
    .line 309
    .line 310
    move-result v8

    .line 311
    invoke-direct {v7, v8}, LA6/e;-><init>(I)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 315
    .line 316
    .line 317
    :cond_a
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 318
    .line 319
    .line 320
    move-result-object v7

    .line 321
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->p()F

    .line 322
    .line 323
    .line 324
    move-result v7

    .line 325
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 326
    .line 327
    .line 328
    move-result v7

    .line 329
    if-nez v7, :cond_b

    .line 330
    .line 331
    new-instance v7, LA6/h;

    .line 332
    .line 333
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 334
    .line 335
    .line 336
    move-result-object v8

    .line 337
    invoke-virtual {v8}, Lcom/facebook/react/views/text/r;->p()F

    .line 338
    .line 339
    .line 340
    move-result v8

    .line 341
    invoke-direct {v7, v8}, LA6/h;-><init>(F)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 345
    .line 346
    .line 347
    :cond_b
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 348
    .line 349
    .line 350
    move-result-object v7

    .line 351
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->o()F

    .line 352
    .line 353
    .line 354
    move-result v7

    .line 355
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 356
    .line 357
    .line 358
    move-result v7

    .line 359
    if-nez v7, :cond_c

    .line 360
    .line 361
    new-instance v7, LA6/a;

    .line 362
    .line 363
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 364
    .line 365
    .line 366
    move-result-object v8

    .line 367
    invoke-virtual {v8}, Lcom/facebook/react/views/text/r;->o()F

    .line 368
    .line 369
    .line 370
    move-result v8

    .line 371
    invoke-direct {v7, v8}, LA6/a;-><init>(F)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 375
    .line 376
    .line 377
    :cond_c
    new-instance v7, LA6/d;

    .line 378
    .line 379
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 380
    .line 381
    .line 382
    move-result-object v8

    .line 383
    iget v8, v8, Lcom/facebook/react/views/text/r;->j:I

    .line 384
    .line 385
    invoke-direct {v7, v8}, LA6/d;-><init>(I)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->j()I

    .line 396
    .line 397
    .line 398
    move-result v7

    .line 399
    if-ne v7, v5, :cond_d

    .line 400
    .line 401
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 402
    .line 403
    .line 404
    move-result-object v7

    .line 405
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->k()I

    .line 406
    .line 407
    .line 408
    move-result v7

    .line 409
    if-ne v7, v5, :cond_d

    .line 410
    .line 411
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 412
    .line 413
    .line 414
    move-result-object v7

    .line 415
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->h()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v7

    .line 419
    if-eqz v7, :cond_e

    .line 420
    .line 421
    :cond_d
    new-instance v8, LA6/c;

    .line 422
    .line 423
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 424
    .line 425
    .line 426
    move-result-object v7

    .line 427
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->j()I

    .line 428
    .line 429
    .line 430
    move-result v9

    .line 431
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 432
    .line 433
    .line 434
    move-result-object v7

    .line 435
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->k()I

    .line 436
    .line 437
    .line 438
    move-result v10

    .line 439
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 440
    .line 441
    .line 442
    move-result-object v7

    .line 443
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->i()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v11

    .line 447
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 448
    .line 449
    .line 450
    move-result-object v7

    .line 451
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->h()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v12

    .line 455
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 456
    .line 457
    .line 458
    move-result-object v13

    .line 459
    const-string v7, "getAssets(...)"

    .line 460
    .line 461
    invoke-static {v13, v7}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    invoke-direct/range {v8 .. v13}, LA6/c;-><init>(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v2, v8, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 468
    .line 469
    .line 470
    :cond_e
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 471
    .line 472
    .line 473
    move-result-object v7

    .line 474
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->B()Z

    .line 475
    .line 476
    .line 477
    move-result v7

    .line 478
    if-eqz v7, :cond_f

    .line 479
    .line 480
    new-instance v7, LA6/m;

    .line 481
    .line 482
    invoke-direct {v7}, LA6/m;-><init>()V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 486
    .line 487
    .line 488
    :cond_f
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 489
    .line 490
    .line 491
    move-result-object v7

    .line 492
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->A()Z

    .line 493
    .line 494
    .line 495
    move-result v7

    .line 496
    if-eqz v7, :cond_10

    .line 497
    .line 498
    new-instance v7, LA6/j;

    .line 499
    .line 500
    invoke-direct {v7}, LA6/j;-><init>()V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 504
    .line 505
    .line 506
    :cond_10
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 507
    .line 508
    .line 509
    move-result-object v7

    .line 510
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->u()F

    .line 511
    .line 512
    .line 513
    move-result v7

    .line 514
    const/4 v8, 0x0

    .line 515
    cmpg-float v7, v7, v8

    .line 516
    .line 517
    if-nez v7, :cond_11

    .line 518
    .line 519
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 520
    .line 521
    .line 522
    move-result-object v7

    .line 523
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->v()F

    .line 524
    .line 525
    .line 526
    move-result v7

    .line 527
    cmpg-float v7, v7, v8

    .line 528
    .line 529
    if-nez v7, :cond_11

    .line 530
    .line 531
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 532
    .line 533
    .line 534
    move-result-object v7

    .line 535
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->w()F

    .line 536
    .line 537
    .line 538
    move-result v7

    .line 539
    cmpg-float v7, v7, v8

    .line 540
    .line 541
    if-nez v7, :cond_11

    .line 542
    .line 543
    goto :goto_6

    .line 544
    :cond_11
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 545
    .line 546
    .line 547
    move-result-object v7

    .line 548
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->t()I

    .line 549
    .line 550
    .line 551
    move-result v7

    .line 552
    invoke-static {v7}, Landroid/graphics/Color;->alpha(I)I

    .line 553
    .line 554
    .line 555
    move-result v7

    .line 556
    if-eqz v7, :cond_12

    .line 557
    .line 558
    new-instance v7, LA6/o;

    .line 559
    .line 560
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 561
    .line 562
    .line 563
    move-result-object v8

    .line 564
    invoke-virtual {v8}, Lcom/facebook/react/views/text/r;->u()F

    .line 565
    .line 566
    .line 567
    move-result v8

    .line 568
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 569
    .line 570
    .line 571
    move-result-object v9

    .line 572
    invoke-virtual {v9}, Lcom/facebook/react/views/text/r;->v()F

    .line 573
    .line 574
    .line 575
    move-result v9

    .line 576
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 577
    .line 578
    .line 579
    move-result-object v10

    .line 580
    invoke-virtual {v10}, Lcom/facebook/react/views/text/r;->w()F

    .line 581
    .line 582
    .line 583
    move-result v10

    .line 584
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 585
    .line 586
    .line 587
    move-result-object v11

    .line 588
    invoke-virtual {v11}, Lcom/facebook/react/views/text/r;->t()I

    .line 589
    .line 590
    .line 591
    move-result v11

    .line 592
    invoke-direct {v7, v8, v9, v10, v11}, LA6/o;-><init>(FFFI)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 596
    .line 597
    .line 598
    :cond_12
    :goto_6
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 599
    .line 600
    .line 601
    move-result-object v7

    .line 602
    invoke-virtual {v7}, Lcom/facebook/react/views/text/r;->f()F

    .line 603
    .line 604
    .line 605
    move-result v7

    .line 606
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 607
    .line 608
    .line 609
    move-result v7

    .line 610
    if-nez v7, :cond_13

    .line 611
    .line 612
    new-instance v7, LA6/b;

    .line 613
    .line 614
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->c()Lcom/facebook/react/views/text/r;

    .line 615
    .line 616
    .line 617
    move-result-object v8

    .line 618
    invoke-virtual {v8}, Lcom/facebook/react/views/text/r;->f()F

    .line 619
    .line 620
    .line 621
    move-result v8

    .line 622
    invoke-direct {v7, v8}, LA6/b;-><init>(F)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 626
    .line 627
    .line 628
    :cond_13
    new-instance v7, LA6/k;

    .line 629
    .line 630
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$b;->d()I

    .line 631
    .line 632
    .line 633
    move-result v1

    .line 634
    invoke-direct {v7, v1}, LA6/k;-><init>(I)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v2, v7, v3, v4, v6}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 638
    .line 639
    .line 640
    :goto_7
    move v3, v4

    .line 641
    goto/16 :goto_3

    .line 642
    .line 643
    :cond_14
    return-object v2
.end method

.method private final d(Landroid/text/Layout;FLcom/facebook/yoga/p;I)F
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/yoga/p;->s:Lcom/facebook/yoga/p;

    .line 2
    .line 3
    if-eq p3, v0, :cond_1

    .line 4
    .line 5
    add-int/lit8 p4, p4, -0x1

    .line 6
    .line 7
    invoke-virtual {p1, p4}, Landroid/text/Layout;->getLineBottom(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    int-to-float p1, p1

    .line 12
    sget-object p4, Lcom/facebook/yoga/p;->t:Lcom/facebook/yoga/p;

    .line 13
    .line 14
    if-ne p3, p4, :cond_0

    .line 15
    .line 16
    cmpl-float p3, p1, p2

    .line 17
    .line 18
    if-lez p3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return p1

    .line 22
    :cond_1
    :goto_0
    return p2
.end method

.method private final e(Landroid/text/Layout;I)I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p2, v0, :cond_0

    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/text/Layout;->getLineCount()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/text/Layout;->getLineCount()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method private final f(Landroid/text/Layout;Landroid/text/Spanned;FLcom/facebook/yoga/p;I)F
    .locals 0

    .line 1
    sget-object p2, Lcom/facebook/yoga/p;->s:Lcom/facebook/yoga/p;

    .line 2
    .line 3
    if-ne p4, p2, :cond_0

    .line 4
    .line 5
    return p3

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/text/Layout;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    int-to-float p1, p1

    .line 11
    return p1
.end method

.method private final g(Landroid/text/Spannable;Landroid/text/BoringLayout$Metrics;FLcom/facebook/yoga/p;ZIILandroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;ILandroid/text/TextPaint;)Landroid/text/Layout;
    .locals 3

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    sget-object v0, Lcom/facebook/yoga/p;->r:Lcom/facebook/yoga/p;

    .line 4
    .line 5
    if-eq p4, v0, :cond_1

    .line 6
    .line 7
    iget v0, p2, Landroid/text/BoringLayout$Metrics;->width:I

    .line 8
    .line 9
    int-to-float v0, v0

    .line 10
    float-to-double v1, p3

    .line 11
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    double-to-float v1, v1

    .line 16
    cmpg-float v0, v0, v1

    .line 17
    .line 18
    if-gtz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p2, p5

    .line 22
    move-object p5, p8

    .line 23
    move-object p8, p12

    .line 24
    goto :goto_3

    .line 25
    :cond_1
    :goto_0
    sget-object p6, Lcom/facebook/yoga/p;->s:Lcom/facebook/yoga/p;

    .line 26
    .line 27
    if-ne p4, p6, :cond_2

    .line 28
    .line 29
    float-to-double p3, p3

    .line 30
    invoke-static {p3, p4}, Ljava/lang/Math;->floor(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide p3

    .line 34
    double-to-float p3, p3

    .line 35
    float-to-int p3, p3

    .line 36
    :goto_1
    move p6, p3

    .line 37
    move-object p7, p8

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    iget p3, p2, Landroid/text/BoringLayout$Metrics;->width:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :goto_2
    const/high16 p8, 0x3f800000    # 1.0f

    .line 43
    .line 44
    const/4 p9, 0x0

    .line 45
    move-object p4, p1

    .line 46
    move-object p10, p2

    .line 47
    move p11, p5

    .line 48
    move-object p5, p12

    .line 49
    invoke-static/range {p4 .. p11}, Landroid/text/BoringLayout;->make(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFLandroid/text/BoringLayout$Metrics;Z)Landroid/text/BoringLayout;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string p2, "make(...)"

    .line 54
    .line 55
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-object p1

    .line 59
    :goto_3
    invoke-static {p1, p8}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;Landroid/text/TextPaint;)F

    .line 60
    .line 61
    .line 62
    move-result p12

    .line 63
    float-to-double v0, p12

    .line 64
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    double-to-float p12, v0

    .line 69
    float-to-int p12, p12

    .line 70
    sget-object v0, Lcom/facebook/react/views/text/t$c;->b:[I

    .line 71
    .line 72
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 73
    .line 74
    .line 75
    move-result p4

    .line 76
    aget p4, v0, p4

    .line 77
    .line 78
    const/4 v0, 0x1

    .line 79
    if-eq p4, v0, :cond_4

    .line 80
    .line 81
    const/4 v1, 0x2

    .line 82
    if-eq p4, v1, :cond_3

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_3
    float-to-double p3, p3

    .line 86
    invoke-static {p3, p4}, Ljava/lang/Math;->floor(D)D

    .line 87
    .line 88
    .line 89
    move-result-wide p3

    .line 90
    double-to-float p3, p3

    .line 91
    float-to-int p3, p3

    .line 92
    invoke-static {p12, p3}, Ljava/lang/Math;->min(II)I

    .line 93
    .line 94
    .line 95
    move-result p12

    .line 96
    goto :goto_4

    .line 97
    :cond_4
    float-to-double p3, p3

    .line 98
    invoke-static {p3, p4}, Ljava/lang/Math;->floor(D)D

    .line 99
    .line 100
    .line 101
    move-result-wide p3

    .line 102
    double-to-float p3, p3

    .line 103
    float-to-int p12, p3

    .line 104
    :goto_4
    const/4 p3, 0x0

    .line 105
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 106
    .line 107
    .line 108
    move-result p4

    .line 109
    invoke-static {p1, p3, p4, p8, p12}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1, p5}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const/4 p3, 0x0

    .line 118
    const/high16 p4, 0x3f800000    # 1.0f

    .line 119
    .line 120
    invoke-virtual {p1, p3, p4}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1, p2}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1, p6}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1, p7}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const-string p2, "setHyphenationFrequency(...)"

    .line 137
    .line 138
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const/4 p2, -0x1

    .line 142
    if-eq p11, p2, :cond_5

    .line 143
    .line 144
    if-eqz p11, :cond_5

    .line 145
    .line 146
    invoke-virtual {p1, p10}, Landroid/text/StaticLayout$Builder;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)Landroid/text/StaticLayout$Builder;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p2, p11}, Landroid/text/StaticLayout$Builder;->setMaxLines(I)Landroid/text/StaticLayout$Builder;

    .line 151
    .line 152
    .line 153
    :cond_5
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 154
    .line 155
    const/16 p3, 0x1a

    .line 156
    .line 157
    if-lt p2, p3, :cond_6

    .line 158
    .line 159
    invoke-static {p1, p9}, Lz0/P;->a(Landroid/text/StaticLayout$Builder;I)Landroid/text/StaticLayout$Builder;

    .line 160
    .line 161
    .line 162
    :cond_6
    const/16 p3, 0x1c

    .line 163
    .line 164
    if-lt p2, p3, :cond_7

    .line 165
    .line 166
    invoke-static {p1, v0}, Lz0/S;->a(Landroid/text/StaticLayout$Builder;Z)Landroid/text/StaticLayout$Builder;

    .line 167
    .line 168
    .line 169
    :cond_7
    invoke-virtual {p1}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    const-string p2, "build(...)"

    .line 174
    .line 175
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    return-object p1
.end method

.method private final h(Landroid/text/Spannable;Landroid/text/TextPaint;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/common/mapbuffer/a;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;)Landroid/text/Layout;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    invoke-direct/range {p0 .. p2}, Lcom/facebook/react/views/text/t;->s(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/4 v4, 0x2

    .line 12
    invoke-interface {v2, v4}, Lcom/facebook/react/common/mapbuffer/a;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-static {v4}, Lcom/facebook/react/views/text/r;->s(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v13

    .line 20
    const/4 v4, 0x4

    .line 21
    invoke-interface {v2, v4}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, 0x1

    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    invoke-interface {v2, v4}, Lcom/facebook/react/common/mapbuffer/a;->getBoolean(I)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    move v12, v4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v12, v6

    .line 35
    :goto_0
    const/4 v4, 0x5

    .line 36
    invoke-interface {v2, v4}, Lcom/facebook/react/common/mapbuffer/a;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-static {v4}, Lcom/facebook/react/views/text/r;->l(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    const/4 v4, 0x3

    .line 45
    invoke-interface {v2, v4}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    const/4 v8, 0x0

    .line 50
    if-eqz v5, :cond_1

    .line 51
    .line 52
    invoke-interface {v2, v4}, Lcom/facebook/react/common/mapbuffer/a;->getBoolean(I)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move v4, v8

    .line 58
    :goto_1
    invoke-interface {v2, v8}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    invoke-interface {v2, v8}, Lcom/facebook/react/common/mapbuffer/a;->getInt(I)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    :goto_2
    move v11, v5

    .line 69
    goto :goto_3

    .line 70
    :cond_2
    const/4 v5, -0x1

    .line 71
    goto :goto_2

    .line 72
    :goto_3
    invoke-interface {v2, v6}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_3

    .line 77
    .line 78
    invoke-interface {v2, v6}, Lcom/facebook/react/common/mapbuffer/a;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-static {v5}, Lcom/facebook/react/views/text/r;->g(Ljava/lang/String;)Landroid/text/TextUtils$TruncateAt;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    :goto_4
    move-object/from16 v18, v5

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_3
    const/4 v5, 0x0

    .line 90
    goto :goto_4

    .line 91
    :goto_5
    invoke-direct {v0, v1}, Lcom/facebook/react/views/text/t;->o(Lcom/facebook/react/common/mapbuffer/a;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    move-object/from16 v6, p1

    .line 96
    .line 97
    invoke-direct {v0, v1, v6, v5}, Lcom/facebook/react/views/text/t;->n(Lcom/facebook/react/common/mapbuffer/a;Landroid/text/Spannable;Ljava/lang/String;)Landroid/text/Layout$Alignment;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    invoke-direct {v0, v5}, Lcom/facebook/react/views/text/t;->q(Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    if-eqz v4, :cond_5

    .line 106
    .line 107
    const/4 v1, 0x6

    .line 108
    invoke-interface {v2, v1}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-eqz v4, :cond_4

    .line 113
    .line 114
    invoke-interface {v2, v1}, Lcom/facebook/react/common/mapbuffer/a;->getDouble(I)D

    .line 115
    .line 116
    .line 117
    move-result-wide v1

    .line 118
    double-to-float v1, v1

    .line 119
    :goto_6
    move v10, v1

    .line 120
    move v14, v7

    .line 121
    goto :goto_7

    .line 122
    :cond_4
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :goto_7
    sget-object v7, Lcom/facebook/yoga/p;->s:Lcom/facebook/yoga/p;

    .line 126
    .line 127
    move-object/from16 v17, p2

    .line 128
    .line 129
    move-object v5, v6

    .line 130
    move-object v15, v8

    .line 131
    move/from16 v16, v9

    .line 132
    .line 133
    move/from16 v6, p5

    .line 134
    .line 135
    move/from16 v8, p7

    .line 136
    .line 137
    move-object/from16 v9, p8

    .line 138
    .line 139
    invoke-static/range {v5 .. v17}, Lcom/facebook/react/views/text/t;->a(Landroid/text/Spannable;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;FIZIILandroid/text/Layout$Alignment;ILandroid/text/TextPaint;)V

    .line 140
    .line 141
    .line 142
    move v7, v14

    .line 143
    move-object v8, v15

    .line 144
    move/from16 v9, v16

    .line 145
    .line 146
    :cond_5
    move-object/from16 v1, p1

    .line 147
    .line 148
    move-object/from16 v4, p6

    .line 149
    .line 150
    move-object v2, v3

    .line 151
    move v5, v12

    .line 152
    move v6, v13

    .line 153
    move-object/from16 v10, v18

    .line 154
    .line 155
    move-object/from16 v12, p2

    .line 156
    .line 157
    move/from16 v3, p5

    .line 158
    .line 159
    invoke-direct/range {v0 .. v12}, Lcom/facebook/react/views/text/t;->g(Landroid/text/Spannable;Landroid/text/BoringLayout$Metrics;FLcom/facebook/yoga/p;ZIILandroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;ILandroid/text/TextPaint;)Landroid/text/Layout;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    return-object v1
.end method

.method private final i(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/common/mapbuffer/a;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;Lcom/facebook/react/views/text/o;)Landroid/text/Layout;
    .locals 9

    .line 1
    move-object/from16 v0, p8

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/facebook/react/views/text/t;->m(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/views/text/o;)Landroid/text/Spannable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v0, 0x3

    .line 8
    invoke-interface {p2, v0}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const-class p1, LA6/l;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-interface {v1, v0, v0, p1}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, [LA6/l;

    .line 22
    .line 23
    aget-object p1, p1, v0

    .line 24
    .line 25
    invoke-virtual {p1}, LA6/l;->a()Landroid/text/TextPaint;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :goto_0
    move-object v0, p0

    .line 30
    move-object v2, p1

    .line 31
    move-object v3, p2

    .line 32
    move-object v4, p3

    .line 33
    move v5, p4

    .line 34
    move-object v6, p5

    .line 35
    move v7, p6

    .line 36
    move-object/from16 v8, p7

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const/4 v0, 0x4

    .line 40
    invoke-interface {p2, v0}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lcom/facebook/react/views/text/r;->a(Lcom/facebook/react/common/mapbuffer/a;)Lcom/facebook/react/views/text/r;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v2, "fromMapBuffer(...)"

    .line 49
    .line 50
    invoke-static {v0, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, v0, p1}, Lcom/facebook/react/views/text/t;->z(Lcom/facebook/react/views/text/r;Landroid/content/Context;)Landroid/text/TextPaint;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    goto :goto_0

    .line 58
    :goto_1
    invoke-direct/range {v0 .. v8}, Lcom/facebook/react/views/text/t;->h(Landroid/text/Spannable;Landroid/text/TextPaint;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/common/mapbuffer/a;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;)Landroid/text/Layout;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method

.method public static final j(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;Lcom/facebook/react/views/text/o;)Lcom/facebook/react/views/text/PreparedLayout;
    .locals 9

    .line 1
    const-string v1, "context"

    .line 2
    .line 3
    invoke-static {p0, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "attributedString"

    .line 7
    .line 8
    invoke-static {p1, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "paragraphAttributes"

    .line 12
    .line 13
    invoke-static {p2, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "widthYogaMeasureMode"

    .line 17
    .line 18
    invoke-static {p4, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v1, "heightYogaMeasureMode"

    .line 22
    .line 23
    invoke-static {p6, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v1, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    .line 27
    .line 28
    move-object/from16 v4, p7

    .line 29
    .line 30
    invoke-virtual {v1, p0, p1, v4}, Lcom/facebook/react/views/text/t;->m(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/views/text/o;)Landroid/text/Spannable;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const/4 v5, 0x4

    .line 35
    invoke-virtual {p1, v5}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->E(I)Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-static {v5}, Lcom/facebook/react/views/text/r;->a(Lcom/facebook/react/common/mapbuffer/a;)Lcom/facebook/react/views/text/r;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    const-string v7, "fromMapBuffer(...)"

    .line 44
    .line 45
    invoke-static {v5, v7}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {v1, v5, p0}, Lcom/facebook/react/views/text/t;->x(Lcom/facebook/react/views/text/r;Landroid/content/Context;)Landroid/text/TextPaint;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v3, p1

    .line 53
    move v5, p3

    .line 54
    move-object v6, p4

    .line 55
    move v7, p5

    .line 56
    move-object v8, p6

    .line 57
    move-object v2, v0

    .line 58
    move-object v0, v1

    .line 59
    move-object v1, v4

    .line 60
    move-object v4, p2

    .line 61
    invoke-direct/range {v0 .. v8}, Lcom/facebook/react/views/text/t;->h(Landroid/text/Spannable;Landroid/text/TextPaint;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/common/mapbuffer/a;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;)Landroid/text/Layout;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const/4 v3, 0x0

    .line 66
    invoke-virtual {p2, v3}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->e(I)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_0

    .line 71
    .line 72
    invoke-virtual {p2, v3}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->getInt(I)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    :goto_0
    move-object v2, p2

    .line 77
    move-object v4, p6

    .line 78
    move v5, v3

    .line 79
    move v3, p5

    .line 80
    goto :goto_1

    .line 81
    :cond_0
    const/4 v3, -0x1

    .line 82
    goto :goto_0

    .line 83
    :goto_1
    invoke-direct/range {v0 .. v5}, Lcom/facebook/react/views/text/t;->r(Landroid/text/Layout;Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;FLcom/facebook/yoga/p;I)F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    move v3, v5

    .line 88
    new-instance v2, Lcom/facebook/react/views/text/PreparedLayout;

    .line 89
    .line 90
    invoke-direct {v2, v1, v3, v0}, Lcom/facebook/react/views/text/PreparedLayout;-><init>(Landroid/text/Layout;IF)V

    .line 91
    .line 92
    .line 93
    return-object v2
.end method

.method private final k(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/views/text/o;)Landroid/text/Spannable;
    .locals 3

    .line 1
    invoke-static {}, LQ5/b;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-interface {p2, v1}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/views/text/t;->c(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;)Landroid/text/Spannable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    invoke-interface {p3, p1}, Lcom/facebook/react/views/text/o;->onPostProcessSpannable(Landroid/text/Spannable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object p1

    .line 22
    :cond_1
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 23
    .line 24
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v2, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-interface {p2, v1}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-direct {p0, p1, p2, v0, v2}, Lcom/facebook/react/views/text/t;->b(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Landroid/text/SpannableStringBuilder;Ljava/util/List;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    const/4 p2, 0x0

    .line 44
    :goto_0
    if-ge p2, p1, :cond_2

    .line 45
    .line 46
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    sub-int/2addr v1, p2

    .line 51
    add-int/lit8 v1, v1, -0x1

    .line 52
    .line 53
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, LA6/n;

    .line 58
    .line 59
    invoke-virtual {v1, v0, p2}, LA6/n;->a(Landroid/text/SpannableStringBuilder;I)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 p2, p2, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    if-eqz p3, :cond_3

    .line 66
    .line 67
    invoke-interface {p3, v0}, Lcom/facebook/react/views/text/o;->onPostProcessSpannable(Landroid/text/Spannable;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-object v0
.end method

.method private final n(Lcom/facebook/react/common/mapbuffer/a;Landroid/text/Spannable;Ljava/lang/String;)Landroid/text/Layout$Alignment;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/text/t;->t(Lcom/facebook/react/common/mapbuffer/a;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sget-object v0, Landroid/text/TextDirectionHeuristics;->FIRSTSTRONG_LTR:Landroid/text/TextDirectionHeuristic;

    .line 6
    .line 7
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-interface {v0, p2, v2, v1}, Landroid/text/TextDirectionHeuristic;->isRtl(Ljava/lang/CharSequence;II)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eq p1, p2, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    :cond_0
    if-eqz v2, :cond_1

    .line 20
    .line 21
    sget-object p1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    sget-object p1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 25
    .line 26
    :goto_0
    if-nez p3, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    const-string p2, "center"

    .line 30
    .line 31
    invoke-static {p3, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    sget-object p1, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 38
    .line 39
    return-object p1

    .line 40
    :cond_3
    const-string p2, "right"

    .line 41
    .line 42
    invoke-static {p3, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_5

    .line 47
    .line 48
    if-eqz v2, :cond_4

    .line 49
    .line 50
    sget-object p1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_4
    sget-object p1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 54
    .line 55
    :cond_5
    :goto_1
    return-object p1
.end method

.method private final o(Lcom/facebook/react/common/mapbuffer/a;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-object v2

    .line 10
    :cond_0
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Lcom/facebook/react/common/mapbuffer/a;->getCount()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x5

    .line 26
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/16 v0, 0xc

    .line 31
    .line 32
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_1
    return-object v2
.end method

.method public static final p(Lcom/facebook/react/common/mapbuffer/a;Landroid/text/Spannable;)I
    .locals 4

    .line 1
    const-string v0, "attributedString"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "spanned"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/facebook/react/views/text/t;->o(Lcom/facebook/react/common/mapbuffer/a;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, p0, p1, v1}, Lcom/facebook/react/views/text/t;->n(Lcom/facebook/react/common/mapbuffer/a;Landroid/text/Spannable;Ljava/lang/String;)Landroid/text/Layout$Alignment;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget-object v0, Landroid/text/TextDirectionHeuristics;->FIRSTSTRONG_LTR:Landroid/text/TextDirectionHeuristic;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-interface {v0, p1, v1, v2}, Landroid/text/TextDirectionHeuristic;->isRtl(Ljava/lang/CharSequence;II)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    sget-object v0, Lcom/facebook/react/views/text/t$c;->a:[I

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    aget p0, v0, p0

    .line 39
    .line 40
    const/4 v0, 0x5

    .line 41
    const/4 v1, 0x3

    .line 42
    const/4 v2, 0x1

    .line 43
    if-eq p0, v2, :cond_3

    .line 44
    .line 45
    const/4 v3, 0x2

    .line 46
    if-eq p0, v3, :cond_1

    .line 47
    .line 48
    if-ne p0, v1, :cond_0

    .line 49
    .line 50
    return v2

    .line 51
    :cond_0
    new-instance p0, LMa/n;

    .line 52
    .line 53
    invoke-direct {p0}, LMa/n;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_1
    if-eqz p1, :cond_2

    .line 58
    .line 59
    return v1

    .line 60
    :cond_2
    return v0

    .line 61
    :cond_3
    if-eqz p1, :cond_4

    .line 62
    .line 63
    return v0

    .line 64
    :cond_4
    return v1
.end method

.method private final q(Ljava/lang/String;)I
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :cond_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const-string v0, "justified"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method private final r(Landroid/text/Layout;Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;FLcom/facebook/yoga/p;I)F
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->e(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p2, 0x0

    .line 15
    :goto_0
    const/4 v0, 0x0

    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    return v0

    .line 19
    :cond_1
    invoke-virtual {p1}, Landroid/text/Layout;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-direct {p0, p1, p5}, Lcom/facebook/react/views/text/t;->e(Landroid/text/Layout;I)I

    .line 24
    .line 25
    .line 26
    move-result p5

    .line 27
    invoke-direct {p0, p1, p3, p4, p5}, Lcom/facebook/react/views/text/t;->d(Landroid/text/Layout;FLcom/facebook/yoga/p;I)F

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    int-to-float p3, v1

    .line 32
    cmpl-float p4, p3, p1

    .line 33
    .line 34
    if-lez p4, :cond_2

    .line 35
    .line 36
    return v0

    .line 37
    :cond_2
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    sparse-switch p4, :sswitch_data_0

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :sswitch_0
    const-string p1, "auto"

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_3

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :sswitch_1
    const-string p1, "top"

    .line 55
    .line 56
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    return v0

    .line 64
    :sswitch_2
    const-string p4, "center"

    .line 65
    .line 66
    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p4

    .line 70
    if-nez p4, :cond_4

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    sub-float/2addr p1, p3

    .line 74
    const/high16 p2, 0x40000000    # 2.0f

    .line 75
    .line 76
    div-float/2addr p1, p2

    .line 77
    return p1

    .line 78
    :sswitch_3
    const-string p4, "bottom"

    .line 79
    .line 80
    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p4

    .line 84
    if-nez p4, :cond_5

    .line 85
    .line 86
    :goto_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string p3, "Invalid textAlignVertical: "

    .line 92
    .line 93
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const-string p2, "ReactNative"

    .line 104
    .line 105
    invoke-static {p2, p1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    return v0

    .line 109
    :cond_5
    sub-float/2addr p1, p3

    .line 110
    return p1

    .line 111
    :sswitch_data_0
    .sparse-switch
        -0x527265d5 -> :sswitch_3
        -0x514d33ab -> :sswitch_2
        0x1c155 -> :sswitch_1
        0x2dddaf -> :sswitch_0
    .end sparse-switch
.end method

.method private final s(Landroid/text/Spannable;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p2}, Landroid/text/BoringLayout;->isBoring(Ljava/lang/CharSequence;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object v0, Landroid/text/TextDirectionHeuristics;->FIRSTSTRONG_LTR:Landroid/text/TextDirectionHeuristic;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {p1, p2, v0, v1, v2}, Lz0/b;->a(Ljava/lang/CharSequence;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;ZLandroid/text/BoringLayout$Metrics;)Landroid/text/BoringLayout$Metrics;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public static final u(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/common/mapbuffer/a;FFLcom/facebook/react/views/text/o;)Lcom/facebook/react/bridge/WritableArray;
    .locals 10

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "attributedString"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "paragraphAttributes"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    .line 17
    .line 18
    sget-object v6, Lcom/facebook/yoga/p;->s:Lcom/facebook/yoga/p;

    .line 19
    .line 20
    move-object v8, v6

    .line 21
    move-object v2, p0

    .line 22
    move-object v3, p1

    .line 23
    move-object v4, p2

    .line 24
    move v5, p3

    .line 25
    move v7, p4

    .line 26
    move-object v9, p5

    .line 27
    invoke-direct/range {v1 .. v9}, Lcom/facebook/react/views/text/t;->i(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/common/mapbuffer/a;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;Lcom/facebook/react/views/text/o;)Landroid/text/Layout;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string p2, "getText(...)"

    .line 36
    .line 37
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p1, p0, v2}, Lcom/facebook/react/views/text/b;->a(Ljava/lang/CharSequence;Landroid/text/Layout;Landroid/content/Context;)Lcom/facebook/react/bridge/WritableArray;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static final v(Lcom/facebook/react/views/text/PreparedLayout;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;)[F
    .locals 9

    .line 1
    const-string v0, "preparedLayout"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "widthYogaMeasureMode"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "heightYogaMeasureMode"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/facebook/react/views/text/PreparedLayout;->a()Landroid/text/Layout;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "null cannot be cast to non-null type android.text.Spanned"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    move-object v3, v0

    .line 30
    check-cast v3, Landroid/text/Spanned;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/facebook/react/views/text/PreparedLayout;->b()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    sget-object v1, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    .line 37
    .line 38
    invoke-direct {v1, v2, v0}, Lcom/facebook/react/views/text/t;->e(Landroid/text/Layout;I)I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    move v4, p1

    .line 43
    move v6, v5

    .line 44
    move-object v5, p2

    .line 45
    invoke-direct/range {v1 .. v6}, Lcom/facebook/react/views/text/t;->f(Landroid/text/Layout;Landroid/text/Spanned;FLcom/facebook/yoga/p;I)F

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    move v5, v6

    .line 50
    invoke-direct {v1, v2, p3, p4, v5}, Lcom/facebook/react/views/text/t;->d(Landroid/text/Layout;FLcom/facebook/yoga/p;I)F

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    new-instance p2, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    sget-object p3, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 60
    .line 61
    invoke-virtual {p3, v4}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 62
    .line 63
    .line 64
    move-result p4

    .line 65
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3, p1}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    new-instance v8, Lcom/facebook/react/views/text/t$a;

    .line 84
    .line 85
    invoke-direct {v8}, Lcom/facebook/react/views/text/t$a;-><init>()V

    .line 86
    .line 87
    .line 88
    const/4 p1, 0x0

    .line 89
    move v6, p1

    .line 90
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    if-ge v6, p3, :cond_1

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/facebook/react/views/text/PreparedLayout;->c()F

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    invoke-direct/range {v1 .. v8}, Lcom/facebook/react/views/text/t;->y(Landroid/text/Layout;Landroid/text/Spanned;FIIFLcom/facebook/react/views/text/t$a;)I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-virtual {v8}, Lcom/facebook/react/views/text/t$a;->d()Z

    .line 105
    .line 106
    .line 107
    move-result p3

    .line 108
    if-eqz p3, :cond_0

    .line 109
    .line 110
    sget-object p3, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 111
    .line 112
    invoke-virtual {v8}, Lcom/facebook/react/views/text/t$a;->c()F

    .line 113
    .line 114
    .line 115
    move-result p4

    .line 116
    invoke-virtual {p3, p4}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 117
    .line 118
    .line 119
    move-result p4

    .line 120
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 121
    .line 122
    .line 123
    move-result-object p4

    .line 124
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    invoke-virtual {v8}, Lcom/facebook/react/views/text/t$a;->b()F

    .line 128
    .line 129
    .line 130
    move-result p4

    .line 131
    invoke-virtual {p3, p4}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 132
    .line 133
    .line 134
    move-result p4

    .line 135
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 136
    .line 137
    .line 138
    move-result-object p4

    .line 139
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-virtual {v8}, Lcom/facebook/react/views/text/t$a;->e()F

    .line 143
    .line 144
    .line 145
    move-result p4

    .line 146
    invoke-virtual {p3, p4}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 147
    .line 148
    .line 149
    move-result p4

    .line 150
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 151
    .line 152
    .line 153
    move-result-object p4

    .line 154
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    invoke-virtual {v8}, Lcom/facebook/react/views/text/t$a;->a()F

    .line 158
    .line 159
    .line 160
    move-result p4

    .line 161
    invoke-virtual {p3, p4}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 162
    .line 163
    .line 164
    move-result p3

    .line 165
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_1
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    new-array p0, p0, [F

    .line 178
    .line 179
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 180
    .line 181
    .line 182
    move-result p3

    .line 183
    :goto_1
    if-ge p1, p3, :cond_2

    .line 184
    .line 185
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p4

    .line 189
    const-string v0, "get(...)"

    .line 190
    .line 191
    invoke-static {p4, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    check-cast p4, Ljava/lang/Number;

    .line 195
    .line 196
    invoke-virtual {p4}, Ljava/lang/Number;->floatValue()F

    .line 197
    .line 198
    .line 199
    move-result p4

    .line 200
    aput p4, p0, p1

    .line 201
    .line 202
    add-int/lit8 p1, p1, 0x1

    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_2
    return-object p0
.end method

.method public static final w(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/common/mapbuffer/a;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;Lcom/facebook/react/views/text/o;[F)J
    .locals 9

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "attributedString"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "paragraphAttributes"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "widthYogaMeasureMode"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "heightYogaMeasureMode"

    .line 22
    .line 23
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    .line 27
    .line 28
    move-object v1, p0

    .line 29
    move-object v2, p1

    .line 30
    move-object v3, p2

    .line 31
    move v4, p3

    .line 32
    move-object v5, p4

    .line 33
    move v6, p5

    .line 34
    move-object v7, p6

    .line 35
    move-object/from16 v8, p7

    .line 36
    .line 37
    invoke-direct/range {v0 .. v8}, Lcom/facebook/react/views/text/t;->i(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/common/mapbuffer/a;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;Lcom/facebook/react/views/text/o;)Landroid/text/Layout;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 p0, 0x0

    .line 42
    invoke-interface {p2, p0}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    invoke-interface {p2, p0}, Lcom/facebook/react/common/mapbuffer/a;->getInt(I)I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 p2, -0x1

    .line 54
    :goto_0
    invoke-virtual {p1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    const-string v2, "null cannot be cast to non-null type android.text.Spanned"

    .line 59
    .line 60
    invoke-static {v1, v2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    move-object v3, v1

    .line 64
    check-cast v3, Landroid/text/Spanned;

    .line 65
    .line 66
    invoke-direct {v0, p1, p2}, Lcom/facebook/react/views/text/t;->e(Landroid/text/Layout;I)I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    move-object v2, p1

    .line 71
    move v4, p3

    .line 72
    move-object v5, p4

    .line 73
    move-object v1, v0

    .line 74
    invoke-direct/range {v1 .. v6}, Lcom/facebook/react/views/text/t;->f(Landroid/text/Layout;Landroid/text/Spanned;FLcom/facebook/yoga/p;I)F

    .line 75
    .line 76
    .line 77
    move-result p3

    .line 78
    move-object p2, v3

    .line 79
    move p4, v6

    .line 80
    invoke-direct {v0, p1, p5, p6, p4}, Lcom/facebook/react/views/text/t;->d(Landroid/text/Layout;FLcom/facebook/yoga/p;I)F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz p8, :cond_2

    .line 85
    .line 86
    new-instance v1, Lcom/facebook/react/views/text/t$a;

    .line 87
    .line 88
    invoke-direct {v1}, Lcom/facebook/react/views/text/t$a;-><init>()V

    .line 89
    .line 90
    .line 91
    move v2, p0

    .line 92
    :cond_1
    :goto_1
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-ge p0, v3, :cond_2

    .line 97
    .line 98
    sget-object v3, Lcom/facebook/react/views/text/t;->a:Lcom/facebook/react/views/text/t;

    .line 99
    .line 100
    const/4 v4, 0x0

    .line 101
    move p5, p0

    .line 102
    move-object/from16 p7, v1

    .line 103
    .line 104
    move-object p0, v3

    .line 105
    move p6, v4

    .line 106
    invoke-direct/range {p0 .. p7}, Lcom/facebook/react/views/text/t;->y(Landroid/text/Layout;Landroid/text/Spanned;FIIFLcom/facebook/react/views/text/t$a;)I

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$a;->d()Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_1

    .line 115
    .line 116
    sget-object v3, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 117
    .line 118
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$a;->c()F

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    invoke-virtual {v3, v4}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    aput v4, p8, v2

    .line 127
    .line 128
    add-int/lit8 v4, v2, 0x1

    .line 129
    .line 130
    invoke-virtual {v1}, Lcom/facebook/react/views/text/t$a;->b()F

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    invoke-virtual {v3, v5}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    aput v3, p8, v4

    .line 139
    .line 140
    add-int/lit8 v2, v2, 0x2

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    sget-object p0, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 144
    .line 145
    invoke-virtual {p0, p3}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    invoke-static {p1, p0}, Lcom/facebook/yoga/q;->a(FF)J

    .line 154
    .line 155
    .line 156
    move-result-wide p0

    .line 157
    return-wide p0
.end method

.method private final x(Lcom/facebook/react/views/text/r;Landroid/content/Context;)Landroid/text/TextPaint;
    .locals 2

    .line 1
    new-instance v0, Landroid/text/TextPaint;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0, p1, p2}, Lcom/facebook/react/views/text/t;->B(Landroid/text/TextPaint;Lcom/facebook/react/views/text/r;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method private final y(Landroid/text/Layout;Landroid/text/Spanned;FIIFLcom/facebook/react/views/text/t$a;)I
    .locals 13

    .line 1
    move/from16 v1, p5

    .line 2
    .line 3
    move-object/from16 v2, p7

    .line 4
    .line 5
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    const-class v4, LA6/q;

    .line 10
    .line 11
    invoke-interface {p2, v1, v3, v4}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-interface {p2, v1, v3, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, [LA6/q;

    .line 20
    .line 21
    array-length v4, v1

    .line 22
    const/4 v5, 0x0

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2, v5}, Lcom/facebook/react/views/text/t$a;->i(Z)V

    .line 26
    .line 27
    .line 28
    return v3

    .line 29
    :cond_0
    array-length v4, v1

    .line 30
    const/4 v6, 0x1

    .line 31
    if-ne v4, v6, :cond_1

    .line 32
    .line 33
    move v4, v6

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move v4, v5

    .line 36
    :goto_0
    invoke-static {v4}, LA5/a;->a(Z)V

    .line 37
    .line 38
    .line 39
    aget-object v1, v1, v5

    .line 40
    .line 41
    invoke-interface {p2, v1}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-virtual {p1, v4}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    if-lez v8, :cond_2

    .line 54
    .line 55
    move v9, v6

    .line 56
    :goto_1
    move/from16 v8, p4

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    move v9, v5

    .line 60
    goto :goto_1

    .line 61
    :goto_2
    if-gt v7, v8, :cond_b

    .line 62
    .line 63
    if-eqz v9, :cond_3

    .line 64
    .line 65
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getLineStart(I)I

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    add-int/2addr v8, v9

    .line 74
    if-lt v4, v8, :cond_3

    .line 75
    .line 76
    goto/16 :goto_7

    .line 77
    .line 78
    :cond_3
    invoke-virtual {v1}, LA6/q;->c()I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    int-to-float v8, v8

    .line 83
    invoke-virtual {v1}, LA6/q;->a()I

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    int-to-float v9, v9

    .line 88
    invoke-virtual {p1, v4}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 89
    .line 90
    .line 91
    move-result v10

    .line 92
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    const/4 v12, -0x1

    .line 97
    if-ne v11, v12, :cond_4

    .line 98
    .line 99
    move v5, v6

    .line 100
    :cond_4
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 101
    .line 102
    .line 103
    move-result v11

    .line 104
    sub-int/2addr v11, v6

    .line 105
    if-ne v4, v11, :cond_7

    .line 106
    .line 107
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-lez v4, :cond_5

    .line 112
    .line 113
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getLineEnd(I)I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    sub-int/2addr v4, v6

    .line 118
    invoke-interface {p2, v4}, Ljava/lang/CharSequence;->charAt(I)C

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    const/16 v4, 0xa

    .line 123
    .line 124
    if-ne v0, v4, :cond_5

    .line 125
    .line 126
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getLineMax(I)F

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    goto :goto_3

    .line 131
    :cond_5
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getLineWidth(I)F

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    :goto_3
    if-eqz v5, :cond_6

    .line 136
    .line 137
    sub-float v0, p3, v0

    .line 138
    .line 139
    goto :goto_6

    .line 140
    :cond_6
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getLineRight(I)F

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    goto :goto_5

    .line 145
    :cond_7
    if-ne v5, v10, :cond_8

    .line 146
    .line 147
    invoke-virtual {p1, v4}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    goto :goto_4

    .line 152
    :cond_8
    invoke-virtual {p1, v4}, Landroid/text/Layout;->getSecondaryHorizontal(I)F

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    :goto_4
    if-eqz v5, :cond_9

    .line 157
    .line 158
    if-nez v10, :cond_9

    .line 159
    .line 160
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getLineRight(I)F

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    sub-float/2addr v4, v0

    .line 165
    sub-float v0, p3, v4

    .line 166
    .line 167
    :cond_9
    if-eqz v10, :cond_a

    .line 168
    .line 169
    :goto_5
    sub-float/2addr v0, v8

    .line 170
    :cond_a
    :goto_6
    invoke-virtual {p1, v7}, Landroid/text/Layout;->getLineBaseline(I)I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    int-to-float p1, p1

    .line 175
    sub-float/2addr p1, v9

    .line 176
    invoke-virtual {v2, p1}, Lcom/facebook/react/views/text/t$a;->h(F)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2, v0}, Lcom/facebook/react/views/text/t$a;->g(F)V

    .line 180
    .line 181
    .line 182
    goto :goto_8

    .line 183
    :cond_b
    :goto_7
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 184
    .line 185
    invoke-virtual {v2, p1}, Lcom/facebook/react/views/text/t$a;->h(F)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2, p1}, Lcom/facebook/react/views/text/t$a;->g(F)V

    .line 189
    .line 190
    .line 191
    :goto_8
    invoke-virtual {v2}, Lcom/facebook/react/views/text/t$a;->c()F

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    add-float p1, p1, p6

    .line 196
    .line 197
    invoke-virtual {v2, p1}, Lcom/facebook/react/views/text/t$a;->h(F)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v6}, Lcom/facebook/react/views/text/t$a;->i(Z)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v1}, LA6/q;->c()I

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    int-to-float p1, p1

    .line 208
    invoke-virtual {v2, p1}, Lcom/facebook/react/views/text/t$a;->j(F)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1}, LA6/q;->a()I

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    int-to-float p1, p1

    .line 216
    invoke-virtual {v2, p1}, Lcom/facebook/react/views/text/t$a;->f(F)V

    .line 217
    .line 218
    .line 219
    return v3
.end method

.method private final z(Lcom/facebook/react/views/text/r;Landroid/content/Context;)Landroid/text/TextPaint;
    .locals 2

    .line 1
    sget-object v0, Lcom/facebook/react/views/text/t;->c:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/text/TextPaint;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 13
    .line 14
    .line 15
    const/high16 v1, 0x41400000    # 12.0f

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSkewX(F)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0, v0, p1, p2}, Lcom/facebook/react/views/text/t;->B(Landroid/text/TextPaint;Lcom/facebook/react/views/text/r;Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string p2, "Required value was null."

    .line 35
    .line 36
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method


# virtual methods
.method public final A(ILandroid/text/Spannable;)V
    .locals 1

    .line 1
    const-string v0, "sp"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lcom/facebook/react/views/text/t;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 11
    .line 12
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final l(I)V
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/views/text/t;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final m(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/views/text/o;)Landroid/text/Spannable;
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "attributedString"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    invoke-interface {p2, v0}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {p2, v0}, Lcom/facebook/react/common/mapbuffer/a;->getInt(I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    sget-object p2, Lcom/facebook/react/views/text/t;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    check-cast p1, Landroid/text/Spannable;

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p2, "Required value was null."

    .line 40
    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/views/text/t;->k(Landroid/content/Context;Lcom/facebook/react/common/mapbuffer/a;Lcom/facebook/react/views/text/o;)Landroid/text/Spannable;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public final t(Lcom/facebook/react/common/mapbuffer/a;)Z
    .locals 3

    .line 1
    const-string v0, "attributedString"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Lcom/facebook/react/common/mapbuffer/a;->getCount()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    return v2

    .line 26
    :cond_1
    invoke-interface {p1, v2}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 v0, 0x5

    .line 31
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->u(I)Lcom/facebook/react/common/mapbuffer/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const/16 v0, 0x17

    .line 36
    .line 37
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->e(I)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    return v2

    .line 44
    :cond_2
    invoke-interface {p1, v0}, Lcom/facebook/react/common/mapbuffer/a;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Lcom/facebook/react/views/text/r;->n(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const/4 v0, 0x1

    .line 53
    if-ne p1, v0, :cond_3

    .line 54
    .line 55
    return v0

    .line 56
    :cond_3
    return v2
.end method
