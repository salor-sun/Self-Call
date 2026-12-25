.class Landroidx/constraintlayout/widget/ConstraintLayout$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR0/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/ConstraintLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "c"
.end annotation


# instance fields
.field a:Landroidx/constraintlayout/widget/ConstraintLayout;

.field b:I

.field c:I

.field d:I

.field e:I

.field f:I

.field g:I

.field final synthetic h:Landroidx/constraintlayout/widget/ConstraintLayout;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_0

    .line 10
    .line 11
    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 20
    .line 21
    invoke-static {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->a(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_1

    .line 30
    .line 31
    :goto_1
    if-ge v1, v0, :cond_1

    .line 32
    .line 33
    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 34
    .line 35
    invoke-static {v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->a(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Landroidx/constraintlayout/widget/c;

    .line 44
    .line 45
    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/widget/c;->j(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    return-void
.end method

.method public final b(LQ0/e;LR0/b$a;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v1}, LQ0/e;->O()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/16 v4, 0x8

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    if-ne v3, v4, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, LQ0/e;->W()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    iput v5, v2, LR0/b$a;->e:I

    .line 26
    .line 27
    iput v5, v2, LR0/b$a;->f:I

    .line 28
    .line 29
    iput v5, v2, LR0/b$a;->g:I

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v3, v2, LR0/b$a;->a:LQ0/e$b;

    .line 33
    .line 34
    iget-object v4, v2, LR0/b$a;->b:LQ0/e$b;

    .line 35
    .line 36
    iget v6, v2, LR0/b$a;->c:I

    .line 37
    .line 38
    iget v7, v2, LR0/b$a;->d:I

    .line 39
    .line 40
    iget v8, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->b:I

    .line 41
    .line 42
    iget v9, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->c:I

    .line 43
    .line 44
    add-int/2addr v8, v9

    .line 45
    iget v9, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->d:I

    .line 46
    .line 47
    invoke-virtual {v1}, LQ0/e;->q()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    check-cast v10, Landroid/view/View;

    .line 52
    .line 53
    sget-object v11, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:[I

    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 56
    .line 57
    .line 58
    move-result v12

    .line 59
    aget v12, v11, v12

    .line 60
    .line 61
    const/4 v13, 0x4

    .line 62
    move/from16 v16, v5

    .line 63
    .line 64
    const/4 v14, 0x3

    .line 65
    const/4 v15, 0x2

    .line 66
    const/4 v5, 0x1

    .line 67
    if-eq v12, v5, :cond_a

    .line 68
    .line 69
    if-eq v12, v15, :cond_9

    .line 70
    .line 71
    if-eq v12, v14, :cond_8

    .line 72
    .line 73
    if-eq v12, v13, :cond_2

    .line 74
    .line 75
    move/from16 v6, v16

    .line 76
    .line 77
    move v9, v6

    .line 78
    goto/16 :goto_5

    .line 79
    .line 80
    :cond_2
    iget v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->f:I

    .line 81
    .line 82
    const/4 v12, -0x2

    .line 83
    invoke-static {v6, v9, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    iget v9, v1, LQ0/e;->l:I

    .line 88
    .line 89
    if-ne v9, v5, :cond_3

    .line 90
    .line 91
    move v9, v5

    .line 92
    goto :goto_0

    .line 93
    :cond_3
    move/from16 v9, v16

    .line 94
    .line 95
    :goto_0
    iget-object v12, v1, LQ0/e;->h:[I

    .line 96
    .line 97
    aput v16, v12, v15

    .line 98
    .line 99
    iget-boolean v13, v2, LR0/b$a;->j:Z

    .line 100
    .line 101
    if-eqz v13, :cond_7

    .line 102
    .line 103
    if-eqz v9, :cond_5

    .line 104
    .line 105
    aget v13, v12, v14

    .line 106
    .line 107
    if-eqz v13, :cond_5

    .line 108
    .line 109
    aget v12, v12, v16

    .line 110
    .line 111
    invoke-virtual {v1}, LQ0/e;->P()I

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    if-ne v12, v13, :cond_4

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_4
    move v12, v5

    .line 119
    goto :goto_2

    .line 120
    :cond_5
    :goto_1
    move/from16 v12, v16

    .line 121
    .line 122
    :goto_2
    if-eqz v9, :cond_6

    .line 123
    .line 124
    if-eqz v12, :cond_7

    .line 125
    .line 126
    :cond_6
    invoke-virtual {v1}, LQ0/e;->P()I

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    const/high16 v9, 0x40000000    # 2.0f

    .line 131
    .line 132
    invoke-static {v6, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    :goto_3
    move/from16 v9, v16

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_7
    :goto_4
    move v9, v5

    .line 140
    goto :goto_5

    .line 141
    :cond_8
    iget v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->f:I

    .line 142
    .line 143
    invoke-virtual {v1}, LQ0/e;->z()I

    .line 144
    .line 145
    .line 146
    move-result v12

    .line 147
    add-int/2addr v9, v12

    .line 148
    const/4 v12, -0x1

    .line 149
    invoke-static {v6, v9, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 150
    .line 151
    .line 152
    move-result v6

    .line 153
    iget-object v9, v1, LQ0/e;->h:[I

    .line 154
    .line 155
    aput v12, v9, v15

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_9
    iget v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->f:I

    .line 159
    .line 160
    const/4 v12, -0x2

    .line 161
    invoke-static {v6, v9, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 162
    .line 163
    .line 164
    move-result v6

    .line 165
    iget-object v9, v1, LQ0/e;->h:[I

    .line 166
    .line 167
    aput v12, v9, v15

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_a
    const/high16 v9, 0x40000000    # 2.0f

    .line 171
    .line 172
    invoke-static {v6, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    iget-object v9, v1, LQ0/e;->h:[I

    .line 177
    .line 178
    aput v6, v9, v15

    .line 179
    .line 180
    move v6, v12

    .line 181
    goto :goto_3

    .line 182
    :goto_5
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    aget v11, v11, v12

    .line 187
    .line 188
    if-eq v11, v5, :cond_13

    .line 189
    .line 190
    if-eq v11, v15, :cond_12

    .line 191
    .line 192
    if-eq v11, v14, :cond_11

    .line 193
    .line 194
    const/4 v7, 0x4

    .line 195
    if-eq v11, v7, :cond_b

    .line 196
    .line 197
    move/from16 v7, v16

    .line 198
    .line 199
    move v8, v7

    .line 200
    goto/16 :goto_b

    .line 201
    .line 202
    :cond_b
    iget v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->g:I

    .line 203
    .line 204
    const/4 v12, -0x2

    .line 205
    invoke-static {v7, v8, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    iget v8, v1, LQ0/e;->m:I

    .line 210
    .line 211
    if-ne v8, v5, :cond_c

    .line 212
    .line 213
    move v8, v5

    .line 214
    goto :goto_6

    .line 215
    :cond_c
    move/from16 v8, v16

    .line 216
    .line 217
    :goto_6
    iget-object v11, v1, LQ0/e;->h:[I

    .line 218
    .line 219
    aput v16, v11, v14

    .line 220
    .line 221
    iget-boolean v12, v2, LR0/b$a;->j:Z

    .line 222
    .line 223
    if-eqz v12, :cond_10

    .line 224
    .line 225
    if-eqz v8, :cond_e

    .line 226
    .line 227
    aget v12, v11, v15

    .line 228
    .line 229
    if-eqz v12, :cond_e

    .line 230
    .line 231
    aget v11, v11, v5

    .line 232
    .line 233
    invoke-virtual {v1}, LQ0/e;->v()I

    .line 234
    .line 235
    .line 236
    move-result v12

    .line 237
    if-ne v11, v12, :cond_d

    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_d
    move v11, v5

    .line 241
    goto :goto_8

    .line 242
    :cond_e
    :goto_7
    move/from16 v11, v16

    .line 243
    .line 244
    :goto_8
    if-eqz v8, :cond_f

    .line 245
    .line 246
    if-eqz v11, :cond_10

    .line 247
    .line 248
    :cond_f
    invoke-virtual {v1}, LQ0/e;->v()I

    .line 249
    .line 250
    .line 251
    move-result v7

    .line 252
    const/high16 v8, 0x40000000    # 2.0f

    .line 253
    .line 254
    invoke-static {v7, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 255
    .line 256
    .line 257
    move-result v7

    .line 258
    :goto_9
    move/from16 v8, v16

    .line 259
    .line 260
    goto :goto_b

    .line 261
    :cond_10
    :goto_a
    move v8, v5

    .line 262
    goto :goto_b

    .line 263
    :cond_11
    iget v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->g:I

    .line 264
    .line 265
    invoke-virtual {v1}, LQ0/e;->N()I

    .line 266
    .line 267
    .line 268
    move-result v11

    .line 269
    add-int/2addr v8, v11

    .line 270
    const/4 v12, -0x1

    .line 271
    invoke-static {v7, v8, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 272
    .line 273
    .line 274
    move-result v7

    .line 275
    iget-object v8, v1, LQ0/e;->h:[I

    .line 276
    .line 277
    aput v12, v8, v14

    .line 278
    .line 279
    goto :goto_9

    .line 280
    :cond_12
    iget v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->g:I

    .line 281
    .line 282
    const/4 v12, -0x2

    .line 283
    invoke-static {v7, v8, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 284
    .line 285
    .line 286
    move-result v7

    .line 287
    iget-object v8, v1, LQ0/e;->h:[I

    .line 288
    .line 289
    aput v12, v8, v14

    .line 290
    .line 291
    goto :goto_a

    .line 292
    :cond_13
    const/high16 v8, 0x40000000    # 2.0f

    .line 293
    .line 294
    invoke-static {v7, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 295
    .line 296
    .line 297
    move-result v11

    .line 298
    iget-object v8, v1, LQ0/e;->h:[I

    .line 299
    .line 300
    aput v7, v8, v14

    .line 301
    .line 302
    move v7, v11

    .line 303
    goto :goto_9

    .line 304
    :goto_b
    sget-object v11, LQ0/e$b;->s:LQ0/e$b;

    .line 305
    .line 306
    if-ne v3, v11, :cond_14

    .line 307
    .line 308
    move v12, v5

    .line 309
    goto :goto_c

    .line 310
    :cond_14
    move/from16 v12, v16

    .line 311
    .line 312
    :goto_c
    if-ne v4, v11, :cond_15

    .line 313
    .line 314
    move v11, v5

    .line 315
    goto :goto_d

    .line 316
    :cond_15
    move/from16 v11, v16

    .line 317
    .line 318
    :goto_d
    sget-object v13, LQ0/e$b;->t:LQ0/e$b;

    .line 319
    .line 320
    move/from16 v17, v14

    .line 321
    .line 322
    if-eq v4, v13, :cond_17

    .line 323
    .line 324
    sget-object v14, LQ0/e$b;->q:LQ0/e$b;

    .line 325
    .line 326
    if-ne v4, v14, :cond_16

    .line 327
    .line 328
    goto :goto_e

    .line 329
    :cond_16
    move/from16 v4, v16

    .line 330
    .line 331
    goto :goto_f

    .line 332
    :cond_17
    :goto_e
    move v4, v5

    .line 333
    :goto_f
    if-eq v3, v13, :cond_19

    .line 334
    .line 335
    sget-object v13, LQ0/e$b;->q:LQ0/e$b;

    .line 336
    .line 337
    if-ne v3, v13, :cond_18

    .line 338
    .line 339
    goto :goto_10

    .line 340
    :cond_18
    move/from16 v3, v16

    .line 341
    .line 342
    goto :goto_11

    .line 343
    :cond_19
    :goto_10
    move v3, v5

    .line 344
    :goto_11
    const/4 v13, 0x0

    .line 345
    if-eqz v12, :cond_1a

    .line 346
    .line 347
    iget v14, v1, LQ0/e;->Q:F

    .line 348
    .line 349
    cmpl-float v14, v14, v13

    .line 350
    .line 351
    if-lez v14, :cond_1a

    .line 352
    .line 353
    move v14, v5

    .line 354
    goto :goto_12

    .line 355
    :cond_1a
    move/from16 v14, v16

    .line 356
    .line 357
    :goto_12
    if-eqz v11, :cond_1b

    .line 358
    .line 359
    move/from16 v18, v13

    .line 360
    .line 361
    iget v13, v1, LQ0/e;->Q:F

    .line 362
    .line 363
    cmpl-float v13, v13, v18

    .line 364
    .line 365
    if-lez v13, :cond_1b

    .line 366
    .line 367
    move v13, v5

    .line 368
    goto :goto_13

    .line 369
    :cond_1b
    move/from16 v13, v16

    .line 370
    .line 371
    :goto_13
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 372
    .line 373
    .line 374
    move-result-object v18

    .line 375
    move/from16 v19, v15

    .line 376
    .line 377
    move-object/from16 v15, v18

    .line 378
    .line 379
    check-cast v15, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 380
    .line 381
    move/from16 v18, v5

    .line 382
    .line 383
    iget-boolean v5, v2, LR0/b$a;->j:Z

    .line 384
    .line 385
    if-nez v5, :cond_1e

    .line 386
    .line 387
    if-eqz v12, :cond_1e

    .line 388
    .line 389
    iget v5, v1, LQ0/e;->l:I

    .line 390
    .line 391
    if-nez v5, :cond_1e

    .line 392
    .line 393
    if-eqz v11, :cond_1e

    .line 394
    .line 395
    iget v5, v1, LQ0/e;->m:I

    .line 396
    .line 397
    if-eqz v5, :cond_1c

    .line 398
    .line 399
    goto :goto_15

    .line 400
    :cond_1c
    move/from16 v8, v16

    .line 401
    .line 402
    move v9, v8

    .line 403
    move v12, v9

    .line 404
    :cond_1d
    :goto_14
    const/4 v0, -0x1

    .line 405
    goto/16 :goto_1c

    .line 406
    .line 407
    :cond_1e
    :goto_15
    instance-of v5, v10, Landroidx/constraintlayout/widget/j;

    .line 408
    .line 409
    if-eqz v5, :cond_1f

    .line 410
    .line 411
    instance-of v5, v1, LQ0/l;

    .line 412
    .line 413
    if-eqz v5, :cond_1f

    .line 414
    .line 415
    move-object v5, v1

    .line 416
    check-cast v5, LQ0/l;

    .line 417
    .line 418
    move-object v11, v10

    .line 419
    check-cast v11, Landroidx/constraintlayout/widget/j;

    .line 420
    .line 421
    invoke-virtual {v11, v5, v6, v7}, Landroidx/constraintlayout/widget/j;->n(LQ0/l;II)V

    .line 422
    .line 423
    .line 424
    goto :goto_16

    .line 425
    :cond_1f
    invoke-virtual {v10, v6, v7}, Landroid/view/View;->measure(II)V

    .line 426
    .line 427
    .line 428
    :goto_16
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 429
    .line 430
    .line 431
    move-result v5

    .line 432
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 433
    .line 434
    .line 435
    move-result v11

    .line 436
    invoke-virtual {v10}, Landroid/view/View;->getBaseline()I

    .line 437
    .line 438
    .line 439
    move-result v12

    .line 440
    if-eqz v9, :cond_20

    .line 441
    .line 442
    iget-object v9, v1, LQ0/e;->h:[I

    .line 443
    .line 444
    aput v5, v9, v16

    .line 445
    .line 446
    aput v11, v9, v19

    .line 447
    .line 448
    goto :goto_17

    .line 449
    :cond_20
    iget-object v9, v1, LQ0/e;->h:[I

    .line 450
    .line 451
    aput v16, v9, v16

    .line 452
    .line 453
    aput v16, v9, v19

    .line 454
    .line 455
    :goto_17
    if-eqz v8, :cond_21

    .line 456
    .line 457
    iget-object v8, v1, LQ0/e;->h:[I

    .line 458
    .line 459
    aput v11, v8, v18

    .line 460
    .line 461
    aput v5, v8, v17

    .line 462
    .line 463
    goto :goto_18

    .line 464
    :cond_21
    iget-object v8, v1, LQ0/e;->h:[I

    .line 465
    .line 466
    aput v16, v8, v18

    .line 467
    .line 468
    aput v16, v8, v17

    .line 469
    .line 470
    :goto_18
    iget v8, v1, LQ0/e;->o:I

    .line 471
    .line 472
    if-lez v8, :cond_22

    .line 473
    .line 474
    invoke-static {v8, v5}, Ljava/lang/Math;->max(II)I

    .line 475
    .line 476
    .line 477
    move-result v8

    .line 478
    goto :goto_19

    .line 479
    :cond_22
    move v8, v5

    .line 480
    :goto_19
    iget v9, v1, LQ0/e;->p:I

    .line 481
    .line 482
    if-lez v9, :cond_23

    .line 483
    .line 484
    invoke-static {v9, v8}, Ljava/lang/Math;->min(II)I

    .line 485
    .line 486
    .line 487
    move-result v8

    .line 488
    :cond_23
    iget v9, v1, LQ0/e;->r:I

    .line 489
    .line 490
    if-lez v9, :cond_24

    .line 491
    .line 492
    invoke-static {v9, v11}, Ljava/lang/Math;->max(II)I

    .line 493
    .line 494
    .line 495
    move-result v9

    .line 496
    goto :goto_1a

    .line 497
    :cond_24
    move v9, v11

    .line 498
    :goto_1a
    iget v0, v1, LQ0/e;->s:I

    .line 499
    .line 500
    if-lez v0, :cond_25

    .line 501
    .line 502
    invoke-static {v0, v9}, Ljava/lang/Math;->min(II)I

    .line 503
    .line 504
    .line 505
    move-result v9

    .line 506
    :cond_25
    const/high16 v0, 0x3f000000    # 0.5f

    .line 507
    .line 508
    if-eqz v14, :cond_26

    .line 509
    .line 510
    if-eqz v4, :cond_26

    .line 511
    .line 512
    iget v3, v1, LQ0/e;->Q:F

    .line 513
    .line 514
    int-to-float v4, v9

    .line 515
    mul-float/2addr v4, v3

    .line 516
    add-float/2addr v4, v0

    .line 517
    float-to-int v8, v4

    .line 518
    goto :goto_1b

    .line 519
    :cond_26
    if-eqz v13, :cond_27

    .line 520
    .line 521
    if-eqz v3, :cond_27

    .line 522
    .line 523
    iget v3, v1, LQ0/e;->Q:F

    .line 524
    .line 525
    int-to-float v4, v8

    .line 526
    div-float/2addr v4, v3

    .line 527
    add-float/2addr v4, v0

    .line 528
    float-to-int v9, v4

    .line 529
    :cond_27
    :goto_1b
    if-ne v5, v8, :cond_28

    .line 530
    .line 531
    if-eq v11, v9, :cond_1d

    .line 532
    .line 533
    :cond_28
    const/high16 v0, 0x40000000    # 2.0f

    .line 534
    .line 535
    if-eq v5, v8, :cond_29

    .line 536
    .line 537
    invoke-static {v8, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 538
    .line 539
    .line 540
    move-result v6

    .line 541
    :cond_29
    if-eq v11, v9, :cond_2a

    .line 542
    .line 543
    invoke-static {v9, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 544
    .line 545
    .line 546
    move-result v7

    .line 547
    :cond_2a
    invoke-virtual {v10, v6, v7}, Landroid/view/View;->measure(II)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 551
    .line 552
    .line 553
    move-result v8

    .line 554
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 555
    .line 556
    .line 557
    move-result v9

    .line 558
    invoke-virtual {v10}, Landroid/view/View;->getBaseline()I

    .line 559
    .line 560
    .line 561
    move-result v12

    .line 562
    goto/16 :goto_14

    .line 563
    .line 564
    :goto_1c
    if-eq v12, v0, :cond_2b

    .line 565
    .line 566
    move/from16 v0, v18

    .line 567
    .line 568
    goto :goto_1d

    .line 569
    :cond_2b
    move/from16 v0, v16

    .line 570
    .line 571
    :goto_1d
    iget v3, v2, LR0/b$a;->c:I

    .line 572
    .line 573
    if-ne v8, v3, :cond_2d

    .line 574
    .line 575
    iget v3, v2, LR0/b$a;->d:I

    .line 576
    .line 577
    if-eq v9, v3, :cond_2c

    .line 578
    .line 579
    goto :goto_1e

    .line 580
    :cond_2c
    move/from16 v5, v16

    .line 581
    .line 582
    goto :goto_1f

    .line 583
    :cond_2d
    :goto_1e
    move/from16 v5, v18

    .line 584
    .line 585
    :goto_1f
    iput-boolean v5, v2, LR0/b$a;->i:Z

    .line 586
    .line 587
    iget-boolean v3, v15, Landroidx/constraintlayout/widget/ConstraintLayout$b;->Y:Z

    .line 588
    .line 589
    if-eqz v3, :cond_2e

    .line 590
    .line 591
    move/from16 v0, v18

    .line 592
    .line 593
    :cond_2e
    if-eqz v0, :cond_2f

    .line 594
    .line 595
    const/4 v3, -0x1

    .line 596
    if-eq v12, v3, :cond_2f

    .line 597
    .line 598
    invoke-virtual {v1}, LQ0/e;->n()I

    .line 599
    .line 600
    .line 601
    move-result v1

    .line 602
    if-eq v1, v12, :cond_2f

    .line 603
    .line 604
    move/from16 v1, v18

    .line 605
    .line 606
    iput-boolean v1, v2, LR0/b$a;->i:Z

    .line 607
    .line 608
    :cond_2f
    iput v8, v2, LR0/b$a;->e:I

    .line 609
    .line 610
    iput v9, v2, LR0/b$a;->f:I

    .line 611
    .line 612
    iput-boolean v0, v2, LR0/b$a;->h:Z

    .line 613
    .line 614
    iput v12, v2, LR0/b$a;->g:I

    .line 615
    .line 616
    return-void
.end method

.method public c(IIIIII)V
    .locals 0

    .line 1
    iput p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->b:I

    .line 2
    .line 3
    iput p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->c:I

    .line 4
    .line 5
    iput p5, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->d:I

    .line 6
    .line 7
    iput p6, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->e:I

    .line 8
    .line 9
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->f:I

    .line 10
    .line 11
    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->g:I

    .line 12
    .line 13
    return-void
.end method
