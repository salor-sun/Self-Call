.class public abstract Lo0/S;
.super Landroidx/compose/ui/layout/m;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/layout/j;
.implements Lo0/Y;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/S$b;,
        Lo0/S$c;
    }
.end annotation


# static fields
.field public static final E:Lo0/S$b;

.field private static final F:Lkotlin/jvm/functions/Function1;


# instance fields
.field private A:Z

.field private final B:Landroidx/compose/ui/layout/m$a;

.field private C:Lo0/w0;

.field private D:Lq/O;

.field private v:Lo0/S$c;

.field private w:Lkotlin/jvm/functions/Function1;

.field private x:Lo0/s0;

.field private y:Z

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo0/S$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo0/S$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo0/S;->E:Lo0/S$b;

    .line 8
    .line 9
    sget-object v0, Lo0/S$a;->r:Lo0/S$a;

    .line 10
    .line 11
    sput-object v0, Lo0/S;->F:Lkotlin/jvm/functions/Function1;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/m;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Landroidx/compose/ui/layout/n;->a(Lo0/S;)Landroidx/compose/ui/layout/m$a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lo0/S;->B:Landroidx/compose/ui/layout/m$a;

    .line 9
    .line 10
    return-void
.end method

.method private final A1(Lq/P;)V
    .locals 13

    .line 1
    iget-object v0, p1, Lq/b0;->b:[Ljava/lang/Object;

    .line 2
    .line 3
    iget-object p1, p1, Lq/b0;->a:[J

    .line 4
    .line 5
    array-length v1, p1

    .line 6
    add-int/lit8 v1, v1, -0x2

    .line 7
    .line 8
    if-ltz v1, :cond_4

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    aget-wide v4, p1, v3

    .line 13
    .line 14
    not-long v6, v4

    .line 15
    const/4 v8, 0x7

    .line 16
    shl-long/2addr v6, v8

    .line 17
    and-long/2addr v6, v4

    .line 18
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    and-long/2addr v6, v8

    .line 24
    cmp-long v6, v6, v8

    .line 25
    .line 26
    if-eqz v6, :cond_3

    .line 27
    .line 28
    sub-int v6, v3, v1

    .line 29
    .line 30
    not-int v6, v6

    .line 31
    ushr-int/lit8 v6, v6, 0x1f

    .line 32
    .line 33
    const/16 v7, 0x8

    .line 34
    .line 35
    rsub-int/lit8 v6, v6, 0x8

    .line 36
    .line 37
    move v8, v2

    .line 38
    :goto_1
    if-ge v8, v6, :cond_2

    .line 39
    .line 40
    const-wide/16 v9, 0xff

    .line 41
    .line 42
    and-long/2addr v9, v4

    .line 43
    const-wide/16 v11, 0x80

    .line 44
    .line 45
    cmp-long v9, v9, v11

    .line 46
    .line 47
    if-gez v9, :cond_1

    .line 48
    .line 49
    shl-int/lit8 v9, v3, 0x3

    .line 50
    .line 51
    add-int/2addr v9, v8

    .line 52
    aget-object v9, v0, v9

    .line 53
    .line 54
    check-cast v9, Lo0/I0;

    .line 55
    .line 56
    invoke-virtual {v9}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    check-cast v9, Lo0/I;

    .line 61
    .line 62
    if-eqz v9, :cond_1

    .line 63
    .line 64
    invoke-virtual {p0}, Lo0/S;->c0()Z

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-eqz v10, :cond_0

    .line 69
    .line 70
    invoke-virtual {v9, v2}, Lo0/I;->p1(Z)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_0
    invoke-virtual {v9, v2}, Lo0/I;->t1(Z)V

    .line 75
    .line 76
    .line 77
    :cond_1
    :goto_2
    shr-long/2addr v4, v7

    .line 78
    add-int/lit8 v8, v8, 0x1

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    if-ne v6, v7, :cond_4

    .line 82
    .line 83
    :cond_3
    if-eq v3, v1, :cond_4

    .line 84
    .line 85
    add-int/lit8 v3, v3, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    return-void
.end method

.method public static final synthetic Q0(Lo0/S;Lo0/s0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lo0/S;->j1(Lo0/s0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Y0(Lo0/S;)Lo0/S$c;
    .locals 0

    .line 1
    invoke-direct {p0}, Lo0/S;->u1()Lo0/S$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final a1(Lo0/I;Landroidx/compose/ui/layout/s;)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v0, Lo0/S;->D:Lq/O;

    .line 6
    .line 7
    const/4 v7, 0x7

    .line 8
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    const/16 v10, 0x8

    .line 14
    .line 15
    if-eqz v2, :cond_b

    .line 16
    .line 17
    iget-object v13, v2, Lq/Z;->c:[Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v2, v2, Lq/Z;->a:[J

    .line 20
    .line 21
    array-length v14, v2

    .line 22
    add-int/lit8 v14, v14, -0x2

    .line 23
    .line 24
    if-ltz v14, :cond_b

    .line 25
    .line 26
    const/4 v15, 0x0

    .line 27
    const-wide/16 v16, 0x80

    .line 28
    .line 29
    :goto_0
    aget-wide v3, v2, v15

    .line 30
    .line 31
    const-wide/16 v18, 0xff

    .line 32
    .line 33
    not-long v5, v3

    .line 34
    shl-long/2addr v5, v7

    .line 35
    and-long/2addr v5, v3

    .line 36
    and-long/2addr v5, v8

    .line 37
    cmp-long v5, v5, v8

    .line 38
    .line 39
    if-eqz v5, :cond_a

    .line 40
    .line 41
    sub-int v5, v15, v14

    .line 42
    .line 43
    not-int v5, v5

    .line 44
    ushr-int/lit8 v5, v5, 0x1f

    .line 45
    .line 46
    rsub-int/lit8 v5, v5, 0x8

    .line 47
    .line 48
    const/4 v6, 0x0

    .line 49
    :goto_1
    if-ge v6, v5, :cond_9

    .line 50
    .line 51
    and-long v20, v3, v18

    .line 52
    .line 53
    cmp-long v20, v20, v16

    .line 54
    .line 55
    if-gez v20, :cond_8

    .line 56
    .line 57
    shl-int/lit8 v20, v15, 0x3

    .line 58
    .line 59
    add-int v20, v20, v6

    .line 60
    .line 61
    aget-object v20, v13, v20

    .line 62
    .line 63
    move/from16 v21, v7

    .line 64
    .line 65
    move-object/from16 v7, v20

    .line 66
    .line 67
    check-cast v7, Lq/P;

    .line 68
    .line 69
    move-wide/from16 v22, v8

    .line 70
    .line 71
    iget-object v8, v7, Lq/b0;->b:[Ljava/lang/Object;

    .line 72
    .line 73
    iget-object v9, v7, Lq/b0;->a:[J

    .line 74
    .line 75
    array-length v12, v9

    .line 76
    add-int/lit8 v12, v12, -0x2

    .line 77
    .line 78
    if-ltz v12, :cond_6

    .line 79
    .line 80
    move/from16 v24, v10

    .line 81
    .line 82
    const/4 v10, 0x0

    .line 83
    :goto_2
    move/from16 v25, v12

    .line 84
    .line 85
    aget-wide v11, v9, v10

    .line 86
    .line 87
    move-object/from16 v26, v2

    .line 88
    .line 89
    move-wide/from16 v27, v3

    .line 90
    .line 91
    not-long v2, v11

    .line 92
    shl-long v2, v2, v21

    .line 93
    .line 94
    and-long/2addr v2, v11

    .line 95
    and-long v2, v2, v22

    .line 96
    .line 97
    cmp-long v2, v2, v22

    .line 98
    .line 99
    if-eqz v2, :cond_5

    .line 100
    .line 101
    sub-int v2, v10, v25

    .line 102
    .line 103
    not-int v2, v2

    .line 104
    ushr-int/lit8 v2, v2, 0x1f

    .line 105
    .line 106
    rsub-int/lit8 v2, v2, 0x8

    .line 107
    .line 108
    const/4 v3, 0x0

    .line 109
    :goto_3
    if-ge v3, v2, :cond_4

    .line 110
    .line 111
    and-long v29, v11, v18

    .line 112
    .line 113
    cmp-long v4, v29, v16

    .line 114
    .line 115
    if-gez v4, :cond_2

    .line 116
    .line 117
    shl-int/lit8 v4, v10, 0x3

    .line 118
    .line 119
    add-int/2addr v4, v3

    .line 120
    aget-object v29, v8, v4

    .line 121
    .line 122
    check-cast v29, Lo0/I0;

    .line 123
    .line 124
    invoke-virtual/range {v29 .. v29}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v29

    .line 128
    check-cast v29, Lo0/I;

    .line 129
    .line 130
    move/from16 v30, v3

    .line 131
    .line 132
    if-eqz v29, :cond_1

    .line 133
    .line 134
    invoke-virtual/range {v29 .. v29}, Lo0/I;->a()Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    move/from16 v29, v6

    .line 139
    .line 140
    const/4 v6, 0x1

    .line 141
    if-ne v3, v6, :cond_0

    .line 142
    .line 143
    const/4 v6, 0x1

    .line 144
    goto :goto_5

    .line 145
    :cond_0
    :goto_4
    const/4 v6, 0x0

    .line 146
    goto :goto_5

    .line 147
    :cond_1
    move/from16 v29, v6

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :goto_5
    if-nez v6, :cond_3

    .line 151
    .line 152
    invoke-virtual {v7, v4}, Lq/P;->A(I)V

    .line 153
    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_2
    move/from16 v30, v3

    .line 157
    .line 158
    move/from16 v29, v6

    .line 159
    .line 160
    :cond_3
    :goto_6
    shr-long v11, v11, v24

    .line 161
    .line 162
    add-int/lit8 v3, v30, 0x1

    .line 163
    .line 164
    move/from16 v6, v29

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_4
    move/from16 v29, v6

    .line 168
    .line 169
    move/from16 v3, v24

    .line 170
    .line 171
    if-ne v2, v3, :cond_7

    .line 172
    .line 173
    :goto_7
    move/from16 v12, v25

    .line 174
    .line 175
    goto :goto_8

    .line 176
    :cond_5
    move/from16 v29, v6

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :goto_8
    if-eq v10, v12, :cond_7

    .line 180
    .line 181
    add-int/lit8 v10, v10, 0x1

    .line 182
    .line 183
    move-object/from16 v2, v26

    .line 184
    .line 185
    move-wide/from16 v3, v27

    .line 186
    .line 187
    move/from16 v6, v29

    .line 188
    .line 189
    const/16 v24, 0x8

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_6
    move-object/from16 v26, v2

    .line 193
    .line 194
    move-wide/from16 v27, v3

    .line 195
    .line 196
    move/from16 v29, v6

    .line 197
    .line 198
    :cond_7
    const/16 v3, 0x8

    .line 199
    .line 200
    goto :goto_9

    .line 201
    :cond_8
    move-object/from16 v26, v2

    .line 202
    .line 203
    move-wide/from16 v27, v3

    .line 204
    .line 205
    move/from16 v29, v6

    .line 206
    .line 207
    move/from16 v21, v7

    .line 208
    .line 209
    move-wide/from16 v22, v8

    .line 210
    .line 211
    move v3, v10

    .line 212
    :goto_9
    shr-long v6, v27, v3

    .line 213
    .line 214
    add-int/lit8 v2, v29, 0x1

    .line 215
    .line 216
    move v10, v3

    .line 217
    move-wide v3, v6

    .line 218
    move/from16 v7, v21

    .line 219
    .line 220
    move-wide/from16 v8, v22

    .line 221
    .line 222
    move v6, v2

    .line 223
    move-object/from16 v2, v26

    .line 224
    .line 225
    goto/16 :goto_1

    .line 226
    .line 227
    :cond_9
    move-object/from16 v26, v2

    .line 228
    .line 229
    move/from16 v21, v7

    .line 230
    .line 231
    move-wide/from16 v22, v8

    .line 232
    .line 233
    move v3, v10

    .line 234
    if-ne v5, v3, :cond_c

    .line 235
    .line 236
    goto :goto_a

    .line 237
    :cond_a
    move-object/from16 v26, v2

    .line 238
    .line 239
    move/from16 v21, v7

    .line 240
    .line 241
    move-wide/from16 v22, v8

    .line 242
    .line 243
    :goto_a
    if-eq v15, v14, :cond_c

    .line 244
    .line 245
    add-int/lit8 v15, v15, 0x1

    .line 246
    .line 247
    move/from16 v7, v21

    .line 248
    .line 249
    move-wide/from16 v8, v22

    .line 250
    .line 251
    move-object/from16 v2, v26

    .line 252
    .line 253
    const/16 v10, 0x8

    .line 254
    .line 255
    goto/16 :goto_0

    .line 256
    .line 257
    :cond_b
    move/from16 v21, v7

    .line 258
    .line 259
    move-wide/from16 v22, v8

    .line 260
    .line 261
    const-wide/16 v16, 0x80

    .line 262
    .line 263
    const-wide/16 v18, 0xff

    .line 264
    .line 265
    :cond_c
    iget-object v2, v0, Lo0/S;->D:Lq/O;

    .line 266
    .line 267
    if-eqz v2, :cond_10

    .line 268
    .line 269
    iget-object v3, v2, Lq/Z;->a:[J

    .line 270
    .line 271
    array-length v4, v3

    .line 272
    add-int/lit8 v4, v4, -0x2

    .line 273
    .line 274
    if-ltz v4, :cond_10

    .line 275
    .line 276
    const/4 v5, 0x0

    .line 277
    :goto_b
    aget-wide v6, v3, v5

    .line 278
    .line 279
    not-long v8, v6

    .line 280
    shl-long v8, v8, v21

    .line 281
    .line 282
    and-long/2addr v8, v6

    .line 283
    and-long v8, v8, v22

    .line 284
    .line 285
    cmp-long v8, v8, v22

    .line 286
    .line 287
    if-eqz v8, :cond_f

    .line 288
    .line 289
    sub-int v8, v5, v4

    .line 290
    .line 291
    not-int v8, v8

    .line 292
    ushr-int/lit8 v8, v8, 0x1f

    .line 293
    .line 294
    const/16 v24, 0x8

    .line 295
    .line 296
    rsub-int/lit8 v10, v8, 0x8

    .line 297
    .line 298
    const/4 v8, 0x0

    .line 299
    :goto_c
    if-ge v8, v10, :cond_e

    .line 300
    .line 301
    and-long v11, v6, v18

    .line 302
    .line 303
    cmp-long v9, v11, v16

    .line 304
    .line 305
    if-gez v9, :cond_d

    .line 306
    .line 307
    shl-int/lit8 v9, v5, 0x3

    .line 308
    .line 309
    add-int/2addr v9, v8

    .line 310
    iget-object v11, v2, Lq/Z;->b:[Ljava/lang/Object;

    .line 311
    .line 312
    aget-object v11, v11, v9

    .line 313
    .line 314
    iget-object v12, v2, Lq/Z;->c:[Ljava/lang/Object;

    .line 315
    .line 316
    aget-object v12, v12, v9

    .line 317
    .line 318
    check-cast v12, Lq/P;

    .line 319
    .line 320
    check-cast v11, Landroidx/compose/ui/layout/s;

    .line 321
    .line 322
    invoke-virtual {v12}, Lq/b0;->d()Z

    .line 323
    .line 324
    .line 325
    move-result v11

    .line 326
    if-eqz v11, :cond_d

    .line 327
    .line 328
    invoke-virtual {v2, v9}, Lq/O;->v(I)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    :cond_d
    const/16 v9, 0x8

    .line 332
    .line 333
    shr-long/2addr v6, v9

    .line 334
    add-int/lit8 v8, v8, 0x1

    .line 335
    .line 336
    goto :goto_c

    .line 337
    :cond_e
    const/16 v9, 0x8

    .line 338
    .line 339
    if-ne v10, v9, :cond_10

    .line 340
    .line 341
    goto :goto_d

    .line 342
    :cond_f
    const/16 v9, 0x8

    .line 343
    .line 344
    :goto_d
    if-eq v5, v4, :cond_10

    .line 345
    .line 346
    add-int/lit8 v5, v5, 0x1

    .line 347
    .line 348
    goto :goto_b

    .line 349
    :cond_10
    iget-object v2, v0, Lo0/S;->D:Lq/O;

    .line 350
    .line 351
    const/4 v3, 0x0

    .line 352
    if-nez v2, :cond_11

    .line 353
    .line 354
    new-instance v2, Lq/O;

    .line 355
    .line 356
    const/4 v4, 0x0

    .line 357
    const/4 v6, 0x1

    .line 358
    invoke-direct {v2, v4, v6, v3}, Lq/O;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 359
    .line 360
    .line 361
    iput-object v2, v0, Lo0/S;->D:Lq/O;

    .line 362
    .line 363
    goto :goto_e

    .line 364
    :cond_11
    const/4 v4, 0x0

    .line 365
    const/4 v6, 0x1

    .line 366
    :goto_e
    invoke-virtual {v2, v1}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v5

    .line 370
    if-nez v5, :cond_12

    .line 371
    .line 372
    new-instance v5, Lq/P;

    .line 373
    .line 374
    invoke-direct {v5, v4, v6, v3}, Lq/P;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v2, v1, v5}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 378
    .line 379
    .line 380
    :cond_12
    check-cast v5, Lq/P;

    .line 381
    .line 382
    new-instance v1, Lo0/I0;

    .line 383
    .line 384
    move-object/from16 v2, p1

    .line 385
    .line 386
    invoke-direct {v1, v2}, Lo0/I0;-><init>(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v5, v1}, Lq/P;->w(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    return-void
.end method

.method private final d1(Lo0/s0;JJ)V
    .locals 11

    .line 1
    iget-object v0, p0, Lo0/S;->D:Lq/O;

    .line 2
    .line 3
    iget-object v1, p0, Lo0/S;->C:Lo0/w0;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Lo0/w0;

    .line 8
    .line 9
    invoke-direct {v1}, Lo0/w0;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lo0/S;->C:Lo0/w0;

    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, Lo0/S;->p1()Lo0/I;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lo0/I;->v0()Lo0/n0;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-interface {v2}, Lo0/n0;->getSnapshotObserver()Lo0/p0;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    sget-object v3, Lo0/S;->F:Lkotlin/jvm/functions/Function1;

    .line 31
    .line 32
    new-instance v4, Lo0/S$d;

    .line 33
    .line 34
    move-object v5, p0

    .line 35
    move-object v10, p1

    .line 36
    move-wide v6, p2

    .line 37
    move-wide v8, p4

    .line 38
    invoke-direct/range {v4 .. v10}, Lo0/S$d;-><init>(Lo0/S;JJLo0/s0;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p1, v3, v4}, Lo0/p0;->h(Lo0/o0;Lkotlin/jvm/functions/Function1;Lab/a;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, Lo0/S;->c0()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {v1, p1, p0, v0}, Lo0/w0;->d(ZLo0/S;Lq/O;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method static synthetic e1(Lo0/S;Lo0/s0;JJILjava/lang/Object;)V
    .locals 6

    .line 1
    if-nez p7, :cond_2

    .line 2
    .line 3
    and-int/lit8 p7, p6, 0x2

    .line 4
    .line 5
    if-eqz p7, :cond_0

    .line 6
    .line 7
    sget-object p2, LK0/n;->b:LK0/n$a;

    .line 8
    .line 9
    invoke-virtual {p2}, LK0/n$a;->a()J

    .line 10
    .line 11
    .line 12
    move-result-wide p2

    .line 13
    :cond_0
    move-wide v2, p2

    .line 14
    and-int/lit8 p2, p6, 0x4

    .line 15
    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    sget-object p2, LK0/r;->b:LK0/r$a;

    .line 19
    .line 20
    invoke-virtual {p2}, LK0/r$a;->a()J

    .line 21
    .line 22
    .line 23
    move-result-wide p4

    .line 24
    :cond_1
    move-object v0, p0

    .line 25
    move-object v1, p1

    .line 26
    move-wide v4, p4

    .line 27
    invoke-direct/range {v0 .. v5}, Lo0/S;->d1(Lo0/s0;JJ)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 32
    .line 33
    const-string p1, "Super calls with default arguments not supported in this target, function: captureRulers-OSxE8f4"

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0
.end method

.method private final j1(Lo0/s0;)V
    .locals 14

    .line 1
    iget-boolean v0, p0, Lo0/S;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p1}, Lo0/s0;->b()Lm0/t;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Lm0/t;->A()Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lo0/S;->D:Lq/O;

    .line 15
    .line 16
    if-nez v0, :cond_6

    .line 17
    .line 18
    if-eqz v1, :cond_5

    .line 19
    .line 20
    iget-object p1, v1, Lq/Z;->c:[Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v0, v1, Lq/Z;->a:[J

    .line 23
    .line 24
    array-length v2, v0

    .line 25
    add-int/lit8 v2, v2, -0x2

    .line 26
    .line 27
    if-ltz v2, :cond_4

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    move v4, v3

    .line 31
    :goto_0
    aget-wide v5, v0, v4

    .line 32
    .line 33
    not-long v7, v5

    .line 34
    const/4 v9, 0x7

    .line 35
    shl-long/2addr v7, v9

    .line 36
    and-long/2addr v7, v5

    .line 37
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    and-long/2addr v7, v9

    .line 43
    cmp-long v7, v7, v9

    .line 44
    .line 45
    if-eqz v7, :cond_3

    .line 46
    .line 47
    sub-int v7, v4, v2

    .line 48
    .line 49
    not-int v7, v7

    .line 50
    ushr-int/lit8 v7, v7, 0x1f

    .line 51
    .line 52
    const/16 v8, 0x8

    .line 53
    .line 54
    rsub-int/lit8 v7, v7, 0x8

    .line 55
    .line 56
    move v9, v3

    .line 57
    :goto_1
    if-ge v9, v7, :cond_2

    .line 58
    .line 59
    const-wide/16 v10, 0xff

    .line 60
    .line 61
    and-long/2addr v10, v5

    .line 62
    const-wide/16 v12, 0x80

    .line 63
    .line 64
    cmp-long v10, v10, v12

    .line 65
    .line 66
    if-gez v10, :cond_1

    .line 67
    .line 68
    shl-int/lit8 v10, v4, 0x3

    .line 69
    .line 70
    add-int/2addr v10, v9

    .line 71
    aget-object v10, p1, v10

    .line 72
    .line 73
    check-cast v10, Lq/P;

    .line 74
    .line 75
    invoke-direct {p0, v10}, Lo0/S;->A1(Lq/P;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    shr-long/2addr v5, v8

    .line 79
    add-int/lit8 v9, v9, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    if-ne v7, v8, :cond_4

    .line 83
    .line 84
    :cond_3
    if-eq v4, v2, :cond_4

    .line 85
    .line 86
    add-int/lit8 v4, v4, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_4
    invoke-virtual {v1}, Lq/O;->k()V

    .line 90
    .line 91
    .line 92
    :cond_5
    :goto_2
    return-void

    .line 93
    :cond_6
    const/4 v11, 0x6

    .line 94
    const/4 v12, 0x0

    .line 95
    const-wide/16 v7, 0x0

    .line 96
    .line 97
    const-wide/16 v9, 0x0

    .line 98
    .line 99
    move-object v5, p0

    .line 100
    move-object v6, p1

    .line 101
    invoke-static/range {v5 .. v12}, Lo0/S;->e1(Lo0/S;Lo0/s0;JJILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, v5, Lo0/S;->w:Lkotlin/jvm/functions/Function1;

    .line 105
    .line 106
    return-void
.end method

.method private final l1(Landroidx/compose/ui/layout/s;)Lo0/S;
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    :goto_0
    iget-object v1, v0, Lo0/S;->C:Lo0/w0;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Lo0/w0;->b(Landroidx/compose/ui/layout/s;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {v0}, Lo0/S;->r1()Lo0/S;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_1
    move-object v0, v1

    .line 22
    goto :goto_0
.end method

.method private final u1()Lo0/S$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/S;->v:Lo0/S$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lo0/S$c;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lo0/S$c;-><init>(Lo0/S;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lo0/S;->v:Lo0/S$c;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final B1(Landroidx/compose/ui/layout/s;F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/S;->C:Lo0/w0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lo0/w0;

    .line 6
    .line 7
    invoke-direct {v0}, Lo0/w0;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lo0/S;->C:Lo0/w0;

    .line 11
    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lo0/w0;->e(Landroidx/compose/ui/layout/s;F)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public abstract C1()V
.end method

.method public D1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/S;->y:Z

    .line 2
    .line 3
    return-void
.end method

.method public final E1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/S;->A:Z

    .line 2
    .line 3
    return-void
.end method

.method public final F1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo0/S;->z:Z

    .line 2
    .line 3
    return-void
.end method

.method public K(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lo0/S;->r1()Lo0/S;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lo0/S;->p1()Lo0/I;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    invoke-virtual {p0}, Lo0/S;->p1()Lo0/I;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {v0, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lo0/S;->D1(Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, Lo0/I;->d0()Lo0/I$e;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move-object v2, v1

    .line 36
    :goto_1
    sget-object v3, Lo0/I$e;->s:Lo0/I$e;

    .line 37
    .line 38
    if-eq v2, v3, :cond_5

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0}, Lo0/I;->d0()Lo0/I$e;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :cond_3
    sget-object v0, Lo0/I$e;->t:Lo0/I$e;

    .line 47
    .line 48
    if-ne v1, v0, :cond_4

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    return-void

    .line 52
    :cond_5
    :goto_2
    invoke-virtual {p0, p1}, Lo0/S;->D1(Z)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final L(Lm0/a;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/S;->o1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, -0x80000000

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lo0/S;->c1(Lm0/a;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-ne p1, v1, :cond_1

    .line 15
    .line 16
    return v1

    .line 17
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m;->s0()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    invoke-static {v0, v1}, LK0/n;->h(J)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    add-int/2addr p1, v0

    .line 26
    return p1
.end method

.method public V0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm0/t;
    .locals 8

    .line 1
    const/high16 v0, -0x1000000

    .line 2
    .line 3
    and-int v1, p1, v0

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    and-int/2addr v0, p2

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v1, "Size("

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, " x "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ") is out of range. Each dimension must be between 0 and 16777215."

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Ll0/a;->b(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    new-instance v1, Lo0/S$e;

    .line 49
    .line 50
    move-object v7, p0

    .line 51
    move v2, p1

    .line 52
    move v3, p2

    .line 53
    move-object v4, p3

    .line 54
    move-object v5, p4

    .line 55
    move-object v6, p5

    .line 56
    invoke-direct/range {v1 .. v7}, Lo0/S$e;-><init>(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lo0/S;)V

    .line 57
    .line 58
    .line 59
    return-object v1
.end method

.method public c0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract c1(Lm0/a;)I
.end method

.method public final k1(Lm0/t;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    iget-object v1, v0, Lo0/S;->D:Lq/O;

    .line 6
    .line 7
    const/4 v7, 0x7

    .line 8
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    const/16 v10, 0x8

    .line 14
    .line 15
    const/4 v11, 0x0

    .line 16
    if-eqz v6, :cond_b

    .line 17
    .line 18
    iget-boolean v12, v0, Lo0/S;->A:Z

    .line 19
    .line 20
    if-eqz v12, :cond_0

    .line 21
    .line 22
    goto/16 :goto_8

    .line 23
    .line 24
    :cond_0
    invoke-interface {v6}, Lm0/t;->A()Lkotlin/jvm/functions/Function1;

    .line 25
    .line 26
    .line 27
    move-result-object v12

    .line 28
    if-nez v12, :cond_5

    .line 29
    .line 30
    if-eqz v1, :cond_11

    .line 31
    .line 32
    iget-object v6, v1, Lq/Z;->c:[Ljava/lang/Object;

    .line 33
    .line 34
    iget-object v12, v1, Lq/Z;->a:[J

    .line 35
    .line 36
    array-length v13, v12

    .line 37
    add-int/lit8 v13, v13, -0x2

    .line 38
    .line 39
    if-ltz v13, :cond_4

    .line 40
    .line 41
    move v14, v11

    .line 42
    const-wide/16 v15, 0x80

    .line 43
    .line 44
    :goto_0
    aget-wide v2, v12, v14

    .line 45
    .line 46
    const-wide/16 v17, 0xff

    .line 47
    .line 48
    not-long v4, v2

    .line 49
    shl-long/2addr v4, v7

    .line 50
    and-long/2addr v4, v2

    .line 51
    and-long/2addr v4, v8

    .line 52
    cmp-long v4, v4, v8

    .line 53
    .line 54
    if-eqz v4, :cond_3

    .line 55
    .line 56
    sub-int v4, v14, v13

    .line 57
    .line 58
    not-int v4, v4

    .line 59
    ushr-int/lit8 v4, v4, 0x1f

    .line 60
    .line 61
    rsub-int/lit8 v4, v4, 0x8

    .line 62
    .line 63
    move v5, v11

    .line 64
    :goto_1
    if-ge v5, v4, :cond_2

    .line 65
    .line 66
    and-long v19, v2, v17

    .line 67
    .line 68
    cmp-long v19, v19, v15

    .line 69
    .line 70
    if-gez v19, :cond_1

    .line 71
    .line 72
    shl-int/lit8 v19, v14, 0x3

    .line 73
    .line 74
    add-int v19, v19, v5

    .line 75
    .line 76
    aget-object v19, v6, v19

    .line 77
    .line 78
    move/from16 v20, v7

    .line 79
    .line 80
    move-object/from16 v7, v19

    .line 81
    .line 82
    check-cast v7, Lq/P;

    .line 83
    .line 84
    invoke-direct {v0, v7}, Lo0/S;->A1(Lq/P;)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_1
    move/from16 v20, v7

    .line 89
    .line 90
    :goto_2
    shr-long/2addr v2, v10

    .line 91
    add-int/lit8 v5, v5, 0x1

    .line 92
    .line 93
    move/from16 v7, v20

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move/from16 v20, v7

    .line 97
    .line 98
    if-ne v4, v10, :cond_4

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_3
    move/from16 v20, v7

    .line 102
    .line 103
    :goto_3
    if-eq v14, v13, :cond_4

    .line 104
    .line 105
    add-int/lit8 v14, v14, 0x1

    .line 106
    .line 107
    move/from16 v7, v20

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_4
    invoke-virtual {v1}, Lq/O;->k()V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_5
    iget-object v1, v0, Lo0/S;->w:Lkotlin/jvm/functions/Function1;

    .line 115
    .line 116
    const/4 v2, 0x1

    .line 117
    if-eq v1, v12, :cond_6

    .line 118
    .line 119
    move v1, v2

    .line 120
    goto :goto_4

    .line 121
    :cond_6
    move v1, v11

    .line 122
    :goto_4
    sget-object v3, LK0/n;->b:LK0/n$a;

    .line 123
    .line 124
    invoke-virtual {v3}, LK0/n$a;->a()J

    .line 125
    .line 126
    .line 127
    move-result-wide v3

    .line 128
    sget-object v5, LK0/r;->b:LK0/r$a;

    .line 129
    .line 130
    invoke-virtual {v5}, LK0/r$a;->a()J

    .line 131
    .line 132
    .line 133
    move-result-wide v7

    .line 134
    if-nez v1, :cond_9

    .line 135
    .line 136
    invoke-direct {v0}, Lo0/S;->u1()Lo0/S$c;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v5}, Lo0/S$c;->a()Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_9

    .line 145
    .line 146
    invoke-virtual {v0}, Lo0/S;->v()Lm0/i;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-static {v1}, Lm0/j;->f(Lm0/i;)J

    .line 151
    .line 152
    .line 153
    move-result-wide v3

    .line 154
    invoke-static {v3, v4}, LK0/o;->d(J)J

    .line 155
    .line 156
    .line 157
    move-result-wide v3

    .line 158
    invoke-interface {v1}, Lm0/i;->g()J

    .line 159
    .line 160
    .line 161
    move-result-wide v7

    .line 162
    invoke-direct {v0}, Lo0/S;->u1()Lo0/S$c;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1}, Lo0/S$c;->b()J

    .line 167
    .line 168
    .line 169
    move-result-wide v9

    .line 170
    invoke-static {v3, v4, v9, v10}, LK0/n;->f(JJ)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_7

    .line 175
    .line 176
    invoke-direct {v0}, Lo0/S;->u1()Lo0/S$c;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v1}, Lo0/S$c;->g()J

    .line 181
    .line 182
    .line 183
    move-result-wide v9

    .line 184
    invoke-static {v7, v8, v9, v10}, LK0/r;->e(JJ)Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-nez v1, :cond_8

    .line 189
    .line 190
    :cond_7
    move v11, v2

    .line 191
    :cond_8
    move v1, v11

    .line 192
    :cond_9
    move-wide v2, v3

    .line 193
    move-wide v4, v7

    .line 194
    if-eqz v1, :cond_11

    .line 195
    .line 196
    iget-object v1, v0, Lo0/S;->x:Lo0/s0;

    .line 197
    .line 198
    if-eqz v1, :cond_a

    .line 199
    .line 200
    invoke-virtual {v1, v6}, Lo0/s0;->c(Lm0/t;)V

    .line 201
    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_a
    new-instance v1, Lo0/s0;

    .line 205
    .line 206
    invoke-direct {v1, v6, v0}, Lo0/s0;-><init>(Lm0/t;Lo0/S;)V

    .line 207
    .line 208
    .line 209
    iput-object v1, v0, Lo0/S;->x:Lo0/s0;

    .line 210
    .line 211
    :goto_5
    invoke-direct/range {v0 .. v5}, Lo0/S;->d1(Lo0/s0;JJ)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v6}, Lm0/t;->A()Lkotlin/jvm/functions/Function1;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    iput-object v1, v0, Lo0/S;->w:Lkotlin/jvm/functions/Function1;

    .line 219
    .line 220
    return-void

    .line 221
    :cond_b
    move/from16 v20, v7

    .line 222
    .line 223
    const-wide/16 v15, 0x80

    .line 224
    .line 225
    const-wide/16 v17, 0xff

    .line 226
    .line 227
    if-eqz v1, :cond_f

    .line 228
    .line 229
    iget-object v2, v1, Lq/Z;->c:[Ljava/lang/Object;

    .line 230
    .line 231
    iget-object v3, v1, Lq/Z;->a:[J

    .line 232
    .line 233
    array-length v4, v3

    .line 234
    add-int/lit8 v4, v4, -0x2

    .line 235
    .line 236
    if-ltz v4, :cond_f

    .line 237
    .line 238
    move v5, v11

    .line 239
    :goto_6
    aget-wide v6, v3, v5

    .line 240
    .line 241
    not-long v12, v6

    .line 242
    shl-long v12, v12, v20

    .line 243
    .line 244
    and-long/2addr v12, v6

    .line 245
    and-long/2addr v12, v8

    .line 246
    cmp-long v12, v12, v8

    .line 247
    .line 248
    if-eqz v12, :cond_e

    .line 249
    .line 250
    sub-int v12, v5, v4

    .line 251
    .line 252
    not-int v12, v12

    .line 253
    ushr-int/lit8 v12, v12, 0x1f

    .line 254
    .line 255
    rsub-int/lit8 v12, v12, 0x8

    .line 256
    .line 257
    move v13, v11

    .line 258
    :goto_7
    if-ge v13, v12, :cond_d

    .line 259
    .line 260
    and-long v21, v6, v17

    .line 261
    .line 262
    cmp-long v14, v21, v15

    .line 263
    .line 264
    if-gez v14, :cond_c

    .line 265
    .line 266
    shl-int/lit8 v14, v5, 0x3

    .line 267
    .line 268
    add-int/2addr v14, v13

    .line 269
    aget-object v14, v2, v14

    .line 270
    .line 271
    check-cast v14, Lq/P;

    .line 272
    .line 273
    invoke-direct {v0, v14}, Lo0/S;->A1(Lq/P;)V

    .line 274
    .line 275
    .line 276
    :cond_c
    shr-long/2addr v6, v10

    .line 277
    add-int/lit8 v13, v13, 0x1

    .line 278
    .line 279
    goto :goto_7

    .line 280
    :cond_d
    if-ne v12, v10, :cond_f

    .line 281
    .line 282
    :cond_e
    if-eq v5, v4, :cond_f

    .line 283
    .line 284
    add-int/lit8 v5, v5, 0x1

    .line 285
    .line 286
    goto :goto_6

    .line 287
    :cond_f
    if-eqz v1, :cond_10

    .line 288
    .line 289
    invoke-virtual {v1}, Lq/O;->k()V

    .line 290
    .line 291
    .line 292
    :cond_10
    iget-object v1, v0, Lo0/S;->C:Lo0/w0;

    .line 293
    .line 294
    if-eqz v1, :cond_11

    .line 295
    .line 296
    invoke-virtual {v1}, Lo0/w0;->a()V

    .line 297
    .line 298
    .line 299
    :cond_11
    :goto_8
    return-void
.end method

.method public final m1(Landroidx/compose/ui/layout/s;F)F
    .locals 3

    .line 1
    iget-boolean v0, p0, Lo0/S;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return p2

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    :goto_0
    iget-object v1, v0, Lo0/S;->C:Lo0/w0;

    .line 8
    .line 9
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {v1, p1, v2}, Lo0/w0;->c(Landroidx/compose/ui/layout/s;F)F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    :cond_1
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0}, Lo0/S;->p1()Lo0/I;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-direct {v0, p2, p1}, Lo0/S;->a1(Lo0/I;Landroidx/compose/ui/layout/s;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lo0/S;->v()Lm0/i;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p0}, Lo0/S;->v()Lm0/i;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v2, p2, v0}, Landroidx/compose/ui/layout/s;->a(FLm0/i;Lm0/i;)F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    return p1

    .line 43
    :cond_2
    invoke-virtual {v0}, Lo0/S;->r1()Lo0/S;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    invoke-virtual {p0}, Lo0/S;->p1()Lo0/I;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-direct {v0, v1, p1}, Lo0/S;->a1(Lo0/I;Landroidx/compose/ui/layout/s;)V

    .line 54
    .line 55
    .line 56
    return p2

    .line 57
    :cond_3
    move-object v0, v1

    .line 58
    goto :goto_0
.end method

.method public abstract n1()Lo0/S;
.end method

.method public abstract o1()Z
.end method

.method public abstract p1()Lo0/I;
.end method

.method public abstract q1()Lm0/t;
.end method

.method public abstract r1()Lo0/S;
.end method

.method public final s1()Landroidx/compose/ui/layout/m$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/S;->B:Landroidx/compose/ui/layout/m$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract t1()J
.end method

.method public abstract v()Lm0/i;
.end method

.method protected final v1(Lo0/d0;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lo0/d0;->s2()Lo0/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lo0/d0;->p1()Lo0/I;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1}, Lo0/d0;->p1()Lo0/I;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lo0/d0;->g2()Lo0/b;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Lo0/b;->y()Lo0/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lo0/a;->m()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {p1}, Lo0/d0;->g2()Lo0/b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p1}, Lo0/b;->I()Lo0/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    invoke-interface {p1}, Lo0/b;->y()Lo0/a;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Lo0/a;->m()V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public final w1(Landroidx/compose/ui/layout/s;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lo0/S;->l1(Landroidx/compose/ui/layout/s;)Lo0/S;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lo0/S;->D:Lq/O;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lq/O;->u(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lq/P;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lo0/S;->A1(Lq/P;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public x1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/S;->y:Z

    .line 2
    .line 3
    return v0
.end method

.method public final y1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/S;->A:Z

    .line 2
    .line 3
    return v0
.end method

.method public final z1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo0/S;->z:Z

    .line 2
    .line 3
    return v0
.end method
