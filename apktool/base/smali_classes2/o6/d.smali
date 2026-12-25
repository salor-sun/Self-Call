.class public Lo6/d;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# instance fields
.field private A:Ls6/k;

.field private final B:Landroid/content/Context;

.field private C:I

.field private a:Lcom/facebook/react/uimanager/k0;

.field private b:Lcom/facebook/react/uimanager/k0;

.field private c:Lcom/facebook/react/uimanager/k0;

.field private d:Ls6/f;

.field private e:Landroid/graphics/Path;

.field private f:Landroid/graphics/Path;

.field private g:Landroid/graphics/Path;

.field private h:Landroid/graphics/Path;

.field private i:Landroid/graphics/Path;

.field private final j:Landroid/graphics/Path;

.field private k:Landroid/graphics/Path;

.field private l:Landroid/graphics/RectF;

.field private m:Landroid/graphics/RectF;

.field private n:Landroid/graphics/RectF;

.field private o:Landroid/graphics/RectF;

.field private p:Landroid/graphics/PointF;

.field private q:Landroid/graphics/PointF;

.field private r:Landroid/graphics/PointF;

.field private s:Landroid/graphics/PointF;

.field private t:Z

.field private final u:Landroid/graphics/Paint;

.field private v:I

.field private w:Ljava/util/List;

.field private x:I

.field private final y:F

.field private z:Ls6/e;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Path;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lo6/d;->j:Landroid/graphics/Path;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lo6/d;->t:Z

    .line 13
    .line 14
    new-instance v1, Landroid/graphics/Paint;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 21
    .line 22
    iput v0, p0, Lo6/d;->v:I

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lo6/d;->w:Ljava/util/List;

    .line 26
    .line 27
    const/16 v0, 0xff

    .line 28
    .line 29
    iput v0, p0, Lo6/d;->x:I

    .line 30
    .line 31
    const v0, 0x3f4ccccd    # 0.8f

    .line 32
    .line 33
    .line 34
    iput v0, p0, Lo6/d;->y:F

    .line 35
    .line 36
    new-instance v0, Ls6/e;

    .line 37
    .line 38
    invoke-direct {v0}, Ls6/e;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lo6/d;->z:Ls6/e;

    .line 42
    .line 43
    new-instance v0, Ls6/k;

    .line 44
    .line 45
    invoke-direct {v0}, Ls6/k;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lo6/d;->A:Ls6/k;

    .line 49
    .line 50
    const/4 v0, -0x1

    .line 51
    iput v0, p0, Lo6/d;->C:I

    .line 52
    .line 53
    iput-object p1, p0, Lo6/d;->B:Landroid/content/Context;

    .line 54
    .line 55
    return-void
.end method

.method private D()V
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lo6/d;->t:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, v0, Lo6/d;->t:Z

    .line 10
    .line 11
    iget-object v2, v0, Lo6/d;->e:Landroid/graphics/Path;

    .line 12
    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    new-instance v2, Landroid/graphics/Path;

    .line 16
    .line 17
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v2, v0, Lo6/d;->e:Landroid/graphics/Path;

    .line 21
    .line 22
    :cond_1
    iget-object v2, v0, Lo6/d;->f:Landroid/graphics/Path;

    .line 23
    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    new-instance v2, Landroid/graphics/Path;

    .line 27
    .line 28
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v2, v0, Lo6/d;->f:Landroid/graphics/Path;

    .line 32
    .line 33
    :cond_2
    iget-object v2, v0, Lo6/d;->g:Landroid/graphics/Path;

    .line 34
    .line 35
    if-nez v2, :cond_3

    .line 36
    .line 37
    new-instance v2, Landroid/graphics/Path;

    .line 38
    .line 39
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v2, v0, Lo6/d;->g:Landroid/graphics/Path;

    .line 43
    .line 44
    :cond_3
    iget-object v2, v0, Lo6/d;->h:Landroid/graphics/Path;

    .line 45
    .line 46
    if-nez v2, :cond_4

    .line 47
    .line 48
    new-instance v2, Landroid/graphics/Path;

    .line 49
    .line 50
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v2, v0, Lo6/d;->h:Landroid/graphics/Path;

    .line 54
    .line 55
    :cond_4
    iget-object v2, v0, Lo6/d;->k:Landroid/graphics/Path;

    .line 56
    .line 57
    if-nez v2, :cond_5

    .line 58
    .line 59
    new-instance v2, Landroid/graphics/Path;

    .line 60
    .line 61
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object v2, v0, Lo6/d;->k:Landroid/graphics/Path;

    .line 65
    .line 66
    :cond_5
    iget-object v2, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 67
    .line 68
    if-nez v2, :cond_6

    .line 69
    .line 70
    new-instance v2, Landroid/graphics/RectF;

    .line 71
    .line 72
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v2, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 76
    .line 77
    :cond_6
    iget-object v2, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 78
    .line 79
    if-nez v2, :cond_7

    .line 80
    .line 81
    new-instance v2, Landroid/graphics/RectF;

    .line 82
    .line 83
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v2, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 87
    .line 88
    :cond_7
    iget-object v2, v0, Lo6/d;->n:Landroid/graphics/RectF;

    .line 89
    .line 90
    if-nez v2, :cond_8

    .line 91
    .line 92
    new-instance v2, Landroid/graphics/RectF;

    .line 93
    .line 94
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 95
    .line 96
    .line 97
    iput-object v2, v0, Lo6/d;->n:Landroid/graphics/RectF;

    .line 98
    .line 99
    :cond_8
    iget-object v2, v0, Lo6/d;->o:Landroid/graphics/RectF;

    .line 100
    .line 101
    if-nez v2, :cond_9

    .line 102
    .line 103
    new-instance v2, Landroid/graphics/RectF;

    .line 104
    .line 105
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object v2, v0, Lo6/d;->o:Landroid/graphics/RectF;

    .line 109
    .line 110
    :cond_9
    iget-object v2, v0, Lo6/d;->e:Landroid/graphics/Path;

    .line 111
    .line 112
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 113
    .line 114
    .line 115
    iget-object v2, v0, Lo6/d;->f:Landroid/graphics/Path;

    .line 116
    .line 117
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 118
    .line 119
    .line 120
    iget-object v2, v0, Lo6/d;->g:Landroid/graphics/Path;

    .line 121
    .line 122
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 123
    .line 124
    .line 125
    iget-object v2, v0, Lo6/d;->h:Landroid/graphics/Path;

    .line 126
    .line 127
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 128
    .line 129
    .line 130
    iget-object v2, v0, Lo6/d;->k:Landroid/graphics/Path;

    .line 131
    .line 132
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 133
    .line 134
    .line 135
    iget-object v2, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 136
    .line 137
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 142
    .line 143
    .line 144
    iget-object v2, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 145
    .line 146
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 151
    .line 152
    .line 153
    iget-object v2, v0, Lo6/d;->n:Landroid/graphics/RectF;

    .line 154
    .line 155
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 160
    .line 161
    .line 162
    iget-object v2, v0, Lo6/d;->o:Landroid/graphics/RectF;

    .line 163
    .line 164
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0}, Lo6/d;->l()Landroid/graphics/RectF;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-virtual {v0, v1}, Lo6/d;->g(I)I

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    const/4 v4, 0x1

    .line 180
    invoke-virtual {v0, v4}, Lo6/d;->g(I)I

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    const/4 v6, 0x2

    .line 185
    invoke-virtual {v0, v6}, Lo6/d;->g(I)I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    const/4 v8, 0x3

    .line 190
    invoke-virtual {v0, v8}, Lo6/d;->g(I)I

    .line 191
    .line 192
    .line 193
    move-result v9

    .line 194
    const/16 v10, 0x8

    .line 195
    .line 196
    invoke-virtual {v0, v10}, Lo6/d;->g(I)I

    .line 197
    .line 198
    .line 199
    move-result v11

    .line 200
    const/16 v12, 0x9

    .line 201
    .line 202
    invoke-virtual {v0, v12}, Lo6/d;->g(I)I

    .line 203
    .line 204
    .line 205
    move-result v13

    .line 206
    const/16 v14, 0xb

    .line 207
    .line 208
    invoke-virtual {v0, v14}, Lo6/d;->g(I)I

    .line 209
    .line 210
    .line 211
    move-result v15

    .line 212
    move/from16 v16, v1

    .line 213
    .line 214
    const/16 v1, 0xa

    .line 215
    .line 216
    invoke-virtual {v0, v1}, Lo6/d;->g(I)I

    .line 217
    .line 218
    .line 219
    move-result v17

    .line 220
    invoke-direct {v0, v12}, Lo6/d;->t(I)Z

    .line 221
    .line 222
    .line 223
    move-result v12

    .line 224
    if-eqz v12, :cond_a

    .line 225
    .line 226
    move v5, v13

    .line 227
    move v9, v5

    .line 228
    :cond_a
    invoke-direct {v0, v1}, Lo6/d;->t(I)Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    if-eqz v1, :cond_b

    .line 233
    .line 234
    goto :goto_0

    .line 235
    :cond_b
    move/from16 v17, v9

    .line 236
    .line 237
    :goto_0
    invoke-direct {v0, v14}, Lo6/d;->t(I)Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-eqz v1, :cond_c

    .line 242
    .line 243
    goto :goto_1

    .line 244
    :cond_c
    move v15, v5

    .line 245
    :goto_1
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    if-nez v1, :cond_d

    .line 250
    .line 251
    invoke-static {v15}, Landroid/graphics/Color;->alpha(I)I

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-nez v1, :cond_d

    .line 256
    .line 257
    invoke-static {v7}, Landroid/graphics/Color;->alpha(I)I

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-nez v1, :cond_d

    .line 262
    .line 263
    invoke-static/range {v17 .. v17}, Landroid/graphics/Color;->alpha(I)I

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    if-nez v1, :cond_d

    .line 268
    .line 269
    invoke-static {v11}, Landroid/graphics/Color;->alpha(I)I

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-eqz v1, :cond_e

    .line 274
    .line 275
    :cond_d
    iget-object v1, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 276
    .line 277
    iget v3, v1, Landroid/graphics/RectF;->top:F

    .line 278
    .line 279
    iget v5, v2, Landroid/graphics/RectF;->top:F

    .line 280
    .line 281
    add-float/2addr v3, v5

    .line 282
    iput v3, v1, Landroid/graphics/RectF;->top:F

    .line 283
    .line 284
    iget v3, v1, Landroid/graphics/RectF;->bottom:F

    .line 285
    .line 286
    iget v5, v2, Landroid/graphics/RectF;->bottom:F

    .line 287
    .line 288
    sub-float/2addr v3, v5

    .line 289
    iput v3, v1, Landroid/graphics/RectF;->bottom:F

    .line 290
    .line 291
    iget v3, v1, Landroid/graphics/RectF;->left:F

    .line 292
    .line 293
    iget v5, v2, Landroid/graphics/RectF;->left:F

    .line 294
    .line 295
    add-float/2addr v3, v5

    .line 296
    iput v3, v1, Landroid/graphics/RectF;->left:F

    .line 297
    .line 298
    iget v3, v1, Landroid/graphics/RectF;->right:F

    .line 299
    .line 300
    iget v5, v2, Landroid/graphics/RectF;->right:F

    .line 301
    .line 302
    sub-float/2addr v3, v5

    .line 303
    iput v3, v1, Landroid/graphics/RectF;->right:F

    .line 304
    .line 305
    :cond_e
    iget-object v1, v0, Lo6/d;->o:Landroid/graphics/RectF;

    .line 306
    .line 307
    iget v3, v1, Landroid/graphics/RectF;->top:F

    .line 308
    .line 309
    iget v5, v2, Landroid/graphics/RectF;->top:F

    .line 310
    .line 311
    const/high16 v7, 0x3f000000    # 0.5f

    .line 312
    .line 313
    mul-float/2addr v5, v7

    .line 314
    add-float/2addr v3, v5

    .line 315
    iput v3, v1, Landroid/graphics/RectF;->top:F

    .line 316
    .line 317
    iget v3, v1, Landroid/graphics/RectF;->bottom:F

    .line 318
    .line 319
    iget v5, v2, Landroid/graphics/RectF;->bottom:F

    .line 320
    .line 321
    mul-float/2addr v5, v7

    .line 322
    sub-float/2addr v3, v5

    .line 323
    iput v3, v1, Landroid/graphics/RectF;->bottom:F

    .line 324
    .line 325
    iget v3, v1, Landroid/graphics/RectF;->left:F

    .line 326
    .line 327
    iget v5, v2, Landroid/graphics/RectF;->left:F

    .line 328
    .line 329
    mul-float/2addr v5, v7

    .line 330
    add-float/2addr v3, v5

    .line 331
    iput v3, v1, Landroid/graphics/RectF;->left:F

    .line 332
    .line 333
    iget v3, v1, Landroid/graphics/RectF;->right:F

    .line 334
    .line 335
    iget v5, v2, Landroid/graphics/RectF;->right:F

    .line 336
    .line 337
    mul-float/2addr v5, v7

    .line 338
    sub-float/2addr v3, v5

    .line 339
    iput v3, v1, Landroid/graphics/RectF;->right:F

    .line 340
    .line 341
    iget-object v1, v0, Lo6/d;->z:Ls6/e;

    .line 342
    .line 343
    invoke-virtual {v0}, Lo6/d;->getLayoutDirection()I

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    iget-object v5, v0, Lo6/d;->B:Landroid/content/Context;

    .line 348
    .line 349
    iget-object v9, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 350
    .line 351
    invoke-virtual {v9}, Landroid/graphics/RectF;->width()F

    .line 352
    .line 353
    .line 354
    move-result v9

    .line 355
    invoke-static {v9}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 356
    .line 357
    .line 358
    move-result v9

    .line 359
    iget-object v11, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 360
    .line 361
    invoke-virtual {v11}, Landroid/graphics/RectF;->height()F

    .line 362
    .line 363
    .line 364
    move-result v11

    .line 365
    invoke-static {v11}, Lcom/facebook/react/uimanager/J;->g(F)F

    .line 366
    .line 367
    .line 368
    move-result v11

    .line 369
    invoke-virtual {v1, v3, v5, v9, v11}, Ls6/e;->d(ILandroid/content/Context;FF)Ls6/k;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    iput-object v1, v0, Lo6/d;->A:Ls6/k;

    .line 374
    .line 375
    invoke-virtual {v1}, Ls6/k;->c()Ls6/l;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    invoke-virtual {v1}, Ls6/l;->c()Ls6/l;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    iget-object v3, v0, Lo6/d;->A:Ls6/k;

    .line 384
    .line 385
    invoke-virtual {v3}, Ls6/k;->d()Ls6/l;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    invoke-virtual {v3}, Ls6/l;->c()Ls6/l;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    iget-object v5, v0, Lo6/d;->A:Ls6/k;

    .line 394
    .line 395
    invoke-virtual {v5}, Ls6/k;->a()Ls6/l;

    .line 396
    .line 397
    .line 398
    move-result-object v5

    .line 399
    invoke-virtual {v5}, Ls6/l;->c()Ls6/l;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    iget-object v9, v0, Lo6/d;->A:Ls6/k;

    .line 404
    .line 405
    invoke-virtual {v9}, Ls6/k;->b()Ls6/l;

    .line 406
    .line 407
    .line 408
    move-result-object v9

    .line 409
    invoke-virtual {v9}, Ls6/l;->c()Ls6/l;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    invoke-virtual {v1}, Ls6/l;->a()F

    .line 414
    .line 415
    .line 416
    move-result v11

    .line 417
    iget v12, v2, Landroid/graphics/RectF;->left:F

    .line 418
    .line 419
    invoke-virtual {v0, v11, v12}, Lo6/d;->o(FF)F

    .line 420
    .line 421
    .line 422
    move-result v11

    .line 423
    invoke-virtual {v1}, Ls6/l;->b()F

    .line 424
    .line 425
    .line 426
    move-result v12

    .line 427
    iget v13, v2, Landroid/graphics/RectF;->top:F

    .line 428
    .line 429
    invoke-virtual {v0, v12, v13}, Lo6/d;->o(FF)F

    .line 430
    .line 431
    .line 432
    move-result v12

    .line 433
    invoke-virtual {v3}, Ls6/l;->a()F

    .line 434
    .line 435
    .line 436
    move-result v13

    .line 437
    iget v14, v2, Landroid/graphics/RectF;->right:F

    .line 438
    .line 439
    invoke-virtual {v0, v13, v14}, Lo6/d;->o(FF)F

    .line 440
    .line 441
    .line 442
    move-result v13

    .line 443
    invoke-virtual {v3}, Ls6/l;->b()F

    .line 444
    .line 445
    .line 446
    move-result v14

    .line 447
    iget v15, v2, Landroid/graphics/RectF;->top:F

    .line 448
    .line 449
    invoke-virtual {v0, v14, v15}, Lo6/d;->o(FF)F

    .line 450
    .line 451
    .line 452
    move-result v14

    .line 453
    invoke-virtual {v9}, Ls6/l;->a()F

    .line 454
    .line 455
    .line 456
    move-result v15

    .line 457
    move/from16 v17, v4

    .line 458
    .line 459
    iget v4, v2, Landroid/graphics/RectF;->right:F

    .line 460
    .line 461
    invoke-virtual {v0, v15, v4}, Lo6/d;->o(FF)F

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    invoke-virtual {v9}, Ls6/l;->b()F

    .line 466
    .line 467
    .line 468
    move-result v15

    .line 469
    move/from16 v18, v6

    .line 470
    .line 471
    iget v6, v2, Landroid/graphics/RectF;->bottom:F

    .line 472
    .line 473
    invoke-virtual {v0, v15, v6}, Lo6/d;->o(FF)F

    .line 474
    .line 475
    .line 476
    move-result v6

    .line 477
    invoke-virtual {v5}, Ls6/l;->a()F

    .line 478
    .line 479
    .line 480
    move-result v15

    .line 481
    move/from16 v19, v7

    .line 482
    .line 483
    iget v7, v2, Landroid/graphics/RectF;->left:F

    .line 484
    .line 485
    invoke-virtual {v0, v15, v7}, Lo6/d;->o(FF)F

    .line 486
    .line 487
    .line 488
    move-result v7

    .line 489
    invoke-virtual {v5}, Ls6/l;->b()F

    .line 490
    .line 491
    .line 492
    move-result v15

    .line 493
    move/from16 v20, v8

    .line 494
    .line 495
    iget v8, v2, Landroid/graphics/RectF;->bottom:F

    .line 496
    .line 497
    invoke-virtual {v0, v15, v8}, Lo6/d;->o(FF)F

    .line 498
    .line 499
    .line 500
    move-result v8

    .line 501
    iget-object v15, v0, Lo6/d;->e:Landroid/graphics/Path;

    .line 502
    .line 503
    move-object/from16 v21, v1

    .line 504
    .line 505
    iget-object v1, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 506
    .line 507
    move-object/from16 v22, v3

    .line 508
    .line 509
    new-array v3, v10, [F

    .line 510
    .line 511
    aput v11, v3, v16

    .line 512
    .line 513
    aput v12, v3, v17

    .line 514
    .line 515
    aput v13, v3, v18

    .line 516
    .line 517
    aput v14, v3, v20

    .line 518
    .line 519
    const/16 v23, 0x4

    .line 520
    .line 521
    aput v4, v3, v23

    .line 522
    .line 523
    const/16 v24, 0x5

    .line 524
    .line 525
    aput v6, v3, v24

    .line 526
    .line 527
    const/16 v25, 0x6

    .line 528
    .line 529
    aput v7, v3, v25

    .line 530
    .line 531
    const/16 v26, 0x7

    .line 532
    .line 533
    aput v8, v3, v26

    .line 534
    .line 535
    sget-object v10, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 536
    .line 537
    invoke-virtual {v15, v1, v3, v10}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 538
    .line 539
    .line 540
    iget-object v1, v0, Lo6/d;->f:Landroid/graphics/Path;

    .line 541
    .line 542
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 543
    .line 544
    const/4 v15, 0x0

    .line 545
    cmpl-float v3, v3, v15

    .line 546
    .line 547
    const v27, 0x3f4ccccd    # 0.8f

    .line 548
    .line 549
    .line 550
    if-lez v3, :cond_f

    .line 551
    .line 552
    iget-object v3, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 553
    .line 554
    iget v3, v3, Landroid/graphics/RectF;->left:F

    .line 555
    .line 556
    sub-float v3, v3, v27

    .line 557
    .line 558
    :goto_2
    move/from16 v28, v3

    .line 559
    .line 560
    goto :goto_3

    .line 561
    :cond_f
    iget-object v3, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 562
    .line 563
    iget v3, v3, Landroid/graphics/RectF;->left:F

    .line 564
    .line 565
    goto :goto_2

    .line 566
    :goto_3
    iget v3, v2, Landroid/graphics/RectF;->top:F

    .line 567
    .line 568
    cmpl-float v3, v3, v15

    .line 569
    .line 570
    if-lez v3, :cond_10

    .line 571
    .line 572
    iget-object v3, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 573
    .line 574
    iget v3, v3, Landroid/graphics/RectF;->top:F

    .line 575
    .line 576
    sub-float v3, v3, v27

    .line 577
    .line 578
    :goto_4
    move/from16 v29, v3

    .line 579
    .line 580
    goto :goto_5

    .line 581
    :cond_10
    iget-object v3, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 582
    .line 583
    iget v3, v3, Landroid/graphics/RectF;->top:F

    .line 584
    .line 585
    goto :goto_4

    .line 586
    :goto_5
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 587
    .line 588
    cmpl-float v3, v3, v15

    .line 589
    .line 590
    if-lez v3, :cond_11

    .line 591
    .line 592
    iget-object v3, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 593
    .line 594
    iget v3, v3, Landroid/graphics/RectF;->right:F

    .line 595
    .line 596
    add-float v3, v3, v27

    .line 597
    .line 598
    :goto_6
    move/from16 v30, v3

    .line 599
    .line 600
    goto :goto_7

    .line 601
    :cond_11
    iget-object v3, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 602
    .line 603
    iget v3, v3, Landroid/graphics/RectF;->right:F

    .line 604
    .line 605
    goto :goto_6

    .line 606
    :goto_7
    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    .line 607
    .line 608
    cmpl-float v3, v3, v15

    .line 609
    .line 610
    if-lez v3, :cond_12

    .line 611
    .line 612
    iget-object v3, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 613
    .line 614
    iget v3, v3, Landroid/graphics/RectF;->bottom:F

    .line 615
    .line 616
    add-float v3, v3, v27

    .line 617
    .line 618
    :goto_8
    move/from16 v31, v3

    .line 619
    .line 620
    const/16 v3, 0x8

    .line 621
    .line 622
    goto :goto_9

    .line 623
    :cond_12
    iget-object v3, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 624
    .line 625
    iget v3, v3, Landroid/graphics/RectF;->bottom:F

    .line 626
    .line 627
    goto :goto_8

    .line 628
    :goto_9
    new-array v15, v3, [F

    .line 629
    .line 630
    aput v11, v15, v16

    .line 631
    .line 632
    aput v12, v15, v17

    .line 633
    .line 634
    aput v13, v15, v18

    .line 635
    .line 636
    aput v14, v15, v20

    .line 637
    .line 638
    aput v4, v15, v23

    .line 639
    .line 640
    aput v6, v15, v24

    .line 641
    .line 642
    aput v7, v15, v25

    .line 643
    .line 644
    aput v8, v15, v26

    .line 645
    .line 646
    move-object/from16 v27, v1

    .line 647
    .line 648
    move-object/from16 v33, v10

    .line 649
    .line 650
    move-object/from16 v32, v15

    .line 651
    .line 652
    invoke-virtual/range {v27 .. v33}, Landroid/graphics/Path;->addRoundRect(FFFF[FLandroid/graphics/Path$Direction;)V

    .line 653
    .line 654
    .line 655
    move-object/from16 v1, v33

    .line 656
    .line 657
    iget-object v3, v0, Lo6/d;->g:Landroid/graphics/Path;

    .line 658
    .line 659
    iget-object v10, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 660
    .line 661
    invoke-virtual/range {v21 .. v21}, Ls6/l;->a()F

    .line 662
    .line 663
    .line 664
    move-result v15

    .line 665
    invoke-virtual/range {v21 .. v21}, Ls6/l;->b()F

    .line 666
    .line 667
    .line 668
    move-result v27

    .line 669
    invoke-virtual/range {v22 .. v22}, Ls6/l;->a()F

    .line 670
    .line 671
    .line 672
    move-result v28

    .line 673
    invoke-virtual/range {v22 .. v22}, Ls6/l;->b()F

    .line 674
    .line 675
    .line 676
    move-result v29

    .line 677
    invoke-virtual {v9}, Ls6/l;->a()F

    .line 678
    .line 679
    .line 680
    move-result v30

    .line 681
    invoke-virtual {v9}, Ls6/l;->b()F

    .line 682
    .line 683
    .line 684
    move-result v31

    .line 685
    invoke-virtual {v5}, Ls6/l;->a()F

    .line 686
    .line 687
    .line 688
    move-result v32

    .line 689
    invoke-virtual {v5}, Ls6/l;->b()F

    .line 690
    .line 691
    .line 692
    move-result v33

    .line 693
    move/from16 v35, v4

    .line 694
    .line 695
    move-object/from16 v36, v5

    .line 696
    .line 697
    const/16 v4, 0x8

    .line 698
    .line 699
    new-array v5, v4, [F

    .line 700
    .line 701
    aput v15, v5, v16

    .line 702
    .line 703
    aput v27, v5, v17

    .line 704
    .line 705
    aput v28, v5, v18

    .line 706
    .line 707
    aput v29, v5, v20

    .line 708
    .line 709
    aput v30, v5, v23

    .line 710
    .line 711
    aput v31, v5, v24

    .line 712
    .line 713
    aput v32, v5, v25

    .line 714
    .line 715
    aput v33, v5, v26

    .line 716
    .line 717
    invoke-virtual {v3, v10, v5, v1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 718
    .line 719
    .line 720
    iget-object v3, v0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 721
    .line 722
    const/high16 v4, 0x40000000    # 2.0f

    .line 723
    .line 724
    if-eqz v3, :cond_13

    .line 725
    .line 726
    const/16 v5, 0x8

    .line 727
    .line 728
    invoke-virtual {v3, v5}, Lcom/facebook/react/uimanager/k0;->a(I)F

    .line 729
    .line 730
    .line 731
    move-result v3

    .line 732
    div-float v15, v3, v4

    .line 733
    .line 734
    goto :goto_a

    .line 735
    :cond_13
    const/4 v15, 0x0

    .line 736
    :goto_a
    iget-object v3, v0, Lo6/d;->h:Landroid/graphics/Path;

    .line 737
    .line 738
    iget-object v5, v0, Lo6/d;->n:Landroid/graphics/RectF;

    .line 739
    .line 740
    invoke-virtual/range {v21 .. v21}, Ls6/l;->a()F

    .line 741
    .line 742
    .line 743
    move-result v10

    .line 744
    add-float/2addr v10, v15

    .line 745
    invoke-virtual/range {v21 .. v21}, Ls6/l;->b()F

    .line 746
    .line 747
    .line 748
    move-result v27

    .line 749
    add-float v27, v27, v15

    .line 750
    .line 751
    invoke-virtual/range {v22 .. v22}, Ls6/l;->a()F

    .line 752
    .line 753
    .line 754
    move-result v28

    .line 755
    add-float v28, v28, v15

    .line 756
    .line 757
    invoke-virtual/range {v22 .. v22}, Ls6/l;->b()F

    .line 758
    .line 759
    .line 760
    move-result v29

    .line 761
    add-float v29, v29, v15

    .line 762
    .line 763
    invoke-virtual {v9}, Ls6/l;->a()F

    .line 764
    .line 765
    .line 766
    move-result v30

    .line 767
    add-float v30, v30, v15

    .line 768
    .line 769
    invoke-virtual {v9}, Ls6/l;->b()F

    .line 770
    .line 771
    .line 772
    move-result v31

    .line 773
    add-float v31, v31, v15

    .line 774
    .line 775
    invoke-virtual/range {v36 .. v36}, Ls6/l;->a()F

    .line 776
    .line 777
    .line 778
    move-result v32

    .line 779
    add-float v32, v32, v15

    .line 780
    .line 781
    invoke-virtual/range {v36 .. v36}, Ls6/l;->b()F

    .line 782
    .line 783
    .line 784
    move-result v33

    .line 785
    add-float v33, v33, v15

    .line 786
    .line 787
    move/from16 v34, v4

    .line 788
    .line 789
    const/16 v15, 0x8

    .line 790
    .line 791
    new-array v4, v15, [F

    .line 792
    .line 793
    aput v10, v4, v16

    .line 794
    .line 795
    aput v27, v4, v17

    .line 796
    .line 797
    aput v28, v4, v18

    .line 798
    .line 799
    aput v29, v4, v20

    .line 800
    .line 801
    aput v30, v4, v23

    .line 802
    .line 803
    aput v31, v4, v24

    .line 804
    .line 805
    aput v32, v4, v25

    .line 806
    .line 807
    aput v33, v4, v26

    .line 808
    .line 809
    invoke-virtual {v3, v5, v4, v1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 810
    .line 811
    .line 812
    iget-object v3, v0, Lo6/d;->k:Landroid/graphics/Path;

    .line 813
    .line 814
    iget-object v4, v0, Lo6/d;->o:Landroid/graphics/RectF;

    .line 815
    .line 816
    invoke-virtual/range {v21 .. v21}, Ls6/l;->a()F

    .line 817
    .line 818
    .line 819
    move-result v5

    .line 820
    iget v10, v2, Landroid/graphics/RectF;->left:F

    .line 821
    .line 822
    mul-float v10, v10, v19

    .line 823
    .line 824
    sub-float/2addr v5, v10

    .line 825
    invoke-virtual/range {v21 .. v21}, Ls6/l;->b()F

    .line 826
    .line 827
    .line 828
    move-result v10

    .line 829
    iget v15, v2, Landroid/graphics/RectF;->top:F

    .line 830
    .line 831
    mul-float v15, v15, v19

    .line 832
    .line 833
    sub-float/2addr v10, v15

    .line 834
    invoke-virtual/range {v22 .. v22}, Ls6/l;->a()F

    .line 835
    .line 836
    .line 837
    move-result v15

    .line 838
    move/from16 v21, v5

    .line 839
    .line 840
    iget v5, v2, Landroid/graphics/RectF;->right:F

    .line 841
    .line 842
    mul-float v5, v5, v19

    .line 843
    .line 844
    sub-float/2addr v15, v5

    .line 845
    invoke-virtual/range {v22 .. v22}, Ls6/l;->b()F

    .line 846
    .line 847
    .line 848
    move-result v5

    .line 849
    move/from16 v22, v5

    .line 850
    .line 851
    iget v5, v2, Landroid/graphics/RectF;->top:F

    .line 852
    .line 853
    mul-float v5, v5, v19

    .line 854
    .line 855
    sub-float v5, v22, v5

    .line 856
    .line 857
    invoke-virtual {v9}, Ls6/l;->a()F

    .line 858
    .line 859
    .line 860
    move-result v22

    .line 861
    move/from16 v27, v5

    .line 862
    .line 863
    iget v5, v2, Landroid/graphics/RectF;->right:F

    .line 864
    .line 865
    mul-float v5, v5, v19

    .line 866
    .line 867
    sub-float v22, v22, v5

    .line 868
    .line 869
    invoke-virtual {v9}, Ls6/l;->b()F

    .line 870
    .line 871
    .line 872
    move-result v5

    .line 873
    iget v9, v2, Landroid/graphics/RectF;->bottom:F

    .line 874
    .line 875
    mul-float v9, v9, v19

    .line 876
    .line 877
    sub-float/2addr v5, v9

    .line 878
    invoke-virtual/range {v36 .. v36}, Ls6/l;->a()F

    .line 879
    .line 880
    .line 881
    move-result v9

    .line 882
    move/from16 v28, v5

    .line 883
    .line 884
    iget v5, v2, Landroid/graphics/RectF;->left:F

    .line 885
    .line 886
    mul-float v5, v5, v19

    .line 887
    .line 888
    sub-float/2addr v9, v5

    .line 889
    invoke-virtual/range {v36 .. v36}, Ls6/l;->b()F

    .line 890
    .line 891
    .line 892
    move-result v5

    .line 893
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 894
    .line 895
    mul-float v2, v2, v19

    .line 896
    .line 897
    sub-float/2addr v5, v2

    .line 898
    const/16 v2, 0x8

    .line 899
    .line 900
    new-array v2, v2, [F

    .line 901
    .line 902
    aput v21, v2, v16

    .line 903
    .line 904
    aput v10, v2, v17

    .line 905
    .line 906
    aput v15, v2, v18

    .line 907
    .line 908
    aput v27, v2, v20

    .line 909
    .line 910
    aput v22, v2, v23

    .line 911
    .line 912
    aput v28, v2, v24

    .line 913
    .line 914
    aput v9, v2, v25

    .line 915
    .line 916
    aput v5, v2, v26

    .line 917
    .line 918
    invoke-virtual {v3, v4, v2, v1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 919
    .line 920
    .line 921
    iget-object v1, v0, Lo6/d;->p:Landroid/graphics/PointF;

    .line 922
    .line 923
    if-nez v1, :cond_14

    .line 924
    .line 925
    new-instance v1, Landroid/graphics/PointF;

    .line 926
    .line 927
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 928
    .line 929
    .line 930
    iput-object v1, v0, Lo6/d;->p:Landroid/graphics/PointF;

    .line 931
    .line 932
    :cond_14
    iget-object v1, v0, Lo6/d;->p:Landroid/graphics/PointF;

    .line 933
    .line 934
    iget-object v2, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 935
    .line 936
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 937
    .line 938
    iput v3, v1, Landroid/graphics/PointF;->x:F

    .line 939
    .line 940
    iget v2, v2, Landroid/graphics/RectF;->top:F

    .line 941
    .line 942
    iput v2, v1, Landroid/graphics/PointF;->y:F

    .line 943
    .line 944
    float-to-double v4, v3

    .line 945
    float-to-double v9, v2

    .line 946
    mul-float v11, v11, v34

    .line 947
    .line 948
    add-float/2addr v11, v3

    .line 949
    move-wide v15, v4

    .line 950
    float-to-double v4, v11

    .line 951
    mul-float v12, v12, v34

    .line 952
    .line 953
    add-float/2addr v12, v2

    .line 954
    float-to-double v11, v12

    .line 955
    move-object/from16 v31, v1

    .line 956
    .line 957
    iget-object v1, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 958
    .line 959
    move-wide/from16 v19, v4

    .line 960
    .line 961
    iget v4, v1, Landroid/graphics/RectF;->left:F

    .line 962
    .line 963
    float-to-double v4, v4

    .line 964
    iget v1, v1, Landroid/graphics/RectF;->top:F

    .line 965
    .line 966
    move-wide/from16 v23, v4

    .line 967
    .line 968
    float-to-double v4, v1

    .line 969
    move-wide/from16 v25, v4

    .line 970
    .line 971
    float-to-double v3, v3

    .line 972
    float-to-double v1, v2

    .line 973
    move-wide/from16 v29, v1

    .line 974
    .line 975
    move-wide/from16 v27, v3

    .line 976
    .line 977
    move-wide/from16 v17, v9

    .line 978
    .line 979
    move-wide/from16 v21, v11

    .line 980
    .line 981
    invoke-static/range {v15 .. v31}, Lo6/d;->m(DDDDDDDDLandroid/graphics/PointF;)V

    .line 982
    .line 983
    .line 984
    iget-object v1, v0, Lo6/d;->s:Landroid/graphics/PointF;

    .line 985
    .line 986
    if-nez v1, :cond_15

    .line 987
    .line 988
    new-instance v1, Landroid/graphics/PointF;

    .line 989
    .line 990
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 991
    .line 992
    .line 993
    iput-object v1, v0, Lo6/d;->s:Landroid/graphics/PointF;

    .line 994
    .line 995
    :cond_15
    iget-object v1, v0, Lo6/d;->s:Landroid/graphics/PointF;

    .line 996
    .line 997
    iget-object v2, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 998
    .line 999
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 1000
    .line 1001
    iput v3, v1, Landroid/graphics/PointF;->x:F

    .line 1002
    .line 1003
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 1004
    .line 1005
    iput v2, v1, Landroid/graphics/PointF;->y:F

    .line 1006
    .line 1007
    float-to-double v4, v3

    .line 1008
    mul-float v8, v8, v34

    .line 1009
    .line 1010
    sub-float v8, v2, v8

    .line 1011
    .line 1012
    float-to-double v8, v8

    .line 1013
    mul-float v7, v7, v34

    .line 1014
    .line 1015
    add-float/2addr v7, v3

    .line 1016
    float-to-double v10, v7

    .line 1017
    move-wide v15, v4

    .line 1018
    float-to-double v4, v2

    .line 1019
    iget-object v7, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 1020
    .line 1021
    iget v12, v7, Landroid/graphics/RectF;->left:F

    .line 1022
    .line 1023
    move-wide/from16 v21, v4

    .line 1024
    .line 1025
    float-to-double v4, v12

    .line 1026
    iget v7, v7, Landroid/graphics/RectF;->bottom:F

    .line 1027
    .line 1028
    move-wide/from16 v23, v4

    .line 1029
    .line 1030
    float-to-double v4, v7

    .line 1031
    move-wide/from16 v25, v4

    .line 1032
    .line 1033
    float-to-double v3, v3

    .line 1034
    move-object/from16 v31, v1

    .line 1035
    .line 1036
    float-to-double v1, v2

    .line 1037
    move-wide/from16 v29, v1

    .line 1038
    .line 1039
    move-wide/from16 v27, v3

    .line 1040
    .line 1041
    move-wide/from16 v17, v8

    .line 1042
    .line 1043
    move-wide/from16 v19, v10

    .line 1044
    .line 1045
    invoke-static/range {v15 .. v31}, Lo6/d;->m(DDDDDDDDLandroid/graphics/PointF;)V

    .line 1046
    .line 1047
    .line 1048
    iget-object v1, v0, Lo6/d;->q:Landroid/graphics/PointF;

    .line 1049
    .line 1050
    if-nez v1, :cond_16

    .line 1051
    .line 1052
    new-instance v1, Landroid/graphics/PointF;

    .line 1053
    .line 1054
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 1055
    .line 1056
    .line 1057
    iput-object v1, v0, Lo6/d;->q:Landroid/graphics/PointF;

    .line 1058
    .line 1059
    :cond_16
    iget-object v1, v0, Lo6/d;->q:Landroid/graphics/PointF;

    .line 1060
    .line 1061
    iget-object v2, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 1062
    .line 1063
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 1064
    .line 1065
    iput v3, v1, Landroid/graphics/PointF;->x:F

    .line 1066
    .line 1067
    iget v2, v2, Landroid/graphics/RectF;->top:F

    .line 1068
    .line 1069
    iput v2, v1, Landroid/graphics/PointF;->y:F

    .line 1070
    .line 1071
    mul-float v13, v13, v34

    .line 1072
    .line 1073
    sub-float v4, v3, v13

    .line 1074
    .line 1075
    float-to-double v4, v4

    .line 1076
    float-to-double v7, v2

    .line 1077
    float-to-double v9, v3

    .line 1078
    mul-float v14, v14, v34

    .line 1079
    .line 1080
    add-float/2addr v14, v2

    .line 1081
    float-to-double v11, v14

    .line 1082
    iget-object v13, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 1083
    .line 1084
    iget v14, v13, Landroid/graphics/RectF;->right:F

    .line 1085
    .line 1086
    float-to-double v14, v14

    .line 1087
    iget v13, v13, Landroid/graphics/RectF;->top:F

    .line 1088
    .line 1089
    move-wide/from16 v16, v4

    .line 1090
    .line 1091
    float-to-double v4, v13

    .line 1092
    move-wide/from16 v25, v4

    .line 1093
    .line 1094
    float-to-double v3, v3

    .line 1095
    move-object/from16 v31, v1

    .line 1096
    .line 1097
    float-to-double v1, v2

    .line 1098
    move-wide/from16 v29, v1

    .line 1099
    .line 1100
    move-wide/from16 v27, v3

    .line 1101
    .line 1102
    move-wide/from16 v19, v9

    .line 1103
    .line 1104
    move-wide/from16 v21, v11

    .line 1105
    .line 1106
    move-wide/from16 v23, v14

    .line 1107
    .line 1108
    move-wide/from16 v15, v16

    .line 1109
    .line 1110
    move-wide/from16 v17, v7

    .line 1111
    .line 1112
    invoke-static/range {v15 .. v31}, Lo6/d;->m(DDDDDDDDLandroid/graphics/PointF;)V

    .line 1113
    .line 1114
    .line 1115
    iget-object v1, v0, Lo6/d;->r:Landroid/graphics/PointF;

    .line 1116
    .line 1117
    if-nez v1, :cond_17

    .line 1118
    .line 1119
    new-instance v1, Landroid/graphics/PointF;

    .line 1120
    .line 1121
    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    .line 1122
    .line 1123
    .line 1124
    iput-object v1, v0, Lo6/d;->r:Landroid/graphics/PointF;

    .line 1125
    .line 1126
    :cond_17
    iget-object v1, v0, Lo6/d;->r:Landroid/graphics/PointF;

    .line 1127
    .line 1128
    iget-object v2, v0, Lo6/d;->l:Landroid/graphics/RectF;

    .line 1129
    .line 1130
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 1131
    .line 1132
    iput v3, v1, Landroid/graphics/PointF;->x:F

    .line 1133
    .line 1134
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 1135
    .line 1136
    iput v2, v1, Landroid/graphics/PointF;->y:F

    .line 1137
    .line 1138
    mul-float v4, v35, v34

    .line 1139
    .line 1140
    sub-float v4, v3, v4

    .line 1141
    .line 1142
    float-to-double v7, v4

    .line 1143
    mul-float v6, v6, v34

    .line 1144
    .line 1145
    sub-float v4, v2, v6

    .line 1146
    .line 1147
    float-to-double v9, v4

    .line 1148
    float-to-double v11, v3

    .line 1149
    float-to-double v13, v2

    .line 1150
    iget-object v4, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 1151
    .line 1152
    iget v5, v4, Landroid/graphics/RectF;->right:F

    .line 1153
    .line 1154
    float-to-double v5, v5

    .line 1155
    iget v4, v4, Landroid/graphics/RectF;->bottom:F

    .line 1156
    .line 1157
    move-object/from16 v23, v1

    .line 1158
    .line 1159
    float-to-double v0, v4

    .line 1160
    float-to-double v3, v3

    .line 1161
    move-wide/from16 v17, v0

    .line 1162
    .line 1163
    float-to-double v0, v2

    .line 1164
    move-wide/from16 v21, v0

    .line 1165
    .line 1166
    move-wide/from16 v19, v3

    .line 1167
    .line 1168
    move-wide v15, v5

    .line 1169
    invoke-static/range {v7 .. v23}, Lo6/d;->m(DDDDDDDDLandroid/graphics/PointF;)V

    .line 1170
    .line 1171
    .line 1172
    return-void
.end method

.method private E()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/d;->d:Ls6/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lo6/d;->n()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lo6/d;->r(Ls6/f;F)Landroid/graphics/PathEffect;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private F(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/d;->d:Ls6/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    int-to-float p1, p1

    .line 6
    invoke-static {v0, p1}, Lo6/d;->r(Ls6/f;F)Landroid/graphics/PathEffect;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    iget-object v0, p0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private static a(FF)I
    .locals 1

    .line 1
    const v0, 0xffffff

    .line 2
    .line 3
    .line 4
    float-to-int p1, p1

    .line 5
    and-int/2addr p1, v0

    .line 6
    float-to-int p0, p0

    .line 7
    shl-int/lit8 p0, p0, 0x18

    .line 8
    .line 9
    const/high16 v0, -0x1000000

    .line 10
    .line 11
    and-int/2addr p0, v0

    .line 12
    or-int/2addr p0, p1

    .line 13
    return p0
.end method

.method private b(Landroid/graphics/Canvas;IFFFFFFFF)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    new-instance v0, Landroid/graphics/Path;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 18
    .line 19
    .line 20
    iget-object p2, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 21
    .line 22
    invoke-virtual {p2}, Landroid/graphics/Path;->reset()V

    .line 23
    .line 24
    .line 25
    iget-object p2, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 26
    .line 27
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 31
    .line 32
    invoke-virtual {p2, p5, p6}, Landroid/graphics/Path;->lineTo(FF)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 36
    .line 37
    invoke-virtual {p2, p7, p8}, Landroid/graphics/Path;->lineTo(FF)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 41
    .line 42
    invoke-virtual {p2, p9, p10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 43
    .line 44
    .line 45
    iget-object p2, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 46
    .line 47
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 48
    .line 49
    .line 50
    iget-object p2, p0, Lo6/d;->i:Landroid/graphics/Path;

    .line 51
    .line 52
    iget-object p3, p0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 53
    .line 54
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private c(Landroid/graphics/Canvas;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 6
    .line 7
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 10
    .line 11
    .line 12
    iget v2, v0, Lo6/d;->v:I

    .line 13
    .line 14
    iget v3, v0, Lo6/d;->x:I

    .line 15
    .line 16
    invoke-static {v2, v3}, Lo6/d;->u(II)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    iget-object v3, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 27
    .line 28
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object v3, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v2, v0, Lo6/d;->w:Ljava/util/List;

    .line 41
    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_1

    .line 49
    .line 50
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 51
    .line 52
    invoke-direct {v0}, Lo6/d;->f()Landroid/graphics/Shader;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    iget-object v3, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 64
    .line 65
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 66
    .line 67
    .line 68
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-virtual {v0}, Lo6/d;->l()Landroid/graphics/RectF;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 79
    .line 80
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    iget v3, v2, Landroid/graphics/RectF;->top:F

    .line 85
    .line 86
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 91
    .line 92
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    .line 97
    .line 98
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-gtz v4, :cond_2

    .line 103
    .line 104
    if-gtz v6, :cond_2

    .line 105
    .line 106
    if-gtz v5, :cond_2

    .line 107
    .line 108
    if-lez v7, :cond_15

    .line 109
    .line 110
    :cond_2
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const/4 v12, 0x0

    .line 115
    invoke-virtual {v0, v12}, Lo6/d;->g(I)I

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    const/4 v13, 0x1

    .line 120
    invoke-virtual {v0, v13}, Lo6/d;->g(I)I

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    const/4 v14, 0x2

    .line 125
    invoke-virtual {v0, v14}, Lo6/d;->g(I)I

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    const/4 v11, 0x3

    .line 130
    invoke-virtual {v0, v11}, Lo6/d;->g(I)I

    .line 131
    .line 132
    .line 133
    move-result v11

    .line 134
    const/16 v15, 0x9

    .line 135
    .line 136
    invoke-virtual {v0, v15}, Lo6/d;->g(I)I

    .line 137
    .line 138
    .line 139
    move-result v16

    .line 140
    move/from16 v17, v14

    .line 141
    .line 142
    const/16 v14, 0xb

    .line 143
    .line 144
    invoke-virtual {v0, v14}, Lo6/d;->g(I)I

    .line 145
    .line 146
    .line 147
    move-result v18

    .line 148
    const/16 v12, 0xa

    .line 149
    .line 150
    invoke-virtual {v0, v12}, Lo6/d;->g(I)I

    .line 151
    .line 152
    .line 153
    move-result v19

    .line 154
    invoke-direct {v0, v15}, Lo6/d;->t(I)Z

    .line 155
    .line 156
    .line 157
    move-result v15

    .line 158
    if-eqz v15, :cond_3

    .line 159
    .line 160
    move/from16 v9, v16

    .line 161
    .line 162
    move v11, v9

    .line 163
    :cond_3
    invoke-direct {v0, v12}, Lo6/d;->t(I)Z

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    if-eqz v12, :cond_4

    .line 168
    .line 169
    move/from16 v11, v19

    .line 170
    .line 171
    :cond_4
    invoke-direct {v0, v14}, Lo6/d;->t(I)Z

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    if-eqz v12, :cond_5

    .line 176
    .line 177
    move/from16 v9, v18

    .line 178
    .line 179
    :cond_5
    invoke-virtual {v0}, Lo6/d;->getLayoutDirection()I

    .line 180
    .line 181
    .line 182
    move-result v12

    .line 183
    if-ne v12, v13, :cond_6

    .line 184
    .line 185
    move v12, v13

    .line 186
    goto :goto_0

    .line 187
    :cond_6
    const/4 v12, 0x0

    .line 188
    :goto_0
    const/4 v14, 0x4

    .line 189
    invoke-virtual {v0, v14}, Lo6/d;->g(I)I

    .line 190
    .line 191
    .line 192
    move-result v15

    .line 193
    const/4 v13, 0x5

    .line 194
    invoke-virtual {v0, v13}, Lo6/d;->g(I)I

    .line 195
    .line 196
    .line 197
    move-result v18

    .line 198
    invoke-static {}, Lcom/facebook/react/modules/i18nmanager/a;->f()Lcom/facebook/react/modules/i18nmanager/a;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    iget-object v14, v0, Lo6/d;->B:Landroid/content/Context;

    .line 203
    .line 204
    invoke-virtual {v13, v14}, Lcom/facebook/react/modules/i18nmanager/a;->d(Landroid/content/Context;)Z

    .line 205
    .line 206
    .line 207
    move-result v13

    .line 208
    if-eqz v13, :cond_b

    .line 209
    .line 210
    const/4 v13, 0x4

    .line 211
    invoke-direct {v0, v13}, Lo6/d;->t(I)Z

    .line 212
    .line 213
    .line 214
    move-result v13

    .line 215
    if-nez v13, :cond_7

    .line 216
    .line 217
    :goto_1
    const/4 v13, 0x5

    .line 218
    goto :goto_2

    .line 219
    :cond_7
    move v8, v15

    .line 220
    goto :goto_1

    .line 221
    :goto_2
    invoke-direct {v0, v13}, Lo6/d;->t(I)Z

    .line 222
    .line 223
    .line 224
    move-result v13

    .line 225
    if-nez v13, :cond_8

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_8
    move/from16 v10, v18

    .line 229
    .line 230
    :goto_3
    if-eqz v12, :cond_9

    .line 231
    .line 232
    move v13, v10

    .line 233
    goto :goto_4

    .line 234
    :cond_9
    move v13, v8

    .line 235
    :goto_4
    if-eqz v12, :cond_a

    .line 236
    .line 237
    move v10, v8

    .line 238
    :cond_a
    move/from16 v18, v4

    .line 239
    .line 240
    move v8, v13

    .line 241
    goto :goto_a

    .line 242
    :cond_b
    if-eqz v12, :cond_c

    .line 243
    .line 244
    move/from16 v13, v18

    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_c
    move v13, v15

    .line 248
    :goto_5
    if-eqz v12, :cond_d

    .line 249
    .line 250
    :goto_6
    const/4 v14, 0x4

    .line 251
    goto :goto_7

    .line 252
    :cond_d
    move/from16 v15, v18

    .line 253
    .line 254
    goto :goto_6

    .line 255
    :goto_7
    invoke-direct {v0, v14}, Lo6/d;->t(I)Z

    .line 256
    .line 257
    .line 258
    move-result v14

    .line 259
    move/from16 v18, v4

    .line 260
    .line 261
    const/4 v4, 0x5

    .line 262
    invoke-direct {v0, v4}, Lo6/d;->t(I)Z

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    if-eqz v12, :cond_e

    .line 267
    .line 268
    move/from16 v19, v4

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_e
    move/from16 v19, v14

    .line 272
    .line 273
    :goto_8
    if-eqz v12, :cond_f

    .line 274
    .line 275
    goto :goto_9

    .line 276
    :cond_f
    move v14, v4

    .line 277
    :goto_9
    if-eqz v19, :cond_10

    .line 278
    .line 279
    move v8, v13

    .line 280
    :cond_10
    if-eqz v14, :cond_11

    .line 281
    .line 282
    move v10, v15

    .line 283
    :cond_11
    :goto_a
    iget v12, v3, Landroid/graphics/Rect;->left:I

    .line 284
    .line 285
    iget v13, v3, Landroid/graphics/Rect;->top:I

    .line 286
    .line 287
    move/from16 v4, v18

    .line 288
    .line 289
    invoke-static/range {v4 .. v11}, Lo6/d;->e(IIIIIIII)I

    .line 290
    .line 291
    .line 292
    move-result v14

    .line 293
    move v15, v6

    .line 294
    move/from16 v19, v7

    .line 295
    .line 296
    move/from16 v21, v9

    .line 297
    .line 298
    move/from16 v22, v10

    .line 299
    .line 300
    move/from16 v20, v11

    .line 301
    .line 302
    move v11, v5

    .line 303
    if-eqz v14, :cond_16

    .line 304
    .line 305
    invoke-static {v14}, Landroid/graphics/Color;->alpha(I)I

    .line 306
    .line 307
    .line 308
    move-result v4

    .line 309
    if-eqz v4, :cond_15

    .line 310
    .line 311
    iget v4, v3, Landroid/graphics/Rect;->right:I

    .line 312
    .line 313
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 314
    .line 315
    iget-object v5, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 316
    .line 317
    invoke-virtual {v5, v14}, Landroid/graphics/Paint;->setColor(I)V

    .line 318
    .line 319
    .line 320
    iget-object v5, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 321
    .line 322
    sget-object v6, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 323
    .line 324
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 325
    .line 326
    .line 327
    if-lez v18, :cond_12

    .line 328
    .line 329
    iget-object v5, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 330
    .line 331
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    .line 332
    .line 333
    .line 334
    iget v5, v2, Landroid/graphics/RectF;->left:F

    .line 335
    .line 336
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 337
    .line 338
    .line 339
    move-result v5

    .line 340
    invoke-direct {v0, v5}, Lo6/d;->F(I)V

    .line 341
    .line 342
    .line 343
    iget-object v6, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 344
    .line 345
    int-to-float v7, v5

    .line 346
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 347
    .line 348
    .line 349
    iget-object v6, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 350
    .line 351
    div-int/lit8 v5, v5, 0x2

    .line 352
    .line 353
    add-int/2addr v5, v12

    .line 354
    int-to-float v5, v5

    .line 355
    int-to-float v7, v13

    .line 356
    invoke-virtual {v6, v5, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 357
    .line 358
    .line 359
    iget-object v6, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 360
    .line 361
    int-to-float v7, v3

    .line 362
    invoke-virtual {v6, v5, v7}, Landroid/graphics/Path;->lineTo(FF)V

    .line 363
    .line 364
    .line 365
    iget-object v5, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 366
    .line 367
    iget-object v6, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 368
    .line 369
    invoke-virtual {v1, v5, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 370
    .line 371
    .line 372
    :cond_12
    if-lez v11, :cond_13

    .line 373
    .line 374
    iget-object v5, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 375
    .line 376
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    .line 377
    .line 378
    .line 379
    iget v5, v2, Landroid/graphics/RectF;->top:F

    .line 380
    .line 381
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 382
    .line 383
    .line 384
    move-result v5

    .line 385
    invoke-direct {v0, v5}, Lo6/d;->F(I)V

    .line 386
    .line 387
    .line 388
    iget-object v6, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 389
    .line 390
    int-to-float v7, v5

    .line 391
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 392
    .line 393
    .line 394
    iget-object v6, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 395
    .line 396
    int-to-float v7, v12

    .line 397
    div-int/lit8 v5, v5, 0x2

    .line 398
    .line 399
    add-int/2addr v5, v13

    .line 400
    int-to-float v5, v5

    .line 401
    invoke-virtual {v6, v7, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 402
    .line 403
    .line 404
    iget-object v6, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 405
    .line 406
    int-to-float v7, v4

    .line 407
    invoke-virtual {v6, v7, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 408
    .line 409
    .line 410
    iget-object v5, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 411
    .line 412
    iget-object v6, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 413
    .line 414
    invoke-virtual {v1, v5, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 415
    .line 416
    .line 417
    :cond_13
    if-lez v15, :cond_14

    .line 418
    .line 419
    iget-object v5, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 420
    .line 421
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    .line 422
    .line 423
    .line 424
    iget v5, v2, Landroid/graphics/RectF;->right:F

    .line 425
    .line 426
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 427
    .line 428
    .line 429
    move-result v5

    .line 430
    invoke-direct {v0, v5}, Lo6/d;->F(I)V

    .line 431
    .line 432
    .line 433
    iget-object v6, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 434
    .line 435
    int-to-float v7, v5

    .line 436
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 437
    .line 438
    .line 439
    iget-object v6, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 440
    .line 441
    div-int/lit8 v5, v5, 0x2

    .line 442
    .line 443
    sub-int v5, v4, v5

    .line 444
    .line 445
    int-to-float v5, v5

    .line 446
    int-to-float v7, v13

    .line 447
    invoke-virtual {v6, v5, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 448
    .line 449
    .line 450
    iget-object v6, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 451
    .line 452
    int-to-float v7, v3

    .line 453
    invoke-virtual {v6, v5, v7}, Landroid/graphics/Path;->lineTo(FF)V

    .line 454
    .line 455
    .line 456
    iget-object v5, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 457
    .line 458
    iget-object v6, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 459
    .line 460
    invoke-virtual {v1, v5, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 461
    .line 462
    .line 463
    :cond_14
    if-lez v19, :cond_15

    .line 464
    .line 465
    iget-object v5, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 466
    .line 467
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    .line 468
    .line 469
    .line 470
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 471
    .line 472
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    invoke-direct {v0, v2}, Lo6/d;->F(I)V

    .line 477
    .line 478
    .line 479
    iget-object v5, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 480
    .line 481
    int-to-float v6, v2

    .line 482
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 483
    .line 484
    .line 485
    iget-object v5, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 486
    .line 487
    int-to-float v6, v12

    .line 488
    div-int/lit8 v2, v2, 0x2

    .line 489
    .line 490
    sub-int/2addr v3, v2

    .line 491
    int-to-float v2, v3

    .line 492
    invoke-virtual {v5, v6, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 493
    .line 494
    .line 495
    iget-object v3, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 496
    .line 497
    int-to-float v4, v4

    .line 498
    invoke-virtual {v3, v4, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 499
    .line 500
    .line 501
    iget-object v2, v0, Lo6/d;->j:Landroid/graphics/Path;

    .line 502
    .line 503
    iget-object v3, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 504
    .line 505
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 506
    .line 507
    .line 508
    :cond_15
    return-void

    .line 509
    :cond_16
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 510
    .line 511
    const/4 v4, 0x0

    .line 512
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 516
    .line 517
    .line 518
    move-result v14

    .line 519
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 520
    .line 521
    .line 522
    move-result v17

    .line 523
    if-lez v18, :cond_17

    .line 524
    .line 525
    int-to-float v3, v12

    .line 526
    int-to-float v4, v13

    .line 527
    add-int v2, v12, v18

    .line 528
    .line 529
    int-to-float v5, v2

    .line 530
    add-int v2, v13, v11

    .line 531
    .line 532
    int-to-float v6, v2

    .line 533
    add-int v2, v13, v17

    .line 534
    .line 535
    sub-int v7, v2, v19

    .line 536
    .line 537
    int-to-float v7, v7

    .line 538
    int-to-float v10, v2

    .line 539
    move v2, v8

    .line 540
    move v8, v7

    .line 541
    move v7, v5

    .line 542
    move v9, v3

    .line 543
    invoke-direct/range {v0 .. v10}, Lo6/d;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 544
    .line 545
    .line 546
    :cond_17
    if-lez v11, :cond_18

    .line 547
    .line 548
    int-to-float v3, v12

    .line 549
    int-to-float v4, v13

    .line 550
    add-int v0, v12, v18

    .line 551
    .line 552
    int-to-float v5, v0

    .line 553
    add-int v0, v13, v11

    .line 554
    .line 555
    int-to-float v6, v0

    .line 556
    add-int v0, v12, v14

    .line 557
    .line 558
    sub-int v1, v0, v15

    .line 559
    .line 560
    int-to-float v7, v1

    .line 561
    int-to-float v9, v0

    .line 562
    move v8, v6

    .line 563
    move v10, v4

    .line 564
    move-object/from16 v0, p0

    .line 565
    .line 566
    move-object/from16 v1, p1

    .line 567
    .line 568
    move/from16 v2, v21

    .line 569
    .line 570
    invoke-direct/range {v0 .. v10}, Lo6/d;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 571
    .line 572
    .line 573
    :cond_18
    if-lez v15, :cond_19

    .line 574
    .line 575
    add-int v0, v12, v14

    .line 576
    .line 577
    int-to-float v3, v0

    .line 578
    int-to-float v4, v13

    .line 579
    add-int v1, v13, v17

    .line 580
    .line 581
    int-to-float v6, v1

    .line 582
    sub-int/2addr v0, v15

    .line 583
    int-to-float v7, v0

    .line 584
    sub-int v1, v1, v19

    .line 585
    .line 586
    int-to-float v8, v1

    .line 587
    add-int v5, v13, v11

    .line 588
    .line 589
    int-to-float v10, v5

    .line 590
    move v5, v3

    .line 591
    move v9, v7

    .line 592
    move-object/from16 v0, p0

    .line 593
    .line 594
    move-object/from16 v1, p1

    .line 595
    .line 596
    move/from16 v2, v22

    .line 597
    .line 598
    invoke-direct/range {v0 .. v10}, Lo6/d;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 599
    .line 600
    .line 601
    :cond_19
    if-lez v19, :cond_1a

    .line 602
    .line 603
    int-to-float v3, v12

    .line 604
    add-int v13, v13, v17

    .line 605
    .line 606
    int-to-float v4, v13

    .line 607
    add-int/2addr v14, v12

    .line 608
    int-to-float v5, v14

    .line 609
    sub-int/2addr v14, v15

    .line 610
    int-to-float v7, v14

    .line 611
    sub-int v13, v13, v19

    .line 612
    .line 613
    int-to-float v8, v13

    .line 614
    add-int v12, v12, v18

    .line 615
    .line 616
    int-to-float v9, v12

    .line 617
    move v6, v4

    .line 618
    move v10, v8

    .line 619
    move-object/from16 v0, p0

    .line 620
    .line 621
    move-object/from16 v1, p1

    .line 622
    .line 623
    move/from16 v2, v20

    .line 624
    .line 625
    invoke-direct/range {v0 .. v10}, Lo6/d;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 626
    .line 627
    .line 628
    goto :goto_b

    .line 629
    :cond_1a
    move-object/from16 v0, p0

    .line 630
    .line 631
    :goto_b
    iget-object v1, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 632
    .line 633
    const/4 v2, 0x1

    .line 634
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 635
    .line 636
    .line 637
    return-void
.end method

.method private d(Landroid/graphics/Canvas;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct {v0}, Lo6/d;->D()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 9
    .line 10
    .line 11
    iget v2, v0, Lo6/d;->v:I

    .line 12
    .line 13
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget v4, v0, Lo6/d;->x:I

    .line 18
    .line 19
    mul-int/2addr v3, v4

    .line 20
    const/16 v4, 0x8

    .line 21
    .line 22
    shr-int/2addr v3, v4

    .line 23
    invoke-static {v2, v3}, LX0/a;->k(II)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    iget-object v3, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 34
    .line 35
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 36
    .line 37
    .line 38
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 39
    .line 40
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, v0, Lo6/d;->f:Landroid/graphics/Path;

    .line 46
    .line 47
    invoke-static {v2}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Landroid/graphics/Path;

    .line 52
    .line 53
    iget-object v3, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 54
    .line 55
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object v2, v0, Lo6/d;->w:Ljava/util/List;

    .line 59
    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-nez v2, :cond_1

    .line 67
    .line 68
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 69
    .line 70
    invoke-direct {v0}, Lo6/d;->f()Landroid/graphics/Shader;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 75
    .line 76
    .line 77
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 78
    .line 79
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 80
    .line 81
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 82
    .line 83
    .line 84
    iget-object v2, v0, Lo6/d;->f:Landroid/graphics/Path;

    .line 85
    .line 86
    invoke-static {v2}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Landroid/graphics/Path;

    .line 91
    .line 92
    iget-object v3, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 93
    .line 94
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 95
    .line 96
    .line 97
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 98
    .line 99
    const/4 v3, 0x0

    .line 100
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 101
    .line 102
    .line 103
    :cond_1
    invoke-virtual {v0}, Lo6/d;->l()Landroid/graphics/RectF;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    const/4 v2, 0x0

    .line 108
    invoke-virtual {v0, v2}, Lo6/d;->g(I)I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    const/4 v5, 0x1

    .line 113
    invoke-virtual {v0, v5}, Lo6/d;->g(I)I

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    const/4 v7, 0x2

    .line 118
    invoke-virtual {v0, v7}, Lo6/d;->g(I)I

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    const/4 v8, 0x3

    .line 123
    invoke-virtual {v0, v8}, Lo6/d;->g(I)I

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    const/16 v9, 0x9

    .line 128
    .line 129
    invoke-virtual {v0, v9}, Lo6/d;->g(I)I

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    const/16 v12, 0xb

    .line 134
    .line 135
    invoke-virtual {v0, v12}, Lo6/d;->g(I)I

    .line 136
    .line 137
    .line 138
    move-result v13

    .line 139
    const/16 v14, 0xa

    .line 140
    .line 141
    invoke-virtual {v0, v14}, Lo6/d;->g(I)I

    .line 142
    .line 143
    .line 144
    move-result v15

    .line 145
    invoke-direct {v0, v9}, Lo6/d;->t(I)Z

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    if-eqz v9, :cond_2

    .line 150
    .line 151
    move v6, v10

    .line 152
    move v8, v6

    .line 153
    :cond_2
    invoke-direct {v0, v14}, Lo6/d;->t(I)Z

    .line 154
    .line 155
    .line 156
    move-result v9

    .line 157
    if-eqz v9, :cond_3

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_3
    move v15, v8

    .line 161
    :goto_0
    invoke-direct {v0, v12}, Lo6/d;->t(I)Z

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    if-eqz v8, :cond_4

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_4
    move v13, v6

    .line 169
    :goto_1
    iget v6, v11, Landroid/graphics/RectF;->top:F

    .line 170
    .line 171
    const/4 v12, 0x0

    .line 172
    cmpl-float v6, v6, v12

    .line 173
    .line 174
    if-gtz v6, :cond_5

    .line 175
    .line 176
    iget v6, v11, Landroid/graphics/RectF;->bottom:F

    .line 177
    .line 178
    cmpl-float v6, v6, v12

    .line 179
    .line 180
    if-gtz v6, :cond_5

    .line 181
    .line 182
    iget v6, v11, Landroid/graphics/RectF;->left:F

    .line 183
    .line 184
    cmpl-float v6, v6, v12

    .line 185
    .line 186
    if-gtz v6, :cond_5

    .line 187
    .line 188
    iget v6, v11, Landroid/graphics/RectF;->right:F

    .line 189
    .line 190
    cmpl-float v6, v6, v12

    .line 191
    .line 192
    if-lez v6, :cond_16

    .line 193
    .line 194
    :cond_5
    iget-object v6, v0, Lo6/d;->g:Landroid/graphics/Path;

    .line 195
    .line 196
    invoke-static {v6}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    check-cast v6, Landroid/graphics/Path;

    .line 201
    .line 202
    sget-object v8, Landroid/graphics/Region$Op;->INTERSECT:Landroid/graphics/Region$Op;

    .line 203
    .line 204
    invoke-virtual {v1, v6, v8}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0}, Lo6/d;->n()F

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    invoke-virtual {v0, v4}, Lo6/d;->g(I)I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    iget v8, v11, Landroid/graphics/RectF;->top:F

    .line 216
    .line 217
    cmpl-float v8, v8, v6

    .line 218
    .line 219
    if-nez v8, :cond_6

    .line 220
    .line 221
    iget v8, v11, Landroid/graphics/RectF;->bottom:F

    .line 222
    .line 223
    cmpl-float v8, v8, v6

    .line 224
    .line 225
    if-nez v8, :cond_6

    .line 226
    .line 227
    iget v8, v11, Landroid/graphics/RectF;->left:F

    .line 228
    .line 229
    cmpl-float v8, v8, v6

    .line 230
    .line 231
    if-nez v8, :cond_6

    .line 232
    .line 233
    iget v8, v11, Landroid/graphics/RectF;->right:F

    .line 234
    .line 235
    cmpl-float v8, v8, v6

    .line 236
    .line 237
    if-nez v8, :cond_6

    .line 238
    .line 239
    if-ne v3, v4, :cond_6

    .line 240
    .line 241
    if-ne v13, v4, :cond_6

    .line 242
    .line 243
    if-ne v7, v4, :cond_6

    .line 244
    .line 245
    if-ne v15, v4, :cond_6

    .line 246
    .line 247
    cmpl-float v2, v6, v12

    .line 248
    .line 249
    if-lez v2, :cond_16

    .line 250
    .line 251
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 252
    .line 253
    iget v3, v0, Lo6/d;->x:I

    .line 254
    .line 255
    invoke-static {v4, v3}, Lo6/d;->u(II)I

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 260
    .line 261
    .line 262
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 263
    .line 264
    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 265
    .line 266
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 267
    .line 268
    .line 269
    iget-object v2, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 270
    .line 271
    invoke-virtual {v2, v6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 272
    .line 273
    .line 274
    iget-object v2, v0, Lo6/d;->k:Landroid/graphics/Path;

    .line 275
    .line 276
    invoke-static {v2}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    check-cast v2, Landroid/graphics/Path;

    .line 281
    .line 282
    iget-object v3, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 283
    .line 284
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 285
    .line 286
    .line 287
    goto/16 :goto_b

    .line 288
    .line 289
    :cond_6
    iget-object v4, v0, Lo6/d;->u:Landroid/graphics/Paint;

    .line 290
    .line 291
    sget-object v6, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 292
    .line 293
    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 294
    .line 295
    .line 296
    iget-object v4, v0, Lo6/d;->e:Landroid/graphics/Path;

    .line 297
    .line 298
    invoke-static {v4}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    check-cast v4, Landroid/graphics/Path;

    .line 303
    .line 304
    sget-object v6, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 305
    .line 306
    invoke-virtual {v1, v4, v6}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0}, Lo6/d;->getLayoutDirection()I

    .line 310
    .line 311
    .line 312
    move-result v4

    .line 313
    if-ne v4, v5, :cond_7

    .line 314
    .line 315
    move v2, v5

    .line 316
    :cond_7
    const/4 v4, 0x4

    .line 317
    invoke-virtual {v0, v4}, Lo6/d;->g(I)I

    .line 318
    .line 319
    .line 320
    move-result v5

    .line 321
    const/4 v6, 0x5

    .line 322
    invoke-virtual {v0, v6}, Lo6/d;->g(I)I

    .line 323
    .line 324
    .line 325
    move-result v8

    .line 326
    invoke-static {}, Lcom/facebook/react/modules/i18nmanager/a;->f()Lcom/facebook/react/modules/i18nmanager/a;

    .line 327
    .line 328
    .line 329
    move-result-object v9

    .line 330
    iget-object v10, v0, Lo6/d;->B:Landroid/content/Context;

    .line 331
    .line 332
    invoke-virtual {v9, v10}, Lcom/facebook/react/modules/i18nmanager/a;->d(Landroid/content/Context;)Z

    .line 333
    .line 334
    .line 335
    move-result v9

    .line 336
    if-eqz v9, :cond_d

    .line 337
    .line 338
    invoke-direct {v0, v4}, Lo6/d;->t(I)Z

    .line 339
    .line 340
    .line 341
    move-result v4

    .line 342
    if-nez v4, :cond_8

    .line 343
    .line 344
    goto :goto_2

    .line 345
    :cond_8
    move v3, v5

    .line 346
    :goto_2
    invoke-direct {v0, v6}, Lo6/d;->t(I)Z

    .line 347
    .line 348
    .line 349
    move-result v4

    .line 350
    if-nez v4, :cond_9

    .line 351
    .line 352
    goto :goto_3

    .line 353
    :cond_9
    move v7, v8

    .line 354
    :goto_3
    if-eqz v2, :cond_a

    .line 355
    .line 356
    move v4, v7

    .line 357
    goto :goto_4

    .line 358
    :cond_a
    move v4, v3

    .line 359
    :goto_4
    if-eqz v2, :cond_b

    .line 360
    .line 361
    move v7, v3

    .line 362
    :cond_b
    move v2, v4

    .line 363
    :cond_c
    move v14, v7

    .line 364
    goto :goto_9

    .line 365
    :cond_d
    if-eqz v2, :cond_e

    .line 366
    .line 367
    move v9, v8

    .line 368
    goto :goto_5

    .line 369
    :cond_e
    move v9, v5

    .line 370
    :goto_5
    if-eqz v2, :cond_f

    .line 371
    .line 372
    goto :goto_6

    .line 373
    :cond_f
    move v5, v8

    .line 374
    :goto_6
    invoke-direct {v0, v4}, Lo6/d;->t(I)Z

    .line 375
    .line 376
    .line 377
    move-result v4

    .line 378
    invoke-direct {v0, v6}, Lo6/d;->t(I)Z

    .line 379
    .line 380
    .line 381
    move-result v6

    .line 382
    if-eqz v2, :cond_10

    .line 383
    .line 384
    move v8, v6

    .line 385
    goto :goto_7

    .line 386
    :cond_10
    move v8, v4

    .line 387
    :goto_7
    if-eqz v2, :cond_11

    .line 388
    .line 389
    goto :goto_8

    .line 390
    :cond_11
    move v4, v6

    .line 391
    :goto_8
    if-eqz v8, :cond_12

    .line 392
    .line 393
    move v3, v9

    .line 394
    :cond_12
    move v2, v3

    .line 395
    if-eqz v4, :cond_c

    .line 396
    .line 397
    move v14, v5

    .line 398
    :goto_9
    iget-object v3, v0, Lo6/d;->m:Landroid/graphics/RectF;

    .line 399
    .line 400
    invoke-static {v3}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    check-cast v3, Landroid/graphics/RectF;

    .line 405
    .line 406
    iget v4, v3, Landroid/graphics/RectF;->left:F

    .line 407
    .line 408
    iget v5, v3, Landroid/graphics/RectF;->right:F

    .line 409
    .line 410
    iget v6, v3, Landroid/graphics/RectF;->top:F

    .line 411
    .line 412
    iget v3, v3, Landroid/graphics/RectF;->bottom:F

    .line 413
    .line 414
    iget-object v7, v0, Lo6/d;->p:Landroid/graphics/PointF;

    .line 415
    .line 416
    invoke-static {v7}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v7

    .line 420
    check-cast v7, Landroid/graphics/PointF;

    .line 421
    .line 422
    iget-object v8, v0, Lo6/d;->q:Landroid/graphics/PointF;

    .line 423
    .line 424
    invoke-static {v8}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v8

    .line 428
    check-cast v8, Landroid/graphics/PointF;

    .line 429
    .line 430
    iget-object v9, v0, Lo6/d;->s:Landroid/graphics/PointF;

    .line 431
    .line 432
    invoke-static {v9}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v9

    .line 436
    check-cast v9, Landroid/graphics/PointF;

    .line 437
    .line 438
    iget-object v10, v0, Lo6/d;->r:Landroid/graphics/PointF;

    .line 439
    .line 440
    invoke-static {v10}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v10

    .line 444
    check-cast v10, Landroid/graphics/PointF;

    .line 445
    .line 446
    move/from16 v16, v12

    .line 447
    .line 448
    iget v12, v11, Landroid/graphics/RectF;->left:F

    .line 449
    .line 450
    cmpl-float v12, v12, v16

    .line 451
    .line 452
    const v17, 0x3f4ccccd    # 0.8f

    .line 453
    .line 454
    .line 455
    if-lez v12, :cond_13

    .line 456
    .line 457
    move v12, v3

    .line 458
    move v3, v4

    .line 459
    sub-float v4, v6, v17

    .line 460
    .line 461
    move/from16 v18, v5

    .line 462
    .line 463
    iget v5, v7, Landroid/graphics/PointF;->x:F

    .line 464
    .line 465
    iget v0, v7, Landroid/graphics/PointF;->y:F

    .line 466
    .line 467
    sub-float v0, v0, v17

    .line 468
    .line 469
    move-object/from16 v19, v7

    .line 470
    .line 471
    iget v7, v9, Landroid/graphics/PointF;->x:F

    .line 472
    .line 473
    move/from16 v20, v0

    .line 474
    .line 475
    iget v0, v9, Landroid/graphics/PointF;->y:F

    .line 476
    .line 477
    add-float v0, v0, v17

    .line 478
    .line 479
    move-object/from16 v21, v10

    .line 480
    .line 481
    add-float v10, v12, v17

    .line 482
    .line 483
    move-object/from16 v22, v9

    .line 484
    .line 485
    move v9, v3

    .line 486
    move/from16 v23, v20

    .line 487
    .line 488
    move/from16 v20, v6

    .line 489
    .line 490
    move/from16 v6, v23

    .line 491
    .line 492
    move-object/from16 v23, v19

    .line 493
    .line 494
    move/from16 v19, v12

    .line 495
    .line 496
    move-object/from16 v12, v23

    .line 497
    .line 498
    move-object/from16 v23, v22

    .line 499
    .line 500
    move/from16 v22, v14

    .line 501
    .line 502
    move-object/from16 v14, v23

    .line 503
    .line 504
    move/from16 v23, v15

    .line 505
    .line 506
    move-object/from16 v15, v21

    .line 507
    .line 508
    move/from16 v21, v13

    .line 509
    .line 510
    move-object v13, v8

    .line 511
    move v8, v0

    .line 512
    move-object/from16 v0, p0

    .line 513
    .line 514
    invoke-direct/range {v0 .. v10}, Lo6/d;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 515
    .line 516
    .line 517
    move/from16 v24, v3

    .line 518
    .line 519
    goto :goto_a

    .line 520
    :cond_13
    move/from16 v19, v3

    .line 521
    .line 522
    move/from16 v24, v4

    .line 523
    .line 524
    move/from16 v18, v5

    .line 525
    .line 526
    move/from16 v20, v6

    .line 527
    .line 528
    move-object v12, v7

    .line 529
    move/from16 v21, v13

    .line 530
    .line 531
    move/from16 v22, v14

    .line 532
    .line 533
    move/from16 v23, v15

    .line 534
    .line 535
    move-object v13, v8

    .line 536
    move-object v14, v9

    .line 537
    move-object v15, v10

    .line 538
    :goto_a
    iget v0, v11, Landroid/graphics/RectF;->top:F

    .line 539
    .line 540
    cmpl-float v0, v0, v16

    .line 541
    .line 542
    if-lez v0, :cond_14

    .line 543
    .line 544
    sub-float v3, v24, v17

    .line 545
    .line 546
    iget v0, v12, Landroid/graphics/PointF;->x:F

    .line 547
    .line 548
    sub-float v5, v0, v17

    .line 549
    .line 550
    iget v6, v12, Landroid/graphics/PointF;->y:F

    .line 551
    .line 552
    iget v0, v13, Landroid/graphics/PointF;->x:F

    .line 553
    .line 554
    add-float v7, v0, v17

    .line 555
    .line 556
    iget v8, v13, Landroid/graphics/PointF;->y:F

    .line 557
    .line 558
    add-float v9, v18, v17

    .line 559
    .line 560
    move/from16 v10, v20

    .line 561
    .line 562
    move-object/from16 v0, p0

    .line 563
    .line 564
    move-object/from16 v1, p1

    .line 565
    .line 566
    move/from16 v4, v20

    .line 567
    .line 568
    move/from16 v2, v21

    .line 569
    .line 570
    invoke-direct/range {v0 .. v10}, Lo6/d;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 571
    .line 572
    .line 573
    :cond_14
    iget v0, v11, Landroid/graphics/RectF;->right:F

    .line 574
    .line 575
    cmpl-float v0, v0, v16

    .line 576
    .line 577
    if-lez v0, :cond_15

    .line 578
    .line 579
    sub-float v4, v20, v17

    .line 580
    .line 581
    iget v5, v13, Landroid/graphics/PointF;->x:F

    .line 582
    .line 583
    iget v0, v13, Landroid/graphics/PointF;->y:F

    .line 584
    .line 585
    sub-float v6, v0, v17

    .line 586
    .line 587
    iget v7, v15, Landroid/graphics/PointF;->x:F

    .line 588
    .line 589
    iget v0, v15, Landroid/graphics/PointF;->y:F

    .line 590
    .line 591
    add-float v8, v0, v17

    .line 592
    .line 593
    add-float v10, v19, v17

    .line 594
    .line 595
    move/from16 v9, v18

    .line 596
    .line 597
    move-object/from16 v0, p0

    .line 598
    .line 599
    move-object/from16 v1, p1

    .line 600
    .line 601
    move/from16 v3, v18

    .line 602
    .line 603
    move/from16 v2, v22

    .line 604
    .line 605
    invoke-direct/range {v0 .. v10}, Lo6/d;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 606
    .line 607
    .line 608
    :cond_15
    iget v0, v11, Landroid/graphics/RectF;->bottom:F

    .line 609
    .line 610
    cmpl-float v0, v0, v16

    .line 611
    .line 612
    if-lez v0, :cond_16

    .line 613
    .line 614
    sub-float v3, v24, v17

    .line 615
    .line 616
    iget v0, v14, Landroid/graphics/PointF;->x:F

    .line 617
    .line 618
    sub-float v5, v0, v17

    .line 619
    .line 620
    iget v6, v14, Landroid/graphics/PointF;->y:F

    .line 621
    .line 622
    iget v0, v15, Landroid/graphics/PointF;->x:F

    .line 623
    .line 624
    add-float v7, v0, v17

    .line 625
    .line 626
    iget v8, v15, Landroid/graphics/PointF;->y:F

    .line 627
    .line 628
    add-float v9, v18, v17

    .line 629
    .line 630
    move/from16 v10, v19

    .line 631
    .line 632
    move-object/from16 v0, p0

    .line 633
    .line 634
    move-object/from16 v1, p1

    .line 635
    .line 636
    move/from16 v4, v19

    .line 637
    .line 638
    move/from16 v2, v23

    .line 639
    .line 640
    invoke-direct/range {v0 .. v10}, Lo6/d;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 641
    .line 642
    .line 643
    :cond_16
    :goto_b
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 644
    .line 645
    .line 646
    return-void
.end method

.method private static e(IIIIIIII)I
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    if-lez p0, :cond_0

    .line 3
    .line 4
    move v1, p4

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move v1, v0

    .line 7
    :goto_0
    if-lez p1, :cond_1

    .line 8
    .line 9
    move v2, p5

    .line 10
    goto :goto_1

    .line 11
    :cond_1
    move v2, v0

    .line 12
    :goto_1
    and-int/2addr v1, v2

    .line 13
    if-lez p2, :cond_2

    .line 14
    .line 15
    move v2, p6

    .line 16
    goto :goto_2

    .line 17
    :cond_2
    move v2, v0

    .line 18
    :goto_2
    and-int/2addr v1, v2

    .line 19
    if-lez p3, :cond_3

    .line 20
    .line 21
    move v0, p7

    .line 22
    :cond_3
    and-int/2addr v0, v1

    .line 23
    const/4 v1, 0x0

    .line 24
    if-lez p0, :cond_4

    .line 25
    .line 26
    goto :goto_3

    .line 27
    :cond_4
    move p4, v1

    .line 28
    :goto_3
    if-lez p1, :cond_5

    .line 29
    .line 30
    goto :goto_4

    .line 31
    :cond_5
    move p5, v1

    .line 32
    :goto_4
    or-int p0, p4, p5

    .line 33
    .line 34
    if-lez p2, :cond_6

    .line 35
    .line 36
    goto :goto_5

    .line 37
    :cond_6
    move p6, v1

    .line 38
    :goto_5
    or-int/2addr p0, p6

    .line 39
    if-lez p3, :cond_7

    .line 40
    .line 41
    goto :goto_6

    .line 42
    :cond_7
    move p7, v1

    .line 43
    :goto_6
    or-int/2addr p0, p7

    .line 44
    if-ne v0, p0, :cond_8

    .line 45
    .line 46
    return v0

    .line 47
    :cond_8
    return v1
.end method

.method private f()Landroid/graphics/Shader;
    .locals 5

    .line 1
    iget-object v0, p0, Lo6/d;->w:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ls6/a;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Ls6/a;->a(Landroid/graphics/Rect;)Landroid/graphics/Shader;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    if-nez v1, :cond_2

    .line 35
    .line 36
    move-object v1, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    new-instance v3, Landroid/graphics/ComposeShader;

    .line 39
    .line 40
    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    .line 41
    .line 42
    invoke-direct {v3, v2, v1, v4}, Landroid/graphics/ComposeShader;-><init>(Landroid/graphics/Shader;Landroid/graphics/Shader;Landroid/graphics/PorterDuff$Mode;)V

    .line 43
    .line 44
    .line 45
    move-object v1, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    return-object v1
.end method

.method private static m(DDDDDDDDLandroid/graphics/PointF;)V
    .locals 21

    .line 1
    move-object/from16 v0, p16

    .line 2
    .line 3
    add-double v1, p0, p4

    .line 4
    .line 5
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 6
    .line 7
    div-double/2addr v1, v3

    .line 8
    add-double v5, p2, p6

    .line 9
    .line 10
    div-double/2addr v5, v3

    .line 11
    sub-double v7, p8, v1

    .line 12
    .line 13
    sub-double v9, p10, v5

    .line 14
    .line 15
    sub-double v11, p12, v1

    .line 16
    .line 17
    sub-double v13, p14, v5

    .line 18
    .line 19
    sub-double v15, p4, p0

    .line 20
    .line 21
    invoke-static/range {v15 .. v16}, Ljava/lang/Math;->abs(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v15

    .line 25
    div-double/2addr v15, v3

    .line 26
    sub-double v17, p6, p2

    .line 27
    .line 28
    invoke-static/range {v17 .. v18}, Ljava/lang/Math;->abs(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v17

    .line 32
    div-double v17, v17, v3

    .line 33
    .line 34
    sub-double/2addr v13, v9

    .line 35
    sub-double/2addr v11, v7

    .line 36
    div-double/2addr v13, v11

    .line 37
    mul-double/2addr v7, v13

    .line 38
    sub-double/2addr v9, v7

    .line 39
    mul-double v17, v17, v17

    .line 40
    .line 41
    mul-double v7, v15, v15

    .line 42
    .line 43
    mul-double v11, v7, v13

    .line 44
    .line 45
    mul-double/2addr v11, v13

    .line 46
    add-double v11, v17, v11

    .line 47
    .line 48
    mul-double v19, v15, v3

    .line 49
    .line 50
    mul-double v19, v19, v15

    .line 51
    .line 52
    mul-double v19, v19, v9

    .line 53
    .line 54
    move-wide v15, v3

    .line 55
    mul-double v3, v19, v13

    .line 56
    .line 57
    mul-double v19, v9, v9

    .line 58
    .line 59
    sub-double v19, v19, v17

    .line 60
    .line 61
    mul-double v7, v7, v19

    .line 62
    .line 63
    neg-double v7, v7

    .line 64
    div-double/2addr v7, v11

    .line 65
    mul-double/2addr v11, v15

    .line 66
    move-wide/from16 v17, v1

    .line 67
    .line 68
    div-double v1, v3, v11

    .line 69
    .line 70
    move-wide/from16 v19, v5

    .line 71
    .line 72
    move-wide v5, v15

    .line 73
    invoke-static {v1, v2, v5, v6}, Ljava/lang/Math;->pow(DD)D

    .line 74
    .line 75
    .line 76
    move-result-wide v1

    .line 77
    add-double/2addr v7, v1

    .line 78
    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    .line 79
    .line 80
    .line 81
    move-result-wide v1

    .line 82
    neg-double v3, v3

    .line 83
    div-double/2addr v3, v11

    .line 84
    sub-double/2addr v3, v1

    .line 85
    mul-double/2addr v13, v3

    .line 86
    add-double/2addr v13, v9

    .line 87
    add-double v3, v3, v17

    .line 88
    .line 89
    add-double v13, v13, v19

    .line 90
    .line 91
    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_0

    .line 96
    .line 97
    invoke-static {v13, v14}, Ljava/lang/Double;->isNaN(D)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_0

    .line 102
    .line 103
    double-to-float v1, v3

    .line 104
    iput v1, v0, Landroid/graphics/PointF;->x:F

    .line 105
    .line 106
    double-to-float v1, v13

    .line 107
    iput v1, v0, Landroid/graphics/PointF;->y:F

    .line 108
    .line 109
    :cond_0
    return-void
.end method

.method private static r(Ls6/f;F)Landroid/graphics/PathEffect;
    .locals 7

    .line 1
    sget-object v0, Lo6/d$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x4

    .line 12
    const/4 v3, 0x3

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x2

    .line 15
    if-eq p0, v5, :cond_1

    .line 16
    .line 17
    if-eq p0, v3, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p0, Landroid/graphics/DashPathEffect;

    .line 22
    .line 23
    new-array v2, v2, [F

    .line 24
    .line 25
    aput p1, v2, v1

    .line 26
    .line 27
    aput p1, v2, v0

    .line 28
    .line 29
    aput p1, v2, v5

    .line 30
    .line 31
    aput p1, v2, v3

    .line 32
    .line 33
    invoke-direct {p0, v2, v4}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    new-instance p0, Landroid/graphics/DashPathEffect;

    .line 38
    .line 39
    const/high16 v6, 0x40400000    # 3.0f

    .line 40
    .line 41
    mul-float/2addr p1, v6

    .line 42
    new-array v2, v2, [F

    .line 43
    .line 44
    aput p1, v2, v1

    .line 45
    .line 46
    aput p1, v2, v0

    .line 47
    .line 48
    aput p1, v2, v5

    .line 49
    .line 50
    aput p1, v2, v3

    .line 51
    .line 52
    invoke-direct {p0, v2, v4}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 53
    .line 54
    .line 55
    return-object p0
.end method

.method private t(I)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lo6/d;->b:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/k0;->a(I)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v1

    .line 13
    :goto_0
    iget-object v2, p0, Lo6/d;->c:Lcom/facebook/react/uimanager/k0;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v2, p1}, Lcom/facebook/react/uimanager/k0;->a(I)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_2

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_2
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method private static u(II)I
    .locals 2

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    const v0, 0xffffff

    .line 7
    .line 8
    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    and-int/2addr p0, v0

    .line 12
    return p0

    .line 13
    :cond_1
    shr-int/lit8 v1, p1, 0x7

    .line 14
    .line 15
    add-int/2addr p1, v1

    .line 16
    ushr-int/lit8 v1, p0, 0x18

    .line 17
    .line 18
    mul-int/2addr v1, p1

    .line 19
    shr-int/lit8 p1, v1, 0x8

    .line 20
    .line 21
    shl-int/lit8 p1, p1, 0x18

    .line 22
    .line 23
    and-int/2addr p0, v0

    .line 24
    or-int/2addr p0, p1

    .line 25
    return p0
.end method

.method private w(IF)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/d;->c:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/facebook/react/uimanager/k0;

    .line 6
    .line 7
    const/high16 v1, 0x437f0000    # 255.0f

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/k0;-><init>(F)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lo6/d;->c:Lcom/facebook/react/uimanager/k0;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lo6/d;->c:Lcom/facebook/react/uimanager/k0;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v0, p2}, Lcom/facebook/react/uimanager/q;->a(FF)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lo6/d;->c:Lcom/facebook/react/uimanager/k0;

    .line 27
    .line 28
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/k0;->c(IF)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method private y(IF)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/d;->b:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/facebook/react/uimanager/k0;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/k0;-><init>(F)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lo6/d;->b:Lcom/facebook/react/uimanager/k0;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lo6/d;->b:Lcom/facebook/react/uimanager/k0;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v0, p2}, Lcom/facebook/react/uimanager/q;->a(FF)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lo6/d;->b:Lcom/facebook/react/uimanager/k0;

    .line 26
    .line 27
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/k0;->c(IF)Z

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method


# virtual methods
.method public A(Ls6/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/d;->d:Ls6/f;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lo6/d;->d:Ls6/f;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lo6/d;->t:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public B(IF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/facebook/react/uimanager/k0;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/facebook/react/uimanager/k0;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {v0, p2}, Lcom/facebook/react/uimanager/q;->a(FF)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 25
    .line 26
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/k0;->c(IF)Z

    .line 27
    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    if-eq p1, p2, :cond_1

    .line 33
    .line 34
    const/4 v0, 0x2

    .line 35
    if-eq p1, v0, :cond_1

    .line 36
    .line 37
    const/4 v0, 0x3

    .line 38
    if-eq p1, v0, :cond_1

    .line 39
    .line 40
    const/4 v0, 0x4

    .line 41
    if-eq p1, v0, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x5

    .line 44
    if-eq p1, v0, :cond_1

    .line 45
    .line 46
    const/16 v0, 0x8

    .line 47
    .line 48
    if-eq p1, v0, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iput-boolean p2, p0, Lo6/d;->t:Z

    .line 52
    .line 53
    :goto_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method public C(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo6/d;->v:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lo6/d;->E()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lo6/d;->s()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0, p1}, Lo6/d;->c(Landroid/graphics/Canvas;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Lo6/d;->d(Landroid/graphics/Canvas;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public g(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/d;->b:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/k0;->a(I)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lo6/d;->c:Lcom/facebook/react/uimanager/k0;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Lcom/facebook/react/uimanager/k0;->a(I)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/high16 p1, 0x437f0000    # 255.0f

    .line 21
    .line 22
    :goto_1
    invoke-static {p1, v0}, Lo6/d;->a(FF)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public getAlpha()I
    .locals 1

    .line 1
    iget v0, p0, Lo6/d;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public getLayoutDirection()I
    .locals 2

    .line 1
    iget v0, p0, Lo6/d;->C:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    :cond_0
    return v0
.end method

.method public getOpacity()I
    .locals 2

    .line 1
    iget v0, p0, Lo6/d;->v:I

    .line 2
    .line 3
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lo6/d;->x:I

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    shr-int/lit8 v0, v0, 0x8

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/16 v1, 0xff

    .line 15
    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v0, -0x3

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, -0x1

    .line 21
    return v0

    .line 22
    :cond_1
    const/4 v0, -0x2

    .line 23
    return v0
.end method

.method public getOutline(Landroid/graphics/Outline;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo6/d;->s()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lo6/d;->D()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lo6/d;->h:Landroid/graphics/Path;

    .line 11
    .line 12
    invoke-static {v0}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/graphics/Path;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setRect(Landroid/graphics/Rect;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public h()Ls6/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/d;->z:Ls6/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public i(I)Ljava/lang/Float;
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public j(FI)F
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lo6/d;->i(I)Ljava/lang/Float;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public k()I
    .locals 1

    .line 1
    iget v0, p0, Lo6/d;->v:I

    .line 2
    .line 3
    return v0
.end method

.method public l()Landroid/graphics/RectF;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lo6/d;->j(FI)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {p0, v0, v1}, Lo6/d;->j(FI)F

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x3

    .line 14
    invoke-virtual {p0, v0, v3}, Lo6/d;->j(FI)F

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-virtual {p0, v0, v4}, Lo6/d;->j(FI)F

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    const/4 v6, 0x2

    .line 24
    invoke-virtual {p0, v0, v6}, Lo6/d;->j(FI)F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v6, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 29
    .line 30
    if-eqz v6, :cond_9

    .line 31
    .line 32
    invoke-virtual {p0}, Lo6/d;->getLayoutDirection()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-ne v6, v1, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v1, v4

    .line 40
    :goto_0
    iget-object v4, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 41
    .line 42
    const/4 v6, 0x4

    .line 43
    invoke-virtual {v4, v6}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    iget-object v6, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 48
    .line 49
    const/4 v7, 0x5

    .line 50
    invoke-virtual {v6, v7}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    invoke-static {}, Lcom/facebook/react/modules/i18nmanager/a;->f()Lcom/facebook/react/modules/i18nmanager/a;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    iget-object v8, p0, Lo6/d;->B:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v7, v8}, Lcom/facebook/react/modules/i18nmanager/a;->d(Landroid/content/Context;)Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    if-eqz v7, :cond_5

    .line 65
    .line 66
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move v5, v4

    .line 74
    :goto_1
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_2

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    move v0, v6

    .line 82
    :goto_2
    if-eqz v1, :cond_3

    .line 83
    .line 84
    move v4, v0

    .line 85
    goto :goto_3

    .line 86
    :cond_3
    move v4, v5

    .line 87
    :goto_3
    if-eqz v1, :cond_4

    .line 88
    .line 89
    move v0, v5

    .line 90
    :cond_4
    move v5, v4

    .line 91
    goto :goto_6

    .line 92
    :cond_5
    if-eqz v1, :cond_6

    .line 93
    .line 94
    move v7, v6

    .line 95
    goto :goto_4

    .line 96
    :cond_6
    move v7, v4

    .line 97
    :goto_4
    if-eqz v1, :cond_7

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_7
    move v4, v6

    .line 101
    :goto_5
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-nez v1, :cond_8

    .line 106
    .line 107
    move v5, v7

    .line 108
    :cond_8
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-nez v1, :cond_9

    .line 113
    .line 114
    move v0, v4

    .line 115
    :cond_9
    :goto_6
    new-instance v1, Landroid/graphics/RectF;

    .line 116
    .line 117
    invoke-direct {v1, v5, v2, v0, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 118
    .line 119
    .line 120
    return-object v1
.end method

.method public n()F
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lo6/d;->a:Lcom/facebook/react/uimanager/k0;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/facebook/react/uimanager/k0;->b(I)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    return v0
.end method

.method public o(FF)F
    .locals 0

    .line 1
    sub-float/2addr p1, p2

    .line 2
    const/4 p2, 0x0

    .line 3
    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lo6/d;->t:Z

    .line 6
    .line 7
    return-void
.end method

.method public p()Landroid/graphics/Path;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo6/d;->s()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lo6/d;->D()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroid/graphics/Path;

    .line 11
    .line 12
    iget-object v1, p0, Lo6/d;->e:Landroid/graphics/Path;

    .line 13
    .line 14
    invoke-static {v1}, Lf1/g;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroid/graphics/Path;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Landroid/graphics/Path;-><init>(Landroid/graphics/Path;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    return-object v0
.end method

.method public q()Landroid/graphics/RectF;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lo6/d;->l()Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/graphics/RectF;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    int-to-float v1, v1

    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    int-to-float v2, v2

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v0, v3, v3, v1, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance v1, Landroid/graphics/RectF;

    .line 33
    .line 34
    iget v2, v0, Landroid/graphics/RectF;->left:F

    .line 35
    .line 36
    iget v3, v0, Landroid/graphics/RectF;->top:F

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    int-to-float v4, v4

    .line 47
    iget v5, v0, Landroid/graphics/RectF;->right:F

    .line 48
    .line 49
    sub-float/2addr v4, v5

    .line 50
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    int-to-float v5, v5

    .line 59
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 60
    .line 61
    sub-float/2addr v5, v0

    .line 62
    invoke-direct {v1, v2, v3, v4, v5}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 63
    .line 64
    .line 65
    return-object v1
.end method

.method public s()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/d;->z:Ls6/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls6/e;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public setAlpha(I)V
    .locals 1

    .line 1
    iget v0, p0, Lo6/d;->x:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lo6/d;->x:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    return-void
.end method

.method public v(Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/d;->w:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public x(ILjava/lang/Integer;)V
    .locals 3

    .line 1
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    move v1, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const v2, 0xffffff

    .line 12
    .line 13
    .line 14
    and-int/2addr v1, v2

    .line 15
    int-to-float v1, v1

    .line 16
    :goto_0
    if-nez p2, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    ushr-int/lit8 p2, p2, 0x18

    .line 24
    .line 25
    int-to-float v0, p2

    .line 26
    :goto_1
    invoke-direct {p0, p1, v1}, Lo6/d;->y(IF)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p1, v0}, Lo6/d;->w(IF)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    iput-boolean p1, p0, Lo6/d;->t:Z

    .line 34
    .line 35
    return-void
.end method

.method public z(Ls6/d;Lcom/facebook/react/uimanager/A;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/d;->z:Ls6/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ls6/e;->b(Ls6/d;)Lcom/facebook/react/uimanager/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lo6/d;->z:Ls6/e;

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Ls6/e;->e(Ls6/d;Lcom/facebook/react/uimanager/A;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, Lo6/d;->t:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
