.class final LE/S$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/S;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/S$b;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LE/S$b;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "$this$Layout"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "measurables"

    .line 11
    .line 12
    move-object/from16 v3, p2

    .line 13
    .line 14
    invoke-static {v3, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, LE/S$b;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    const-string v6, "Collection contains no element matching the predicate."

    .line 28
    .line 29
    if-eqz v5, :cond_a

    .line 30
    .line 31
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    check-cast v5, Lm0/r;

    .line 36
    .line 37
    invoke-static {v5}, Landroidx/compose/ui/layout/g;->a(Lm0/r;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    invoke-static {v7, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-eqz v7, :cond_9

    .line 46
    .line 47
    move-wide/from16 v8, p3

    .line 48
    .line 49
    invoke-interface {v5, v8, v9}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v8, v9}, LK0/b;->l(J)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-virtual {v2}, Landroidx/compose/ui/layout/m;->C0()I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    sub-int/2addr v4, v5

    .line 62
    invoke-static {}, LE/S;->m()F

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    invoke-interface {v1, v5}, LK0/d;->i0(F)I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    sub-int/2addr v4, v5

    .line 71
    invoke-static {v8, v9}, LK0/b;->n(J)I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    invoke-static {v4, v5}, Lhb/g;->e(II)I

    .line 76
    .line 77
    .line 78
    move-result v11

    .line 79
    iget-object v4, v0, LE/S$b;->b:Ljava/lang/String;

    .line 80
    .line 81
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_8

    .line 90
    .line 91
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    check-cast v5, Lm0/r;

    .line 96
    .line 97
    invoke-static {v5}, Landroidx/compose/ui/layout/g;->a(Lm0/r;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    invoke-static {v7, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_7

    .line 106
    .line 107
    const/16 v14, 0x9

    .line 108
    .line 109
    const/4 v15, 0x0

    .line 110
    const/4 v10, 0x0

    .line 111
    const/4 v12, 0x0

    .line 112
    const/4 v13, 0x0

    .line 113
    invoke-static/range {v8 .. v15}, LK0/b;->d(JIIIIILjava/lang/Object;)J

    .line 114
    .line 115
    .line 116
    move-result-wide v3

    .line 117
    invoke-interface {v5, v3, v4}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    invoke-static {}, Lm0/b;->a()Lm0/f;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-interface {v8, v3}, Lm0/u;->L(Lm0/a;)I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    const/4 v4, 0x1

    .line 130
    const/high16 v5, -0x80000000

    .line 131
    .line 132
    const/4 v6, 0x0

    .line 133
    if-eq v3, v5, :cond_0

    .line 134
    .line 135
    move v7, v4

    .line 136
    goto :goto_2

    .line 137
    :cond_0
    move v7, v6

    .line 138
    :goto_2
    const-string v9, "No baselines for text"

    .line 139
    .line 140
    if-eqz v7, :cond_6

    .line 141
    .line 142
    invoke-static {}, Lm0/b;->b()Lm0/f;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    invoke-interface {v8, v7}, Lm0/u;->L(Lm0/a;)I

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    if-eq v7, v5, :cond_1

    .line 151
    .line 152
    move v10, v4

    .line 153
    goto :goto_3

    .line 154
    :cond_1
    move v10, v6

    .line 155
    :goto_3
    if-eqz v10, :cond_5

    .line 156
    .line 157
    if-ne v3, v7, :cond_2

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_2
    move v4, v6

    .line 161
    :goto_4
    invoke-static/range {p3 .. p4}, LK0/b;->l(J)I

    .line 162
    .line 163
    .line 164
    move-result v7

    .line 165
    invoke-virtual {v2}, Landroidx/compose/ui/layout/m;->C0()I

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    sub-int v11, v7, v9

    .line 170
    .line 171
    if-eqz v4, :cond_4

    .line 172
    .line 173
    invoke-static {}, LE/S;->j()F

    .line 174
    .line 175
    .line 176
    move-result v4

    .line 177
    invoke-interface {v1, v4}, LK0/d;->i0(F)I

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    invoke-virtual {v2}, Landroidx/compose/ui/layout/m;->t0()I

    .line 182
    .line 183
    .line 184
    move-result v7

    .line 185
    invoke-static {v4, v7}, Ljava/lang/Math;->max(II)I

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    invoke-virtual {v8}, Landroidx/compose/ui/layout/m;->t0()I

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    sub-int v7, v4, v7

    .line 194
    .line 195
    div-int/lit8 v7, v7, 0x2

    .line 196
    .line 197
    invoke-static {}, Lm0/b;->a()Lm0/f;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    invoke-interface {v2, v9}, Lm0/u;->L(Lm0/a;)I

    .line 202
    .line 203
    .line 204
    move-result v9

    .line 205
    if-eq v9, v5, :cond_3

    .line 206
    .line 207
    add-int/2addr v3, v7

    .line 208
    sub-int v6, v3, v9

    .line 209
    .line 210
    :cond_3
    :goto_5
    move-object v10, v2

    .line 211
    move v3, v4

    .line 212
    move v12, v6

    .line 213
    move v9, v7

    .line 214
    goto :goto_6

    .line 215
    :cond_4
    invoke-static {}, LE/S;->i()F

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    invoke-interface {v1, v4}, LK0/d;->i0(F)I

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    sub-int/2addr v4, v3

    .line 224
    invoke-static {}, LE/S;->l()F

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    invoke-interface {v1, v3}, LK0/d;->i0(F)I

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    sub-int v7, v4, v3

    .line 233
    .line 234
    invoke-static {}, LE/S;->k()F

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    invoke-interface {v1, v3}, LK0/d;->i0(F)I

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    invoke-virtual {v8}, Landroidx/compose/ui/layout/m;->t0()I

    .line 243
    .line 244
    .line 245
    move-result v4

    .line 246
    add-int/2addr v4, v7

    .line 247
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    invoke-virtual {v2}, Landroidx/compose/ui/layout/m;->t0()I

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    sub-int v3, v4, v3

    .line 256
    .line 257
    div-int/lit8 v6, v3, 0x2

    .line 258
    .line 259
    goto :goto_5

    .line 260
    :goto_6
    invoke-static/range {p3 .. p4}, LK0/b;->l(J)I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    new-instance v5, LE/S$b$a;

    .line 265
    .line 266
    move-object v7, v5

    .line 267
    invoke-direct/range {v7 .. v12}, LE/S$b$a;-><init>(Landroidx/compose/ui/layout/m;ILandroidx/compose/ui/layout/m;II)V

    .line 268
    .line 269
    .line 270
    const/4 v6, 0x4

    .line 271
    const/4 v7, 0x0

    .line 272
    const/4 v4, 0x0

    .line 273
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/j$a;->a(Landroidx/compose/ui/layout/j;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lm0/t;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    return-object v1

    .line 278
    :cond_5
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 279
    .line 280
    invoke-direct {v1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw v1

    .line 284
    :cond_6
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 285
    .line 286
    invoke-direct {v1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    throw v1

    .line 290
    :cond_7
    move-object/from16 v1, p1

    .line 291
    .line 292
    move-wide/from16 v8, p3

    .line 293
    .line 294
    goto/16 :goto_1

    .line 295
    .line 296
    :cond_8
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 297
    .line 298
    invoke-direct {v1, v6}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw v1

    .line 302
    :cond_9
    move-object/from16 v1, p1

    .line 303
    .line 304
    goto/16 :goto_0

    .line 305
    .line 306
    :cond_a
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 307
    .line 308
    invoke-direct {v1, v6}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw v1
.end method
