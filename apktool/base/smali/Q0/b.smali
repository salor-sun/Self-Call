.class abstract LQ0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static a(LQ0/f;LP0/d;I)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget v1, p0, LQ0/f;->G0:I

    .line 5
    .line 6
    iget-object v2, p0, LQ0/f;->J0:[LQ0/c;

    .line 7
    .line 8
    move v3, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v1, p0, LQ0/f;->H0:I

    .line 11
    .line 12
    iget-object v2, p0, LQ0/f;->I0:[LQ0/c;

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    :goto_0
    if-ge v0, v1, :cond_1

    .line 16
    .line 17
    aget-object v4, v2, v0

    .line 18
    .line 19
    invoke-virtual {v4}, LQ0/c;->a()V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, p1, p2, v3, v4}, LQ0/b;->b(LQ0/f;LP0/d;IILQ0/c;)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-void
.end method

.method static b(LQ0/f;LP0/d;IILQ0/c;)V
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    iget-object v9, v2, LQ0/c;->a:LQ0/e;

    .line 8
    .line 9
    iget-object v10, v2, LQ0/c;->c:LQ0/e;

    .line 10
    .line 11
    iget-object v11, v2, LQ0/c;->b:LQ0/e;

    .line 12
    .line 13
    iget-object v12, v2, LQ0/c;->d:LQ0/e;

    .line 14
    .line 15
    iget-object v3, v2, LQ0/c;->e:LQ0/e;

    .line 16
    .line 17
    iget v4, v2, LQ0/c;->k:F

    .line 18
    .line 19
    iget-object v5, v0, LQ0/e;->M:[LQ0/e$b;

    .line 20
    .line 21
    aget-object v5, v5, p2

    .line 22
    .line 23
    sget-object v6, LQ0/e$b;->r:LQ0/e$b;

    .line 24
    .line 25
    const/4 v13, 0x1

    .line 26
    if-ne v5, v6, :cond_0

    .line 27
    .line 28
    move v5, v13

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v5, 0x0

    .line 31
    :goto_0
    const/4 v6, 0x2

    .line 32
    if-nez p2, :cond_4

    .line 33
    .line 34
    iget v8, v3, LQ0/e;->m0:I

    .line 35
    .line 36
    if-nez v8, :cond_1

    .line 37
    .line 38
    move v14, v13

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v14, 0x0

    .line 41
    :goto_1
    if-ne v8, v13, :cond_2

    .line 42
    .line 43
    move v15, v13

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/4 v15, 0x0

    .line 46
    :goto_2
    if-ne v8, v6, :cond_3

    .line 47
    .line 48
    :goto_3
    move v6, v13

    .line 49
    goto :goto_4

    .line 50
    :cond_3
    const/4 v6, 0x0

    .line 51
    :goto_4
    move-object v13, v9

    .line 52
    const/4 v8, 0x0

    .line 53
    goto :goto_7

    .line 54
    :cond_4
    iget v8, v3, LQ0/e;->n0:I

    .line 55
    .line 56
    if-nez v8, :cond_5

    .line 57
    .line 58
    move v14, v13

    .line 59
    goto :goto_5

    .line 60
    :cond_5
    const/4 v14, 0x0

    .line 61
    :goto_5
    if-ne v8, v13, :cond_6

    .line 62
    .line 63
    move v15, v13

    .line 64
    goto :goto_6

    .line 65
    :cond_6
    const/4 v15, 0x0

    .line 66
    :goto_6
    if-ne v8, v6, :cond_3

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :goto_7
    move/from16 v18, v4

    .line 70
    .line 71
    const/16 v21, 0x0

    .line 72
    .line 73
    if-nez v8, :cond_13

    .line 74
    .line 75
    iget-object v4, v13, LQ0/e;->J:[LQ0/d;

    .line 76
    .line 77
    aget-object v4, v4, p3

    .line 78
    .line 79
    if-eqz v6, :cond_7

    .line 80
    .line 81
    const/16 v19, 0x1

    .line 82
    .line 83
    goto :goto_8

    .line 84
    :cond_7
    const/16 v19, 0x4

    .line 85
    .line 86
    :goto_8
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 87
    .line 88
    .line 89
    move-result v22

    .line 90
    iget-object v7, v13, LQ0/e;->M:[LQ0/e$b;

    .line 91
    .line 92
    aget-object v7, v7, p2

    .line 93
    .line 94
    move/from16 v23, v5

    .line 95
    .line 96
    sget-object v5, LQ0/e$b;->s:LQ0/e$b;

    .line 97
    .line 98
    if-ne v7, v5, :cond_8

    .line 99
    .line 100
    iget-object v7, v13, LQ0/e;->n:[I

    .line 101
    .line 102
    aget v7, v7, p2

    .line 103
    .line 104
    if-nez v7, :cond_8

    .line 105
    .line 106
    const/4 v7, 0x1

    .line 107
    :goto_9
    move/from16 v24, v6

    .line 108
    .line 109
    goto :goto_a

    .line 110
    :cond_8
    const/4 v7, 0x0

    .line 111
    goto :goto_9

    .line 112
    :goto_a
    iget-object v6, v4, LQ0/d;->d:LQ0/d;

    .line 113
    .line 114
    if-eqz v6, :cond_9

    .line 115
    .line 116
    if-eq v13, v9, :cond_9

    .line 117
    .line 118
    invoke-virtual {v6}, LQ0/d;->c()I

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    add-int v22, v22, v6

    .line 123
    .line 124
    :cond_9
    move/from16 v6, v22

    .line 125
    .line 126
    if-eqz v24, :cond_a

    .line 127
    .line 128
    if-eq v13, v9, :cond_a

    .line 129
    .line 130
    if-eq v13, v11, :cond_a

    .line 131
    .line 132
    const/16 v19, 0x5

    .line 133
    .line 134
    :cond_a
    move/from16 v22, v7

    .line 135
    .line 136
    iget-object v7, v4, LQ0/d;->d:LQ0/d;

    .line 137
    .line 138
    if-eqz v7, :cond_d

    .line 139
    .line 140
    if-ne v13, v11, :cond_b

    .line 141
    .line 142
    move/from16 v25, v8

    .line 143
    .line 144
    iget-object v8, v4, LQ0/d;->g:LP0/i;

    .line 145
    .line 146
    iget-object v7, v7, LQ0/d;->g:LP0/i;

    .line 147
    .line 148
    move/from16 v26, v14

    .line 149
    .line 150
    const/4 v14, 0x6

    .line 151
    invoke-virtual {v1, v8, v7, v6, v14}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 152
    .line 153
    .line 154
    goto :goto_b

    .line 155
    :cond_b
    move/from16 v25, v8

    .line 156
    .line 157
    move/from16 v26, v14

    .line 158
    .line 159
    iget-object v8, v4, LQ0/d;->g:LP0/i;

    .line 160
    .line 161
    iget-object v7, v7, LQ0/d;->g:LP0/i;

    .line 162
    .line 163
    const/16 v14, 0x8

    .line 164
    .line 165
    invoke-virtual {v1, v8, v7, v6, v14}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 166
    .line 167
    .line 168
    :goto_b
    if-eqz v22, :cond_c

    .line 169
    .line 170
    if-nez v24, :cond_c

    .line 171
    .line 172
    const/4 v7, 0x5

    .line 173
    goto :goto_c

    .line 174
    :cond_c
    move/from16 v7, v19

    .line 175
    .line 176
    :goto_c
    iget-object v8, v4, LQ0/d;->g:LP0/i;

    .line 177
    .line 178
    iget-object v4, v4, LQ0/d;->d:LQ0/d;

    .line 179
    .line 180
    iget-object v4, v4, LQ0/d;->g:LP0/i;

    .line 181
    .line 182
    invoke-virtual {v1, v8, v4, v6, v7}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 183
    .line 184
    .line 185
    goto :goto_d

    .line 186
    :cond_d
    move/from16 v25, v8

    .line 187
    .line 188
    move/from16 v26, v14

    .line 189
    .line 190
    :goto_d
    if-eqz v23, :cond_f

    .line 191
    .line 192
    invoke-virtual {v13}, LQ0/e;->O()I

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    const/16 v14, 0x8

    .line 197
    .line 198
    if-eq v4, v14, :cond_e

    .line 199
    .line 200
    iget-object v4, v13, LQ0/e;->M:[LQ0/e$b;

    .line 201
    .line 202
    aget-object v4, v4, p2

    .line 203
    .line 204
    if-ne v4, v5, :cond_e

    .line 205
    .line 206
    iget-object v4, v13, LQ0/e;->J:[LQ0/d;

    .line 207
    .line 208
    add-int/lit8 v5, p3, 0x1

    .line 209
    .line 210
    aget-object v5, v4, v5

    .line 211
    .line 212
    iget-object v5, v5, LQ0/d;->g:LP0/i;

    .line 213
    .line 214
    aget-object v4, v4, p3

    .line 215
    .line 216
    iget-object v4, v4, LQ0/d;->g:LP0/i;

    .line 217
    .line 218
    const/4 v6, 0x5

    .line 219
    const/4 v7, 0x0

    .line 220
    invoke-virtual {v1, v5, v4, v7, v6}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 221
    .line 222
    .line 223
    goto :goto_e

    .line 224
    :cond_e
    const/4 v7, 0x0

    .line 225
    :goto_e
    iget-object v4, v13, LQ0/e;->J:[LQ0/d;

    .line 226
    .line 227
    aget-object v4, v4, p3

    .line 228
    .line 229
    iget-object v4, v4, LQ0/d;->g:LP0/i;

    .line 230
    .line 231
    iget-object v5, v0, LQ0/e;->J:[LQ0/d;

    .line 232
    .line 233
    aget-object v5, v5, p3

    .line 234
    .line 235
    iget-object v5, v5, LQ0/d;->g:LP0/i;

    .line 236
    .line 237
    const/16 v14, 0x8

    .line 238
    .line 239
    invoke-virtual {v1, v4, v5, v7, v14}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 240
    .line 241
    .line 242
    :cond_f
    iget-object v4, v13, LQ0/e;->J:[LQ0/d;

    .line 243
    .line 244
    add-int/lit8 v5, p3, 0x1

    .line 245
    .line 246
    aget-object v4, v4, v5

    .line 247
    .line 248
    iget-object v4, v4, LQ0/d;->d:LQ0/d;

    .line 249
    .line 250
    if-eqz v4, :cond_11

    .line 251
    .line 252
    iget-object v4, v4, LQ0/d;->b:LQ0/e;

    .line 253
    .line 254
    iget-object v5, v4, LQ0/e;->J:[LQ0/d;

    .line 255
    .line 256
    aget-object v5, v5, p3

    .line 257
    .line 258
    iget-object v5, v5, LQ0/d;->d:LQ0/d;

    .line 259
    .line 260
    if-eqz v5, :cond_11

    .line 261
    .line 262
    iget-object v5, v5, LQ0/d;->b:LQ0/e;

    .line 263
    .line 264
    if-eq v5, v13, :cond_10

    .line 265
    .line 266
    goto :goto_f

    .line 267
    :cond_10
    move-object/from16 v21, v4

    .line 268
    .line 269
    :cond_11
    :goto_f
    if-eqz v21, :cond_12

    .line 270
    .line 271
    move-object/from16 v13, v21

    .line 272
    .line 273
    move/from16 v8, v25

    .line 274
    .line 275
    goto :goto_10

    .line 276
    :cond_12
    const/4 v8, 0x1

    .line 277
    :goto_10
    move/from16 v4, v18

    .line 278
    .line 279
    move/from16 v5, v23

    .line 280
    .line 281
    move/from16 v6, v24

    .line 282
    .line 283
    move/from16 v14, v26

    .line 284
    .line 285
    goto/16 :goto_7

    .line 286
    .line 287
    :cond_13
    move/from16 v23, v5

    .line 288
    .line 289
    move/from16 v24, v6

    .line 290
    .line 291
    move/from16 v26, v14

    .line 292
    .line 293
    if-eqz v12, :cond_16

    .line 294
    .line 295
    iget-object v4, v10, LQ0/e;->J:[LQ0/d;

    .line 296
    .line 297
    add-int/lit8 v5, p3, 0x1

    .line 298
    .line 299
    aget-object v4, v4, v5

    .line 300
    .line 301
    iget-object v4, v4, LQ0/d;->d:LQ0/d;

    .line 302
    .line 303
    if-eqz v4, :cond_16

    .line 304
    .line 305
    iget-object v4, v12, LQ0/e;->J:[LQ0/d;

    .line 306
    .line 307
    aget-object v4, v4, v5

    .line 308
    .line 309
    iget-object v6, v12, LQ0/e;->M:[LQ0/e$b;

    .line 310
    .line 311
    aget-object v6, v6, p2

    .line 312
    .line 313
    sget-object v7, LQ0/e$b;->s:LQ0/e$b;

    .line 314
    .line 315
    if-ne v6, v7, :cond_14

    .line 316
    .line 317
    iget-object v6, v12, LQ0/e;->n:[I

    .line 318
    .line 319
    aget v6, v6, p2

    .line 320
    .line 321
    if-nez v6, :cond_14

    .line 322
    .line 323
    if-nez v24, :cond_14

    .line 324
    .line 325
    iget-object v6, v4, LQ0/d;->d:LQ0/d;

    .line 326
    .line 327
    iget-object v7, v6, LQ0/d;->b:LQ0/e;

    .line 328
    .line 329
    if-ne v7, v0, :cond_14

    .line 330
    .line 331
    iget-object v7, v4, LQ0/d;->g:LP0/i;

    .line 332
    .line 333
    iget-object v6, v6, LQ0/d;->g:LP0/i;

    .line 334
    .line 335
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 336
    .line 337
    .line 338
    move-result v8

    .line 339
    neg-int v8, v8

    .line 340
    const/4 v14, 0x5

    .line 341
    invoke-virtual {v1, v7, v6, v8, v14}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 342
    .line 343
    .line 344
    goto :goto_11

    .line 345
    :cond_14
    const/4 v14, 0x5

    .line 346
    if-eqz v24, :cond_15

    .line 347
    .line 348
    iget-object v6, v4, LQ0/d;->d:LQ0/d;

    .line 349
    .line 350
    iget-object v7, v6, LQ0/d;->b:LQ0/e;

    .line 351
    .line 352
    if-ne v7, v0, :cond_15

    .line 353
    .line 354
    iget-object v7, v4, LQ0/d;->g:LP0/i;

    .line 355
    .line 356
    iget-object v6, v6, LQ0/d;->g:LP0/i;

    .line 357
    .line 358
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 359
    .line 360
    .line 361
    move-result v8

    .line 362
    neg-int v8, v8

    .line 363
    const/4 v13, 0x4

    .line 364
    invoke-virtual {v1, v7, v6, v8, v13}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 365
    .line 366
    .line 367
    :cond_15
    :goto_11
    iget-object v6, v4, LQ0/d;->g:LP0/i;

    .line 368
    .line 369
    iget-object v7, v10, LQ0/e;->J:[LQ0/d;

    .line 370
    .line 371
    aget-object v5, v7, v5

    .line 372
    .line 373
    iget-object v5, v5, LQ0/d;->d:LQ0/d;

    .line 374
    .line 375
    iget-object v5, v5, LQ0/d;->g:LP0/i;

    .line 376
    .line 377
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 378
    .line 379
    .line 380
    move-result v4

    .line 381
    neg-int v4, v4

    .line 382
    const/4 v7, 0x6

    .line 383
    invoke-virtual {v1, v6, v5, v4, v7}, LP0/d;->j(LP0/i;LP0/i;II)V

    .line 384
    .line 385
    .line 386
    goto :goto_12

    .line 387
    :cond_16
    const/4 v14, 0x5

    .line 388
    :goto_12
    if-eqz v23, :cond_17

    .line 389
    .line 390
    iget-object v0, v0, LQ0/e;->J:[LQ0/d;

    .line 391
    .line 392
    add-int/lit8 v4, p3, 0x1

    .line 393
    .line 394
    aget-object v0, v0, v4

    .line 395
    .line 396
    iget-object v0, v0, LQ0/d;->g:LP0/i;

    .line 397
    .line 398
    iget-object v5, v10, LQ0/e;->J:[LQ0/d;

    .line 399
    .line 400
    aget-object v4, v5, v4

    .line 401
    .line 402
    iget-object v5, v4, LQ0/d;->g:LP0/i;

    .line 403
    .line 404
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    const/16 v6, 0x8

    .line 409
    .line 410
    invoke-virtual {v1, v0, v5, v4, v6}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 411
    .line 412
    .line 413
    :cond_17
    iget-object v0, v2, LQ0/c;->h:Ljava/util/ArrayList;

    .line 414
    .line 415
    if-eqz v0, :cond_1d

    .line 416
    .line 417
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 418
    .line 419
    .line 420
    move-result v4

    .line 421
    const/4 v5, 0x1

    .line 422
    if-le v4, v5, :cond_1d

    .line 423
    .line 424
    iget-boolean v5, v2, LQ0/c;->r:Z

    .line 425
    .line 426
    if-eqz v5, :cond_18

    .line 427
    .line 428
    iget-boolean v5, v2, LQ0/c;->t:Z

    .line 429
    .line 430
    if-nez v5, :cond_18

    .line 431
    .line 432
    iget v5, v2, LQ0/c;->j:I

    .line 433
    .line 434
    int-to-float v5, v5

    .line 435
    move/from16 v29, v5

    .line 436
    .line 437
    goto :goto_13

    .line 438
    :cond_18
    move/from16 v29, v18

    .line 439
    .line 440
    :goto_13
    const/4 v5, 0x0

    .line 441
    move/from16 v28, v5

    .line 442
    .line 443
    move-object/from16 v6, v21

    .line 444
    .line 445
    const/4 v7, 0x0

    .line 446
    :goto_14
    if-ge v7, v4, :cond_1d

    .line 447
    .line 448
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v8

    .line 452
    check-cast v8, LQ0/e;

    .line 453
    .line 454
    iget-object v13, v8, LQ0/e;->q0:[F

    .line 455
    .line 456
    aget v13, v13, p2

    .line 457
    .line 458
    cmpg-float v18, v13, v5

    .line 459
    .line 460
    if-gez v18, :cond_1a

    .line 461
    .line 462
    iget-boolean v13, v2, LQ0/c;->t:Z

    .line 463
    .line 464
    if-eqz v13, :cond_19

    .line 465
    .line 466
    iget-object v8, v8, LQ0/e;->J:[LQ0/d;

    .line 467
    .line 468
    add-int/lit8 v13, p3, 0x1

    .line 469
    .line 470
    aget-object v13, v8, v13

    .line 471
    .line 472
    iget-object v13, v13, LQ0/d;->g:LP0/i;

    .line 473
    .line 474
    aget-object v8, v8, p3

    .line 475
    .line 476
    iget-object v8, v8, LQ0/d;->g:LP0/i;

    .line 477
    .line 478
    move/from16 p0, v5

    .line 479
    .line 480
    const/4 v5, 0x4

    .line 481
    const/4 v14, 0x0

    .line 482
    invoke-virtual {v1, v13, v8, v14, v5}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 483
    .line 484
    .line 485
    move v5, v14

    .line 486
    goto :goto_17

    .line 487
    :cond_19
    move/from16 p0, v5

    .line 488
    .line 489
    const/4 v5, 0x4

    .line 490
    const/high16 v13, 0x3f800000    # 1.0f

    .line 491
    .line 492
    :goto_15
    move/from16 v30, v13

    .line 493
    .line 494
    goto :goto_16

    .line 495
    :cond_1a
    move/from16 p0, v5

    .line 496
    .line 497
    const/4 v5, 0x4

    .line 498
    goto :goto_15

    .line 499
    :goto_16
    cmpl-float v13, v30, p0

    .line 500
    .line 501
    if-nez v13, :cond_1b

    .line 502
    .line 503
    iget-object v8, v8, LQ0/e;->J:[LQ0/d;

    .line 504
    .line 505
    add-int/lit8 v13, p3, 0x1

    .line 506
    .line 507
    aget-object v13, v8, v13

    .line 508
    .line 509
    iget-object v13, v13, LQ0/d;->g:LP0/i;

    .line 510
    .line 511
    aget-object v8, v8, p3

    .line 512
    .line 513
    iget-object v8, v8, LQ0/d;->g:LP0/i;

    .line 514
    .line 515
    const/4 v5, 0x0

    .line 516
    const/16 v14, 0x8

    .line 517
    .line 518
    invoke-virtual {v1, v13, v8, v5, v14}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 519
    .line 520
    .line 521
    :goto_17
    move-object/from16 v18, v0

    .line 522
    .line 523
    goto :goto_19

    .line 524
    :cond_1b
    const/4 v5, 0x0

    .line 525
    if-eqz v6, :cond_1c

    .line 526
    .line 527
    iget-object v6, v6, LQ0/e;->J:[LQ0/d;

    .line 528
    .line 529
    aget-object v13, v6, p3

    .line 530
    .line 531
    iget-object v13, v13, LQ0/d;->g:LP0/i;

    .line 532
    .line 533
    add-int/lit8 v14, p3, 0x1

    .line 534
    .line 535
    aget-object v6, v6, v14

    .line 536
    .line 537
    iget-object v6, v6, LQ0/d;->g:LP0/i;

    .line 538
    .line 539
    iget-object v5, v8, LQ0/e;->J:[LQ0/d;

    .line 540
    .line 541
    move-object/from16 v18, v0

    .line 542
    .line 543
    aget-object v0, v5, p3

    .line 544
    .line 545
    iget-object v0, v0, LQ0/d;->g:LP0/i;

    .line 546
    .line 547
    aget-object v5, v5, v14

    .line 548
    .line 549
    iget-object v5, v5, LQ0/d;->g:LP0/i;

    .line 550
    .line 551
    invoke-virtual {v1}, LP0/d;->r()LP0/b;

    .line 552
    .line 553
    .line 554
    move-result-object v27

    .line 555
    move-object/from16 v33, v0

    .line 556
    .line 557
    move-object/from16 v34, v5

    .line 558
    .line 559
    move-object/from16 v32, v6

    .line 560
    .line 561
    move-object/from16 v31, v13

    .line 562
    .line 563
    invoke-virtual/range {v27 .. v34}, LP0/b;->l(FFFLP0/i;LP0/i;LP0/i;LP0/i;)LP0/b;

    .line 564
    .line 565
    .line 566
    move-object/from16 v0, v27

    .line 567
    .line 568
    invoke-virtual {v1, v0}, LP0/d;->d(LP0/b;)V

    .line 569
    .line 570
    .line 571
    goto :goto_18

    .line 572
    :cond_1c
    move-object/from16 v18, v0

    .line 573
    .line 574
    :goto_18
    move-object v6, v8

    .line 575
    move/from16 v28, v30

    .line 576
    .line 577
    :goto_19
    add-int/lit8 v7, v7, 0x1

    .line 578
    .line 579
    move/from16 v5, p0

    .line 580
    .line 581
    move-object/from16 v0, v18

    .line 582
    .line 583
    const/4 v14, 0x5

    .line 584
    goto/16 :goto_14

    .line 585
    .line 586
    :cond_1d
    if-eqz v11, :cond_23

    .line 587
    .line 588
    if-eq v11, v12, :cond_1e

    .line 589
    .line 590
    if-eqz v24, :cond_23

    .line 591
    .line 592
    :cond_1e
    iget-object v0, v9, LQ0/e;->J:[LQ0/d;

    .line 593
    .line 594
    aget-object v0, v0, p3

    .line 595
    .line 596
    iget-object v2, v10, LQ0/e;->J:[LQ0/d;

    .line 597
    .line 598
    add-int/lit8 v4, p3, 0x1

    .line 599
    .line 600
    aget-object v2, v2, v4

    .line 601
    .line 602
    iget-object v0, v0, LQ0/d;->d:LQ0/d;

    .line 603
    .line 604
    if-eqz v0, :cond_1f

    .line 605
    .line 606
    iget-object v0, v0, LQ0/d;->g:LP0/i;

    .line 607
    .line 608
    goto :goto_1a

    .line 609
    :cond_1f
    move-object/from16 v0, v21

    .line 610
    .line 611
    :goto_1a
    iget-object v2, v2, LQ0/d;->d:LQ0/d;

    .line 612
    .line 613
    if-eqz v2, :cond_20

    .line 614
    .line 615
    iget-object v2, v2, LQ0/d;->g:LP0/i;

    .line 616
    .line 617
    move-object v5, v2

    .line 618
    goto :goto_1b

    .line 619
    :cond_20
    move-object/from16 v5, v21

    .line 620
    .line 621
    :goto_1b
    iget-object v2, v11, LQ0/e;->J:[LQ0/d;

    .line 622
    .line 623
    aget-object v2, v2, p3

    .line 624
    .line 625
    iget-object v6, v12, LQ0/e;->J:[LQ0/d;

    .line 626
    .line 627
    aget-object v4, v6, v4

    .line 628
    .line 629
    if-eqz v0, :cond_22

    .line 630
    .line 631
    if-eqz v5, :cond_22

    .line 632
    .line 633
    if-nez p2, :cond_21

    .line 634
    .line 635
    iget v3, v3, LQ0/e;->b0:F

    .line 636
    .line 637
    goto :goto_1c

    .line 638
    :cond_21
    iget v3, v3, LQ0/e;->c0:F

    .line 639
    .line 640
    :goto_1c
    invoke-virtual {v2}, LQ0/d;->c()I

    .line 641
    .line 642
    .line 643
    move-result v6

    .line 644
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 645
    .line 646
    .line 647
    move-result v7

    .line 648
    iget-object v2, v2, LQ0/d;->g:LP0/i;

    .line 649
    .line 650
    iget-object v4, v4, LQ0/d;->g:LP0/i;

    .line 651
    .line 652
    const/4 v8, 0x7

    .line 653
    move-object/from16 v35, v2

    .line 654
    .line 655
    move-object v2, v0

    .line 656
    move-object v0, v1

    .line 657
    move-object/from16 v1, v35

    .line 658
    .line 659
    move-object/from16 v35, v4

    .line 660
    .line 661
    move v4, v3

    .line 662
    move v3, v6

    .line 663
    move-object/from16 v6, v35

    .line 664
    .line 665
    invoke-virtual/range {v0 .. v8}, LP0/d;->c(LP0/i;LP0/i;IFLP0/i;LP0/i;II)V

    .line 666
    .line 667
    .line 668
    :cond_22
    move-object/from16 v0, p1

    .line 669
    .line 670
    goto/16 :goto_30

    .line 671
    .line 672
    :cond_23
    if-eqz v26, :cond_36

    .line 673
    .line 674
    if-eqz v11, :cond_36

    .line 675
    .line 676
    iget v0, v2, LQ0/c;->j:I

    .line 677
    .line 678
    if-lez v0, :cond_24

    .line 679
    .line 680
    iget v1, v2, LQ0/c;->i:I

    .line 681
    .line 682
    if-ne v1, v0, :cond_24

    .line 683
    .line 684
    const/16 v17, 0x1

    .line 685
    .line 686
    goto :goto_1d

    .line 687
    :cond_24
    const/16 v17, 0x0

    .line 688
    .line 689
    :goto_1d
    move-object v13, v11

    .line 690
    move-object v14, v13

    .line 691
    :goto_1e
    if-eqz v13, :cond_22

    .line 692
    .line 693
    iget-object v0, v13, LQ0/e;->s0:[LQ0/e;

    .line 694
    .line 695
    aget-object v0, v0, p2

    .line 696
    .line 697
    :goto_1f
    if-eqz v0, :cond_25

    .line 698
    .line 699
    invoke-virtual {v0}, LQ0/e;->O()I

    .line 700
    .line 701
    .line 702
    move-result v1

    .line 703
    const/16 v6, 0x8

    .line 704
    .line 705
    if-ne v1, v6, :cond_26

    .line 706
    .line 707
    iget-object v0, v0, LQ0/e;->s0:[LQ0/e;

    .line 708
    .line 709
    aget-object v0, v0, p2

    .line 710
    .line 711
    goto :goto_1f

    .line 712
    :cond_25
    const/16 v6, 0x8

    .line 713
    .line 714
    :cond_26
    if-nez v0, :cond_28

    .line 715
    .line 716
    if-ne v13, v12, :cond_27

    .line 717
    .line 718
    goto :goto_20

    .line 719
    :cond_27
    move-object/from16 v18, v0

    .line 720
    .line 721
    move-object/from16 p0, v13

    .line 722
    .line 723
    const/16 v20, 0x5

    .line 724
    .line 725
    move v13, v6

    .line 726
    goto/16 :goto_26

    .line 727
    .line 728
    :cond_28
    :goto_20
    iget-object v1, v13, LQ0/e;->J:[LQ0/d;

    .line 729
    .line 730
    aget-object v1, v1, p3

    .line 731
    .line 732
    iget-object v2, v1, LQ0/d;->g:LP0/i;

    .line 733
    .line 734
    iget-object v3, v1, LQ0/d;->d:LQ0/d;

    .line 735
    .line 736
    if-eqz v3, :cond_29

    .line 737
    .line 738
    iget-object v3, v3, LQ0/d;->g:LP0/i;

    .line 739
    .line 740
    goto :goto_21

    .line 741
    :cond_29
    move-object/from16 v3, v21

    .line 742
    .line 743
    :goto_21
    if-eq v14, v13, :cond_2a

    .line 744
    .line 745
    iget-object v3, v14, LQ0/e;->J:[LQ0/d;

    .line 746
    .line 747
    add-int/lit8 v4, p3, 0x1

    .line 748
    .line 749
    aget-object v3, v3, v4

    .line 750
    .line 751
    iget-object v3, v3, LQ0/d;->g:LP0/i;

    .line 752
    .line 753
    goto :goto_22

    .line 754
    :cond_2a
    if-ne v13, v11, :cond_2c

    .line 755
    .line 756
    if-ne v14, v13, :cond_2c

    .line 757
    .line 758
    iget-object v3, v9, LQ0/e;->J:[LQ0/d;

    .line 759
    .line 760
    aget-object v3, v3, p3

    .line 761
    .line 762
    iget-object v3, v3, LQ0/d;->d:LQ0/d;

    .line 763
    .line 764
    if-eqz v3, :cond_2b

    .line 765
    .line 766
    iget-object v3, v3, LQ0/d;->g:LP0/i;

    .line 767
    .line 768
    goto :goto_22

    .line 769
    :cond_2b
    move-object/from16 v3, v21

    .line 770
    .line 771
    :cond_2c
    :goto_22
    invoke-virtual {v1}, LQ0/d;->c()I

    .line 772
    .line 773
    .line 774
    move-result v1

    .line 775
    iget-object v4, v13, LQ0/e;->J:[LQ0/d;

    .line 776
    .line 777
    add-int/lit8 v5, p3, 0x1

    .line 778
    .line 779
    aget-object v4, v4, v5

    .line 780
    .line 781
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 782
    .line 783
    .line 784
    move-result v4

    .line 785
    if-eqz v0, :cond_2d

    .line 786
    .line 787
    iget-object v7, v0, LQ0/e;->J:[LQ0/d;

    .line 788
    .line 789
    aget-object v7, v7, p3

    .line 790
    .line 791
    iget-object v8, v7, LQ0/d;->g:LP0/i;

    .line 792
    .line 793
    iget-object v6, v13, LQ0/e;->J:[LQ0/d;

    .line 794
    .line 795
    aget-object v6, v6, v5

    .line 796
    .line 797
    iget-object v6, v6, LQ0/d;->g:LP0/i;

    .line 798
    .line 799
    goto :goto_24

    .line 800
    :cond_2d
    iget-object v6, v10, LQ0/e;->J:[LQ0/d;

    .line 801
    .line 802
    aget-object v6, v6, v5

    .line 803
    .line 804
    iget-object v7, v6, LQ0/d;->d:LQ0/d;

    .line 805
    .line 806
    if-eqz v7, :cond_2e

    .line 807
    .line 808
    iget-object v6, v7, LQ0/d;->g:LP0/i;

    .line 809
    .line 810
    move-object v8, v6

    .line 811
    goto :goto_23

    .line 812
    :cond_2e
    move-object/from16 v8, v21

    .line 813
    .line 814
    :goto_23
    iget-object v6, v13, LQ0/e;->J:[LQ0/d;

    .line 815
    .line 816
    aget-object v6, v6, v5

    .line 817
    .line 818
    iget-object v6, v6, LQ0/d;->g:LP0/i;

    .line 819
    .line 820
    :goto_24
    if-eqz v7, :cond_2f

    .line 821
    .line 822
    invoke-virtual {v7}, LQ0/d;->c()I

    .line 823
    .line 824
    .line 825
    move-result v7

    .line 826
    add-int/2addr v4, v7

    .line 827
    :cond_2f
    if-eqz v14, :cond_30

    .line 828
    .line 829
    iget-object v7, v14, LQ0/e;->J:[LQ0/d;

    .line 830
    .line 831
    aget-object v7, v7, v5

    .line 832
    .line 833
    invoke-virtual {v7}, LQ0/d;->c()I

    .line 834
    .line 835
    .line 836
    move-result v7

    .line 837
    add-int/2addr v1, v7

    .line 838
    :cond_30
    if-eqz v2, :cond_34

    .line 839
    .line 840
    if-eqz v3, :cond_34

    .line 841
    .line 842
    if-eqz v8, :cond_34

    .line 843
    .line 844
    if-eqz v6, :cond_34

    .line 845
    .line 846
    if-ne v13, v11, :cond_31

    .line 847
    .line 848
    iget-object v1, v11, LQ0/e;->J:[LQ0/d;

    .line 849
    .line 850
    aget-object v1, v1, p3

    .line 851
    .line 852
    invoke-virtual {v1}, LQ0/d;->c()I

    .line 853
    .line 854
    .line 855
    move-result v1

    .line 856
    :cond_31
    if-ne v13, v12, :cond_32

    .line 857
    .line 858
    iget-object v4, v12, LQ0/e;->J:[LQ0/d;

    .line 859
    .line 860
    aget-object v4, v4, v5

    .line 861
    .line 862
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 863
    .line 864
    .line 865
    move-result v4

    .line 866
    :cond_32
    move v7, v4

    .line 867
    move-object v5, v8

    .line 868
    if-eqz v17, :cond_33

    .line 869
    .line 870
    const/16 v8, 0x8

    .line 871
    .line 872
    goto :goto_25

    .line 873
    :cond_33
    const/4 v8, 0x5

    .line 874
    :goto_25
    const/high16 v4, 0x3f000000    # 0.5f

    .line 875
    .line 876
    move-object/from16 p0, v3

    .line 877
    .line 878
    move v3, v1

    .line 879
    move-object v1, v2

    .line 880
    move-object/from16 v2, p0

    .line 881
    .line 882
    move-object/from16 v18, v0

    .line 883
    .line 884
    move-object/from16 p0, v13

    .line 885
    .line 886
    const/16 v13, 0x8

    .line 887
    .line 888
    const/16 v20, 0x5

    .line 889
    .line 890
    move-object/from16 v0, p1

    .line 891
    .line 892
    invoke-virtual/range {v0 .. v8}, LP0/d;->c(LP0/i;LP0/i;IFLP0/i;LP0/i;II)V

    .line 893
    .line 894
    .line 895
    goto :goto_26

    .line 896
    :cond_34
    move-object/from16 v18, v0

    .line 897
    .line 898
    move-object/from16 p0, v13

    .line 899
    .line 900
    const/16 v13, 0x8

    .line 901
    .line 902
    const/16 v20, 0x5

    .line 903
    .line 904
    :goto_26
    invoke-virtual/range {p0 .. p0}, LQ0/e;->O()I

    .line 905
    .line 906
    .line 907
    move-result v0

    .line 908
    if-eq v0, v13, :cond_35

    .line 909
    .line 910
    move-object/from16 v14, p0

    .line 911
    .line 912
    :cond_35
    move-object/from16 v13, v18

    .line 913
    .line 914
    goto/16 :goto_1e

    .line 915
    .line 916
    :cond_36
    const/16 v13, 0x8

    .line 917
    .line 918
    if-eqz v15, :cond_22

    .line 919
    .line 920
    if-eqz v11, :cond_22

    .line 921
    .line 922
    iget v0, v2, LQ0/c;->j:I

    .line 923
    .line 924
    if-lez v0, :cond_37

    .line 925
    .line 926
    iget v1, v2, LQ0/c;->i:I

    .line 927
    .line 928
    if-ne v1, v0, :cond_37

    .line 929
    .line 930
    const/16 v17, 0x1

    .line 931
    .line 932
    goto :goto_27

    .line 933
    :cond_37
    const/16 v17, 0x0

    .line 934
    .line 935
    :goto_27
    move-object v0, v11

    .line 936
    move-object v14, v0

    .line 937
    :goto_28
    if-eqz v14, :cond_43

    .line 938
    .line 939
    iget-object v1, v14, LQ0/e;->s0:[LQ0/e;

    .line 940
    .line 941
    aget-object v1, v1, p2

    .line 942
    .line 943
    :goto_29
    if-eqz v1, :cond_38

    .line 944
    .line 945
    invoke-virtual {v1}, LQ0/e;->O()I

    .line 946
    .line 947
    .line 948
    move-result v2

    .line 949
    if-ne v2, v13, :cond_38

    .line 950
    .line 951
    iget-object v1, v1, LQ0/e;->s0:[LQ0/e;

    .line 952
    .line 953
    aget-object v1, v1, p2

    .line 954
    .line 955
    goto :goto_29

    .line 956
    :cond_38
    if-eq v14, v11, :cond_41

    .line 957
    .line 958
    if-eq v14, v12, :cond_41

    .line 959
    .line 960
    if-eqz v1, :cond_41

    .line 961
    .line 962
    if-ne v1, v12, :cond_39

    .line 963
    .line 964
    move-object/from16 v1, v21

    .line 965
    .line 966
    :cond_39
    iget-object v2, v14, LQ0/e;->J:[LQ0/d;

    .line 967
    .line 968
    aget-object v2, v2, p3

    .line 969
    .line 970
    iget-object v3, v2, LQ0/d;->g:LP0/i;

    .line 971
    .line 972
    iget-object v4, v2, LQ0/d;->d:LQ0/d;

    .line 973
    .line 974
    if-eqz v4, :cond_3a

    .line 975
    .line 976
    iget-object v4, v4, LQ0/d;->g:LP0/i;

    .line 977
    .line 978
    :cond_3a
    iget-object v4, v0, LQ0/e;->J:[LQ0/d;

    .line 979
    .line 980
    add-int/lit8 v5, p3, 0x1

    .line 981
    .line 982
    aget-object v4, v4, v5

    .line 983
    .line 984
    iget-object v4, v4, LQ0/d;->g:LP0/i;

    .line 985
    .line 986
    invoke-virtual {v2}, LQ0/d;->c()I

    .line 987
    .line 988
    .line 989
    move-result v2

    .line 990
    iget-object v6, v14, LQ0/e;->J:[LQ0/d;

    .line 991
    .line 992
    aget-object v6, v6, v5

    .line 993
    .line 994
    invoke-virtual {v6}, LQ0/d;->c()I

    .line 995
    .line 996
    .line 997
    move-result v6

    .line 998
    if-eqz v1, :cond_3c

    .line 999
    .line 1000
    iget-object v7, v1, LQ0/e;->J:[LQ0/d;

    .line 1001
    .line 1002
    aget-object v7, v7, p3

    .line 1003
    .line 1004
    iget-object v8, v7, LQ0/d;->g:LP0/i;

    .line 1005
    .line 1006
    iget-object v13, v7, LQ0/d;->d:LQ0/d;

    .line 1007
    .line 1008
    if-eqz v13, :cond_3b

    .line 1009
    .line 1010
    iget-object v13, v13, LQ0/d;->g:LP0/i;

    .line 1011
    .line 1012
    goto :goto_2b

    .line 1013
    :cond_3b
    move-object/from16 v13, v21

    .line 1014
    .line 1015
    goto :goto_2b

    .line 1016
    :cond_3c
    iget-object v7, v12, LQ0/e;->J:[LQ0/d;

    .line 1017
    .line 1018
    aget-object v7, v7, p3

    .line 1019
    .line 1020
    if-eqz v7, :cond_3d

    .line 1021
    .line 1022
    iget-object v8, v7, LQ0/d;->g:LP0/i;

    .line 1023
    .line 1024
    goto :goto_2a

    .line 1025
    :cond_3d
    move-object/from16 v8, v21

    .line 1026
    .line 1027
    :goto_2a
    iget-object v13, v14, LQ0/e;->J:[LQ0/d;

    .line 1028
    .line 1029
    aget-object v13, v13, v5

    .line 1030
    .line 1031
    iget-object v13, v13, LQ0/d;->g:LP0/i;

    .line 1032
    .line 1033
    :goto_2b
    if-eqz v7, :cond_3e

    .line 1034
    .line 1035
    invoke-virtual {v7}, LQ0/d;->c()I

    .line 1036
    .line 1037
    .line 1038
    move-result v7

    .line 1039
    add-int/2addr v6, v7

    .line 1040
    :cond_3e
    move v7, v6

    .line 1041
    iget-object v6, v0, LQ0/e;->J:[LQ0/d;

    .line 1042
    .line 1043
    aget-object v5, v6, v5

    .line 1044
    .line 1045
    invoke-virtual {v5}, LQ0/d;->c()I

    .line 1046
    .line 1047
    .line 1048
    move-result v5

    .line 1049
    add-int/2addr v2, v5

    .line 1050
    move-object v5, v8

    .line 1051
    if-eqz v17, :cond_3f

    .line 1052
    .line 1053
    const/16 v8, 0x8

    .line 1054
    .line 1055
    goto :goto_2c

    .line 1056
    :cond_3f
    const/4 v8, 0x4

    .line 1057
    :goto_2c
    if-eqz v3, :cond_40

    .line 1058
    .line 1059
    if-eqz v4, :cond_40

    .line 1060
    .line 1061
    if-eqz v5, :cond_40

    .line 1062
    .line 1063
    if-eqz v13, :cond_40

    .line 1064
    .line 1065
    move-object v6, v1

    .line 1066
    move-object v1, v3

    .line 1067
    move v3, v2

    .line 1068
    move-object v2, v4

    .line 1069
    const/high16 v4, 0x3f000000    # 0.5f

    .line 1070
    .line 1071
    move-object/from16 v18, v6

    .line 1072
    .line 1073
    move-object v6, v13

    .line 1074
    const/16 v19, 0x4

    .line 1075
    .line 1076
    move-object v13, v0

    .line 1077
    move-object/from16 v0, p1

    .line 1078
    .line 1079
    invoke-virtual/range {v0 .. v8}, LP0/d;->c(LP0/i;LP0/i;IFLP0/i;LP0/i;II)V

    .line 1080
    .line 1081
    .line 1082
    goto :goto_2d

    .line 1083
    :cond_40
    move-object v13, v0

    .line 1084
    move-object/from16 v18, v1

    .line 1085
    .line 1086
    const/16 v19, 0x4

    .line 1087
    .line 1088
    move-object/from16 v0, p1

    .line 1089
    .line 1090
    :goto_2d
    move-object/from16 v1, v18

    .line 1091
    .line 1092
    goto :goto_2e

    .line 1093
    :cond_41
    move-object v13, v0

    .line 1094
    const/16 v19, 0x4

    .line 1095
    .line 1096
    move-object/from16 v0, p1

    .line 1097
    .line 1098
    :goto_2e
    invoke-virtual {v14}, LQ0/e;->O()I

    .line 1099
    .line 1100
    .line 1101
    move-result v2

    .line 1102
    const/16 v6, 0x8

    .line 1103
    .line 1104
    if-eq v2, v6, :cond_42

    .line 1105
    .line 1106
    move-object v13, v14

    .line 1107
    :cond_42
    move-object v14, v1

    .line 1108
    move-object v0, v13

    .line 1109
    move v13, v6

    .line 1110
    goto/16 :goto_28

    .line 1111
    .line 1112
    :cond_43
    move-object/from16 v0, p1

    .line 1113
    .line 1114
    iget-object v1, v11, LQ0/e;->J:[LQ0/d;

    .line 1115
    .line 1116
    aget-object v1, v1, p3

    .line 1117
    .line 1118
    iget-object v2, v9, LQ0/e;->J:[LQ0/d;

    .line 1119
    .line 1120
    aget-object v2, v2, p3

    .line 1121
    .line 1122
    iget-object v2, v2, LQ0/d;->d:LQ0/d;

    .line 1123
    .line 1124
    iget-object v3, v12, LQ0/e;->J:[LQ0/d;

    .line 1125
    .line 1126
    add-int/lit8 v4, p3, 0x1

    .line 1127
    .line 1128
    aget-object v9, v3, v4

    .line 1129
    .line 1130
    iget-object v3, v10, LQ0/e;->J:[LQ0/d;

    .line 1131
    .line 1132
    aget-object v3, v3, v4

    .line 1133
    .line 1134
    iget-object v13, v3, LQ0/d;->d:LQ0/d;

    .line 1135
    .line 1136
    const/4 v8, 0x5

    .line 1137
    if-eqz v2, :cond_45

    .line 1138
    .line 1139
    if-eq v11, v12, :cond_44

    .line 1140
    .line 1141
    iget-object v3, v1, LQ0/d;->g:LP0/i;

    .line 1142
    .line 1143
    iget-object v2, v2, LQ0/d;->g:LP0/i;

    .line 1144
    .line 1145
    invoke-virtual {v1}, LQ0/d;->c()I

    .line 1146
    .line 1147
    .line 1148
    move-result v1

    .line 1149
    invoke-virtual {v0, v3, v2, v1, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 1150
    .line 1151
    .line 1152
    goto :goto_2f

    .line 1153
    :cond_44
    if-eqz v13, :cond_45

    .line 1154
    .line 1155
    move-object v3, v1

    .line 1156
    iget-object v1, v3, LQ0/d;->g:LP0/i;

    .line 1157
    .line 1158
    iget-object v2, v2, LQ0/d;->g:LP0/i;

    .line 1159
    .line 1160
    invoke-virtual {v3}, LQ0/d;->c()I

    .line 1161
    .line 1162
    .line 1163
    move-result v3

    .line 1164
    iget-object v5, v9, LQ0/d;->g:LP0/i;

    .line 1165
    .line 1166
    iget-object v6, v13, LQ0/d;->g:LP0/i;

    .line 1167
    .line 1168
    invoke-virtual {v9}, LQ0/d;->c()I

    .line 1169
    .line 1170
    .line 1171
    move-result v7

    .line 1172
    const/high16 v4, 0x3f000000    # 0.5f

    .line 1173
    .line 1174
    invoke-virtual/range {v0 .. v8}, LP0/d;->c(LP0/i;LP0/i;IFLP0/i;LP0/i;II)V

    .line 1175
    .line 1176
    .line 1177
    :cond_45
    :goto_2f
    if-eqz v13, :cond_46

    .line 1178
    .line 1179
    if-eq v11, v12, :cond_46

    .line 1180
    .line 1181
    iget-object v1, v9, LQ0/d;->g:LP0/i;

    .line 1182
    .line 1183
    iget-object v2, v13, LQ0/d;->g:LP0/i;

    .line 1184
    .line 1185
    invoke-virtual {v9}, LQ0/d;->c()I

    .line 1186
    .line 1187
    .line 1188
    move-result v3

    .line 1189
    neg-int v3, v3

    .line 1190
    invoke-virtual {v0, v1, v2, v3, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 1191
    .line 1192
    .line 1193
    :cond_46
    :goto_30
    if-nez v26, :cond_47

    .line 1194
    .line 1195
    if-eqz v15, :cond_4d

    .line 1196
    .line 1197
    :cond_47
    if-eqz v11, :cond_4d

    .line 1198
    .line 1199
    if-eq v11, v12, :cond_4d

    .line 1200
    .line 1201
    iget-object v1, v11, LQ0/e;->J:[LQ0/d;

    .line 1202
    .line 1203
    aget-object v2, v1, p3

    .line 1204
    .line 1205
    iget-object v3, v12, LQ0/e;->J:[LQ0/d;

    .line 1206
    .line 1207
    const/16 v16, 0x1

    .line 1208
    .line 1209
    add-int/lit8 v4, p3, 0x1

    .line 1210
    .line 1211
    aget-object v3, v3, v4

    .line 1212
    .line 1213
    iget-object v5, v2, LQ0/d;->d:LQ0/d;

    .line 1214
    .line 1215
    if-eqz v5, :cond_48

    .line 1216
    .line 1217
    iget-object v5, v5, LQ0/d;->g:LP0/i;

    .line 1218
    .line 1219
    goto :goto_31

    .line 1220
    :cond_48
    move-object/from16 v5, v21

    .line 1221
    .line 1222
    :goto_31
    iget-object v6, v3, LQ0/d;->d:LQ0/d;

    .line 1223
    .line 1224
    if-eqz v6, :cond_49

    .line 1225
    .line 1226
    iget-object v6, v6, LQ0/d;->g:LP0/i;

    .line 1227
    .line 1228
    goto :goto_32

    .line 1229
    :cond_49
    move-object/from16 v6, v21

    .line 1230
    .line 1231
    :goto_32
    if-eq v10, v12, :cond_4b

    .line 1232
    .line 1233
    iget-object v6, v10, LQ0/e;->J:[LQ0/d;

    .line 1234
    .line 1235
    aget-object v6, v6, v4

    .line 1236
    .line 1237
    iget-object v6, v6, LQ0/d;->d:LQ0/d;

    .line 1238
    .line 1239
    if-eqz v6, :cond_4a

    .line 1240
    .line 1241
    iget-object v6, v6, LQ0/d;->g:LP0/i;

    .line 1242
    .line 1243
    move-object/from16 v21, v6

    .line 1244
    .line 1245
    :cond_4a
    move-object/from16 v6, v21

    .line 1246
    .line 1247
    :cond_4b
    if-ne v11, v12, :cond_4c

    .line 1248
    .line 1249
    aget-object v3, v1, v4

    .line 1250
    .line 1251
    :cond_4c
    if-eqz v5, :cond_4d

    .line 1252
    .line 1253
    if-eqz v6, :cond_4d

    .line 1254
    .line 1255
    invoke-virtual {v2}, LQ0/d;->c()I

    .line 1256
    .line 1257
    .line 1258
    move-result v1

    .line 1259
    iget-object v7, v12, LQ0/e;->J:[LQ0/d;

    .line 1260
    .line 1261
    aget-object v4, v7, v4

    .line 1262
    .line 1263
    invoke-virtual {v4}, LQ0/d;->c()I

    .line 1264
    .line 1265
    .line 1266
    move-result v7

    .line 1267
    iget-object v2, v2, LQ0/d;->g:LP0/i;

    .line 1268
    .line 1269
    iget-object v3, v3, LQ0/d;->g:LP0/i;

    .line 1270
    .line 1271
    const/4 v8, 0x5

    .line 1272
    const/high16 v4, 0x3f000000    # 0.5f

    .line 1273
    .line 1274
    move-object/from16 v35, v3

    .line 1275
    .line 1276
    move v3, v1

    .line 1277
    move-object v1, v2

    .line 1278
    move-object v2, v5

    .line 1279
    move-object v5, v6

    .line 1280
    move-object/from16 v6, v35

    .line 1281
    .line 1282
    invoke-virtual/range {v0 .. v8}, LP0/d;->c(LP0/i;LP0/i;IFLP0/i;LP0/i;II)V

    .line 1283
    .line 1284
    .line 1285
    :cond_4d
    return-void
.end method
