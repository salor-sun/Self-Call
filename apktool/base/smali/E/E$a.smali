.class final LE/E$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/E;->a(Lkotlin/jvm/functions/Function2;Lab/a;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lw/k;La0/x0;JJLE/D;LG/m;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lkotlin/jvm/functions/Function2;

.field final synthetic s:Lkotlin/jvm/functions/Function2;

.field final synthetic t:I


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/E$a;->r:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LE/E$a;->s:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput p3, p0, LE/E$a;->t:I

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    and-int/lit8 v4, p2, 0xb

    .line 11
    .line 12
    xor-int/lit8 v4, v4, 0x2

    .line 13
    .line 14
    if-nez v4, :cond_1

    .line 15
    .line 16
    invoke-interface {v1}, LG/m;->k()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v1}, LG/m;->M()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    :goto_0
    sget-object v5, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 28
    .line 29
    invoke-static {}, LE/E;->d()F

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    invoke-static {}, LE/E;->d()F

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    const/16 v10, 0xa

    .line 38
    .line 39
    const/4 v11, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v9, 0x0

    .line 42
    invoke-static/range {v5 .. v11}, Landroidx/compose/foundation/layout/h;->j(Landroidx/compose/ui/e;FFFFILjava/lang/Object;)Landroidx/compose/ui/e;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    sget-object v6, LT/d;->a:LT/d$a;

    .line 47
    .line 48
    invoke-virtual {v6}, LT/d$a;->d()LT/d;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    iget-object v8, v0, LE/E$a;->r:Lkotlin/jvm/functions/Function2;

    .line 53
    .line 54
    iget-object v9, v0, LE/E$a;->s:Lkotlin/jvm/functions/Function2;

    .line 55
    .line 56
    iget v10, v0, LE/E$a;->t:I

    .line 57
    .line 58
    const v11, -0x76a43a57

    .line 59
    .line 60
    .line 61
    invoke-interface {v1, v11}, LG/m;->B(I)V

    .line 62
    .line 63
    .line 64
    invoke-static {v7, v2, v1, v2}, Ly/f;->k(LT/d;ZLG/m;I)Lm0/s;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    const v11, 0x520574f7

    .line 69
    .line 70
    .line 71
    invoke-interface {v1, v11}, LG/m;->B(I)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 75
    .line 76
    .line 77
    move-result-object v12

    .line 78
    invoke-interface {v1, v12}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v12

    .line 82
    check-cast v12, LK0/d;

    .line 83
    .line 84
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 85
    .line 86
    .line 87
    move-result-object v13

    .line 88
    invoke-interface {v1, v13}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v13

    .line 92
    check-cast v13, LK0/t;

    .line 93
    .line 94
    sget-object v14, Lo0/g;->k:Lo0/g$a;

    .line 95
    .line 96
    invoke-virtual {v14}, Lo0/g$a;->a()Lab/a;

    .line 97
    .line 98
    .line 99
    move-result-object v15

    .line 100
    invoke-static {v4}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-interface {v1}, LG/m;->l()LG/d;

    .line 105
    .line 106
    .line 107
    move-result-object v16

    .line 108
    if-nez v16, :cond_2

    .line 109
    .line 110
    invoke-static {}, LG/h;->d()V

    .line 111
    .line 112
    .line 113
    :cond_2
    invoke-interface {v1}, LG/m;->J()V

    .line 114
    .line 115
    .line 116
    invoke-interface {v1}, LG/m;->g()Z

    .line 117
    .line 118
    .line 119
    move-result v16

    .line 120
    if-eqz v16, :cond_3

    .line 121
    .line 122
    invoke-interface {v1, v15}, LG/m;->b(Lab/a;)V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_3
    invoke-interface {v1}, LG/m;->t()V

    .line 127
    .line 128
    .line 129
    :goto_1
    invoke-interface {v1}, LG/m;->K()V

    .line 130
    .line 131
    .line 132
    invoke-static {v1}, LG/g2;->a(LG/m;)LG/m;

    .line 133
    .line 134
    .line 135
    move-result-object v15

    .line 136
    invoke-virtual {v14}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 137
    .line 138
    .line 139
    move-result-object v11

    .line 140
    invoke-static {v15, v7, v11}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v14}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-static {v15, v12, v7}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v14}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    invoke-static {v15, v13, v7}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 155
    .line 156
    .line 157
    invoke-interface {v1}, LG/m;->d()V

    .line 158
    .line 159
    .line 160
    invoke-static {v1}, LG/y1;->b(LG/m;)LG/m;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    invoke-static {v7}, LG/y1;->a(LG/m;)LG/y1;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-interface {v4, v7, v1, v3}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    const v4, 0x7ab4aae9

    .line 172
    .line 173
    .line 174
    invoke-interface {v1, v4}, LG/m;->B(I)V

    .line 175
    .line 176
    .line 177
    const v7, -0x4ab8dd79

    .line 178
    .line 179
    .line 180
    invoke-interface {v1, v7}, LG/m;->B(I)V

    .line 181
    .line 182
    .line 183
    sget-object v7, Ly/k;->a:Ly/k;

    .line 184
    .line 185
    const v7, -0x558bc6ae

    .line 186
    .line 187
    .line 188
    invoke-interface {v1, v7}, LG/m;->B(I)V

    .line 189
    .line 190
    .line 191
    if-nez v8, :cond_4

    .line 192
    .line 193
    const v2, -0x558bc69c

    .line 194
    .line 195
    .line 196
    invoke-interface {v1, v2}, LG/m;->B(I)V

    .line 197
    .line 198
    .line 199
    and-int/lit8 v2, v10, 0xe

    .line 200
    .line 201
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-interface {v9, v1, v2}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    invoke-interface {v1}, LG/m;->V()V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_3

    .line 212
    .line 213
    :cond_4
    const v7, -0x558bc670

    .line 214
    .line 215
    .line 216
    invoke-interface {v1, v7}, LG/m;->B(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v6}, LT/d$a;->h()LT/d$c;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    const v7, -0x769cf3ea

    .line 224
    .line 225
    .line 226
    invoke-interface {v1, v7}, LG/m;->B(I)V

    .line 227
    .line 228
    .line 229
    sget-object v7, Ly/b;->a:Ly/b;

    .line 230
    .line 231
    invoke-virtual {v7}, Ly/b;->b()Ly/b$d;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    invoke-static {v7, v6, v1, v2}, Ly/J;->b(Ly/b$d;LT/d$c;LG/m;I)Lm0/s;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    const v6, 0x520574f7

    .line 240
    .line 241
    .line 242
    invoke-interface {v1, v6}, LG/m;->B(I)V

    .line 243
    .line 244
    .line 245
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    invoke-interface {v1, v6}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    check-cast v6, LK0/d;

    .line 254
    .line 255
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 256
    .line 257
    .line 258
    move-result-object v7

    .line 259
    invoke-interface {v1, v7}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    check-cast v7, LK0/t;

    .line 264
    .line 265
    invoke-virtual {v14}, Lo0/g$a;->a()Lab/a;

    .line 266
    .line 267
    .line 268
    move-result-object v11

    .line 269
    invoke-static {v5}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    .line 270
    .line 271
    .line 272
    move-result-object v12

    .line 273
    invoke-interface {v1}, LG/m;->l()LG/d;

    .line 274
    .line 275
    .line 276
    move-result-object v13

    .line 277
    if-nez v13, :cond_5

    .line 278
    .line 279
    invoke-static {}, LG/h;->d()V

    .line 280
    .line 281
    .line 282
    :cond_5
    invoke-interface {v1}, LG/m;->J()V

    .line 283
    .line 284
    .line 285
    invoke-interface {v1}, LG/m;->g()Z

    .line 286
    .line 287
    .line 288
    move-result v13

    .line 289
    if-eqz v13, :cond_6

    .line 290
    .line 291
    invoke-interface {v1, v11}, LG/m;->b(Lab/a;)V

    .line 292
    .line 293
    .line 294
    goto :goto_2

    .line 295
    :cond_6
    invoke-interface {v1}, LG/m;->t()V

    .line 296
    .line 297
    .line 298
    :goto_2
    invoke-interface {v1}, LG/m;->K()V

    .line 299
    .line 300
    .line 301
    invoke-static {v1}, LG/g2;->a(LG/m;)LG/m;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    invoke-virtual {v14}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 306
    .line 307
    .line 308
    move-result-object v13

    .line 309
    invoke-static {v11, v2, v13}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v14}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-static {v11, v6, v2}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v14}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-static {v11, v7, v2}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 324
    .line 325
    .line 326
    invoke-interface {v1}, LG/m;->d()V

    .line 327
    .line 328
    .line 329
    invoke-static {v1}, LG/y1;->b(LG/m;)LG/m;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    invoke-static {v2}, LG/y1;->a(LG/m;)LG/y1;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-interface {v12, v2, v1, v3}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    invoke-interface {v1, v4}, LG/m;->B(I)V

    .line 341
    .line 342
    .line 343
    const v2, -0x1378c877

    .line 344
    .line 345
    .line 346
    invoke-interface {v1, v2}, LG/m;->B(I)V

    .line 347
    .line 348
    .line 349
    sget-object v2, Ly/N;->a:Ly/N;

    .line 350
    .line 351
    const v2, 0x22efb48d

    .line 352
    .line 353
    .line 354
    invoke-interface {v1, v2}, LG/m;->B(I)V

    .line 355
    .line 356
    .line 357
    shr-int/lit8 v2, v10, 0x9

    .line 358
    .line 359
    and-int/lit8 v2, v2, 0xe

    .line 360
    .line 361
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    invoke-interface {v8, v1, v2}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    invoke-static {}, LE/E;->c()F

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    invoke-static {v5, v2}, Landroidx/compose/foundation/layout/m;->h(Landroidx/compose/ui/e;F)Landroidx/compose/ui/e;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    const/4 v3, 0x6

    .line 377
    invoke-static {v2, v1, v3}, Ly/O;->a(Landroidx/compose/ui/e;LG/m;I)V

    .line 378
    .line 379
    .line 380
    and-int/lit8 v2, v10, 0xe

    .line 381
    .line 382
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-interface {v9, v1, v2}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    invoke-interface {v1}, LG/m;->V()V

    .line 390
    .line 391
    .line 392
    invoke-interface {v1}, LG/m;->V()V

    .line 393
    .line 394
    .line 395
    invoke-interface {v1}, LG/m;->V()V

    .line 396
    .line 397
    .line 398
    invoke-interface {v1}, LG/m;->w()V

    .line 399
    .line 400
    .line 401
    invoke-interface {v1}, LG/m;->V()V

    .line 402
    .line 403
    .line 404
    invoke-interface {v1}, LG/m;->V()V

    .line 405
    .line 406
    .line 407
    invoke-interface {v1}, LG/m;->V()V

    .line 408
    .line 409
    .line 410
    :goto_3
    invoke-interface {v1}, LG/m;->V()V

    .line 411
    .line 412
    .line 413
    invoke-interface {v1}, LG/m;->V()V

    .line 414
    .line 415
    .line 416
    invoke-interface {v1}, LG/m;->V()V

    .line 417
    .line 418
    .line 419
    invoke-interface {v1}, LG/m;->w()V

    .line 420
    .line 421
    .line 422
    invoke-interface {v1}, LG/m;->V()V

    .line 423
    .line 424
    .line 425
    invoke-interface {v1}, LG/m;->V()V

    .line 426
    .line 427
    .line 428
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, LE/E$a;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
