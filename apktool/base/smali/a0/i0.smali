.class public final La0/i0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La0/i0$a;
    }
.end annotation


# static fields
.field public static final b:La0/i0$a;


# instance fields
.field private final a:[F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, La0/i0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, La0/i0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, La0/i0;->b:La0/i0$a;

    .line 8
    .line 9
    return-void
.end method

.method private synthetic constructor <init>([F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La0/i0;->a:[F

    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic a([F)La0/i0;
    .locals 1

    .line 1
    new-instance v0, La0/i0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, La0/i0;-><init>([F)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static b([F)[F
    .locals 0

    .line 1
    return-object p0
.end method

.method public static synthetic c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F
    .locals 1

    .line 1
    const/4 p2, 0x1

    .line 2
    and-int/2addr p1, p2

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 p0, 0x10

    .line 6
    .line 7
    new-array p0, p0, [F

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    const/high16 v0, 0x3f800000    # 1.0f

    .line 11
    .line 12
    aput v0, p0, p1

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    aput p1, p0, p2

    .line 16
    .line 17
    const/4 p2, 0x2

    .line 18
    aput p1, p0, p2

    .line 19
    .line 20
    const/4 p2, 0x3

    .line 21
    aput p1, p0, p2

    .line 22
    .line 23
    const/4 p2, 0x4

    .line 24
    aput p1, p0, p2

    .line 25
    .line 26
    const/4 p2, 0x5

    .line 27
    aput v0, p0, p2

    .line 28
    .line 29
    const/4 p2, 0x6

    .line 30
    aput p1, p0, p2

    .line 31
    .line 32
    const/4 p2, 0x7

    .line 33
    aput p1, p0, p2

    .line 34
    .line 35
    const/16 p2, 0x8

    .line 36
    .line 37
    aput p1, p0, p2

    .line 38
    .line 39
    const/16 p2, 0x9

    .line 40
    .line 41
    aput p1, p0, p2

    .line 42
    .line 43
    const/16 p2, 0xa

    .line 44
    .line 45
    aput v0, p0, p2

    .line 46
    .line 47
    const/16 p2, 0xb

    .line 48
    .line 49
    aput p1, p0, p2

    .line 50
    .line 51
    const/16 p2, 0xc

    .line 52
    .line 53
    aput p1, p0, p2

    .line 54
    .line 55
    const/16 p2, 0xd

    .line 56
    .line 57
    aput p1, p0, p2

    .line 58
    .line 59
    const/16 p2, 0xe

    .line 60
    .line 61
    aput p1, p0, p2

    .line 62
    .line 63
    const/16 p1, 0xf

    .line 64
    .line 65
    aput v0, p0, p1

    .line 66
    .line 67
    :cond_0
    invoke-static {p0}, La0/i0;->b([F)[F

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method

.method public static d([FLjava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, La0/i0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, La0/i0;

    .line 8
    .line 9
    invoke-virtual {p1}, La0/i0;->n()[F

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p0, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public static e([F)I
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final f([FJ)J
    .locals 13

    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x10

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    return-wide p1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    aget v0, p0, v0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    aget v2, p0, v1

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    aget v3, p0, v3

    .line 15
    .line 16
    const/4 v4, 0x4

    .line 17
    aget v4, p0, v4

    .line 18
    .line 19
    const/4 v5, 0x5

    .line 20
    aget v5, p0, v5

    .line 21
    .line 22
    const/4 v6, 0x7

    .line 23
    aget v6, p0, v6

    .line 24
    .line 25
    const/16 v7, 0xc

    .line 26
    .line 27
    aget v7, p0, v7

    .line 28
    .line 29
    const/16 v8, 0xd

    .line 30
    .line 31
    aget v8, p0, v8

    .line 32
    .line 33
    const/16 v9, 0xf

    .line 34
    .line 35
    aget p0, p0, v9

    .line 36
    .line 37
    const/16 v9, 0x20

    .line 38
    .line 39
    shr-long v10, p1, v9

    .line 40
    .line 41
    long-to-int v10, v10

    .line 42
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 43
    .line 44
    .line 45
    move-result v10

    .line 46
    const-wide v11, 0xffffffffL

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    and-long/2addr p1, v11

    .line 52
    long-to-int p1, p1

    .line 53
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    mul-float/2addr v3, v10

    .line 58
    mul-float/2addr v6, p1

    .line 59
    add-float/2addr v3, v6

    .line 60
    add-float/2addr v3, p0

    .line 61
    int-to-float p0, v1

    .line 62
    div-float/2addr p0, v3

    .line 63
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    const v1, 0x7fffffff

    .line 68
    .line 69
    .line 70
    and-int/2addr p2, v1

    .line 71
    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 72
    .line 73
    if-ge p2, v1, :cond_1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/4 p0, 0x0

    .line 77
    :goto_0
    mul-float/2addr v0, v10

    .line 78
    mul-float/2addr v4, p1

    .line 79
    add-float/2addr v0, v4

    .line 80
    add-float/2addr v0, v7

    .line 81
    mul-float/2addr v0, p0

    .line 82
    mul-float/2addr v2, v10

    .line 83
    mul-float/2addr v5, p1

    .line 84
    add-float/2addr v2, v5

    .line 85
    add-float/2addr v2, v8

    .line 86
    mul-float/2addr p0, v2

    .line 87
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    int-to-long p1, p1

    .line 92
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    int-to-long v0, p0

    .line 97
    shl-long p0, p1, v9

    .line 98
    .line 99
    and-long/2addr v0, v11

    .line 100
    or-long/2addr p0, v0

    .line 101
    invoke-static {p0, p1}, LZ/e;->e(J)J

    .line 102
    .line 103
    .line 104
    move-result-wide p0

    .line 105
    return-wide p0
.end method

.method public static final g([FLZ/c;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    array-length v2, v0

    .line 6
    const/16 v3, 0x10

    .line 7
    .line 8
    if-ge v2, v3, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v2, 0x0

    .line 12
    aget v2, v0, v2

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    aget v3, v0, v3

    .line 16
    .line 17
    const/4 v4, 0x3

    .line 18
    aget v4, v0, v4

    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    aget v5, v0, v5

    .line 22
    .line 23
    const/4 v6, 0x5

    .line 24
    aget v6, v0, v6

    .line 25
    .line 26
    const/4 v7, 0x7

    .line 27
    aget v7, v0, v7

    .line 28
    .line 29
    const/16 v8, 0xc

    .line 30
    .line 31
    aget v8, v0, v8

    .line 32
    .line 33
    const/16 v9, 0xd

    .line 34
    .line 35
    aget v9, v0, v9

    .line 36
    .line 37
    const/16 v10, 0xf

    .line 38
    .line 39
    aget v0, v0, v10

    .line 40
    .line 41
    invoke-virtual {v1}, LZ/c;->b()F

    .line 42
    .line 43
    .line 44
    move-result v10

    .line 45
    invoke-virtual {v1}, LZ/c;->d()F

    .line 46
    .line 47
    .line 48
    move-result v11

    .line 49
    invoke-virtual {v1}, LZ/c;->c()F

    .line 50
    .line 51
    .line 52
    move-result v12

    .line 53
    invoke-virtual {v1}, LZ/c;->a()F

    .line 54
    .line 55
    .line 56
    move-result v13

    .line 57
    mul-float v14, v4, v10

    .line 58
    .line 59
    mul-float v15, v7, v11

    .line 60
    .line 61
    add-float v16, v14, v15

    .line 62
    .line 63
    add-float v16, v16, v0

    .line 64
    .line 65
    const/high16 v17, 0x3f800000    # 1.0f

    .line 66
    .line 67
    div-float v16, v17, v16

    .line 68
    .line 69
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 70
    .line 71
    .line 72
    move-result v18

    .line 73
    const v19, 0x7fffffff

    .line 74
    .line 75
    .line 76
    move/from16 p0, v0

    .line 77
    .line 78
    and-int v0, v18, v19

    .line 79
    .line 80
    const/16 v18, 0x0

    .line 81
    .line 82
    move/from16 v20, v2

    .line 83
    .line 84
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 85
    .line 86
    if-ge v0, v2, :cond_1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    move/from16 v16, v18

    .line 90
    .line 91
    :goto_0
    mul-float v0, v20, v10

    .line 92
    .line 93
    mul-float v21, v5, v11

    .line 94
    .line 95
    add-float v22, v0, v21

    .line 96
    .line 97
    add-float v22, v22, v8

    .line 98
    .line 99
    mul-float v2, v16, v22

    .line 100
    .line 101
    mul-float/2addr v10, v3

    .line 102
    mul-float/2addr v11, v6

    .line 103
    add-float v22, v10, v11

    .line 104
    .line 105
    add-float v22, v22, v9

    .line 106
    .line 107
    move/from16 v23, v0

    .line 108
    .line 109
    mul-float v0, v16, v22

    .line 110
    .line 111
    mul-float/2addr v7, v13

    .line 112
    add-float/2addr v14, v7

    .line 113
    add-float v14, v14, p0

    .line 114
    .line 115
    div-float v14, v17, v14

    .line 116
    .line 117
    invoke-static {v14}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 118
    .line 119
    .line 120
    move-result v16

    .line 121
    move/from16 v22, v3

    .line 122
    .line 123
    and-int v3, v16, v19

    .line 124
    .line 125
    move/from16 v16, v4

    .line 126
    .line 127
    const/high16 v4, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 128
    .line 129
    if-ge v3, v4, :cond_2

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_2
    move/from16 v14, v18

    .line 133
    .line 134
    :goto_1
    mul-float/2addr v5, v13

    .line 135
    add-float v3, v23, v5

    .line 136
    .line 137
    add-float/2addr v3, v8

    .line 138
    mul-float/2addr v3, v14

    .line 139
    mul-float/2addr v6, v13

    .line 140
    add-float/2addr v10, v6

    .line 141
    add-float/2addr v10, v9

    .line 142
    mul-float/2addr v14, v10

    .line 143
    mul-float v4, v16, v12

    .line 144
    .line 145
    add-float/2addr v15, v4

    .line 146
    add-float v15, v15, p0

    .line 147
    .line 148
    div-float v10, v17, v15

    .line 149
    .line 150
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 151
    .line 152
    .line 153
    move-result v13

    .line 154
    and-int v13, v13, v19

    .line 155
    .line 156
    const/high16 v15, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 157
    .line 158
    if-ge v13, v15, :cond_3

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_3
    move/from16 v10, v18

    .line 162
    .line 163
    :goto_2
    mul-float v13, v20, v12

    .line 164
    .line 165
    add-float v21, v13, v21

    .line 166
    .line 167
    add-float v21, v21, v8

    .line 168
    .line 169
    mul-float v15, v10, v21

    .line 170
    .line 171
    mul-float v12, v12, v22

    .line 172
    .line 173
    add-float/2addr v11, v12

    .line 174
    add-float/2addr v11, v9

    .line 175
    mul-float/2addr v10, v11

    .line 176
    add-float/2addr v4, v7

    .line 177
    add-float v4, v4, p0

    .line 178
    .line 179
    div-float v17, v17, v4

    .line 180
    .line 181
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    and-int v4, v4, v19

    .line 186
    .line 187
    const/high16 v7, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 188
    .line 189
    if-ge v4, v7, :cond_4

    .line 190
    .line 191
    move/from16 v18, v17

    .line 192
    .line 193
    :cond_4
    add-float/2addr v13, v5

    .line 194
    add-float/2addr v13, v8

    .line 195
    mul-float v13, v13, v18

    .line 196
    .line 197
    add-float/2addr v12, v6

    .line 198
    add-float/2addr v12, v9

    .line 199
    mul-float v4, v18, v12

    .line 200
    .line 201
    invoke-static {v15, v13}, Ljava/lang/Math;->min(FF)F

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    .line 206
    .line 207
    .line 208
    move-result v5

    .line 209
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    invoke-virtual {v1, v5}, LZ/c;->i(F)V

    .line 214
    .line 215
    .line 216
    invoke-static {v10, v4}, Ljava/lang/Math;->min(FF)F

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    invoke-static {v14, v5}, Ljava/lang/Math;->min(FF)F

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    invoke-static {v0, v5}, Ljava/lang/Math;->min(FF)F

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    invoke-virtual {v1, v5}, LZ/c;->k(F)V

    .line 229
    .line 230
    .line 231
    invoke-static {v15, v13}, Ljava/lang/Math;->max(FF)F

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    invoke-virtual {v1, v2}, LZ/c;->j(F)V

    .line 244
    .line 245
    .line 246
    invoke-static {v10, v4}, Ljava/lang/Math;->max(FF)F

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    invoke-static {v14, v2}, Ljava/lang/Math;->max(FF)F

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    invoke-virtual {v1, v0}, LZ/c;->h(F)V

    .line 259
    .line 260
    .line 261
    return-void
.end method

.method public static final h([F)V
    .locals 3

    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x10

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    .line 10
    aput v1, p0, v0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v2, 0x0

    .line 14
    aput v2, p0, v0

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    aput v2, p0, v0

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    aput v2, p0, v0

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    aput v2, p0, v0

    .line 24
    .line 25
    const/4 v0, 0x5

    .line 26
    aput v1, p0, v0

    .line 27
    .line 28
    const/4 v0, 0x6

    .line 29
    aput v2, p0, v0

    .line 30
    .line 31
    const/4 v0, 0x7

    .line 32
    aput v2, p0, v0

    .line 33
    .line 34
    const/16 v0, 0x8

    .line 35
    .line 36
    aput v2, p0, v0

    .line 37
    .line 38
    const/16 v0, 0x9

    .line 39
    .line 40
    aput v2, p0, v0

    .line 41
    .line 42
    const/16 v0, 0xa

    .line 43
    .line 44
    aput v1, p0, v0

    .line 45
    .line 46
    const/16 v0, 0xb

    .line 47
    .line 48
    aput v2, p0, v0

    .line 49
    .line 50
    const/16 v0, 0xc

    .line 51
    .line 52
    aput v2, p0, v0

    .line 53
    .line 54
    const/16 v0, 0xd

    .line 55
    .line 56
    aput v2, p0, v0

    .line 57
    .line 58
    const/16 v0, 0xe

    .line 59
    .line 60
    aput v2, p0, v0

    .line 61
    .line 62
    const/16 v0, 0xf

    .line 63
    .line 64
    aput v1, p0, v0

    .line 65
    .line 66
    return-void
.end method

.method public static final i([FFFFFFFFFFFF)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p6

    .line 8
    .line 9
    float-to-double v3, v3

    .line 10
    const-wide v5, 0x3f91df46a2529d39L    # 0.017453292519943295

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    mul-double/2addr v3, v5

    .line 16
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 17
    .line 18
    .line 19
    move-result-wide v7

    .line 20
    double-to-float v7, v7

    .line 21
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    double-to-float v3, v3

    .line 26
    neg-float v4, v7

    .line 27
    mul-float v8, p4, v3

    .line 28
    .line 29
    mul-float v9, p5, v7

    .line 30
    .line 31
    sub-float/2addr v8, v9

    .line 32
    mul-float v9, p4, v7

    .line 33
    .line 34
    mul-float v10, p5, v3

    .line 35
    .line 36
    add-float/2addr v9, v10

    .line 37
    move/from16 v10, p7

    .line 38
    .line 39
    float-to-double v10, v10

    .line 40
    mul-double/2addr v10, v5

    .line 41
    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v12

    .line 45
    double-to-float v12, v12

    .line 46
    invoke-static {v10, v11}, Ljava/lang/Math;->cos(D)D

    .line 47
    .line 48
    .line 49
    move-result-wide v10

    .line 50
    double-to-float v10, v10

    .line 51
    neg-float v11, v12

    .line 52
    mul-float v13, v7, v12

    .line 53
    .line 54
    mul-float/2addr v7, v10

    .line 55
    mul-float v14, v3, v12

    .line 56
    .line 57
    mul-float v15, v3, v10

    .line 58
    .line 59
    mul-float v16, v2, v10

    .line 60
    .line 61
    mul-float v17, v9, v12

    .line 62
    .line 63
    add-float v16, v16, v17

    .line 64
    .line 65
    neg-float v2, v2

    .line 66
    mul-float/2addr v2, v12

    .line 67
    mul-float/2addr v9, v10

    .line 68
    add-float/2addr v2, v9

    .line 69
    move/from16 v9, p8

    .line 70
    .line 71
    move-wide/from16 v17, v5

    .line 72
    .line 73
    float-to-double v5, v9

    .line 74
    mul-double v5, v5, v17

    .line 75
    .line 76
    move/from16 p3, v2

    .line 77
    .line 78
    move v9, v3

    .line 79
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 80
    .line 81
    .line 82
    move-result-wide v2

    .line 83
    double-to-float v2, v2

    .line 84
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 85
    .line 86
    .line 87
    move-result-wide v5

    .line 88
    double-to-float v3, v5

    .line 89
    neg-float v5, v2

    .line 90
    mul-float v6, v5, v10

    .line 91
    .line 92
    mul-float v12, v3, v13

    .line 93
    .line 94
    add-float/2addr v6, v12

    .line 95
    mul-float/2addr v10, v3

    .line 96
    mul-float/2addr v13, v2

    .line 97
    add-float/2addr v10, v13

    .line 98
    mul-float v12, v2, v9

    .line 99
    .line 100
    mul-float/2addr v9, v3

    .line 101
    mul-float/2addr v5, v11

    .line 102
    mul-float v13, v3, v7

    .line 103
    .line 104
    add-float/2addr v5, v13

    .line 105
    mul-float/2addr v3, v11

    .line 106
    mul-float/2addr v2, v7

    .line 107
    add-float/2addr v3, v2

    .line 108
    mul-float v10, v10, p9

    .line 109
    .line 110
    mul-float v12, v12, p9

    .line 111
    .line 112
    mul-float v3, v3, p9

    .line 113
    .line 114
    mul-float v6, v6, p10

    .line 115
    .line 116
    mul-float v9, v9, p10

    .line 117
    .line 118
    mul-float v5, v5, p10

    .line 119
    .line 120
    mul-float v14, v14, p11

    .line 121
    .line 122
    mul-float v4, v4, p11

    .line 123
    .line 124
    mul-float v15, v15, p11

    .line 125
    .line 126
    array-length v2, v0

    .line 127
    const/16 v7, 0x10

    .line 128
    .line 129
    if-ge v2, v7, :cond_0

    .line 130
    .line 131
    return-void

    .line 132
    :cond_0
    const/4 v2, 0x0

    .line 133
    aput v10, v0, v2

    .line 134
    .line 135
    const/4 v2, 0x1

    .line 136
    aput v12, v0, v2

    .line 137
    .line 138
    const/4 v2, 0x2

    .line 139
    aput v3, v0, v2

    .line 140
    .line 141
    const/4 v2, 0x3

    .line 142
    const/4 v7, 0x0

    .line 143
    aput v7, v0, v2

    .line 144
    .line 145
    const/4 v2, 0x4

    .line 146
    aput v6, v0, v2

    .line 147
    .line 148
    const/4 v2, 0x5

    .line 149
    aput v9, v0, v2

    .line 150
    .line 151
    const/4 v2, 0x6

    .line 152
    aput v5, v0, v2

    .line 153
    .line 154
    const/4 v2, 0x7

    .line 155
    aput v7, v0, v2

    .line 156
    .line 157
    const/16 v2, 0x8

    .line 158
    .line 159
    aput v14, v0, v2

    .line 160
    .line 161
    const/16 v2, 0x9

    .line 162
    .line 163
    aput v4, v0, v2

    .line 164
    .line 165
    const/16 v2, 0xa

    .line 166
    .line 167
    aput v15, v0, v2

    .line 168
    .line 169
    const/16 v2, 0xb

    .line 170
    .line 171
    aput v7, v0, v2

    .line 172
    .line 173
    neg-float v2, v1

    .line 174
    mul-float/2addr v10, v2

    .line 175
    mul-float v6, v6, p2

    .line 176
    .line 177
    sub-float/2addr v10, v6

    .line 178
    add-float v10, v10, v16

    .line 179
    .line 180
    add-float/2addr v10, v1

    .line 181
    const/16 v1, 0xc

    .line 182
    .line 183
    aput v10, v0, v1

    .line 184
    .line 185
    mul-float/2addr v12, v2

    .line 186
    mul-float v9, v9, p2

    .line 187
    .line 188
    sub-float/2addr v12, v9

    .line 189
    add-float/2addr v12, v8

    .line 190
    add-float v12, v12, p2

    .line 191
    .line 192
    const/16 v1, 0xd

    .line 193
    .line 194
    aput v12, v0, v1

    .line 195
    .line 196
    mul-float/2addr v2, v3

    .line 197
    mul-float v1, p2, v5

    .line 198
    .line 199
    sub-float/2addr v2, v1

    .line 200
    add-float v2, v2, p3

    .line 201
    .line 202
    const/16 v1, 0xe

    .line 203
    .line 204
    aput v2, v0, v1

    .line 205
    .line 206
    const/high16 v1, 0x3f800000    # 1.0f

    .line 207
    .line 208
    const/16 v2, 0xf

    .line 209
    .line 210
    aput v1, v0, v2

    .line 211
    .line 212
    return-void
.end method

.method public static final j([F[F)V
    .locals 49

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    array-length v2, v0

    .line 6
    const/16 v3, 0x10

    .line 7
    .line 8
    if-ge v2, v3, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    array-length v2, v1

    .line 12
    if-ge v2, v3, :cond_1

    .line 13
    .line 14
    :goto_0
    return-void

    .line 15
    :cond_1
    const/4 v2, 0x0

    .line 16
    aget v3, v0, v2

    .line 17
    .line 18
    aget v4, v1, v2

    .line 19
    .line 20
    mul-float v5, v3, v4

    .line 21
    .line 22
    const/4 v6, 0x1

    .line 23
    aget v7, v0, v6

    .line 24
    .line 25
    const/4 v8, 0x4

    .line 26
    aget v9, v1, v8

    .line 27
    .line 28
    mul-float v10, v7, v9

    .line 29
    .line 30
    add-float/2addr v5, v10

    .line 31
    const/4 v10, 0x2

    .line 32
    aget v11, v0, v10

    .line 33
    .line 34
    const/16 v12, 0x8

    .line 35
    .line 36
    aget v13, v1, v12

    .line 37
    .line 38
    mul-float v14, v11, v13

    .line 39
    .line 40
    add-float/2addr v5, v14

    .line 41
    const/4 v14, 0x3

    .line 42
    aget v15, v0, v14

    .line 43
    .line 44
    const/16 v16, 0xc

    .line 45
    .line 46
    aget v17, v1, v16

    .line 47
    .line 48
    mul-float v18, v15, v17

    .line 49
    .line 50
    add-float v5, v5, v18

    .line 51
    .line 52
    aget v18, v1, v6

    .line 53
    .line 54
    mul-float v19, v3, v18

    .line 55
    .line 56
    const/16 v20, 0x5

    .line 57
    .line 58
    aget v21, v1, v20

    .line 59
    .line 60
    mul-float v22, v7, v21

    .line 61
    .line 62
    add-float v19, v19, v22

    .line 63
    .line 64
    const/16 v22, 0x9

    .line 65
    .line 66
    aget v23, v1, v22

    .line 67
    .line 68
    mul-float v24, v11, v23

    .line 69
    .line 70
    add-float v19, v19, v24

    .line 71
    .line 72
    const/16 v24, 0xd

    .line 73
    .line 74
    aget v25, v1, v24

    .line 75
    .line 76
    mul-float v26, v15, v25

    .line 77
    .line 78
    add-float v19, v19, v26

    .line 79
    .line 80
    aget v26, v1, v10

    .line 81
    .line 82
    mul-float v27, v3, v26

    .line 83
    .line 84
    const/16 v28, 0x6

    .line 85
    .line 86
    aget v29, v1, v28

    .line 87
    .line 88
    mul-float v30, v7, v29

    .line 89
    .line 90
    add-float v27, v27, v30

    .line 91
    .line 92
    const/16 v30, 0xa

    .line 93
    .line 94
    aget v31, v1, v30

    .line 95
    .line 96
    mul-float v32, v11, v31

    .line 97
    .line 98
    add-float v27, v27, v32

    .line 99
    .line 100
    const/16 v32, 0xe

    .line 101
    .line 102
    aget v33, v1, v32

    .line 103
    .line 104
    mul-float v34, v15, v33

    .line 105
    .line 106
    add-float v27, v27, v34

    .line 107
    .line 108
    aget v34, v1, v14

    .line 109
    .line 110
    mul-float v3, v3, v34

    .line 111
    .line 112
    const/16 v35, 0x7

    .line 113
    .line 114
    aget v36, v1, v35

    .line 115
    .line 116
    mul-float v7, v7, v36

    .line 117
    .line 118
    add-float/2addr v3, v7

    .line 119
    const/16 v7, 0xb

    .line 120
    .line 121
    aget v37, v1, v7

    .line 122
    .line 123
    mul-float v11, v11, v37

    .line 124
    .line 125
    add-float/2addr v3, v11

    .line 126
    const/16 v11, 0xf

    .line 127
    .line 128
    aget v1, v1, v11

    .line 129
    .line 130
    mul-float/2addr v15, v1

    .line 131
    add-float/2addr v3, v15

    .line 132
    aget v15, v0, v8

    .line 133
    .line 134
    mul-float v38, v15, v4

    .line 135
    .line 136
    aget v39, v0, v20

    .line 137
    .line 138
    mul-float v40, v39, v9

    .line 139
    .line 140
    add-float v38, v38, v40

    .line 141
    .line 142
    aget v40, v0, v28

    .line 143
    .line 144
    mul-float v41, v40, v13

    .line 145
    .line 146
    add-float v38, v38, v41

    .line 147
    .line 148
    aget v41, v0, v35

    .line 149
    .line 150
    mul-float v42, v41, v17

    .line 151
    .line 152
    add-float v38, v38, v42

    .line 153
    .line 154
    mul-float v42, v15, v18

    .line 155
    .line 156
    mul-float v43, v39, v21

    .line 157
    .line 158
    add-float v42, v42, v43

    .line 159
    .line 160
    mul-float v43, v40, v23

    .line 161
    .line 162
    add-float v42, v42, v43

    .line 163
    .line 164
    mul-float v43, v41, v25

    .line 165
    .line 166
    add-float v42, v42, v43

    .line 167
    .line 168
    mul-float v43, v15, v26

    .line 169
    .line 170
    mul-float v44, v39, v29

    .line 171
    .line 172
    add-float v43, v43, v44

    .line 173
    .line 174
    mul-float v44, v40, v31

    .line 175
    .line 176
    add-float v43, v43, v44

    .line 177
    .line 178
    mul-float v44, v41, v33

    .line 179
    .line 180
    add-float v43, v43, v44

    .line 181
    .line 182
    mul-float v15, v15, v34

    .line 183
    .line 184
    mul-float v39, v39, v36

    .line 185
    .line 186
    add-float v15, v15, v39

    .line 187
    .line 188
    mul-float v40, v40, v37

    .line 189
    .line 190
    add-float v15, v15, v40

    .line 191
    .line 192
    mul-float v41, v41, v1

    .line 193
    .line 194
    add-float v15, v15, v41

    .line 195
    .line 196
    aget v39, v0, v12

    .line 197
    .line 198
    mul-float v40, v39, v4

    .line 199
    .line 200
    aget v41, v0, v22

    .line 201
    .line 202
    mul-float v44, v41, v9

    .line 203
    .line 204
    add-float v40, v40, v44

    .line 205
    .line 206
    aget v44, v0, v30

    .line 207
    .line 208
    mul-float v45, v44, v13

    .line 209
    .line 210
    add-float v40, v40, v45

    .line 211
    .line 212
    aget v45, v0, v7

    .line 213
    .line 214
    mul-float v46, v45, v17

    .line 215
    .line 216
    add-float v40, v40, v46

    .line 217
    .line 218
    mul-float v46, v39, v18

    .line 219
    .line 220
    mul-float v47, v41, v21

    .line 221
    .line 222
    add-float v46, v46, v47

    .line 223
    .line 224
    mul-float v47, v44, v23

    .line 225
    .line 226
    add-float v46, v46, v47

    .line 227
    .line 228
    mul-float v47, v45, v25

    .line 229
    .line 230
    add-float v46, v46, v47

    .line 231
    .line 232
    mul-float v47, v39, v26

    .line 233
    .line 234
    mul-float v48, v41, v29

    .line 235
    .line 236
    add-float v47, v47, v48

    .line 237
    .line 238
    mul-float v48, v44, v31

    .line 239
    .line 240
    add-float v47, v47, v48

    .line 241
    .line 242
    mul-float v48, v45, v33

    .line 243
    .line 244
    add-float v47, v47, v48

    .line 245
    .line 246
    mul-float v39, v39, v34

    .line 247
    .line 248
    mul-float v41, v41, v36

    .line 249
    .line 250
    add-float v39, v39, v41

    .line 251
    .line 252
    mul-float v44, v44, v37

    .line 253
    .line 254
    add-float v39, v39, v44

    .line 255
    .line 256
    mul-float v45, v45, v1

    .line 257
    .line 258
    add-float v39, v39, v45

    .line 259
    .line 260
    aget v41, v0, v16

    .line 261
    .line 262
    mul-float v4, v4, v41

    .line 263
    .line 264
    aget v44, v0, v24

    .line 265
    .line 266
    mul-float v9, v9, v44

    .line 267
    .line 268
    add-float/2addr v4, v9

    .line 269
    aget v9, v0, v32

    .line 270
    .line 271
    mul-float/2addr v13, v9

    .line 272
    add-float/2addr v4, v13

    .line 273
    aget v13, v0, v11

    .line 274
    .line 275
    mul-float v17, v17, v13

    .line 276
    .line 277
    add-float v4, v4, v17

    .line 278
    .line 279
    mul-float v18, v18, v41

    .line 280
    .line 281
    mul-float v21, v21, v44

    .line 282
    .line 283
    add-float v18, v18, v21

    .line 284
    .line 285
    mul-float v23, v23, v9

    .line 286
    .line 287
    add-float v18, v18, v23

    .line 288
    .line 289
    mul-float v25, v25, v13

    .line 290
    .line 291
    add-float v18, v18, v25

    .line 292
    .line 293
    mul-float v26, v26, v41

    .line 294
    .line 295
    mul-float v29, v29, v44

    .line 296
    .line 297
    add-float v26, v26, v29

    .line 298
    .line 299
    mul-float v31, v31, v9

    .line 300
    .line 301
    add-float v26, v26, v31

    .line 302
    .line 303
    mul-float v33, v33, v13

    .line 304
    .line 305
    add-float v26, v26, v33

    .line 306
    .line 307
    mul-float v41, v41, v34

    .line 308
    .line 309
    mul-float v44, v44, v36

    .line 310
    .line 311
    add-float v41, v41, v44

    .line 312
    .line 313
    mul-float v9, v9, v37

    .line 314
    .line 315
    add-float v41, v41, v9

    .line 316
    .line 317
    mul-float/2addr v13, v1

    .line 318
    add-float v41, v41, v13

    .line 319
    .line 320
    aput v5, v0, v2

    .line 321
    .line 322
    aput v19, v0, v6

    .line 323
    .line 324
    aput v27, v0, v10

    .line 325
    .line 326
    aput v3, v0, v14

    .line 327
    .line 328
    aput v38, v0, v8

    .line 329
    .line 330
    aput v42, v0, v20

    .line 331
    .line 332
    aput v43, v0, v28

    .line 333
    .line 334
    aput v15, v0, v35

    .line 335
    .line 336
    aput v40, v0, v12

    .line 337
    .line 338
    aput v46, v0, v22

    .line 339
    .line 340
    aput v47, v0, v30

    .line 341
    .line 342
    aput v39, v0, v7

    .line 343
    .line 344
    aput v4, v0, v16

    .line 345
    .line 346
    aput v18, v0, v24

    .line 347
    .line 348
    aput v26, v0, v32

    .line 349
    .line 350
    aput v41, v0, v11

    .line 351
    .line 352
    return-void
.end method

.method public static k([F)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "\n            |"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    aget v1, p0, v1

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const/16 v1, 0x20

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    aget v2, p0, v2

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    aget v2, p0, v2

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const/4 v2, 0x3

    .line 41
    aget v2, p0, v2

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, "|\n            |"

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const/4 v3, 0x4

    .line 52
    aget v3, p0, v3

    .line 53
    .line 54
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x5

    .line 61
    aget v3, p0, v3

    .line 62
    .line 63
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const/4 v3, 0x6

    .line 70
    aget v3, p0, v3

    .line 71
    .line 72
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const/4 v3, 0x7

    .line 79
    aget v3, p0, v3

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const/16 v3, 0x8

    .line 88
    .line 89
    aget v3, p0, v3

    .line 90
    .line 91
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const/16 v3, 0x9

    .line 98
    .line 99
    aget v3, p0, v3

    .line 100
    .line 101
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const/16 v3, 0xa

    .line 108
    .line 109
    aget v3, p0, v3

    .line 110
    .line 111
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const/16 v3, 0xb

    .line 118
    .line 119
    aget v3, p0, v3

    .line 120
    .line 121
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const/16 v2, 0xc

    .line 128
    .line 129
    aget v2, p0, v2

    .line 130
    .line 131
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const/16 v2, 0xd

    .line 138
    .line 139
    aget v2, p0, v2

    .line 140
    .line 141
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const/16 v2, 0xe

    .line 148
    .line 149
    aget v2, p0, v2

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const/16 v1, 0xf

    .line 158
    .line 159
    aget p0, p0, v1

    .line 160
    .line 161
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string p0, "|\n        "

    .line 165
    .line 166
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-static {p0}, Lvc/q;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    return-object p0
.end method

.method public static final l([FFFF)V
    .locals 7

    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x10

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    aget v0, p0, v0

    .line 9
    .line 10
    mul-float/2addr v0, p1

    .line 11
    const/4 v1, 0x4

    .line 12
    aget v1, p0, v1

    .line 13
    .line 14
    mul-float/2addr v1, p2

    .line 15
    add-float/2addr v0, v1

    .line 16
    const/16 v1, 0x8

    .line 17
    .line 18
    aget v1, p0, v1

    .line 19
    .line 20
    mul-float/2addr v1, p3

    .line 21
    add-float/2addr v0, v1

    .line 22
    const/16 v1, 0xc

    .line 23
    .line 24
    aget v2, p0, v1

    .line 25
    .line 26
    add-float/2addr v0, v2

    .line 27
    const/4 v2, 0x1

    .line 28
    aget v2, p0, v2

    .line 29
    .line 30
    mul-float/2addr v2, p1

    .line 31
    const/4 v3, 0x5

    .line 32
    aget v3, p0, v3

    .line 33
    .line 34
    mul-float/2addr v3, p2

    .line 35
    add-float/2addr v2, v3

    .line 36
    const/16 v3, 0x9

    .line 37
    .line 38
    aget v3, p0, v3

    .line 39
    .line 40
    mul-float/2addr v3, p3

    .line 41
    add-float/2addr v2, v3

    .line 42
    const/16 v3, 0xd

    .line 43
    .line 44
    aget v4, p0, v3

    .line 45
    .line 46
    add-float/2addr v2, v4

    .line 47
    const/4 v4, 0x2

    .line 48
    aget v4, p0, v4

    .line 49
    .line 50
    mul-float/2addr v4, p1

    .line 51
    const/4 v5, 0x6

    .line 52
    aget v5, p0, v5

    .line 53
    .line 54
    mul-float/2addr v5, p2

    .line 55
    add-float/2addr v4, v5

    .line 56
    const/16 v5, 0xa

    .line 57
    .line 58
    aget v5, p0, v5

    .line 59
    .line 60
    mul-float/2addr v5, p3

    .line 61
    add-float/2addr v4, v5

    .line 62
    const/16 v5, 0xe

    .line 63
    .line 64
    aget v6, p0, v5

    .line 65
    .line 66
    add-float/2addr v4, v6

    .line 67
    const/4 v6, 0x3

    .line 68
    aget v6, p0, v6

    .line 69
    .line 70
    mul-float/2addr v6, p1

    .line 71
    const/4 p1, 0x7

    .line 72
    aget p1, p0, p1

    .line 73
    .line 74
    mul-float/2addr p1, p2

    .line 75
    add-float/2addr v6, p1

    .line 76
    const/16 p1, 0xb

    .line 77
    .line 78
    aget p1, p0, p1

    .line 79
    .line 80
    mul-float/2addr p1, p3

    .line 81
    add-float/2addr v6, p1

    .line 82
    const/16 p1, 0xf

    .line 83
    .line 84
    aget p2, p0, p1

    .line 85
    .line 86
    add-float/2addr v6, p2

    .line 87
    aput v0, p0, v1

    .line 88
    .line 89
    aput v2, p0, v3

    .line 90
    .line 91
    aput v4, p0, v5

    .line 92
    .line 93
    aput v6, p0, p1

    .line 94
    .line 95
    return-void
.end method

.method public static synthetic m([FFFFILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 5
    .line 6
    move p1, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move p2, v0

    .line 12
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 13
    .line 14
    if-eqz p4, :cond_2

    .line 15
    .line 16
    move p3, v0

    .line 17
    :cond_2
    invoke-static {p0, p1, p2, p3}, La0/i0;->l([FFFF)V

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, La0/i0;->a:[F

    .line 2
    .line 3
    invoke-static {v0, p1}, La0/i0;->d([FLjava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, La0/i0;->a:[F

    .line 2
    .line 3
    invoke-static {v0}, La0/i0;->e([F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic n()[F
    .locals 1

    .line 1
    iget-object v0, p0, La0/i0;->a:[F

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La0/i0;->a:[F

    .line 2
    .line 3
    invoke-static {v0}, La0/i0;->k([F)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
