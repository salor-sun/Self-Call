.class public Lcom/facebook/react/views/text/h;
.super Lcom/facebook/react/views/text/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/text/h$a;
    }
.end annotation


# static fields
.field private static final g0:Lcom/facebook/react/views/text/h$a;

.field private static final h0:Landroid/text/TextPaint;


# instance fields
.field private c0:Landroid/text/Spannable;

.field private d0:Z

.field private final e0:Lcom/facebook/yoga/o;

.field private final f0:Lcom/facebook/yoga/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/views/text/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/views/text/h$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/views/text/h;->g0:Lcom/facebook/react/views/text/h$a;

    .line 8
    .line 9
    new-instance v0, Landroid/text/TextPaint;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/facebook/react/views/text/h;->h0:Landroid/text/TextPaint;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/views/text/o;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/views/text/d;-><init>(Lcom/facebook/react/views/text/o;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/facebook/react/views/text/f;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lcom/facebook/react/views/text/f;-><init>(Lcom/facebook/react/views/text/h;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/facebook/react/views/text/h;->e0:Lcom/facebook/yoga/o;

    .line 10
    .line 11
    new-instance p1, Lcom/facebook/react/views/text/g;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Lcom/facebook/react/views/text/g;-><init>(Lcom/facebook/react/views/text/h;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/facebook/react/views/text/h;->f0:Lcom/facebook/yoga/b;

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/facebook/react/views/text/h;->B1()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private final A1()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/facebook/react/views/text/d;->J:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->getLayoutDirection()Lcom/facebook/yoga/h;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Lcom/facebook/yoga/h;->t:Lcom/facebook/yoga/h;

    .line 8
    .line 9
    if-ne v1, v2, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x5

    .line 12
    const/4 v2, 0x3

    .line 13
    if-eq v0, v2, :cond_1

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return v2

    .line 19
    :cond_1
    return v1

    .line 20
    :cond_2
    :goto_0
    return v0
.end method

.method private final B1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->Q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/facebook/react/views/text/h;->e0:Lcom/facebook/yoga/o;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/Y;->Y0(Lcom/facebook/yoga/o;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/facebook/react/views/text/h;->f0:Lcom/facebook/yoga/b;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/Y;->G0(Lcom/facebook/yoga/b;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method private static final C1(Lcom/facebook/react/views/text/h;Lcom/facebook/yoga/r;FF)F
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/facebook/react/views/text/h;->c0:Landroid/text/Spannable;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object p3, Lcom/facebook/yoga/p;->s:Lcom/facebook/yoga/p;

    .line 6
    .line 7
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/react/views/text/h;->D1(Landroid/text/Spannable;FLcom/facebook/yoga/p;)Landroid/text/Layout;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/text/Layout;->getLineCount()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    add-int/lit8 p1, p1, -0x1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineBaseline(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    int-to-float p0, p0

    .line 22
    return p0

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "Spannable element has not been prepared in onBeforeLayout"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0
.end method

.method private final D1(Landroid/text/Spannable;FLcom/facebook/yoga/p;)Landroid/text/Layout;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v3, p2

    .line 6
    .line 7
    sget-object v2, Lcom/facebook/react/views/text/h;->h0:Landroid/text/TextPaint;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 10
    .line 11
    invoke-virtual {v4}, Lcom/facebook/react/views/text/s;->c()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    int-to-float v4, v4

    .line 16
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1, v2}, Landroid/text/BoringLayout;->isBoring(Ljava/lang/CharSequence;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    if-nez v7, :cond_0

    .line 24
    .line 25
    invoke-static {v1, v2}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;Landroid/text/TextPaint;)F

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 31
    .line 32
    :goto_0
    sget-object v5, Lcom/facebook/yoga/p;->r:Lcom/facebook/yoga/p;

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v9, 0x1

    .line 37
    move-object/from16 v10, p3

    .line 38
    .line 39
    if-eq v10, v5, :cond_2

    .line 40
    .line 41
    cmpg-float v5, v3, v8

    .line 42
    .line 43
    if-gez v5, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v5, v6

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    :goto_1
    move v5, v9

    .line 49
    :goto_2
    invoke-direct {v0}, Lcom/facebook/react/views/text/h;->A1()I

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    if-eq v10, v9, :cond_5

    .line 54
    .line 55
    const/4 v11, 0x3

    .line 56
    if-eq v10, v11, :cond_4

    .line 57
    .line 58
    const/4 v11, 0x5

    .line 59
    if-eq v10, v11, :cond_3

    .line 60
    .line 61
    sget-object v10, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    sget-object v10, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    sget-object v10, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_5
    sget-object v10, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 71
    .line 72
    :goto_3
    const-string v11, "build(...)"

    .line 73
    .line 74
    const/16 v12, 0x1c

    .line 75
    .line 76
    const/16 v13, 0x1a

    .line 77
    .line 78
    const-string v14, "setHyphenationFrequency(...)"

    .line 79
    .line 80
    const/high16 v15, 0x3f800000    # 1.0f

    .line 81
    .line 82
    if-nez v7, :cond_9

    .line 83
    .line 84
    if-nez v5, :cond_6

    .line 85
    .line 86
    invoke-static {v4}, Lcom/facebook/yoga/g;->a(F)Z

    .line 87
    .line 88
    .line 89
    move-result v16

    .line 90
    if-nez v16, :cond_9

    .line 91
    .line 92
    cmpg-float v16, v4, v3

    .line 93
    .line 94
    if-gtz v16, :cond_9

    .line 95
    .line 96
    :cond_6
    float-to-double v3, v4

    .line 97
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 98
    .line 99
    .line 100
    move-result-wide v3

    .line 101
    double-to-int v3, v3

    .line 102
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    invoke-static {v1, v6, v4, v2, v3}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v1, v10}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1, v8, v15}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    iget-boolean v2, v0, Lcom/facebook/react/views/text/d;->T:Z

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iget v2, v0, Lcom/facebook/react/views/text/d;->K:I

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    iget v2, v0, Lcom/facebook/react/views/text/d;->L:I

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-static {v1, v14}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 140
    .line 141
    if-lt v2, v13, :cond_7

    .line 142
    .line 143
    iget v3, v0, Lcom/facebook/react/views/text/d;->M:I

    .line 144
    .line 145
    invoke-static {v1, v3}, Lz0/P;->a(Landroid/text/StaticLayout$Builder;I)Landroid/text/StaticLayout$Builder;

    .line 146
    .line 147
    .line 148
    :cond_7
    if-lt v2, v12, :cond_8

    .line 149
    .line 150
    invoke-static {v1, v9}, Lz0/S;->a(Landroid/text/StaticLayout$Builder;Z)Landroid/text/StaticLayout$Builder;

    .line 151
    .line 152
    .line 153
    :cond_8
    invoke-virtual {v1}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-static {v1, v11}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    return-object v1

    .line 161
    :cond_9
    if-eqz v7, :cond_a

    .line 162
    .line 163
    if-nez v5, :cond_b

    .line 164
    .line 165
    iget v4, v7, Landroid/text/BoringLayout$Metrics;->width:I

    .line 166
    .line 167
    int-to-float v4, v4

    .line 168
    cmpg-float v4, v4, v3

    .line 169
    .line 170
    if-gtz v4, :cond_a

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_a
    move-object v4, v10

    .line 174
    goto :goto_5

    .line 175
    :cond_b
    :goto_4
    iget v3, v7, Landroid/text/BoringLayout$Metrics;->width:I

    .line 176
    .line 177
    int-to-double v3, v3

    .line 178
    const-wide/16 v5, 0x0

    .line 179
    .line 180
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->max(DD)D

    .line 181
    .line 182
    .line 183
    move-result-wide v3

    .line 184
    double-to-int v3, v3

    .line 185
    const/4 v6, 0x0

    .line 186
    iget-boolean v8, v0, Lcom/facebook/react/views/text/d;->T:Z

    .line 187
    .line 188
    const/high16 v5, 0x3f800000    # 1.0f

    .line 189
    .line 190
    move-object v4, v10

    .line 191
    invoke-static/range {v1 .. v8}, Landroid/text/BoringLayout;->make(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFLandroid/text/BoringLayout$Metrics;Z)Landroid/text/BoringLayout;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    const-string v2, "make(...)"

    .line 196
    .line 197
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    return-object v1

    .line 201
    :goto_5
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 202
    .line 203
    const/16 v7, 0x1d

    .line 204
    .line 205
    if-le v5, v7, :cond_c

    .line 206
    .line 207
    float-to-double v9, v3

    .line 208
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 209
    .line 210
    .line 211
    move-result-wide v9

    .line 212
    double-to-float v3, v9

    .line 213
    :cond_c
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 214
    .line 215
    .line 216
    move-result v9

    .line 217
    float-to-int v3, v3

    .line 218
    invoke-static {v1, v6, v9, v2, v3}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {v1, v4}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v1, v8, v15}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    iget-boolean v2, v0, Lcom/facebook/react/views/text/d;->T:Z

    .line 231
    .line 232
    invoke-virtual {v1, v2}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    iget v2, v0, Lcom/facebook/react/views/text/d;->K:I

    .line 237
    .line 238
    invoke-virtual {v1, v2}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    iget v2, v0, Lcom/facebook/react/views/text/d;->L:I

    .line 243
    .line 244
    invoke-virtual {v1, v2}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-static {v1, v14}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    if-lt v5, v13, :cond_d

    .line 252
    .line 253
    iget v2, v0, Lcom/facebook/react/views/text/d;->M:I

    .line 254
    .line 255
    invoke-static {v1, v2}, Lz0/P;->a(Landroid/text/StaticLayout$Builder;I)Landroid/text/StaticLayout$Builder;

    .line 256
    .line 257
    .line 258
    :cond_d
    if-lt v5, v12, :cond_e

    .line 259
    .line 260
    const/4 v7, 0x1

    .line 261
    invoke-static {v1, v7}, Lz0/S;->a(Landroid/text/StaticLayout$Builder;Z)Landroid/text/StaticLayout$Builder;

    .line 262
    .line 263
    .line 264
    :cond_e
    invoke-virtual {v1}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-static {v1, v11}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    return-object v1
.end method

.method private static final E1(Lcom/facebook/react/views/text/h;Lcom/facebook/yoga/r;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;)J
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    iget-object v4, v0, Lcom/facebook/react/views/text/h;->c0:Landroid/text/Spannable;

    .line 10
    .line 11
    if-eqz v4, :cond_f

    .line 12
    .line 13
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, v4, v1, v2}, Lcom/facebook/react/views/text/h;->D1(Landroid/text/Spannable;FLcom/facebook/yoga/p;)Landroid/text/Layout;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    iget-boolean v6, v0, Lcom/facebook/react/views/text/d;->U:Z

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v8, -0x1

    .line 24
    const/4 v9, 0x1

    .line 25
    if-eqz v6, :cond_3

    .line 26
    .line 27
    iget-object v6, v0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 28
    .line 29
    invoke-virtual {v6}, Lcom/facebook/react/views/text/s;->c()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    iget-object v10, v0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 34
    .line 35
    invoke-virtual {v10}, Lcom/facebook/react/views/text/s;->c()I

    .line 36
    .line 37
    .line 38
    move-result v10

    .line 39
    iget v11, v0, Lcom/facebook/react/views/text/d;->V:F

    .line 40
    .line 41
    int-to-float v6, v6

    .line 42
    mul-float/2addr v11, v6

    .line 43
    const/high16 v12, 0x40800000    # 4.0f

    .line 44
    .line 45
    invoke-static {v12}, Lcom/facebook/react/uimanager/J;->i(F)F

    .line 46
    .line 47
    .line 48
    move-result v12

    .line 49
    invoke-static {v11, v12}, Ljava/lang/Math;->max(FF)F

    .line 50
    .line 51
    .line 52
    move-result v11

    .line 53
    float-to-int v11, v11

    .line 54
    :goto_0
    if-le v10, v11, :cond_3

    .line 55
    .line 56
    iget v12, v0, Lcom/facebook/react/views/text/d;->I:I

    .line 57
    .line 58
    if-eq v12, v8, :cond_0

    .line 59
    .line 60
    invoke-virtual {v5}, Landroid/text/Layout;->getLineCount()I

    .line 61
    .line 62
    .line 63
    move-result v12

    .line 64
    iget v13, v0, Lcom/facebook/react/views/text/d;->I:I

    .line 65
    .line 66
    if-gt v12, v13, :cond_1

    .line 67
    .line 68
    :cond_0
    sget-object v12, Lcom/facebook/yoga/p;->r:Lcom/facebook/yoga/p;

    .line 69
    .line 70
    if-eq v3, v12, :cond_3

    .line 71
    .line 72
    invoke-virtual {v5}, Landroid/text/Layout;->getHeight()I

    .line 73
    .line 74
    .line 75
    move-result v12

    .line 76
    int-to-float v12, v12

    .line 77
    cmpl-float v12, v12, p4

    .line 78
    .line 79
    if-lez v12, :cond_3

    .line 80
    .line 81
    :cond_1
    const/high16 v5, 0x3f800000    # 1.0f

    .line 82
    .line 83
    invoke-static {v5}, Lcom/facebook/react/uimanager/J;->i(F)F

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    float-to-int v5, v5

    .line 88
    invoke-static {v9, v5}, Ljava/lang/Math;->max(II)I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    sub-int/2addr v10, v5

    .line 93
    int-to-float v5, v10

    .line 94
    div-float/2addr v5, v6

    .line 95
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    const-class v13, LA6/d;

    .line 100
    .line 101
    invoke-interface {v4, v7, v12, v13}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    check-cast v12, [LA6/d;

    .line 106
    .line 107
    invoke-static {v12}, Lbb/c;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v12

    .line 111
    :goto_1
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    if-eqz v13, :cond_2

    .line 116
    .line 117
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v13

    .line 121
    check-cast v13, LA6/d;

    .line 122
    .line 123
    new-instance v14, LA6/d;

    .line 124
    .line 125
    invoke-virtual {v13}, Landroid/text/style/AbsoluteSizeSpan;->getSize()I

    .line 126
    .line 127
    .line 128
    move-result v15

    .line 129
    int-to-float v15, v15

    .line 130
    mul-float/2addr v15, v5

    .line 131
    move/from16 p1, v9

    .line 132
    .line 133
    move/from16 v16, v10

    .line 134
    .line 135
    float-to-double v9, v15

    .line 136
    int-to-double v7, v11

    .line 137
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->max(DD)D

    .line 138
    .line 139
    .line 140
    move-result-wide v7

    .line 141
    double-to-int v7, v7

    .line 142
    invoke-direct {v14, v7}, LA6/d;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v4, v13}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    invoke-interface {v4, v13}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    invoke-interface {v4, v13}, Landroid/text/Spanned;->getSpanFlags(Ljava/lang/Object;)I

    .line 154
    .line 155
    .line 156
    move-result v9

    .line 157
    invoke-interface {v4, v14, v7, v8, v9}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 158
    .line 159
    .line 160
    invoke-interface {v4, v13}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    move/from16 v9, p1

    .line 164
    .line 165
    move/from16 v10, v16

    .line 166
    .line 167
    const/4 v7, 0x0

    .line 168
    const/4 v8, -0x1

    .line 169
    goto :goto_1

    .line 170
    :cond_2
    move/from16 p1, v9

    .line 171
    .line 172
    move/from16 v16, v10

    .line 173
    .line 174
    invoke-direct {v0, v4, v1, v2}, Lcom/facebook/react/views/text/h;->D1(Landroid/text/Spannable;FLcom/facebook/yoga/p;)Landroid/text/Layout;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    const/4 v7, 0x0

    .line 179
    const/4 v8, -0x1

    .line 180
    goto :goto_0

    .line 181
    :cond_3
    move/from16 p1, v9

    .line 182
    .line 183
    iget-boolean v6, v0, Lcom/facebook/react/views/text/h;->d0:Z

    .line 184
    .line 185
    if-eqz v6, :cond_5

    .line 186
    .line 187
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/Y;->T()Lcom/facebook/react/uimanager/m0;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-static {v6}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    invoke-static {v4, v5, v6}, Lcom/facebook/react/views/text/b;->a(Ljava/lang/CharSequence;Landroid/text/Layout;Landroid/content/Context;)Lcom/facebook/react/bridge/WritableArray;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    const-string v9, "lines"

    .line 203
    .line 204
    invoke-interface {v8, v9, v7}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 205
    .line 206
    .line 207
    const-string v7, "apply(...)"

    .line 208
    .line 209
    invoke-static {v8, v7}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v6}, Lcom/facebook/react/uimanager/m0;->hasActiveReactInstance()Z

    .line 213
    .line 214
    .line 215
    move-result v7

    .line 216
    if-eqz v7, :cond_4

    .line 217
    .line 218
    const-class v7, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    .line 219
    .line 220
    invoke-virtual {v6, v7}, Lcom/facebook/react/uimanager/m0;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    check-cast v6, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    .line 225
    .line 226
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/Y;->N()I

    .line 227
    .line 228
    .line 229
    move-result v7

    .line 230
    const-string v9, "topTextLayout"

    .line 231
    .line 232
    invoke-interface {v6, v7, v9, v8}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    .line 233
    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_4
    new-instance v6, Lcom/facebook/react/bridge/ReactNoCrashSoftException;

    .line 237
    .line 238
    const-string v7, "Cannot get RCTEventEmitter, no CatalystInstance"

    .line 239
    .line 240
    invoke-direct {v6, v7}, Lcom/facebook/react/bridge/ReactNoCrashSoftException;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    const-string v7, "ReactTextShadowNode"

    .line 244
    .line 245
    invoke-static {v7, v6}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 246
    .line 247
    .line 248
    :cond_5
    :goto_2
    iget v0, v0, Lcom/facebook/react/views/text/d;->I:I

    .line 249
    .line 250
    const/4 v6, -0x1

    .line 251
    if-ne v0, v6, :cond_6

    .line 252
    .line 253
    invoke-virtual {v5}, Landroid/text/Layout;->getLineCount()I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    goto :goto_3

    .line 258
    :cond_6
    int-to-double v6, v0

    .line 259
    invoke-virtual {v5}, Landroid/text/Layout;->getLineCount()I

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    int-to-double v8, v0

    .line 264
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(DD)D

    .line 265
    .line 266
    .line 267
    move-result-wide v6

    .line 268
    double-to-int v0, v6

    .line 269
    :goto_3
    sget-object v6, Lcom/facebook/yoga/p;->s:Lcom/facebook/yoga/p;

    .line 270
    .line 271
    if-ne v2, v6, :cond_7

    .line 272
    .line 273
    goto :goto_6

    .line 274
    :cond_7
    const/4 v6, 0x0

    .line 275
    const/4 v7, 0x0

    .line 276
    :goto_4
    if-ge v7, v0, :cond_a

    .line 277
    .line 278
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 279
    .line 280
    .line 281
    move-result v8

    .line 282
    if-lez v8, :cond_8

    .line 283
    .line 284
    invoke-virtual {v5, v7}, Landroid/text/Layout;->getLineEnd(I)I

    .line 285
    .line 286
    .line 287
    move-result v8

    .line 288
    add-int/lit8 v8, v8, -0x1

    .line 289
    .line 290
    invoke-interface {v4, v8}, Ljava/lang/CharSequence;->charAt(I)C

    .line 291
    .line 292
    .line 293
    move-result v8

    .line 294
    const/16 v9, 0xa

    .line 295
    .line 296
    if-ne v8, v9, :cond_8

    .line 297
    .line 298
    invoke-virtual {v5, v7}, Landroid/text/Layout;->getLineMax(I)F

    .line 299
    .line 300
    .line 301
    move-result v8

    .line 302
    goto :goto_5

    .line 303
    :cond_8
    invoke-virtual {v5, v7}, Landroid/text/Layout;->getLineWidth(I)F

    .line 304
    .line 305
    .line 306
    move-result v8

    .line 307
    :goto_5
    cmpl-float v9, v8, v6

    .line 308
    .line 309
    if-lez v9, :cond_9

    .line 310
    .line 311
    move v6, v8

    .line 312
    :cond_9
    add-int/lit8 v7, v7, 0x1

    .line 313
    .line 314
    goto :goto_4

    .line 315
    :cond_a
    sget-object v4, Lcom/facebook/yoga/p;->t:Lcom/facebook/yoga/p;

    .line 316
    .line 317
    if-ne v2, v4, :cond_b

    .line 318
    .line 319
    cmpl-float v2, v6, v1

    .line 320
    .line 321
    if-lez v2, :cond_b

    .line 322
    .line 323
    goto :goto_6

    .line 324
    :cond_b
    move v1, v6

    .line 325
    :goto_6
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 326
    .line 327
    const/16 v4, 0x1d

    .line 328
    .line 329
    if-le v2, v4, :cond_c

    .line 330
    .line 331
    float-to-double v1, v1

    .line 332
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 333
    .line 334
    .line 335
    move-result-wide v1

    .line 336
    double-to-float v1, v1

    .line 337
    :cond_c
    sget-object v2, Lcom/facebook/yoga/p;->s:Lcom/facebook/yoga/p;

    .line 338
    .line 339
    if-eq v3, v2, :cond_d

    .line 340
    .line 341
    add-int/lit8 v0, v0, -0x1

    .line 342
    .line 343
    invoke-virtual {v5, v0}, Landroid/text/Layout;->getLineBottom(I)I

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    int-to-float v0, v0

    .line 348
    sget-object v2, Lcom/facebook/yoga/p;->t:Lcom/facebook/yoga/p;

    .line 349
    .line 350
    if-ne v3, v2, :cond_e

    .line 351
    .line 352
    cmpl-float v2, v0, p4

    .line 353
    .line 354
    if-lez v2, :cond_e

    .line 355
    .line 356
    :cond_d
    move/from16 v0, p4

    .line 357
    .line 358
    :cond_e
    invoke-static {v1, v0}, Lcom/facebook/yoga/q;->a(FF)J

    .line 359
    .line 360
    .line 361
    move-result-wide v0

    .line 362
    return-wide v0

    .line 363
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 364
    .line 365
    const-string v1, "Spannable element has not been prepared in onBeforeLayout"

    .line 366
    .line 367
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    throw v0
.end method

.method public static synthetic y1(Lcom/facebook/react/views/text/h;Lcom/facebook/yoga/r;FF)F
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/facebook/react/views/text/h;->C1(Lcom/facebook/react/views/text/h;Lcom/facebook/yoga/r;FF)F

    move-result p0

    return p0
.end method

.method public static synthetic z1(Lcom/facebook/react/views/text/h;Lcom/facebook/yoga/r;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;)J
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/facebook/react/views/text/h;->E1(Lcom/facebook/react/views/text/h;Lcom/facebook/yoga/r;FLcom/facebook/yoga/p;FLcom/facebook/yoga/p;)J

    move-result-wide p0

    return-wide p0
.end method


# virtual methods
.method public A0(Lcom/facebook/react/uimanager/v0;)V
    .locals 12

    .line 1
    const-string v0, "uiViewOperationQueue"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/Y;->A0(Lcom/facebook/react/uimanager/v0;)V

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, Lcom/facebook/react/views/text/h;->c0:Landroid/text/Spannable;

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v1, Lcom/facebook/react/views/text/i;

    .line 15
    .line 16
    iget-boolean v4, p0, Lcom/facebook/react/views/text/d;->a0:Z

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/Y;->l0(I)F

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/Y;->l0(I)F

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    const/4 v0, 0x5

    .line 29
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/Y;->l0(I)F

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    const/4 v0, 0x3

    .line 34
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/Y;->l0(I)F

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    invoke-direct {p0}, Lcom/facebook/react/views/text/h;->A1()I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    iget v10, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 43
    .line 44
    iget v11, p0, Lcom/facebook/react/views/text/d;->M:I

    .line 45
    .line 46
    const/4 v3, -0x1

    .line 47
    invoke-direct/range {v1 .. v11}, Lcom/facebook/react/views/text/i;-><init>(Landroid/text/Spannable;IZFFFFIII)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->N()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-virtual {p1, v0, v1}, Lcom/facebook/react/uimanager/v0;->O(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public M()Ljava/lang/Iterable;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->b0:Ljava/util/Map;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_2

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/views/text/h;->c0:Landroid/text/Spannable;

    .line 14
    .line 15
    if-eqz v0, :cond_4

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-class v3, LA6/q;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-interface {v0, v4, v2, v3}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, [LA6/q;

    .line 29
    .line 30
    new-instance v2, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Lbb/c;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, LA6/q;

    .line 50
    .line 51
    iget-object v4, p0, Lcom/facebook/react/views/text/d;->b0:Ljava/util/Map;

    .line 52
    .line 53
    if-eqz v4, :cond_1

    .line 54
    .line 55
    invoke-virtual {v3}, LA6/q;->b()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, Lcom/facebook/react/uimanager/X;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move-object v3, v1

    .line 71
    :goto_1
    if-eqz v3, :cond_2

    .line 72
    .line 73
    invoke-interface {v3}, Lcom/facebook/react/uimanager/X;->P()V

    .line 74
    .line 75
    .line 76
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    .line 82
    const-string v1, "Child is null"

    .line 83
    .line 84
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_3
    return-object v2

    .line 89
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    const-string v1, "Spannable element has not been prepared in onBeforeLayout"

    .line 92
    .line 93
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :cond_5
    :goto_2
    return-object v1
.end method

.method public a0(Lcom/facebook/react/uimanager/G;)V
    .locals 2

    .line 1
    const-string v0, "nativeViewHierarchyOptimizer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, p0, v0, v1, p1}, Lcom/facebook/react/views/text/d;->x1(Lcom/facebook/react/views/text/d;Ljava/lang/String;ZLcom/facebook/react/uimanager/G;)Landroid/text/Spannable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/facebook/react/views/text/h;->c0:Landroid/text/Spannable;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/facebook/react/views/text/h;->y0()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public p0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public final setShouldNotifyOnTextLayout(Z)V
    .locals 0
    .annotation runtime Ll6/a;
        name = "onTextLayout"
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/facebook/react/views/text/h;->d0:Z

    .line 2
    .line 3
    return-void
.end method

.method public v0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public y0()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/facebook/react/uimanager/Y;->J()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
