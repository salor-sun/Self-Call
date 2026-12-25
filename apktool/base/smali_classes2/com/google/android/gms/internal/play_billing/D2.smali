.class final Lcom/google/android/gms/internal/play_billing/D2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/L2;


# static fields
.field private static final l:[I

.field private static final m:Lsun/misc/Unsafe;


# instance fields
.field private final a:[I

.field private final b:[Ljava/lang/Object;

.field private final c:I

.field private final d:I

.field private final e:Lcom/google/android/gms/internal/play_billing/A2;

.field private final f:Z

.field private final g:[I

.field private final h:I

.field private final i:I

.field private final j:Lcom/google/android/gms/internal/play_billing/Z2;

.field private final k:Lcom/google/android/gms/internal/play_billing/T1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/google/android/gms/internal/play_billing/D2;->l:[I

    .line 5
    .line 6
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/g3;->g()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method private constructor <init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/play_billing/A2;Z[IIILcom/google/android/gms/internal/play_billing/F2;Lcom/google/android/gms/internal/play_billing/o2;Lcom/google/android/gms/internal/play_billing/Z2;Lcom/google/android/gms/internal/play_billing/T1;Lcom/google/android/gms/internal/play_billing/w2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/D2;->b:[Ljava/lang/Object;

    iput p3, p0, Lcom/google/android/gms/internal/play_billing/D2;->c:I

    iput p4, p0, Lcom/google/android/gms/internal/play_billing/D2;->d:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    iput-object p7, p0, Lcom/google/android/gms/internal/play_billing/D2;->g:[I

    iput p8, p0, Lcom/google/android/gms/internal/play_billing/D2;->h:I

    iput p9, p0, Lcom/google/android/gms/internal/play_billing/D2;->i:I

    iput-object p12, p0, Lcom/google/android/gms/internal/play_billing/D2;->j:Lcom/google/android/gms/internal/play_billing/Z2;

    iput-object p13, p0, Lcom/google/android/gms/internal/play_billing/D2;->k:Lcom/google/android/gms/internal/play_billing/T1;

    iput-object p5, p0, Lcom/google/android/gms/internal/play_billing/D2;->e:Lcom/google/android/gms/internal/play_billing/A2;

    return-void
.end method

.method static A(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/a3;
    .locals 2

    .line 1
    check-cast p0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 4
    .line 5
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/a3;->c()Lcom/google/android/gms/internal/play_billing/a3;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/a3;->f()Lcom/google/android/gms/internal/play_billing/a3;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method static B(Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/y2;Lcom/google/android/gms/internal/play_billing/F2;Lcom/google/android/gms/internal/play_billing/o2;Lcom/google/android/gms/internal/play_billing/Z2;Lcom/google/android/gms/internal/play_billing/T1;Lcom/google/android/gms/internal/play_billing/w2;)Lcom/google/android/gms/internal/play_billing/D2;
    .locals 32

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 4
    .line 5
    if-eqz v1, :cond_37

    .line 6
    .line 7
    instance-of v2, v0, Lcom/google/android/gms/internal/play_billing/K2;

    .line 8
    .line 9
    if-eqz v2, :cond_36

    .line 10
    .line 11
    check-cast v0, Lcom/google/android/gms/internal/play_billing/K2;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/K2;->a()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    const v6, 0xd800

    .line 27
    .line 28
    .line 29
    if-lt v5, v6, :cond_0

    .line 30
    .line 31
    const/4 v5, 0x1

    .line 32
    :goto_0
    add-int/lit8 v8, v5, 0x1

    .line 33
    .line 34
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-lt v5, v6, :cond_1

    .line 39
    .line 40
    move v5, v8

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v8, 0x1

    .line 43
    :cond_1
    add-int/lit8 v5, v8, 0x1

    .line 44
    .line 45
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-lt v8, v6, :cond_3

    .line 50
    .line 51
    and-int/lit16 v8, v8, 0x1fff

    .line 52
    .line 53
    const/16 v10, 0xd

    .line 54
    .line 55
    :goto_1
    add-int/lit8 v11, v5, 0x1

    .line 56
    .line 57
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-lt v5, v6, :cond_2

    .line 62
    .line 63
    and-int/lit16 v5, v5, 0x1fff

    .line 64
    .line 65
    shl-int/2addr v5, v10

    .line 66
    or-int/2addr v8, v5

    .line 67
    add-int/lit8 v10, v10, 0xd

    .line 68
    .line 69
    move v5, v11

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    shl-int/2addr v5, v10

    .line 72
    or-int/2addr v8, v5

    .line 73
    move v5, v11

    .line 74
    :cond_3
    if-nez v8, :cond_4

    .line 75
    .line 76
    sget-object v8, Lcom/google/android/gms/internal/play_billing/D2;->l:[I

    .line 77
    .line 78
    move v12, v4

    .line 79
    move v13, v12

    .line 80
    move v14, v13

    .line 81
    move/from16 v16, v14

    .line 82
    .line 83
    move/from16 v18, v16

    .line 84
    .line 85
    move-object/from16 v17, v8

    .line 86
    .line 87
    move/from16 v8, v18

    .line 88
    .line 89
    goto/16 :goto_a

    .line 90
    .line 91
    :cond_4
    add-int/lit8 v8, v5, 0x1

    .line 92
    .line 93
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-lt v5, v6, :cond_6

    .line 98
    .line 99
    and-int/lit16 v5, v5, 0x1fff

    .line 100
    .line 101
    const/16 v10, 0xd

    .line 102
    .line 103
    :goto_2
    add-int/lit8 v11, v8, 0x1

    .line 104
    .line 105
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    if-lt v8, v6, :cond_5

    .line 110
    .line 111
    and-int/lit16 v8, v8, 0x1fff

    .line 112
    .line 113
    shl-int/2addr v8, v10

    .line 114
    or-int/2addr v5, v8

    .line 115
    add-int/lit8 v10, v10, 0xd

    .line 116
    .line 117
    move v8, v11

    .line 118
    goto :goto_2

    .line 119
    :cond_5
    shl-int/2addr v8, v10

    .line 120
    or-int/2addr v5, v8

    .line 121
    move v8, v11

    .line 122
    :cond_6
    add-int/lit8 v10, v8, 0x1

    .line 123
    .line 124
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-lt v8, v6, :cond_8

    .line 129
    .line 130
    and-int/lit16 v8, v8, 0x1fff

    .line 131
    .line 132
    const/16 v11, 0xd

    .line 133
    .line 134
    :goto_3
    add-int/lit8 v12, v10, 0x1

    .line 135
    .line 136
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    .line 137
    .line 138
    .line 139
    move-result v10

    .line 140
    if-lt v10, v6, :cond_7

    .line 141
    .line 142
    and-int/lit16 v10, v10, 0x1fff

    .line 143
    .line 144
    shl-int/2addr v10, v11

    .line 145
    or-int/2addr v8, v10

    .line 146
    add-int/lit8 v11, v11, 0xd

    .line 147
    .line 148
    move v10, v12

    .line 149
    goto :goto_3

    .line 150
    :cond_7
    shl-int/2addr v10, v11

    .line 151
    or-int/2addr v8, v10

    .line 152
    move v10, v12

    .line 153
    :cond_8
    add-int/lit8 v11, v10, 0x1

    .line 154
    .line 155
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    .line 156
    .line 157
    .line 158
    move-result v10

    .line 159
    if-lt v10, v6, :cond_a

    .line 160
    .line 161
    and-int/lit16 v10, v10, 0x1fff

    .line 162
    .line 163
    const/16 v12, 0xd

    .line 164
    .line 165
    :goto_4
    add-int/lit8 v13, v11, 0x1

    .line 166
    .line 167
    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    if-lt v11, v6, :cond_9

    .line 172
    .line 173
    and-int/lit16 v11, v11, 0x1fff

    .line 174
    .line 175
    shl-int/2addr v11, v12

    .line 176
    or-int/2addr v10, v11

    .line 177
    add-int/lit8 v12, v12, 0xd

    .line 178
    .line 179
    move v11, v13

    .line 180
    goto :goto_4

    .line 181
    :cond_9
    shl-int/2addr v11, v12

    .line 182
    or-int/2addr v10, v11

    .line 183
    move v11, v13

    .line 184
    :cond_a
    add-int/lit8 v12, v11, 0x1

    .line 185
    .line 186
    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    if-lt v11, v6, :cond_c

    .line 191
    .line 192
    and-int/lit16 v11, v11, 0x1fff

    .line 193
    .line 194
    const/16 v13, 0xd

    .line 195
    .line 196
    :goto_5
    add-int/lit8 v14, v12, 0x1

    .line 197
    .line 198
    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    .line 199
    .line 200
    .line 201
    move-result v12

    .line 202
    if-lt v12, v6, :cond_b

    .line 203
    .line 204
    and-int/lit16 v12, v12, 0x1fff

    .line 205
    .line 206
    shl-int/2addr v12, v13

    .line 207
    or-int/2addr v11, v12

    .line 208
    add-int/lit8 v13, v13, 0xd

    .line 209
    .line 210
    move v12, v14

    .line 211
    goto :goto_5

    .line 212
    :cond_b
    shl-int/2addr v12, v13

    .line 213
    or-int/2addr v11, v12

    .line 214
    move v12, v14

    .line 215
    :cond_c
    add-int/lit8 v13, v12, 0x1

    .line 216
    .line 217
    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    .line 218
    .line 219
    .line 220
    move-result v12

    .line 221
    if-lt v12, v6, :cond_e

    .line 222
    .line 223
    and-int/lit16 v12, v12, 0x1fff

    .line 224
    .line 225
    const/16 v14, 0xd

    .line 226
    .line 227
    :goto_6
    add-int/lit8 v15, v13, 0x1

    .line 228
    .line 229
    invoke-virtual {v2, v13}, Ljava/lang/String;->charAt(I)C

    .line 230
    .line 231
    .line 232
    move-result v13

    .line 233
    if-lt v13, v6, :cond_d

    .line 234
    .line 235
    and-int/lit16 v13, v13, 0x1fff

    .line 236
    .line 237
    shl-int/2addr v13, v14

    .line 238
    or-int/2addr v12, v13

    .line 239
    add-int/lit8 v14, v14, 0xd

    .line 240
    .line 241
    move v13, v15

    .line 242
    goto :goto_6

    .line 243
    :cond_d
    shl-int/2addr v13, v14

    .line 244
    or-int/2addr v12, v13

    .line 245
    move v13, v15

    .line 246
    :cond_e
    add-int/lit8 v14, v13, 0x1

    .line 247
    .line 248
    invoke-virtual {v2, v13}, Ljava/lang/String;->charAt(I)C

    .line 249
    .line 250
    .line 251
    move-result v13

    .line 252
    if-lt v13, v6, :cond_10

    .line 253
    .line 254
    and-int/lit16 v13, v13, 0x1fff

    .line 255
    .line 256
    const/16 v15, 0xd

    .line 257
    .line 258
    :goto_7
    add-int/lit8 v16, v14, 0x1

    .line 259
    .line 260
    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    .line 261
    .line 262
    .line 263
    move-result v14

    .line 264
    if-lt v14, v6, :cond_f

    .line 265
    .line 266
    and-int/lit16 v14, v14, 0x1fff

    .line 267
    .line 268
    shl-int/2addr v14, v15

    .line 269
    or-int/2addr v13, v14

    .line 270
    add-int/lit8 v15, v15, 0xd

    .line 271
    .line 272
    move/from16 v14, v16

    .line 273
    .line 274
    goto :goto_7

    .line 275
    :cond_f
    shl-int/2addr v14, v15

    .line 276
    or-int/2addr v13, v14

    .line 277
    move/from16 v14, v16

    .line 278
    .line 279
    :cond_10
    add-int/lit8 v15, v14, 0x1

    .line 280
    .line 281
    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    .line 282
    .line 283
    .line 284
    move-result v14

    .line 285
    if-lt v14, v6, :cond_12

    .line 286
    .line 287
    :goto_8
    add-int/lit8 v14, v15, 0x1

    .line 288
    .line 289
    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    .line 290
    .line 291
    .line 292
    move-result v15

    .line 293
    if-lt v15, v6, :cond_11

    .line 294
    .line 295
    move v15, v14

    .line 296
    goto :goto_8

    .line 297
    :cond_11
    move v15, v14

    .line 298
    :cond_12
    add-int/lit8 v14, v15, 0x1

    .line 299
    .line 300
    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    .line 301
    .line 302
    .line 303
    move-result v15

    .line 304
    if-lt v15, v6, :cond_14

    .line 305
    .line 306
    and-int/lit16 v15, v15, 0x1fff

    .line 307
    .line 308
    const/16 v16, 0xd

    .line 309
    .line 310
    :goto_9
    add-int/lit8 v17, v14, 0x1

    .line 311
    .line 312
    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    .line 313
    .line 314
    .line 315
    move-result v14

    .line 316
    if-lt v14, v6, :cond_13

    .line 317
    .line 318
    and-int/lit16 v14, v14, 0x1fff

    .line 319
    .line 320
    shl-int v14, v14, v16

    .line 321
    .line 322
    or-int/2addr v15, v14

    .line 323
    add-int/lit8 v16, v16, 0xd

    .line 324
    .line 325
    move/from16 v14, v17

    .line 326
    .line 327
    goto :goto_9

    .line 328
    :cond_13
    shl-int v14, v14, v16

    .line 329
    .line 330
    or-int/2addr v15, v14

    .line 331
    move/from16 v14, v17

    .line 332
    .line 333
    :cond_14
    add-int v16, v15, v13

    .line 334
    .line 335
    add-int v4, v16, v5

    .line 336
    .line 337
    add-int v16, v5, v5

    .line 338
    .line 339
    add-int v16, v16, v8

    .line 340
    .line 341
    new-array v8, v4, [I

    .line 342
    .line 343
    move v4, v5

    .line 344
    move-object/from16 v17, v8

    .line 345
    .line 346
    move v8, v13

    .line 347
    move v5, v14

    .line 348
    move/from16 v18, v15

    .line 349
    .line 350
    move v13, v10

    .line 351
    move v14, v11

    .line 352
    :goto_a
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/K2;->b()[Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v10

    .line 356
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/K2;->c()Lcom/google/android/gms/internal/play_billing/A2;

    .line 357
    .line 358
    .line 359
    move-result-object v11

    .line 360
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 361
    .line 362
    .line 363
    move-result-object v11

    .line 364
    add-int v19, v18, v8

    .line 365
    .line 366
    add-int v8, v12, v12

    .line 367
    .line 368
    mul-int/lit8 v12, v12, 0x3

    .line 369
    .line 370
    new-array v12, v12, [I

    .line 371
    .line 372
    new-array v8, v8, [Ljava/lang/Object;

    .line 373
    .line 374
    move/from16 v22, v18

    .line 375
    .line 376
    move/from16 v21, v19

    .line 377
    .line 378
    const/4 v15, 0x0

    .line 379
    const/16 v20, 0x0

    .line 380
    .line 381
    :goto_b
    if-ge v5, v3, :cond_35

    .line 382
    .line 383
    add-int/lit8 v23, v5, 0x1

    .line 384
    .line 385
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 386
    .line 387
    .line 388
    move-result v5

    .line 389
    if-lt v5, v6, :cond_16

    .line 390
    .line 391
    and-int/lit16 v5, v5, 0x1fff

    .line 392
    .line 393
    move/from16 v9, v23

    .line 394
    .line 395
    const/16 v23, 0xd

    .line 396
    .line 397
    :goto_c
    add-int/lit8 v24, v9, 0x1

    .line 398
    .line 399
    invoke-virtual {v2, v9}, Ljava/lang/String;->charAt(I)C

    .line 400
    .line 401
    .line 402
    move-result v9

    .line 403
    if-lt v9, v6, :cond_15

    .line 404
    .line 405
    and-int/lit16 v9, v9, 0x1fff

    .line 406
    .line 407
    shl-int v9, v9, v23

    .line 408
    .line 409
    or-int/2addr v5, v9

    .line 410
    add-int/lit8 v23, v23, 0xd

    .line 411
    .line 412
    move/from16 v9, v24

    .line 413
    .line 414
    goto :goto_c

    .line 415
    :cond_15
    shl-int v9, v9, v23

    .line 416
    .line 417
    or-int/2addr v5, v9

    .line 418
    move/from16 v9, v24

    .line 419
    .line 420
    goto :goto_d

    .line 421
    :cond_16
    move/from16 v9, v23

    .line 422
    .line 423
    :goto_d
    add-int/lit8 v23, v9, 0x1

    .line 424
    .line 425
    invoke-virtual {v2, v9}, Ljava/lang/String;->charAt(I)C

    .line 426
    .line 427
    .line 428
    move-result v9

    .line 429
    if-lt v9, v6, :cond_18

    .line 430
    .line 431
    and-int/lit16 v9, v9, 0x1fff

    .line 432
    .line 433
    move/from16 v7, v23

    .line 434
    .line 435
    const/16 v23, 0xd

    .line 436
    .line 437
    :goto_e
    add-int/lit8 v25, v7, 0x1

    .line 438
    .line 439
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    .line 440
    .line 441
    .line 442
    move-result v7

    .line 443
    if-lt v7, v6, :cond_17

    .line 444
    .line 445
    and-int/lit16 v7, v7, 0x1fff

    .line 446
    .line 447
    shl-int v7, v7, v23

    .line 448
    .line 449
    or-int/2addr v9, v7

    .line 450
    add-int/lit8 v23, v23, 0xd

    .line 451
    .line 452
    move/from16 v7, v25

    .line 453
    .line 454
    goto :goto_e

    .line 455
    :cond_17
    shl-int v7, v7, v23

    .line 456
    .line 457
    or-int/2addr v9, v7

    .line 458
    move/from16 v7, v25

    .line 459
    .line 460
    goto :goto_f

    .line 461
    :cond_18
    move/from16 v7, v23

    .line 462
    .line 463
    :goto_f
    and-int/lit16 v6, v9, 0x400

    .line 464
    .line 465
    if-eqz v6, :cond_19

    .line 466
    .line 467
    add-int/lit8 v6, v15, 0x1

    .line 468
    .line 469
    aput v20, v17, v15

    .line 470
    .line 471
    move v15, v6

    .line 472
    :cond_19
    and-int/lit16 v6, v9, 0xff

    .line 473
    .line 474
    move-object/from16 v25, v0

    .line 475
    .line 476
    and-int/lit16 v0, v9, 0x800

    .line 477
    .line 478
    move/from16 v26, v0

    .line 479
    .line 480
    const/16 v0, 0x33

    .line 481
    .line 482
    if-lt v6, v0, :cond_23

    .line 483
    .line 484
    add-int/lit8 v0, v7, 0x1

    .line 485
    .line 486
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    .line 487
    .line 488
    .line 489
    move-result v7

    .line 490
    move/from16 v27, v0

    .line 491
    .line 492
    const v0, 0xd800

    .line 493
    .line 494
    .line 495
    if-lt v7, v0, :cond_1b

    .line 496
    .line 497
    and-int/lit16 v7, v7, 0x1fff

    .line 498
    .line 499
    move/from16 v30, v27

    .line 500
    .line 501
    move/from16 v27, v7

    .line 502
    .line 503
    move/from16 v7, v30

    .line 504
    .line 505
    const/16 v30, 0xd

    .line 506
    .line 507
    :goto_10
    add-int/lit8 v31, v7, 0x1

    .line 508
    .line 509
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    .line 510
    .line 511
    .line 512
    move-result v7

    .line 513
    if-lt v7, v0, :cond_1a

    .line 514
    .line 515
    and-int/lit16 v0, v7, 0x1fff

    .line 516
    .line 517
    shl-int v0, v0, v30

    .line 518
    .line 519
    or-int v27, v27, v0

    .line 520
    .line 521
    add-int/lit8 v30, v30, 0xd

    .line 522
    .line 523
    move/from16 v7, v31

    .line 524
    .line 525
    const v0, 0xd800

    .line 526
    .line 527
    .line 528
    goto :goto_10

    .line 529
    :cond_1a
    shl-int v0, v7, v30

    .line 530
    .line 531
    or-int v7, v27, v0

    .line 532
    .line 533
    move/from16 v0, v31

    .line 534
    .line 535
    goto :goto_11

    .line 536
    :cond_1b
    move/from16 v0, v27

    .line 537
    .line 538
    :goto_11
    move/from16 v27, v0

    .line 539
    .line 540
    add-int/lit8 v0, v6, -0x33

    .line 541
    .line 542
    move/from16 v30, v3

    .line 543
    .line 544
    const/16 v3, 0x9

    .line 545
    .line 546
    if-eq v0, v3, :cond_1c

    .line 547
    .line 548
    const/16 v3, 0x11

    .line 549
    .line 550
    if-ne v0, v3, :cond_1d

    .line 551
    .line 552
    :cond_1c
    const/4 v3, 0x1

    .line 553
    goto :goto_14

    .line 554
    :cond_1d
    const/16 v3, 0xc

    .line 555
    .line 556
    if-ne v0, v3, :cond_20

    .line 557
    .line 558
    invoke-virtual/range {v25 .. v25}, Lcom/google/android/gms/internal/play_billing/K2;->g()I

    .line 559
    .line 560
    .line 561
    move-result v0

    .line 562
    const/4 v3, 0x1

    .line 563
    if-eq v0, v3, :cond_1f

    .line 564
    .line 565
    if-eqz v26, :cond_1e

    .line 566
    .line 567
    goto :goto_12

    .line 568
    :cond_1e
    const/4 v0, 0x0

    .line 569
    goto :goto_15

    .line 570
    :cond_1f
    :goto_12
    add-int/lit8 v0, v16, 0x1

    .line 571
    .line 572
    div-int/lit8 v24, v20, 0x3

    .line 573
    .line 574
    add-int v24, v24, v24

    .line 575
    .line 576
    add-int/lit8 v24, v24, 0x1

    .line 577
    .line 578
    aget-object v16, v10, v16

    .line 579
    .line 580
    aput-object v16, v8, v24

    .line 581
    .line 582
    :goto_13
    move/from16 v16, v0

    .line 583
    .line 584
    :cond_20
    move/from16 v0, v26

    .line 585
    .line 586
    goto :goto_15

    .line 587
    :goto_14
    add-int/lit8 v0, v16, 0x1

    .line 588
    .line 589
    div-int/lit8 v24, v20, 0x3

    .line 590
    .line 591
    add-int v24, v24, v24

    .line 592
    .line 593
    add-int/lit8 v28, v24, 0x1

    .line 594
    .line 595
    aget-object v3, v10, v16

    .line 596
    .line 597
    aput-object v3, v8, v28

    .line 598
    .line 599
    goto :goto_13

    .line 600
    :goto_15
    add-int/2addr v7, v7

    .line 601
    aget-object v3, v10, v7

    .line 602
    .line 603
    move/from16 v26, v0

    .line 604
    .line 605
    instance-of v0, v3, Ljava/lang/reflect/Field;

    .line 606
    .line 607
    if-eqz v0, :cond_21

    .line 608
    .line 609
    check-cast v3, Ljava/lang/reflect/Field;

    .line 610
    .line 611
    :goto_16
    move v0, v4

    .line 612
    goto :goto_17

    .line 613
    :cond_21
    check-cast v3, Ljava/lang/String;

    .line 614
    .line 615
    invoke-static {v11, v3}, Lcom/google/android/gms/internal/play_billing/D2;->O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 616
    .line 617
    .line 618
    move-result-object v3

    .line 619
    aput-object v3, v10, v7

    .line 620
    .line 621
    add-int/lit8 v0, v21, 0x1

    .line 622
    .line 623
    aput v20, v17, v21

    .line 624
    .line 625
    move/from16 v21, v0

    .line 626
    .line 627
    goto :goto_16

    .line 628
    :goto_17
    invoke-virtual {v1, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 629
    .line 630
    .line 631
    move-result-wide v3

    .line 632
    long-to-int v3, v3

    .line 633
    add-int/lit8 v7, v7, 0x1

    .line 634
    .line 635
    aget-object v4, v10, v7

    .line 636
    .line 637
    move/from16 v31, v0

    .line 638
    .line 639
    instance-of v0, v4, Ljava/lang/reflect/Field;

    .line 640
    .line 641
    if-eqz v0, :cond_22

    .line 642
    .line 643
    check-cast v4, Ljava/lang/reflect/Field;

    .line 644
    .line 645
    :goto_18
    move v0, v3

    .line 646
    goto :goto_19

    .line 647
    :cond_22
    check-cast v4, Ljava/lang/String;

    .line 648
    .line 649
    invoke-static {v11, v4}, Lcom/google/android/gms/internal/play_billing/D2;->O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 650
    .line 651
    .line 652
    move-result-object v4

    .line 653
    aput-object v4, v10, v7

    .line 654
    .line 655
    goto :goto_18

    .line 656
    :goto_19
    invoke-virtual {v1, v4}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 657
    .line 658
    .line 659
    move-result-wide v3

    .line 660
    long-to-int v3, v3

    .line 661
    move-object/from16 v28, v2

    .line 662
    .line 663
    move/from16 v7, v27

    .line 664
    .line 665
    const/4 v2, 0x0

    .line 666
    move/from16 v27, v16

    .line 667
    .line 668
    move/from16 v16, v3

    .line 669
    .line 670
    move v3, v0

    .line 671
    move/from16 v0, v26

    .line 672
    .line 673
    goto/16 :goto_23

    .line 674
    .line 675
    :cond_23
    move/from16 v30, v3

    .line 676
    .line 677
    move/from16 v31, v4

    .line 678
    .line 679
    add-int/lit8 v0, v16, 0x1

    .line 680
    .line 681
    aget-object v3, v10, v16

    .line 682
    .line 683
    check-cast v3, Ljava/lang/String;

    .line 684
    .line 685
    invoke-static {v11, v3}, Lcom/google/android/gms/internal/play_billing/D2;->O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 686
    .line 687
    .line 688
    move-result-object v3

    .line 689
    const/16 v4, 0x9

    .line 690
    .line 691
    if-eq v6, v4, :cond_24

    .line 692
    .line 693
    const/16 v4, 0x11

    .line 694
    .line 695
    if-ne v6, v4, :cond_25

    .line 696
    .line 697
    :cond_24
    move/from16 v27, v0

    .line 698
    .line 699
    const/4 v0, 0x1

    .line 700
    goto/16 :goto_1e

    .line 701
    .line 702
    :cond_25
    const/16 v4, 0x1b

    .line 703
    .line 704
    if-eq v6, v4, :cond_2d

    .line 705
    .line 706
    const/16 v4, 0x31

    .line 707
    .line 708
    if-ne v6, v4, :cond_26

    .line 709
    .line 710
    add-int/lit8 v16, v16, 0x2

    .line 711
    .line 712
    move/from16 v27, v0

    .line 713
    .line 714
    const/4 v0, 0x1

    .line 715
    goto :goto_1d

    .line 716
    :cond_26
    const/16 v4, 0xc

    .line 717
    .line 718
    if-eq v6, v4, :cond_2a

    .line 719
    .line 720
    const/16 v4, 0x1e

    .line 721
    .line 722
    if-eq v6, v4, :cond_2a

    .line 723
    .line 724
    const/16 v4, 0x2c

    .line 725
    .line 726
    if-ne v6, v4, :cond_27

    .line 727
    .line 728
    goto :goto_1a

    .line 729
    :cond_27
    const/16 v4, 0x32

    .line 730
    .line 731
    if-ne v6, v4, :cond_28

    .line 732
    .line 733
    add-int/lit8 v4, v16, 0x2

    .line 734
    .line 735
    add-int/lit8 v27, v22, 0x1

    .line 736
    .line 737
    aput v20, v17, v22

    .line 738
    .line 739
    div-int/lit8 v22, v20, 0x3

    .line 740
    .line 741
    aget-object v0, v10, v0

    .line 742
    .line 743
    add-int v22, v22, v22

    .line 744
    .line 745
    aput-object v0, v8, v22

    .line 746
    .line 747
    if-eqz v26, :cond_29

    .line 748
    .line 749
    add-int/lit8 v22, v22, 0x1

    .line 750
    .line 751
    add-int/lit8 v0, v16, 0x3

    .line 752
    .line 753
    aget-object v4, v10, v4

    .line 754
    .line 755
    aput-object v4, v8, v22

    .line 756
    .line 757
    move/from16 v22, v27

    .line 758
    .line 759
    :cond_28
    move/from16 v27, v0

    .line 760
    .line 761
    const/4 v0, 0x1

    .line 762
    goto :goto_1f

    .line 763
    :cond_29
    move/from16 v22, v27

    .line 764
    .line 765
    const/4 v0, 0x1

    .line 766
    const/16 v26, 0x0

    .line 767
    .line 768
    move/from16 v27, v4

    .line 769
    .line 770
    goto :goto_1f

    .line 771
    :cond_2a
    :goto_1a
    invoke-virtual/range {v25 .. v25}, Lcom/google/android/gms/internal/play_billing/K2;->g()I

    .line 772
    .line 773
    .line 774
    move-result v4

    .line 775
    move/from16 v27, v0

    .line 776
    .line 777
    const/4 v0, 0x1

    .line 778
    if-eq v4, v0, :cond_2c

    .line 779
    .line 780
    if-eqz v26, :cond_2b

    .line 781
    .line 782
    goto :goto_1b

    .line 783
    :cond_2b
    const/16 v26, 0x0

    .line 784
    .line 785
    goto :goto_1f

    .line 786
    :cond_2c
    :goto_1b
    add-int/lit8 v16, v16, 0x2

    .line 787
    .line 788
    div-int/lit8 v4, v20, 0x3

    .line 789
    .line 790
    add-int/2addr v4, v4

    .line 791
    add-int/2addr v4, v0

    .line 792
    aget-object v24, v10, v27

    .line 793
    .line 794
    aput-object v24, v8, v4

    .line 795
    .line 796
    :goto_1c
    move/from16 v27, v16

    .line 797
    .line 798
    goto :goto_1f

    .line 799
    :cond_2d
    move/from16 v27, v0

    .line 800
    .line 801
    const/4 v0, 0x1

    .line 802
    add-int/lit8 v16, v16, 0x2

    .line 803
    .line 804
    :goto_1d
    div-int/lit8 v4, v20, 0x3

    .line 805
    .line 806
    add-int/2addr v4, v4

    .line 807
    add-int/2addr v4, v0

    .line 808
    aget-object v24, v10, v27

    .line 809
    .line 810
    aput-object v24, v8, v4

    .line 811
    .line 812
    goto :goto_1c

    .line 813
    :goto_1e
    div-int/lit8 v4, v20, 0x3

    .line 814
    .line 815
    add-int/2addr v4, v4

    .line 816
    add-int/2addr v4, v0

    .line 817
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 818
    .line 819
    .line 820
    move-result-object v16

    .line 821
    aput-object v16, v8, v4

    .line 822
    .line 823
    :goto_1f
    invoke-virtual {v1, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 824
    .line 825
    .line 826
    move-result-wide v3

    .line 827
    long-to-int v3, v3

    .line 828
    and-int/lit16 v4, v9, 0x1000

    .line 829
    .line 830
    const v16, 0xfffff

    .line 831
    .line 832
    .line 833
    if-eqz v4, :cond_31

    .line 834
    .line 835
    const/16 v4, 0x11

    .line 836
    .line 837
    if-gt v6, v4, :cond_31

    .line 838
    .line 839
    add-int/lit8 v4, v7, 0x1

    .line 840
    .line 841
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    .line 842
    .line 843
    .line 844
    move-result v7

    .line 845
    const v0, 0xd800

    .line 846
    .line 847
    .line 848
    if-lt v7, v0, :cond_2f

    .line 849
    .line 850
    and-int/lit16 v7, v7, 0x1fff

    .line 851
    .line 852
    const/16 v16, 0xd

    .line 853
    .line 854
    :goto_20
    add-int/lit8 v23, v4, 0x1

    .line 855
    .line 856
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 857
    .line 858
    .line 859
    move-result v4

    .line 860
    if-lt v4, v0, :cond_2e

    .line 861
    .line 862
    and-int/lit16 v4, v4, 0x1fff

    .line 863
    .line 864
    shl-int v4, v4, v16

    .line 865
    .line 866
    or-int/2addr v7, v4

    .line 867
    add-int/lit8 v16, v16, 0xd

    .line 868
    .line 869
    move/from16 v4, v23

    .line 870
    .line 871
    goto :goto_20

    .line 872
    :cond_2e
    shl-int v4, v4, v16

    .line 873
    .line 874
    or-int/2addr v7, v4

    .line 875
    move/from16 v4, v23

    .line 876
    .line 877
    :cond_2f
    add-int v16, v31, v31

    .line 878
    .line 879
    div-int/lit8 v23, v7, 0x20

    .line 880
    .line 881
    add-int v16, v16, v23

    .line 882
    .line 883
    aget-object v0, v10, v16

    .line 884
    .line 885
    move-object/from16 v28, v2

    .line 886
    .line 887
    instance-of v2, v0, Ljava/lang/reflect/Field;

    .line 888
    .line 889
    if-eqz v2, :cond_30

    .line 890
    .line 891
    check-cast v0, Ljava/lang/reflect/Field;

    .line 892
    .line 893
    :goto_21
    move/from16 v29, v3

    .line 894
    .line 895
    goto :goto_22

    .line 896
    :cond_30
    check-cast v0, Ljava/lang/String;

    .line 897
    .line 898
    invoke-static {v11, v0}, Lcom/google/android/gms/internal/play_billing/D2;->O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 899
    .line 900
    .line 901
    move-result-object v0

    .line 902
    aput-object v0, v10, v16

    .line 903
    .line 904
    goto :goto_21

    .line 905
    :goto_22
    invoke-virtual {v1, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 906
    .line 907
    .line 908
    move-result-wide v2

    .line 909
    long-to-int v3, v2

    .line 910
    rem-int/lit8 v7, v7, 0x20

    .line 911
    .line 912
    move/from16 v16, v3

    .line 913
    .line 914
    move v2, v7

    .line 915
    move/from16 v0, v26

    .line 916
    .line 917
    move/from16 v3, v29

    .line 918
    .line 919
    move v7, v4

    .line 920
    goto :goto_23

    .line 921
    :cond_31
    move-object/from16 v28, v2

    .line 922
    .line 923
    move/from16 v29, v3

    .line 924
    .line 925
    move/from16 v0, v26

    .line 926
    .line 927
    const/4 v2, 0x0

    .line 928
    :goto_23
    add-int/lit8 v4, v20, 0x1

    .line 929
    .line 930
    aput v5, v12, v20

    .line 931
    .line 932
    add-int/lit8 v5, v20, 0x2

    .line 933
    .line 934
    move/from16 v26, v0

    .line 935
    .line 936
    and-int/lit16 v0, v9, 0x200

    .line 937
    .line 938
    if-eqz v0, :cond_32

    .line 939
    .line 940
    const/high16 v0, 0x20000000

    .line 941
    .line 942
    goto :goto_24

    .line 943
    :cond_32
    const/4 v0, 0x0

    .line 944
    :goto_24
    and-int/lit16 v9, v9, 0x100

    .line 945
    .line 946
    if-eqz v9, :cond_33

    .line 947
    .line 948
    const/high16 v9, 0x10000000

    .line 949
    .line 950
    goto :goto_25

    .line 951
    :cond_33
    const/4 v9, 0x0

    .line 952
    :goto_25
    if-eqz v26, :cond_34

    .line 953
    .line 954
    const/high16 v26, -0x80000000

    .line 955
    .line 956
    goto :goto_26

    .line 957
    :cond_34
    const/16 v26, 0x0

    .line 958
    .line 959
    :goto_26
    shl-int/lit8 v6, v6, 0x14

    .line 960
    .line 961
    or-int/2addr v0, v9

    .line 962
    or-int v0, v0, v26

    .line 963
    .line 964
    or-int/2addr v0, v6

    .line 965
    or-int/2addr v0, v3

    .line 966
    aput v0, v12, v4

    .line 967
    .line 968
    add-int/lit8 v20, v20, 0x3

    .line 969
    .line 970
    shl-int/lit8 v0, v2, 0x14

    .line 971
    .line 972
    or-int v0, v0, v16

    .line 973
    .line 974
    aput v0, v12, v5

    .line 975
    .line 976
    move v5, v7

    .line 977
    move-object/from16 v0, v25

    .line 978
    .line 979
    move/from16 v16, v27

    .line 980
    .line 981
    move-object/from16 v2, v28

    .line 982
    .line 983
    move/from16 v3, v30

    .line 984
    .line 985
    move/from16 v4, v31

    .line 986
    .line 987
    const v6, 0xd800

    .line 988
    .line 989
    .line 990
    goto/16 :goto_b

    .line 991
    .line 992
    :cond_35
    move-object/from16 v25, v0

    .line 993
    .line 994
    new-instance v10, Lcom/google/android/gms/internal/play_billing/D2;

    .line 995
    .line 996
    invoke-virtual/range {v25 .. v25}, Lcom/google/android/gms/internal/play_billing/K2;->c()Lcom/google/android/gms/internal/play_billing/A2;

    .line 997
    .line 998
    .line 999
    move-result-object v15

    .line 1000
    const/16 v16, 0x0

    .line 1001
    .line 1002
    move-object/from16 v20, p2

    .line 1003
    .line 1004
    move-object/from16 v21, p3

    .line 1005
    .line 1006
    move-object/from16 v22, p4

    .line 1007
    .line 1008
    move-object/from16 v23, p5

    .line 1009
    .line 1010
    move-object/from16 v24, p6

    .line 1011
    .line 1012
    move-object v11, v12

    .line 1013
    move-object v12, v8

    .line 1014
    invoke-direct/range {v10 .. v24}, Lcom/google/android/gms/internal/play_billing/D2;-><init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/play_billing/A2;Z[IIILcom/google/android/gms/internal/play_billing/F2;Lcom/google/android/gms/internal/play_billing/o2;Lcom/google/android/gms/internal/play_billing/Z2;Lcom/google/android/gms/internal/play_billing/T1;Lcom/google/android/gms/internal/play_billing/w2;)V

    .line 1015
    .line 1016
    .line 1017
    return-object v10

    .line 1018
    :cond_36
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 1019
    .line 1020
    .line 1021
    const/4 v0, 0x0

    .line 1022
    throw v0

    .line 1023
    :cond_37
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1024
    .line 1025
    const-string v1, "Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode."

    .line 1026
    .line 1027
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1028
    .line 1029
    .line 1030
    throw v0
.end method

.method private static C(Ljava/lang/Object;J)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private final D(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 2
    .line 3
    add-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    return p1
.end method

.method private final E(II)I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    div-int/lit8 v1, v1, 0x3

    .line 5
    .line 6
    const/4 v2, -0x1

    .line 7
    add-int/2addr v1, v2

    .line 8
    :goto_0
    if-gt p2, v1, :cond_2

    .line 9
    .line 10
    add-int v3, v1, p2

    .line 11
    .line 12
    ushr-int/lit8 v3, v3, 0x1

    .line 13
    .line 14
    mul-int/lit8 v4, v3, 0x3

    .line 15
    .line 16
    aget v5, v0, v4

    .line 17
    .line 18
    if-ne p1, v5, :cond_0

    .line 19
    .line 20
    return v4

    .line 21
    :cond_0
    if-ge p1, v5, :cond_1

    .line 22
    .line 23
    add-int/lit8 v1, v3, -0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    add-int/lit8 p2, v3, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    return v2
.end method

.method private static F(I)I
    .locals 0

    .line 1
    ushr-int/lit8 p0, p0, 0x14

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method private final G(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 2
    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    return p1
.end method

.method private static H(Ljava/lang/Object;J)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private final I(I)Lcom/google/android/gms/internal/play_billing/f2;
    .locals 1

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    add-int/2addr p1, p1

    .line 4
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->b:[Ljava/lang/Object;

    .line 5
    .line 6
    add-int/lit8 p1, p1, 0x1

    .line 7
    .line 8
    aget-object p1, v0, p1

    .line 9
    .line 10
    check-cast p1, Lcom/google/android/gms/internal/play_billing/f2;

    .line 11
    .line 12
    return-object p1
.end method

.method private final J(I)Lcom/google/android/gms/internal/play_billing/L2;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->b:[Ljava/lang/Object;

    .line 2
    .line 3
    div-int/lit8 p1, p1, 0x3

    .line 4
    .line 5
    add-int/2addr p1, p1

    .line 6
    aget-object v1, v0, p1

    .line 7
    .line 8
    check-cast v1, Lcom/google/android/gms/internal/play_billing/L2;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    add-int/lit8 v1, p1, 0x1

    .line 14
    .line 15
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/H2;->a()Lcom/google/android/gms/internal/play_billing/H2;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    aget-object v1, v0, v1

    .line 20
    .line 21
    check-cast v1, Ljava/lang/Class;

    .line 22
    .line 23
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/play_billing/H2;->b(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/L2;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    aput-object v1, v0, p1

    .line 28
    .line 29
    return-object v1
.end method

.method private final K(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/Z2;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object p4, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 2
    .line 3
    aget p4, p4, p2

    .line 4
    .line 5
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v1, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v0, v1

    .line 13
    int-to-long v0, v0

    .line 14
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->I(I)Lcom/google/android/gms/internal/play_billing/f2;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    :goto_0
    return-object p3

    .line 28
    :cond_1
    check-cast p1, Lcom/google/android/gms/internal/play_billing/v2;

    .line 29
    .line 30
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->L(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Lcom/google/android/gms/internal/play_billing/u2;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/u2;->c()Lcom/google/android/gms/internal/play_billing/t2;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_4

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Ljava/util/Map$Entry;

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Ljava/lang/Integer;

    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-interface {v0, v2}, Lcom/google/android/gms/internal/play_billing/f2;->y(I)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_2

    .line 75
    .line 76
    if-nez p3, :cond_3

    .line 77
    .line 78
    invoke-static {p5}, Lcom/google/android/gms/internal/play_billing/b3;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/a3;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    :cond_3
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/u2;->b(Lcom/google/android/gms/internal/play_billing/t2;Ljava/lang/Object;Ljava/lang/Object;)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    sget-object v3, Lcom/google/android/gms/internal/play_billing/F1;->r:Lcom/google/android/gms/internal/play_billing/F1;

    .line 95
    .line 96
    new-array v3, v2, [B

    .line 97
    .line 98
    new-instance v4, Lcom/google/android/gms/internal/play_billing/K1;

    .line 99
    .line 100
    const/4 v5, 0x0

    .line 101
    invoke-direct {v4, v3, v5, v2}, Lcom/google/android/gms/internal/play_billing/K1;-><init>([BII)V

    .line 102
    .line 103
    .line 104
    :try_start_0
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-static {v4, p2, v2, v1}, Lcom/google/android/gms/internal/play_billing/u2;->e(Lcom/google/android/gms/internal/play_billing/N1;Lcom/google/android/gms/internal/play_billing/t2;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    .line 114
    .line 115
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/play_billing/B1;->a(Lcom/google/android/gms/internal/play_billing/N1;[B)Lcom/google/android/gms/internal/play_billing/F1;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    move-object v2, p3

    .line 120
    check-cast v2, Lcom/google/android/gms/internal/play_billing/a3;

    .line 121
    .line 122
    shl-int/lit8 v3, p4, 0x3

    .line 123
    .line 124
    or-int/lit8 v3, v3, 0x2

    .line 125
    .line 126
    invoke-virtual {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/a3;->j(ILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :catch_0
    move-exception p1

    .line 134
    new-instance p2, Ljava/lang/RuntimeException;

    .line 135
    .line 136
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    throw p2

    .line 140
    :cond_4
    return-object p3
.end method

.method private final L(I)Ljava/lang/Object;
    .locals 1

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->b:[Ljava/lang/Object;

    .line 4
    .line 5
    add-int/2addr p1, p1

    .line 6
    aget-object p1, v0, p1

    .line 7
    .line 8
    return-object p1
.end method

.method private final M(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const v2, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v1, v2

    .line 13
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/L2;->e()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    int-to-long v1, v1

    .line 25
    sget-object p2, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 26
    .line 27
    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/D2;->t(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/L2;->e()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/L2;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p2
.end method

.method private final N(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/L2;->e()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p2, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 17
    .line 18
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    const v1, 0xfffff

    .line 23
    .line 24
    .line 25
    and-int/2addr p3, v1

    .line 26
    int-to-long v1, p3

    .line 27
    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/D2;->t(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/L2;->e()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/L2;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p2
.end method

.method private static O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 6

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_1

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    return-object v4

    .line 28
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v2, Ljava/lang/RuntimeException;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v3, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v4, "Field "

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p1, " for "

    .line 55
    .line 56
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p0, " not found. Known fields are "

    .line 63
    .line 64
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-direct {v2, p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw v2
.end method

.method private static P(Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/D2;->t(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v1, "Mutating immutable message: "

    .line 15
    .line 16
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method private final j(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 5

    .line 1
    invoke-direct {p0, p2, p3}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    sget-object v1, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 17
    .line 18
    int-to-long v2, v0

    .line 19
    invoke-virtual {v1, p2, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_4

    .line 24
    .line 25
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-direct {p0, p1, p3}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/D2;->t(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p2}, Lcom/google/android/gms/internal/play_billing/L2;->e()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p2, v4, v0}, Lcom/google/android/gms/internal/play_billing/L2;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-direct {p0, p1, p3}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v1, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-static {p3}, Lcom/google/android/gms/internal/play_billing/D2;->t(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    invoke-interface {p2}, Lcom/google/android/gms/internal/play_billing/L2;->e()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p2, v4, p3}, Lcom/google/android/gms/internal/play_billing/L2;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p3, v4

    .line 80
    :cond_3
    invoke-interface {p2, p3, v0}, Lcom/google/android/gms/internal/play_billing/L2;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    iget-object p1, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 85
    .line 86
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 87
    .line 88
    aget p1, p1, p3

    .line 89
    .line 90
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    new-instance p3, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    const-string v1, "Source subfield "

    .line 100
    .line 101
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string p1, " is present but null: "

    .line 108
    .line 109
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw v0
.end method

.method private final k(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 2
    .line 3
    aget v1, v0, p3

    .line 4
    .line 5
    invoke-direct {p0, p2, v1, p3}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const v3, 0xfffff

    .line 17
    .line 18
    .line 19
    and-int/2addr v2, v3

    .line 20
    sget-object v3, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 21
    .line 22
    int-to-long v4, v2

    .line 23
    invoke-virtual {v3, p2, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_4

    .line 28
    .line 29
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p0, p1, v1, p3}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/D2;->t(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v3, p1, v4, v5, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p2}, Lcom/google/android/gms/internal/play_billing/L2;->e()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {p2, v0, v2}, Lcom/google/android/gms/internal/play_billing/L2;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, p1, v4, v5, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    invoke-direct {p0, p1, v1, p3}, Lcom/google/android/gms/internal/play_billing/D2;->m(Ljava/lang/Object;II)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-static {p3}, Lcom/google/android/gms/internal/play_billing/D2;->t(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_3

    .line 72
    .line 73
    invoke-interface {p2}, Lcom/google/android/gms/internal/play_billing/L2;->e()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-interface {p2, v0, p3}, Lcom/google/android/gms/internal/play_billing/L2;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, p1, v4, v5, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object p3, v0

    .line 84
    :cond_3
    invoke-interface {p2, p3, v2}, Lcom/google/android/gms/internal/play_billing/L2;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 89
    .line 90
    aget p3, v0, p3

    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    new-instance v0, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    const-string v1, "Source subfield "

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string p3, " is present but null: "

    .line 110
    .line 111
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p1
.end method

.method private final l(Ljava/lang/Object;I)V
    .locals 4

    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->D(I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const v0, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr v0, p2

    .line 9
    int-to-long v0, v0

    .line 10
    const-wide/32 v2, 0xfffff

    .line 11
    .line 12
    .line 13
    cmp-long v2, v0, v2

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    ushr-int/lit8 p2, p2, 0x14

    .line 19
    .line 20
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x1

    .line 25
    shl-int p2, v3, p2

    .line 26
    .line 27
    or-int/2addr p2, v2

    .line 28
    invoke-static {p1, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/g3;->n(Ljava/lang/Object;JI)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private final m(Ljava/lang/Object;II)V
    .locals 2

    .line 1
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->D(I)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/g3;->n(Ljava/lang/Object;JI)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final n(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private final o(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/gms/internal/play_billing/D2;->m(Ljava/lang/Object;II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private final p(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-direct {p0, p2, p3}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method private final q(Ljava/lang/Object;I)Z
    .locals 7

    .line 1
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->D(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int v2, v0, v1

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    const-wide/32 v4, 0xfffff

    .line 12
    .line 13
    .line 14
    cmp-long v4, v2, v4

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x1

    .line 18
    if-nez v4, :cond_14

    .line 19
    .line 20
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    and-int v0, p2, v1

    .line 25
    .line 26
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    int-to-long v0, v0

    .line 31
    const-wide/16 v2, 0x0

    .line 32
    .line 33
    packed-switch p2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/D2;->w()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1

    .line 41
    :pswitch_0
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    return v6

    .line 48
    :cond_0
    return v5

    .line 49
    :pswitch_1
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 50
    .line 51
    .line 52
    move-result-wide p1

    .line 53
    cmp-long p1, p1, v2

    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    return v6

    .line 58
    :cond_1
    return v5

    .line 59
    :pswitch_2
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    return v6

    .line 66
    :cond_2
    return v5

    .line 67
    :pswitch_3
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 68
    .line 69
    .line 70
    move-result-wide p1

    .line 71
    cmp-long p1, p1, v2

    .line 72
    .line 73
    if-eqz p1, :cond_3

    .line 74
    .line 75
    return v6

    .line 76
    :cond_3
    return v5

    .line 77
    :pswitch_4
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    return v6

    .line 84
    :cond_4
    return v5

    .line 85
    :pswitch_5
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    return v6

    .line 92
    :cond_5
    return v5

    .line 93
    :pswitch_6
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_6

    .line 98
    .line 99
    return v6

    .line 100
    :cond_6
    return v5

    .line 101
    :pswitch_7
    sget-object p2, Lcom/google/android/gms/internal/play_billing/F1;->r:Lcom/google/android/gms/internal/play_billing/F1;

    .line 102
    .line 103
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/play_billing/F1;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_7

    .line 112
    .line 113
    return v6

    .line 114
    :cond_7
    return v5

    .line 115
    :pswitch_8
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-eqz p1, :cond_8

    .line 120
    .line 121
    return v6

    .line 122
    :cond_8
    return v5

    .line 123
    :pswitch_9
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    instance-of p2, p1, Ljava/lang/String;

    .line 128
    .line 129
    if-eqz p2, :cond_a

    .line 130
    .line 131
    check-cast p1, Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-nez p1, :cond_9

    .line 138
    .line 139
    return v6

    .line 140
    :cond_9
    return v5

    .line 141
    :cond_a
    instance-of p2, p1, Lcom/google/android/gms/internal/play_billing/F1;

    .line 142
    .line 143
    if-eqz p2, :cond_c

    .line 144
    .line 145
    sget-object p2, Lcom/google/android/gms/internal/play_billing/F1;->r:Lcom/google/android/gms/internal/play_billing/F1;

    .line 146
    .line 147
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/play_billing/F1;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-nez p1, :cond_b

    .line 152
    .line 153
    return v6

    .line 154
    :cond_b
    return v5

    .line 155
    :cond_c
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/D2;->w()Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    return p1

    .line 160
    :pswitch_a
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->t(Ljava/lang/Object;J)Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    return p1

    .line 165
    :pswitch_b
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-eqz p1, :cond_d

    .line 170
    .line 171
    return v6

    .line 172
    :cond_d
    return v5

    .line 173
    :pswitch_c
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 174
    .line 175
    .line 176
    move-result-wide p1

    .line 177
    cmp-long p1, p1, v2

    .line 178
    .line 179
    if-eqz p1, :cond_e

    .line 180
    .line 181
    return v6

    .line 182
    :cond_e
    return v5

    .line 183
    :pswitch_d
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_f

    .line 188
    .line 189
    return v6

    .line 190
    :cond_f
    return v5

    .line 191
    :pswitch_e
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 192
    .line 193
    .line 194
    move-result-wide p1

    .line 195
    cmp-long p1, p1, v2

    .line 196
    .line 197
    if-eqz p1, :cond_10

    .line 198
    .line 199
    return v6

    .line 200
    :cond_10
    return v5

    .line 201
    :pswitch_f
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 202
    .line 203
    .line 204
    move-result-wide p1

    .line 205
    cmp-long p1, p1, v2

    .line 206
    .line 207
    if-eqz p1, :cond_11

    .line 208
    .line 209
    return v6

    .line 210
    :cond_11
    return v5

    .line 211
    :pswitch_10
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->b(Ljava/lang/Object;J)F

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    if-eqz p1, :cond_12

    .line 220
    .line 221
    return v6

    .line 222
    :cond_12
    return v5

    .line 223
    :pswitch_11
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->a(Ljava/lang/Object;J)D

    .line 224
    .line 225
    .line 226
    move-result-wide p1

    .line 227
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 228
    .line 229
    .line 230
    move-result-wide p1

    .line 231
    cmp-long p1, p1, v2

    .line 232
    .line 233
    if-eqz p1, :cond_13

    .line 234
    .line 235
    return v6

    .line 236
    :cond_13
    return v5

    .line 237
    :cond_14
    ushr-int/lit8 p2, v0, 0x14

    .line 238
    .line 239
    shl-int p2, v6, p2

    .line 240
    .line 241
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 242
    .line 243
    .line 244
    move-result p1

    .line 245
    and-int/2addr p1, p2

    .line 246
    if-eqz p1, :cond_15

    .line 247
    .line 248
    return v6

    .line 249
    :cond_15
    return v5

    .line 250
    nop

    .line 251
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final r(Ljava/lang/Object;IIII)Z
    .locals 1

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :cond_0
    and-int p1, p4, p5

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method private static s(Ljava/lang/Object;ILcom/google/android/gms/internal/play_billing/L2;)Z
    .locals 2

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    int-to-long v0, p1

    .line 6
    invoke-static {p0, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p2, p0}, Lcom/google/android/gms/internal/play_billing/L2;->h(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private static t(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->k()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private final u(Ljava/lang/Object;Ljava/lang/Object;I)Z
    .locals 2

    .line 1
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->D(I)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {p2, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-ne p1, p2, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method private final v(Ljava/lang/Object;II)Z
    .locals 2

    .line 1
    invoke-direct {p0, p3}, Lcom/google/android/gms/internal/play_billing/D2;->D(I)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const v0, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p3, v0

    .line 9
    int-to-long v0, p3

    .line 10
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-ne p1, p2, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method private w()Z
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method private static final x([BIILcom/google/android/gms/internal/play_billing/p3;Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/u1;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/p3;->s:Lcom/google/android/gms/internal/play_billing/p3;

    .line 2
    .line 3
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    packed-switch p3, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    :pswitch_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 11
    .line 12
    const-string p1, "unsupported field type."

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_1
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    iget-wide p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 23
    .line 24
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/J1;->b(J)J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_2
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    iget p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 40
    .line 41
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/J1;->a(I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 50
    .line 51
    return p0

    .line 52
    :pswitch_3
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/v1;->a([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    return p0

    .line 57
    :pswitch_4
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/H2;->a()Lcom/google/android/gms/internal/play_billing/H2;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p3, p4}, Lcom/google/android/gms/internal/play_billing/H2;->b(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/L2;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    invoke-static {p3, p0, p1, p2, p5}, Lcom/google/android/gms/internal/play_billing/v1;->d(Lcom/google/android/gms/internal/play_billing/L2;[BIILcom/google/android/gms/internal/play_billing/u1;)I

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    return p0

    .line 70
    :pswitch_5
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/v1;->g([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    return p0

    .line 75
    :pswitch_6
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    iget-wide p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 80
    .line 81
    const-wide/16 p3, 0x0

    .line 82
    .line 83
    cmp-long p1, p1, p3

    .line 84
    .line 85
    if-eqz p1, :cond_0

    .line 86
    .line 87
    const/4 p1, 0x1

    .line 88
    goto :goto_0

    .line 89
    :cond_0
    const/4 p1, 0x0

    .line 90
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iput-object p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 95
    .line 96
    return p0

    .line 97
    :pswitch_7
    add-int/lit8 p2, p1, 0x4

    .line 98
    .line 99
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    iput-object p0, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 108
    .line 109
    return p2

    .line 110
    :pswitch_8
    add-int/lit8 p2, p1, 0x8

    .line 111
    .line 112
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/play_billing/v1;->p([BI)J

    .line 113
    .line 114
    .line 115
    move-result-wide p0

    .line 116
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    iput-object p0, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 121
    .line 122
    return p2

    .line 123
    :pswitch_9
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    iget p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 128
    .line 129
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 134
    .line 135
    return p0

    .line 136
    :pswitch_a
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 137
    .line 138
    .line 139
    move-result p0

    .line 140
    iget-wide p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 141
    .line 142
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    iput-object p1, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 147
    .line 148
    return p0

    .line 149
    :pswitch_b
    add-int/lit8 p2, p1, 0x4

    .line 150
    .line 151
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    iput-object p0, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 164
    .line 165
    return p2

    .line 166
    :pswitch_c
    add-int/lit8 p2, p1, 0x8

    .line 167
    .line 168
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/play_billing/v1;->p([BI)J

    .line 169
    .line 170
    .line 171
    move-result-wide p0

    .line 172
    invoke-static {p0, p1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 173
    .line 174
    .line 175
    move-result-wide p0

    .line 176
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    iput-object p0, p5, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 181
    .line 182
    return p2

    .line 183
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_9
        :pswitch_7
        :pswitch_8
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private static final y(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/r3;)V
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {p2, p0, p1}, Lcom/google/android/gms/internal/play_billing/r3;->h(ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    check-cast p1, Lcom/google/android/gms/internal/play_billing/F1;

    .line 12
    .line 13
    invoke-interface {p2, p0, p1}, Lcom/google/android/gms/internal/play_billing/r3;->k(ILcom/google/android/gms/internal/play_billing/F1;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)I
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    iget-object v3, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 5
    .line 6
    array-length v3, v3

    .line 7
    const v4, 0xfffff

    .line 8
    .line 9
    .line 10
    if-ge v1, v3, :cond_3

    .line 11
    .line 12
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    const/16 v6, 0x32

    .line 21
    .line 22
    if-le v5, v6, :cond_0

    .line 23
    .line 24
    const/16 v6, 0x45

    .line 25
    .line 26
    if-lt v5, v6, :cond_2

    .line 27
    .line 28
    :cond_0
    and-int/2addr v3, v4

    .line 29
    int-to-long v3, v3

    .line 30
    const/16 v6, 0x25

    .line 31
    .line 32
    const/16 v7, 0x20

    .line 33
    .line 34
    packed-switch v5, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    goto/16 :goto_4

    .line 38
    .line 39
    :pswitch_0
    mul-int/lit8 v2, v2, 0x35

    .line 40
    .line 41
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    :goto_1
    add-int/2addr v2, v3

    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :pswitch_1
    mul-int/lit8 v2, v2, 0x35

    .line 53
    .line 54
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    goto :goto_1

    .line 63
    :pswitch_2
    mul-int/lit8 v2, v2, 0x35

    .line 64
    .line 65
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    :cond_1
    :goto_2
    add-int/2addr v2, v6

    .line 76
    goto/16 :goto_4

    .line 77
    .line 78
    :pswitch_3
    mul-int/lit8 v2, v2, 0x35

    .line 79
    .line 80
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    sget-object v5, Lcom/google/android/gms/internal/play_billing/i2;->a:[B

    .line 85
    .line 86
    :goto_3
    ushr-long v5, v3, v7

    .line 87
    .line 88
    xor-long/2addr v3, v5

    .line 89
    long-to-int v3, v3

    .line 90
    goto :goto_1

    .line 91
    :pswitch_4
    mul-int/lit8 v2, v2, 0x35

    .line 92
    .line 93
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    goto :goto_1

    .line 98
    :pswitch_5
    mul-int/lit8 v2, v2, 0x35

    .line 99
    .line 100
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 101
    .line 102
    .line 103
    move-result-wide v3

    .line 104
    sget-object v5, Lcom/google/android/gms/internal/play_billing/i2;->a:[B

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :pswitch_6
    mul-int/lit8 v2, v2, 0x35

    .line 108
    .line 109
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    goto :goto_1

    .line 114
    :pswitch_7
    mul-int/lit8 v2, v2, 0x35

    .line 115
    .line 116
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    goto :goto_1

    .line 121
    :pswitch_8
    mul-int/lit8 v2, v2, 0x35

    .line 122
    .line 123
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    goto :goto_1

    .line 128
    :pswitch_9
    mul-int/lit8 v2, v2, 0x35

    .line 129
    .line 130
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    goto :goto_1

    .line 139
    :pswitch_a
    mul-int/lit8 v2, v2, 0x35

    .line 140
    .line 141
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    if-eqz v3, :cond_1

    .line 146
    .line 147
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    goto :goto_2

    .line 152
    :pswitch_b
    mul-int/lit8 v2, v2, 0x35

    .line 153
    .line 154
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    check-cast v3, Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    goto :goto_1

    .line 165
    :pswitch_c
    mul-int/lit8 v2, v2, 0x35

    .line 166
    .line 167
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->t(Ljava/lang/Object;J)Z

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/i2;->a(Z)I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    goto :goto_1

    .line 176
    :pswitch_d
    mul-int/lit8 v2, v2, 0x35

    .line 177
    .line 178
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    goto/16 :goto_1

    .line 183
    .line 184
    :pswitch_e
    mul-int/lit8 v2, v2, 0x35

    .line 185
    .line 186
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 187
    .line 188
    .line 189
    move-result-wide v3

    .line 190
    sget-object v5, Lcom/google/android/gms/internal/play_billing/i2;->a:[B

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :pswitch_f
    mul-int/lit8 v2, v2, 0x35

    .line 194
    .line 195
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :pswitch_10
    mul-int/lit8 v2, v2, 0x35

    .line 202
    .line 203
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 204
    .line 205
    .line 206
    move-result-wide v3

    .line 207
    sget-object v5, Lcom/google/android/gms/internal/play_billing/i2;->a:[B

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :pswitch_11
    mul-int/lit8 v2, v2, 0x35

    .line 211
    .line 212
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 213
    .line 214
    .line 215
    move-result-wide v3

    .line 216
    sget-object v5, Lcom/google/android/gms/internal/play_billing/i2;->a:[B

    .line 217
    .line 218
    goto/16 :goto_3

    .line 219
    .line 220
    :pswitch_12
    mul-int/lit8 v2, v2, 0x35

    .line 221
    .line 222
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->b(Ljava/lang/Object;J)F

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    goto/16 :goto_1

    .line 231
    .line 232
    :pswitch_13
    mul-int/lit8 v2, v2, 0x35

    .line 233
    .line 234
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->a(Ljava/lang/Object;J)D

    .line 235
    .line 236
    .line 237
    move-result-wide v3

    .line 238
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 239
    .line 240
    .line 241
    move-result-wide v3

    .line 242
    sget-object v5, Lcom/google/android/gms/internal/play_billing/i2;->a:[B

    .line 243
    .line 244
    goto/16 :goto_3

    .line 245
    .line 246
    :cond_2
    :goto_4
    add-int/lit8 v1, v1, 0x3

    .line 247
    .line 248
    goto/16 :goto_0

    .line 249
    .line 250
    :cond_3
    iget v1, p0, Lcom/google/android/gms/internal/play_billing/D2;->i:I

    .line 251
    .line 252
    :goto_5
    iget-object v3, p0, Lcom/google/android/gms/internal/play_billing/D2;->g:[I

    .line 253
    .line 254
    array-length v5, v3

    .line 255
    if-ge v1, v5, :cond_5

    .line 256
    .line 257
    aget v3, v3, v1

    .line 258
    .line 259
    invoke-direct {p0, p1, v0, v3}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    if-nez v5, :cond_4

    .line 264
    .line 265
    mul-int/lit8 v2, v2, 0x35

    .line 266
    .line 267
    invoke-direct {p0, v3}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 268
    .line 269
    .line 270
    move-result v3

    .line 271
    and-int/2addr v3, v4

    .line 272
    int-to-long v5, v3

    .line 273
    invoke-static {p1, v5, v6}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    add-int/2addr v2, v3

    .line 282
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 283
    .line 284
    goto :goto_5

    .line 285
    :cond_5
    mul-int/lit8 v2, v2, 0x35

    .line 286
    .line 287
    move-object v0, p1

    .line 288
    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 289
    .line 290
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 291
    .line 292
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    add-int/2addr v2, v0

    .line 297
    iget-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    .line 298
    .line 299
    if-nez v0, :cond_6

    .line 300
    .line 301
    return v2

    .line 302
    :cond_6
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    const/4 p1, 0x0

    .line 306
    throw p1

    .line 307
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/D2;->t(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    instance-of v0, p1, Lcom/google/android/gms/internal/play_billing/c2;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 16
    .line 17
    const v2, 0x7fffffff

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/c2;->j(I)V

    .line 21
    .line 22
    .line 23
    iput v1, v0, Lcom/google/android/gms/internal/play_billing/r1;->zza:I

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->h()V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 29
    .line 30
    :goto_0
    array-length v2, v0

    .line 31
    if-ge v1, v2, :cond_5

    .line 32
    .line 33
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const v3, 0xfffff

    .line 38
    .line 39
    .line 40
    and-int/2addr v3, v2

    .line 41
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    int-to-long v3, v3

    .line 46
    const/16 v5, 0x9

    .line 47
    .line 48
    if-eq v2, v5, :cond_3

    .line 49
    .line 50
    const/16 v5, 0x3c

    .line 51
    .line 52
    if-eq v2, v5, :cond_2

    .line 53
    .line 54
    const/16 v5, 0x44

    .line 55
    .line 56
    if-eq v2, v5, :cond_2

    .line 57
    .line 58
    packed-switch v2, :pswitch_data_0

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :pswitch_0
    sget-object v2, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 63
    .line 64
    invoke-virtual {v2, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    if-eqz v5, :cond_4

    .line 69
    .line 70
    move-object v6, v5

    .line 71
    check-cast v6, Lcom/google/android/gms/internal/play_billing/v2;

    .line 72
    .line 73
    invoke-virtual {v6}, Lcom/google/android/gms/internal/play_billing/v2;->e()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, p1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :pswitch_1
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Lcom/google/android/gms/internal/play_billing/h2;

    .line 85
    .line 86
    invoke-interface {v2}, Lcom/google/android/gms/internal/play_billing/h2;->d()V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    aget v2, v0, v1

    .line 91
    .line 92
    invoke-direct {p0, p1, v2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_4

    .line 97
    .line 98
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    sget-object v5, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 103
    .line 104
    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/play_billing/L2;->b(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_3
    :pswitch_2
    invoke-direct {p0, p1, v1}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_4

    .line 117
    .line 118
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    sget-object v5, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 123
    .line 124
    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/play_billing/L2;->b(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x3

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_5
    move-object v0, p1

    .line 135
    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 136
    .line 137
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 138
    .line 139
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/a3;->h()V

    .line 140
    .line 141
    .line 142
    iget-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    .line 143
    .line 144
    if-nez v0, :cond_6

    .line 145
    .line 146
    :goto_2
    return-void

    .line 147
    :cond_6
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    const/4 p1, 0x0

    .line 151
    throw p1

    .line 152
    nop

    .line 153
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/r3;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    iget-boolean v2, v0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    .line 8
    .line 9
    if-nez v2, :cond_6

    .line 10
    .line 11
    iget-object v7, v0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 12
    .line 13
    sget-object v8, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 14
    .line 15
    const v9, 0xfffff

    .line 16
    .line 17
    .line 18
    move v3, v9

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    :goto_0
    array-length v5, v7

    .line 22
    if-ge v2, v5, :cond_5

    .line 23
    .line 24
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    .line 29
    .line 30
    .line 31
    move-result v11

    .line 32
    aget v12, v7, v2

    .line 33
    .line 34
    const/16 v13, 0x11

    .line 35
    .line 36
    const/4 v14, 0x1

    .line 37
    if-gt v11, v13, :cond_2

    .line 38
    .line 39
    add-int/lit8 v13, v2, 0x2

    .line 40
    .line 41
    aget v13, v7, v13

    .line 42
    .line 43
    and-int v15, v13, v9

    .line 44
    .line 45
    if-eq v15, v3, :cond_1

    .line 46
    .line 47
    if-ne v15, v9, :cond_0

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    int-to-long v3, v15

    .line 52
    invoke-virtual {v8, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    move v4, v3

    .line 57
    :goto_1
    move v3, v15

    .line 58
    :cond_1
    ushr-int/lit8 v13, v13, 0x14

    .line 59
    .line 60
    shl-int v13, v14, v13

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    const/4 v13, 0x0

    .line 64
    :goto_2
    and-int/2addr v5, v9

    .line 65
    int-to-long v9, v5

    .line 66
    packed-switch v11, :pswitch_data_0

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_3
    const/4 v11, 0x0

    .line 70
    goto/16 :goto_6

    .line 71
    .line 72
    :pswitch_0
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_3

    .line 77
    .line 78
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    invoke-interface {v6, v12, v5, v9}, Lcom/google/android/gms/internal/play_billing/r3;->v(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 87
    .line 88
    .line 89
    goto :goto_3

    .line 90
    :pswitch_1
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-eqz v5, :cond_3

    .line 95
    .line 96
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->H(Ljava/lang/Object;J)J

    .line 97
    .line 98
    .line 99
    move-result-wide v9

    .line 100
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->n(IJ)V

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :pswitch_2
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-eqz v5, :cond_3

    .line 109
    .line 110
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->t(II)V

    .line 115
    .line 116
    .line 117
    goto :goto_3

    .line 118
    :pswitch_3
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_3

    .line 123
    .line 124
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->H(Ljava/lang/Object;J)J

    .line 125
    .line 126
    .line 127
    move-result-wide v9

    .line 128
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->d(IJ)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :pswitch_4
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    if-eqz v5, :cond_3

    .line 137
    .line 138
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->y(II)V

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :pswitch_5
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_3

    .line 151
    .line 152
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->A(II)V

    .line 157
    .line 158
    .line 159
    goto :goto_3

    .line 160
    :pswitch_6
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    if-eqz v5, :cond_3

    .line 165
    .line 166
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->I(II)V

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :pswitch_7
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-eqz v5, :cond_3

    .line 179
    .line 180
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    check-cast v5, Lcom/google/android/gms/internal/play_billing/F1;

    .line 185
    .line 186
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->k(ILcom/google/android/gms/internal/play_billing/F1;)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :pswitch_8
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    if-eqz v5, :cond_3

    .line 195
    .line 196
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    invoke-interface {v6, v12, v5, v9}, Lcom/google/android/gms/internal/play_billing/r3;->r(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_3

    .line 208
    .line 209
    :pswitch_9
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    if-eqz v5, :cond_3

    .line 214
    .line 215
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    invoke-static {v12, v5, v6}, Lcom/google/android/gms/internal/play_billing/D2;->y(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/r3;)V

    .line 220
    .line 221
    .line 222
    goto/16 :goto_3

    .line 223
    .line 224
    :pswitch_a
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_3

    .line 229
    .line 230
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    check-cast v5, Ljava/lang/Boolean;

    .line 235
    .line 236
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->b(IZ)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_3

    .line 244
    .line 245
    :pswitch_b
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-eqz v5, :cond_3

    .line 250
    .line 251
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->x(II)V

    .line 256
    .line 257
    .line 258
    goto/16 :goto_3

    .line 259
    .line 260
    :pswitch_c
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 261
    .line 262
    .line 263
    move-result v5

    .line 264
    if-eqz v5, :cond_3

    .line 265
    .line 266
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->H(Ljava/lang/Object;J)J

    .line 267
    .line 268
    .line 269
    move-result-wide v9

    .line 270
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->J(IJ)V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_3

    .line 274
    .line 275
    :pswitch_d
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    if-eqz v5, :cond_3

    .line 280
    .line 281
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->i(II)V

    .line 286
    .line 287
    .line 288
    goto/16 :goto_3

    .line 289
    .line 290
    :pswitch_e
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 291
    .line 292
    .line 293
    move-result v5

    .line 294
    if-eqz v5, :cond_3

    .line 295
    .line 296
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->H(Ljava/lang/Object;J)J

    .line 297
    .line 298
    .line 299
    move-result-wide v9

    .line 300
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->C(IJ)V

    .line 301
    .line 302
    .line 303
    goto/16 :goto_3

    .line 304
    .line 305
    :pswitch_f
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 306
    .line 307
    .line 308
    move-result v5

    .line 309
    if-eqz v5, :cond_3

    .line 310
    .line 311
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/D2;->H(Ljava/lang/Object;J)J

    .line 312
    .line 313
    .line 314
    move-result-wide v9

    .line 315
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->e(IJ)V

    .line 316
    .line 317
    .line 318
    goto/16 :goto_3

    .line 319
    .line 320
    :pswitch_10
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    if-eqz v5, :cond_3

    .line 325
    .line 326
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    check-cast v5, Ljava/lang/Float;

    .line 331
    .line 332
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 333
    .line 334
    .line 335
    move-result v5

    .line 336
    invoke-interface {v6, v12, v5}, Lcom/google/android/gms/internal/play_billing/r3;->D(IF)V

    .line 337
    .line 338
    .line 339
    goto/16 :goto_3

    .line 340
    .line 341
    :pswitch_11
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    if-eqz v5, :cond_3

    .line 346
    .line 347
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    check-cast v5, Ljava/lang/Double;

    .line 352
    .line 353
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 354
    .line 355
    .line 356
    move-result-wide v9

    .line 357
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->j(ID)V

    .line 358
    .line 359
    .line 360
    goto/16 :goto_3

    .line 361
    .line 362
    :pswitch_12
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    if-eqz v5, :cond_3

    .line 367
    .line 368
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->L(I)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v9

    .line 372
    check-cast v9, Lcom/google/android/gms/internal/play_billing/u2;

    .line 373
    .line 374
    invoke-virtual {v9}, Lcom/google/android/gms/internal/play_billing/u2;->c()Lcom/google/android/gms/internal/play_billing/t2;

    .line 375
    .line 376
    .line 377
    move-result-object v9

    .line 378
    check-cast v5, Lcom/google/android/gms/internal/play_billing/v2;

    .line 379
    .line 380
    invoke-interface {v6, v12, v9, v5}, Lcom/google/android/gms/internal/play_billing/r3;->q(ILcom/google/android/gms/internal/play_billing/t2;Ljava/util/Map;)V

    .line 381
    .line 382
    .line 383
    goto/16 :goto_3

    .line 384
    .line 385
    :pswitch_13
    aget v5, v7, v2

    .line 386
    .line 387
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v9

    .line 391
    check-cast v9, Ljava/util/List;

    .line 392
    .line 393
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 394
    .line 395
    .line 396
    move-result-object v10

    .line 397
    sget v11, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 398
    .line 399
    if-eqz v9, :cond_3

    .line 400
    .line 401
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 402
    .line 403
    .line 404
    move-result v11

    .line 405
    if-nez v11, :cond_3

    .line 406
    .line 407
    const/4 v11, 0x0

    .line 408
    :goto_4
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 409
    .line 410
    .line 411
    move-result v12

    .line 412
    if-ge v11, v12, :cond_3

    .line 413
    .line 414
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v12

    .line 418
    move-object v13, v6

    .line 419
    check-cast v13, Lcom/google/android/gms/internal/play_billing/O1;

    .line 420
    .line 421
    invoke-virtual {v13, v5, v12, v10}, Lcom/google/android/gms/internal/play_billing/O1;->v(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 422
    .line 423
    .line 424
    add-int/lit8 v11, v11, 0x1

    .line 425
    .line 426
    goto :goto_4

    .line 427
    :pswitch_14
    aget v5, v7, v2

    .line 428
    .line 429
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v9

    .line 433
    check-cast v9, Ljava/util/List;

    .line 434
    .line 435
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->b(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 436
    .line 437
    .line 438
    goto/16 :goto_3

    .line 439
    .line 440
    :pswitch_15
    aget v5, v7, v2

    .line 441
    .line 442
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v9

    .line 446
    check-cast v9, Ljava/util/List;

    .line 447
    .line 448
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->a(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 449
    .line 450
    .line 451
    goto/16 :goto_3

    .line 452
    .line 453
    :pswitch_16
    aget v5, v7, v2

    .line 454
    .line 455
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v9

    .line 459
    check-cast v9, Ljava/util/List;

    .line 460
    .line 461
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->E(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 462
    .line 463
    .line 464
    goto/16 :goto_3

    .line 465
    .line 466
    :pswitch_17
    aget v5, v7, v2

    .line 467
    .line 468
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v9

    .line 472
    check-cast v9, Ljava/util/List;

    .line 473
    .line 474
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->D(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 475
    .line 476
    .line 477
    goto/16 :goto_3

    .line 478
    .line 479
    :pswitch_18
    aget v5, v7, v2

    .line 480
    .line 481
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v9

    .line 485
    check-cast v9, Ljava/util/List;

    .line 486
    .line 487
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->x(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 488
    .line 489
    .line 490
    goto/16 :goto_3

    .line 491
    .line 492
    :pswitch_19
    aget v5, v7, v2

    .line 493
    .line 494
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v9

    .line 498
    check-cast v9, Ljava/util/List;

    .line 499
    .line 500
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->c(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 501
    .line 502
    .line 503
    goto/16 :goto_3

    .line 504
    .line 505
    :pswitch_1a
    aget v5, v7, v2

    .line 506
    .line 507
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v9

    .line 511
    check-cast v9, Ljava/util/List;

    .line 512
    .line 513
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->v(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 514
    .line 515
    .line 516
    goto/16 :goto_3

    .line 517
    .line 518
    :pswitch_1b
    aget v5, v7, v2

    .line 519
    .line 520
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v9

    .line 524
    check-cast v9, Ljava/util/List;

    .line 525
    .line 526
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->y(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 527
    .line 528
    .line 529
    goto/16 :goto_3

    .line 530
    .line 531
    :pswitch_1c
    aget v5, v7, v2

    .line 532
    .line 533
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v9

    .line 537
    check-cast v9, Ljava/util/List;

    .line 538
    .line 539
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->z(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 540
    .line 541
    .line 542
    goto/16 :goto_3

    .line 543
    .line 544
    :pswitch_1d
    aget v5, v7, v2

    .line 545
    .line 546
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v9

    .line 550
    check-cast v9, Ljava/util/List;

    .line 551
    .line 552
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->B(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 553
    .line 554
    .line 555
    goto/16 :goto_3

    .line 556
    .line 557
    :pswitch_1e
    aget v5, v7, v2

    .line 558
    .line 559
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v9

    .line 563
    check-cast v9, Ljava/util/List;

    .line 564
    .line 565
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->d(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 566
    .line 567
    .line 568
    goto/16 :goto_3

    .line 569
    .line 570
    :pswitch_1f
    aget v5, v7, v2

    .line 571
    .line 572
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v9

    .line 576
    check-cast v9, Ljava/util/List;

    .line 577
    .line 578
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->C(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 579
    .line 580
    .line 581
    goto/16 :goto_3

    .line 582
    .line 583
    :pswitch_20
    aget v5, v7, v2

    .line 584
    .line 585
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v9

    .line 589
    check-cast v9, Ljava/util/List;

    .line 590
    .line 591
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->A(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 592
    .line 593
    .line 594
    goto/16 :goto_3

    .line 595
    .line 596
    :pswitch_21
    aget v5, v7, v2

    .line 597
    .line 598
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v9

    .line 602
    check-cast v9, Ljava/util/List;

    .line 603
    .line 604
    invoke-static {v5, v9, v6, v14}, Lcom/google/android/gms/internal/play_billing/M2;->w(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 605
    .line 606
    .line 607
    goto/16 :goto_3

    .line 608
    .line 609
    :pswitch_22
    aget v5, v7, v2

    .line 610
    .line 611
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 612
    .line 613
    .line 614
    move-result-object v9

    .line 615
    check-cast v9, Ljava/util/List;

    .line 616
    .line 617
    const/4 v11, 0x0

    .line 618
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->b(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 619
    .line 620
    .line 621
    goto/16 :goto_6

    .line 622
    .line 623
    :pswitch_23
    const/4 v11, 0x0

    .line 624
    aget v5, v7, v2

    .line 625
    .line 626
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v9

    .line 630
    check-cast v9, Ljava/util/List;

    .line 631
    .line 632
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->a(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 633
    .line 634
    .line 635
    goto/16 :goto_6

    .line 636
    .line 637
    :pswitch_24
    const/4 v11, 0x0

    .line 638
    aget v5, v7, v2

    .line 639
    .line 640
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    move-result-object v9

    .line 644
    check-cast v9, Ljava/util/List;

    .line 645
    .line 646
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->E(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 647
    .line 648
    .line 649
    goto/16 :goto_6

    .line 650
    .line 651
    :pswitch_25
    const/4 v11, 0x0

    .line 652
    aget v5, v7, v2

    .line 653
    .line 654
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v9

    .line 658
    check-cast v9, Ljava/util/List;

    .line 659
    .line 660
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->D(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 661
    .line 662
    .line 663
    goto/16 :goto_6

    .line 664
    .line 665
    :pswitch_26
    const/4 v11, 0x0

    .line 666
    aget v5, v7, v2

    .line 667
    .line 668
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object v9

    .line 672
    check-cast v9, Ljava/util/List;

    .line 673
    .line 674
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->x(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 675
    .line 676
    .line 677
    goto/16 :goto_6

    .line 678
    .line 679
    :pswitch_27
    const/4 v11, 0x0

    .line 680
    aget v5, v7, v2

    .line 681
    .line 682
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 683
    .line 684
    .line 685
    move-result-object v9

    .line 686
    check-cast v9, Ljava/util/List;

    .line 687
    .line 688
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->c(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 689
    .line 690
    .line 691
    goto/16 :goto_6

    .line 692
    .line 693
    :pswitch_28
    aget v5, v7, v2

    .line 694
    .line 695
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    move-result-object v9

    .line 699
    check-cast v9, Ljava/util/List;

    .line 700
    .line 701
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 702
    .line 703
    if-eqz v9, :cond_3

    .line 704
    .line 705
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 706
    .line 707
    .line 708
    move-result v10

    .line 709
    if-nez v10, :cond_3

    .line 710
    .line 711
    invoke-interface {v6, v5, v9}, Lcom/google/android/gms/internal/play_billing/r3;->a(ILjava/util/List;)V

    .line 712
    .line 713
    .line 714
    goto/16 :goto_3

    .line 715
    .line 716
    :pswitch_29
    aget v5, v7, v2

    .line 717
    .line 718
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 719
    .line 720
    .line 721
    move-result-object v9

    .line 722
    check-cast v9, Ljava/util/List;

    .line 723
    .line 724
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 725
    .line 726
    .line 727
    move-result-object v10

    .line 728
    sget v11, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 729
    .line 730
    if-eqz v9, :cond_3

    .line 731
    .line 732
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 733
    .line 734
    .line 735
    move-result v11

    .line 736
    if-nez v11, :cond_3

    .line 737
    .line 738
    const/4 v11, 0x0

    .line 739
    :goto_5
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 740
    .line 741
    .line 742
    move-result v12

    .line 743
    if-ge v11, v12, :cond_3

    .line 744
    .line 745
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v12

    .line 749
    move-object v13, v6

    .line 750
    check-cast v13, Lcom/google/android/gms/internal/play_billing/O1;

    .line 751
    .line 752
    invoke-virtual {v13, v5, v12, v10}, Lcom/google/android/gms/internal/play_billing/O1;->r(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 753
    .line 754
    .line 755
    add-int/lit8 v11, v11, 0x1

    .line 756
    .line 757
    goto :goto_5

    .line 758
    :pswitch_2a
    aget v5, v7, v2

    .line 759
    .line 760
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v9

    .line 764
    check-cast v9, Ljava/util/List;

    .line 765
    .line 766
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 767
    .line 768
    if-eqz v9, :cond_3

    .line 769
    .line 770
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 771
    .line 772
    .line 773
    move-result v10

    .line 774
    if-nez v10, :cond_3

    .line 775
    .line 776
    invoke-interface {v6, v5, v9}, Lcom/google/android/gms/internal/play_billing/r3;->G(ILjava/util/List;)V

    .line 777
    .line 778
    .line 779
    goto/16 :goto_3

    .line 780
    .line 781
    :pswitch_2b
    aget v5, v7, v2

    .line 782
    .line 783
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v9

    .line 787
    check-cast v9, Ljava/util/List;

    .line 788
    .line 789
    const/4 v11, 0x0

    .line 790
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->v(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 791
    .line 792
    .line 793
    goto/16 :goto_6

    .line 794
    .line 795
    :pswitch_2c
    const/4 v11, 0x0

    .line 796
    aget v5, v7, v2

    .line 797
    .line 798
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    move-result-object v9

    .line 802
    check-cast v9, Ljava/util/List;

    .line 803
    .line 804
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->y(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 805
    .line 806
    .line 807
    goto/16 :goto_6

    .line 808
    .line 809
    :pswitch_2d
    const/4 v11, 0x0

    .line 810
    aget v5, v7, v2

    .line 811
    .line 812
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 813
    .line 814
    .line 815
    move-result-object v9

    .line 816
    check-cast v9, Ljava/util/List;

    .line 817
    .line 818
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->z(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 819
    .line 820
    .line 821
    goto/16 :goto_6

    .line 822
    .line 823
    :pswitch_2e
    const/4 v11, 0x0

    .line 824
    aget v5, v7, v2

    .line 825
    .line 826
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 827
    .line 828
    .line 829
    move-result-object v9

    .line 830
    check-cast v9, Ljava/util/List;

    .line 831
    .line 832
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->B(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 833
    .line 834
    .line 835
    goto/16 :goto_6

    .line 836
    .line 837
    :pswitch_2f
    const/4 v11, 0x0

    .line 838
    aget v5, v7, v2

    .line 839
    .line 840
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 841
    .line 842
    .line 843
    move-result-object v9

    .line 844
    check-cast v9, Ljava/util/List;

    .line 845
    .line 846
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->d(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 847
    .line 848
    .line 849
    goto/16 :goto_6

    .line 850
    .line 851
    :pswitch_30
    const/4 v11, 0x0

    .line 852
    aget v5, v7, v2

    .line 853
    .line 854
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 855
    .line 856
    .line 857
    move-result-object v9

    .line 858
    check-cast v9, Ljava/util/List;

    .line 859
    .line 860
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->C(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 861
    .line 862
    .line 863
    goto/16 :goto_6

    .line 864
    .line 865
    :pswitch_31
    const/4 v11, 0x0

    .line 866
    aget v5, v7, v2

    .line 867
    .line 868
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 869
    .line 870
    .line 871
    move-result-object v9

    .line 872
    check-cast v9, Ljava/util/List;

    .line 873
    .line 874
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->A(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 875
    .line 876
    .line 877
    goto/16 :goto_6

    .line 878
    .line 879
    :pswitch_32
    const/4 v11, 0x0

    .line 880
    aget v5, v7, v2

    .line 881
    .line 882
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 883
    .line 884
    .line 885
    move-result-object v9

    .line 886
    check-cast v9, Ljava/util/List;

    .line 887
    .line 888
    invoke-static {v5, v9, v6, v11}, Lcom/google/android/gms/internal/play_billing/M2;->w(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/r3;Z)V

    .line 889
    .line 890
    .line 891
    goto/16 :goto_6

    .line 892
    .line 893
    :pswitch_33
    move v5, v13

    .line 894
    const/4 v11, 0x0

    .line 895
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 896
    .line 897
    .line 898
    move-result v5

    .line 899
    if-eqz v5, :cond_4

    .line 900
    .line 901
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 902
    .line 903
    .line 904
    move-result-object v5

    .line 905
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 906
    .line 907
    .line 908
    move-result-object v9

    .line 909
    invoke-interface {v6, v12, v5, v9}, Lcom/google/android/gms/internal/play_billing/r3;->v(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 910
    .line 911
    .line 912
    goto/16 :goto_6

    .line 913
    .line 914
    :pswitch_34
    move v5, v13

    .line 915
    const/4 v11, 0x0

    .line 916
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 917
    .line 918
    .line 919
    move-result v5

    .line 920
    if-eqz v5, :cond_4

    .line 921
    .line 922
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 923
    .line 924
    .line 925
    move-result-wide v9

    .line 926
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->n(IJ)V

    .line 927
    .line 928
    .line 929
    goto/16 :goto_6

    .line 930
    .line 931
    :pswitch_35
    move v5, v13

    .line 932
    const/4 v11, 0x0

    .line 933
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 934
    .line 935
    .line 936
    move-result v5

    .line 937
    if-eqz v5, :cond_4

    .line 938
    .line 939
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 940
    .line 941
    .line 942
    move-result v0

    .line 943
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->t(II)V

    .line 944
    .line 945
    .line 946
    goto/16 :goto_6

    .line 947
    .line 948
    :pswitch_36
    move v5, v13

    .line 949
    const/4 v11, 0x0

    .line 950
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 951
    .line 952
    .line 953
    move-result v5

    .line 954
    if-eqz v5, :cond_4

    .line 955
    .line 956
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 957
    .line 958
    .line 959
    move-result-wide v9

    .line 960
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->d(IJ)V

    .line 961
    .line 962
    .line 963
    goto/16 :goto_6

    .line 964
    .line 965
    :pswitch_37
    move v5, v13

    .line 966
    const/4 v11, 0x0

    .line 967
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 968
    .line 969
    .line 970
    move-result v5

    .line 971
    if-eqz v5, :cond_4

    .line 972
    .line 973
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 974
    .line 975
    .line 976
    move-result v0

    .line 977
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->y(II)V

    .line 978
    .line 979
    .line 980
    goto/16 :goto_6

    .line 981
    .line 982
    :pswitch_38
    move v5, v13

    .line 983
    const/4 v11, 0x0

    .line 984
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 985
    .line 986
    .line 987
    move-result v5

    .line 988
    if-eqz v5, :cond_4

    .line 989
    .line 990
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 991
    .line 992
    .line 993
    move-result v0

    .line 994
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->A(II)V

    .line 995
    .line 996
    .line 997
    goto/16 :goto_6

    .line 998
    .line 999
    :pswitch_39
    move v5, v13

    .line 1000
    const/4 v11, 0x0

    .line 1001
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1002
    .line 1003
    .line 1004
    move-result v5

    .line 1005
    if-eqz v5, :cond_4

    .line 1006
    .line 1007
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1008
    .line 1009
    .line 1010
    move-result v0

    .line 1011
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->I(II)V

    .line 1012
    .line 1013
    .line 1014
    goto/16 :goto_6

    .line 1015
    .line 1016
    :pswitch_3a
    move v5, v13

    .line 1017
    const/4 v11, 0x0

    .line 1018
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1019
    .line 1020
    .line 1021
    move-result v5

    .line 1022
    if-eqz v5, :cond_4

    .line 1023
    .line 1024
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v0

    .line 1028
    check-cast v0, Lcom/google/android/gms/internal/play_billing/F1;

    .line 1029
    .line 1030
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->k(ILcom/google/android/gms/internal/play_billing/F1;)V

    .line 1031
    .line 1032
    .line 1033
    goto/16 :goto_6

    .line 1034
    .line 1035
    :pswitch_3b
    move v5, v13

    .line 1036
    const/4 v11, 0x0

    .line 1037
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1038
    .line 1039
    .line 1040
    move-result v5

    .line 1041
    if-eqz v5, :cond_4

    .line 1042
    .line 1043
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v5

    .line 1047
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v9

    .line 1051
    invoke-interface {v6, v12, v5, v9}, Lcom/google/android/gms/internal/play_billing/r3;->r(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 1052
    .line 1053
    .line 1054
    goto/16 :goto_6

    .line 1055
    .line 1056
    :pswitch_3c
    move v5, v13

    .line 1057
    const/4 v11, 0x0

    .line 1058
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1059
    .line 1060
    .line 1061
    move-result v5

    .line 1062
    if-eqz v5, :cond_4

    .line 1063
    .line 1064
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v0

    .line 1068
    invoke-static {v12, v0, v6}, Lcom/google/android/gms/internal/play_billing/D2;->y(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/r3;)V

    .line 1069
    .line 1070
    .line 1071
    goto/16 :goto_6

    .line 1072
    .line 1073
    :pswitch_3d
    move v5, v13

    .line 1074
    const/4 v11, 0x0

    .line 1075
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1076
    .line 1077
    .line 1078
    move-result v5

    .line 1079
    if-eqz v5, :cond_4

    .line 1080
    .line 1081
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/g3;->t(Ljava/lang/Object;J)Z

    .line 1082
    .line 1083
    .line 1084
    move-result v0

    .line 1085
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->b(IZ)V

    .line 1086
    .line 1087
    .line 1088
    goto/16 :goto_6

    .line 1089
    .line 1090
    :pswitch_3e
    move v5, v13

    .line 1091
    const/4 v11, 0x0

    .line 1092
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1093
    .line 1094
    .line 1095
    move-result v5

    .line 1096
    if-eqz v5, :cond_4

    .line 1097
    .line 1098
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1099
    .line 1100
    .line 1101
    move-result v0

    .line 1102
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->x(II)V

    .line 1103
    .line 1104
    .line 1105
    goto :goto_6

    .line 1106
    :pswitch_3f
    move v5, v13

    .line 1107
    const/4 v11, 0x0

    .line 1108
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1109
    .line 1110
    .line 1111
    move-result v5

    .line 1112
    if-eqz v5, :cond_4

    .line 1113
    .line 1114
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1115
    .line 1116
    .line 1117
    move-result-wide v9

    .line 1118
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->J(IJ)V

    .line 1119
    .line 1120
    .line 1121
    goto :goto_6

    .line 1122
    :pswitch_40
    move v5, v13

    .line 1123
    const/4 v11, 0x0

    .line 1124
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1125
    .line 1126
    .line 1127
    move-result v5

    .line 1128
    if-eqz v5, :cond_4

    .line 1129
    .line 1130
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1131
    .line 1132
    .line 1133
    move-result v0

    .line 1134
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->i(II)V

    .line 1135
    .line 1136
    .line 1137
    goto :goto_6

    .line 1138
    :pswitch_41
    move v5, v13

    .line 1139
    const/4 v11, 0x0

    .line 1140
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1141
    .line 1142
    .line 1143
    move-result v5

    .line 1144
    if-eqz v5, :cond_4

    .line 1145
    .line 1146
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1147
    .line 1148
    .line 1149
    move-result-wide v9

    .line 1150
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->C(IJ)V

    .line 1151
    .line 1152
    .line 1153
    goto :goto_6

    .line 1154
    :pswitch_42
    move v5, v13

    .line 1155
    const/4 v11, 0x0

    .line 1156
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1157
    .line 1158
    .line 1159
    move-result v5

    .line 1160
    if-eqz v5, :cond_4

    .line 1161
    .line 1162
    invoke-virtual {v8, v1, v9, v10}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1163
    .line 1164
    .line 1165
    move-result-wide v9

    .line 1166
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->e(IJ)V

    .line 1167
    .line 1168
    .line 1169
    goto :goto_6

    .line 1170
    :pswitch_43
    move v5, v13

    .line 1171
    const/4 v11, 0x0

    .line 1172
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1173
    .line 1174
    .line 1175
    move-result v5

    .line 1176
    if-eqz v5, :cond_4

    .line 1177
    .line 1178
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/g3;->b(Ljava/lang/Object;J)F

    .line 1179
    .line 1180
    .line 1181
    move-result v0

    .line 1182
    invoke-interface {v6, v12, v0}, Lcom/google/android/gms/internal/play_billing/r3;->D(IF)V

    .line 1183
    .line 1184
    .line 1185
    goto :goto_6

    .line 1186
    :pswitch_44
    move v5, v13

    .line 1187
    const/4 v11, 0x0

    .line 1188
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 1189
    .line 1190
    .line 1191
    move-result v5

    .line 1192
    if-eqz v5, :cond_4

    .line 1193
    .line 1194
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/g3;->a(Ljava/lang/Object;J)D

    .line 1195
    .line 1196
    .line 1197
    move-result-wide v9

    .line 1198
    invoke-interface {v6, v12, v9, v10}, Lcom/google/android/gms/internal/play_billing/r3;->j(ID)V

    .line 1199
    .line 1200
    .line 1201
    :cond_4
    :goto_6
    add-int/lit8 v2, v2, 0x3

    .line 1202
    .line 1203
    const v9, 0xfffff

    .line 1204
    .line 1205
    .line 1206
    move-object/from16 v0, p0

    .line 1207
    .line 1208
    goto/16 :goto_0

    .line 1209
    .line 1210
    :cond_5
    move-object v0, v1

    .line 1211
    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 1212
    .line 1213
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 1214
    .line 1215
    invoke-virtual {v0, v6}, Lcom/google/android/gms/internal/play_billing/a3;->k(Lcom/google/android/gms/internal/play_billing/r3;)V

    .line 1216
    .line 1217
    .line 1218
    return-void

    .line 1219
    :cond_6
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 1220
    .line 1221
    .line 1222
    const/4 v0, 0x0

    .line 1223
    throw v0

    .line 1224
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Ljava/lang/Object;)I
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    sget-object v6, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    const/4 v7, 0x0

    const v8, 0xfffff

    move v2, v7

    move v4, v2

    move v9, v4

    move v3, v8

    :goto_0
    iget-object v5, v0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    array-length v10, v5

    if-ge v2, v10, :cond_1a

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    move-result v10

    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    move-result v11

    .line 2
    aget v12, v5, v2

    add-int/lit8 v13, v2, 0x2

    .line 3
    aget v5, v5, v13

    and-int v13, v5, v8

    const/16 v14, 0x11

    const/4 v15, 0x1

    if-gt v11, v14, :cond_2

    if-eq v13, v3, :cond_1

    if-ne v13, v8, :cond_0

    move v4, v7

    goto :goto_1

    :cond_0
    int-to-long v3, v13

    .line 4
    invoke-virtual {v6, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v3

    move v4, v3

    :goto_1
    move v3, v13

    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    shl-int v5, v15, v5

    goto :goto_2

    :cond_2
    move v5, v7

    :goto_2
    and-int/2addr v10, v8

    .line 5
    sget-object v13, Lcom/google/android/gms/internal/play_billing/Y1;->a0:Lcom/google/android/gms/internal/play_billing/Y1;

    .line 6
    invoke-virtual {v13}, Lcom/google/android/gms/internal/play_billing/Y1;->c()I

    move-result v13

    if-lt v11, v13, :cond_3

    sget-object v13, Lcom/google/android/gms/internal/play_billing/Y1;->n0:Lcom/google/android/gms/internal/play_billing/Y1;

    .line 7
    invoke-virtual {v13}, Lcom/google/android/gms/internal/play_billing/Y1;->c()I

    :cond_3
    int-to-long v13, v10

    const/16 v10, 0x3f

    packed-switch v11, :pswitch_data_0

    goto/16 :goto_1c

    .line 8
    :pswitch_0
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    .line 9
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/play_billing/A2;

    .line 10
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v10

    .line 11
    invoke-static {v12, v5, v10}, Lcom/google/android/gms/internal/play_billing/M2;->f(ILcom/google/android/gms/internal/play_billing/A2;Lcom/google/android/gms/internal/play_billing/L2;)I

    move-result v5

    :goto_3
    add-int/2addr v9, v5

    goto/16 :goto_1c

    .line 12
    :pswitch_1
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 13
    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/play_billing/D2;->H(Ljava/lang/Object;J)J

    move-result-wide v11

    add-long v13, v11, v11

    shr-long v10, v11, v10

    .line 14
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    xor-long/2addr v10, v13

    .line 15
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v10

    :goto_4
    add-int/2addr v5, v10

    goto :goto_3

    .line 16
    :pswitch_2
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 17
    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    move-result v10

    add-int v11, v10, v10

    shr-int/lit8 v10, v10, 0x1f

    .line 18
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    xor-int/2addr v10, v11

    .line 19
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    goto :goto_4

    .line 20
    :pswitch_3
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 21
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    :goto_5
    add-int/lit8 v5, v5, 0x8

    goto :goto_3

    .line 22
    :pswitch_4
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 23
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    :goto_6
    add-int/lit8 v5, v5, 0x4

    goto :goto_3

    .line 24
    :pswitch_5
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 25
    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    move-result v10

    int-to-long v10, v10

    .line 26
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 27
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v10

    goto :goto_4

    .line 28
    :pswitch_6
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 29
    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    move-result v10

    .line 30
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 31
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    goto :goto_4

    .line 32
    :pswitch_7
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 33
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/google/android/gms/internal/play_billing/F1;

    .line 34
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 35
    invoke-virtual {v10}, Lcom/google/android/gms/internal/play_billing/F1;->f()I

    move-result v10

    .line 36
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    :goto_7
    add-int/2addr v11, v10

    add-int/2addr v5, v11

    goto/16 :goto_3

    .line 37
    :pswitch_8
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 38
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v10

    .line 39
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v11

    sget v12, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 40
    check-cast v10, Lcom/google/android/gms/internal/play_billing/r1;

    .line 41
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 42
    invoke-virtual {v10, v11}, Lcom/google/android/gms/internal/play_billing/r1;->b(Lcom/google/android/gms/internal/play_billing/L2;)I

    move-result v10

    .line 43
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_7

    .line 44
    :pswitch_9
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 45
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v10

    instance-of v11, v10, Lcom/google/android/gms/internal/play_billing/F1;

    if-eqz v11, :cond_4

    .line 46
    check-cast v10, Lcom/google/android/gms/internal/play_billing/F1;

    .line 47
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 48
    invoke-virtual {v10}, Lcom/google/android/gms/internal/play_billing/F1;->f()I

    move-result v10

    .line 49
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_7

    .line 50
    :cond_4
    check-cast v10, Ljava/lang/String;

    .line 51
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 52
    sget v11, Lcom/google/android/gms/internal/play_billing/l3;->a:I

    .line 53
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/i3;->b(Ljava/lang/String;)I

    move-result v10

    .line 54
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_7

    .line 55
    :pswitch_a
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 56
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    add-int/2addr v5, v15

    goto/16 :goto_3

    .line 57
    :pswitch_b
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 58
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    goto/16 :goto_6

    .line 59
    :pswitch_c
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 60
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    goto/16 :goto_5

    .line 61
    :pswitch_d
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 62
    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/play_billing/D2;->C(Ljava/lang/Object;J)I

    move-result v10

    int-to-long v10, v10

    .line 63
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 64
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v10

    goto/16 :goto_4

    .line 65
    :pswitch_e
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 66
    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/play_billing/D2;->H(Ljava/lang/Object;J)J

    move-result-wide v10

    .line 67
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 68
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v10

    goto/16 :goto_4

    .line 69
    :pswitch_f
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 70
    invoke-static {v1, v13, v14}, Lcom/google/android/gms/internal/play_billing/D2;->H(Ljava/lang/Object;J)J

    move-result-wide v10

    .line 71
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 72
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v10

    goto/16 :goto_4

    .line 73
    :pswitch_10
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 74
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    goto/16 :goto_6

    .line 75
    :pswitch_11
    invoke-direct {v0, v1, v12, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 76
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    goto/16 :goto_5

    .line 77
    :pswitch_12
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->L(I)Ljava/lang/Object;

    move-result-object v10

    .line 78
    check-cast v5, Lcom/google/android/gms/internal/play_billing/v2;

    .line 79
    check-cast v10, Lcom/google/android/gms/internal/play_billing/u2;

    .line 80
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_5

    :goto_8
    move v11, v7

    goto :goto_a

    .line 81
    :cond_5
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/v2;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move v11, v7

    :goto_9
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/Map$Entry;

    .line 82
    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v14

    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v10, v12, v14, v13}, Lcom/google/android/gms/internal/play_billing/u2;->a(ILjava/lang/Object;Ljava/lang/Object;)I

    move-result v13

    add-int/2addr v11, v13

    goto :goto_9

    :cond_6
    :goto_a
    add-int/2addr v9, v11

    goto/16 :goto_1c

    .line 83
    :pswitch_13
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 84
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v10

    .line 85
    sget v11, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 86
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_7

    move v14, v7

    goto :goto_c

    :cond_7
    move v13, v7

    move v14, v13

    :goto_b
    if-ge v13, v11, :cond_8

    .line 87
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lcom/google/android/gms/internal/play_billing/A2;

    invoke-static {v12, v15, v10}, Lcom/google/android/gms/internal/play_billing/M2;->f(ILcom/google/android/gms/internal/play_billing/A2;Lcom/google/android/gms/internal/play_billing/L2;)I

    move-result v15

    add-int/2addr v14, v15

    add-int/lit8 v13, v13, 0x1

    goto :goto_b

    :cond_8
    :goto_c
    add-int/2addr v9, v14

    goto/16 :goto_1c

    .line 88
    :pswitch_14
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 89
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->o(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 90
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 91
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    :goto_d
    add-int/2addr v10, v11

    add-int/2addr v10, v5

    :cond_9
    :goto_e
    add-int/2addr v9, v10

    goto/16 :goto_1c

    .line 92
    :pswitch_15
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 93
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->n(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 94
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 95
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_d

    .line 96
    :pswitch_16
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 97
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->k(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 98
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 99
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_d

    .line 100
    :pswitch_17
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 101
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->i(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 102
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 103
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_d

    .line 104
    :pswitch_18
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 105
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->g(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 106
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 107
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_d

    .line 108
    :pswitch_19
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 109
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->p(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 110
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 111
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_d

    .line 112
    :pswitch_1a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 113
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 114
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 115
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 116
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_d

    .line 117
    :pswitch_1b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 118
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->i(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 119
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 120
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_d

    .line 121
    :pswitch_1c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 122
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->k(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 123
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 124
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_d

    .line 125
    :pswitch_1d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 126
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->l(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 127
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 128
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_d

    .line 129
    :pswitch_1e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 130
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->q(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 131
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 132
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_d

    .line 133
    :pswitch_1f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 134
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->m(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 135
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 136
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_d

    .line 137
    :pswitch_20
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 138
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->i(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 139
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 140
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_d

    .line 141
    :pswitch_21
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 142
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->k(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_19

    shl-int/lit8 v10, v12, 0x3

    .line 143
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    .line 144
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_d

    .line 145
    :pswitch_22
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 146
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 147
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_a

    :goto_f
    move v5, v7

    goto/16 :goto_3

    :cond_a
    shl-int/lit8 v11, v12, 0x3

    .line 148
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->o(Ljava/util/List;)I

    move-result v5

    .line 149
    invoke-static {v11}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    :goto_10
    mul-int/2addr v10, v11

    goto/16 :goto_4

    .line 150
    :pswitch_23
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 151
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 152
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_b

    goto :goto_f

    :cond_b
    shl-int/lit8 v11, v12, 0x3

    .line 153
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->n(Ljava/util/List;)I

    move-result v5

    .line 154
    invoke-static {v11}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_10

    .line 155
    :pswitch_24
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 156
    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/play_billing/M2;->j(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    .line 157
    :pswitch_25
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 158
    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/play_billing/M2;->h(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    .line 159
    :pswitch_26
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 160
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 161
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_c

    goto :goto_f

    :cond_c
    shl-int/lit8 v11, v12, 0x3

    .line 162
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->g(Ljava/util/List;)I

    move-result v5

    .line 163
    invoke-static {v11}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_10

    .line 164
    :pswitch_27
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 165
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 166
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_d

    goto :goto_f

    :cond_d
    shl-int/lit8 v11, v12, 0x3

    .line 167
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->p(Ljava/util/List;)I

    move-result v5

    .line 168
    invoke-static {v11}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto :goto_10

    .line 169
    :pswitch_28
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 170
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 171
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_e

    move v10, v7

    goto/16 :goto_e

    :cond_e
    shl-int/lit8 v11, v12, 0x3

    .line 172
    invoke-static {v11}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    mul-int/2addr v10, v11

    move v11, v7

    .line 173
    :goto_11
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v12

    if-ge v11, v12, :cond_9

    .line 174
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/google/android/gms/internal/play_billing/F1;

    .line 175
    invoke-virtual {v12}, Lcom/google/android/gms/internal/play_billing/F1;->f()I

    move-result v12

    .line 176
    invoke-static {v12}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v13

    add-int/2addr v13, v12

    add-int/2addr v10, v13

    add-int/lit8 v11, v11, 0x1

    goto :goto_11

    .line 177
    :pswitch_29
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v10

    .line 178
    sget v11, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 179
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_f

    move v12, v7

    goto :goto_13

    :cond_f
    shl-int/lit8 v12, v12, 0x3

    .line 180
    invoke-static {v12}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v12

    mul-int/2addr v12, v11

    move v13, v7

    :goto_12
    if-ge v13, v11, :cond_10

    .line 181
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    .line 182
    check-cast v14, Lcom/google/android/gms/internal/play_billing/r1;

    .line 183
    invoke-virtual {v14, v10}, Lcom/google/android/gms/internal/play_billing/r1;->b(Lcom/google/android/gms/internal/play_billing/L2;)I

    move-result v14

    .line 184
    invoke-static {v14}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v15

    add-int/2addr v15, v14

    add-int/2addr v12, v15

    add-int/lit8 v13, v13, 0x1

    goto :goto_12

    :cond_10
    :goto_13
    add-int/2addr v9, v12

    goto/16 :goto_1c

    .line 185
    :pswitch_2a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 186
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_11

    goto/16 :goto_8

    :cond_11
    shl-int/lit8 v11, v12, 0x3

    .line 187
    invoke-static {v11}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    mul-int/2addr v11, v10

    move v12, v7

    :goto_14
    if-ge v12, v10, :cond_6

    .line 188
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    instance-of v14, v13, Lcom/google/android/gms/internal/play_billing/F1;

    if-eqz v14, :cond_12

    .line 189
    check-cast v13, Lcom/google/android/gms/internal/play_billing/F1;

    .line 190
    invoke-virtual {v13}, Lcom/google/android/gms/internal/play_billing/F1;->f()I

    move-result v13

    .line 191
    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v14

    :goto_15
    add-int/2addr v14, v13

    add-int/2addr v11, v14

    goto :goto_16

    .line 192
    :cond_12
    check-cast v13, Ljava/lang/String;

    .line 193
    sget v14, Lcom/google/android/gms/internal/play_billing/l3;->a:I

    .line 194
    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/i3;->b(Ljava/lang/String;)I

    move-result v13

    .line 195
    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v14

    goto :goto_15

    :goto_16
    add-int/lit8 v12, v12, 0x1

    goto :goto_14

    .line 196
    :pswitch_2b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 197
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 198
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-nez v5, :cond_13

    goto/16 :goto_f

    :cond_13
    shl-int/lit8 v10, v12, 0x3

    .line 199
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    add-int/2addr v10, v15

    mul-int/2addr v5, v10

    goto/16 :goto_3

    .line 200
    :pswitch_2c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 201
    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/play_billing/M2;->h(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    .line 202
    :pswitch_2d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 203
    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/play_billing/M2;->j(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    .line 204
    :pswitch_2e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 205
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 206
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_14

    goto/16 :goto_f

    :cond_14
    shl-int/lit8 v11, v12, 0x3

    .line 207
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->l(Ljava/util/List;)I

    move-result v5

    .line 208
    invoke-static {v11}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_10

    .line 209
    :pswitch_2f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 210
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 211
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_15

    goto/16 :goto_f

    :cond_15
    shl-int/lit8 v11, v12, 0x3

    .line 212
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->q(Ljava/util/List;)I

    move-result v5

    .line 213
    invoke-static {v11}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_10

    .line 214
    :pswitch_30
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 215
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 216
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_16

    goto/16 :goto_8

    :cond_16
    shl-int/lit8 v10, v12, 0x3

    .line 217
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/M2;->m(Ljava/util/List;)I

    move-result v11

    .line 218
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    .line 219
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    mul-int/2addr v5, v10

    add-int/2addr v11, v5

    goto/16 :goto_a

    .line 220
    :pswitch_31
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 221
    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/play_billing/M2;->h(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    .line 222
    :pswitch_32
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 223
    invoke-static {v12, v5, v7}, Lcom/google/android/gms/internal/play_billing/M2;->j(ILjava/util/List;Z)I

    move-result v5

    goto/16 :goto_3

    .line 224
    :pswitch_33
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    .line 225
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/play_billing/A2;

    .line 226
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v10

    .line 227
    invoke-static {v12, v5, v10}, Lcom/google/android/gms/internal/play_billing/M2;->f(ILcom/google/android/gms/internal/play_billing/A2;Lcom/google/android/gms/internal/play_billing/L2;)I

    move-result v5

    goto/16 :goto_3

    .line 228
    :pswitch_34
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 229
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v11

    add-long v13, v11, v11

    shr-long v10, v11, v10

    .line 230
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    xor-long/2addr v10, v13

    .line 231
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v5

    :goto_17
    add-int/2addr v0, v5

    :goto_18
    add-int/2addr v9, v0

    :cond_17
    move-object/from16 v0, p0

    goto/16 :goto_1c

    .line 232
    :pswitch_35
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 233
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v5

    add-int v10, v5, v5

    shr-int/lit8 v5, v5, 0x1f

    .line 234
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    xor-int/2addr v5, v10

    .line 235
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    goto :goto_17

    .line 236
    :pswitch_36
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 237
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    :goto_19
    add-int/lit8 v0, v0, 0x8

    goto :goto_18

    .line 238
    :pswitch_37
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 239
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    :goto_1a
    add-int/lit8 v0, v0, 0x4

    goto :goto_18

    .line 240
    :pswitch_38
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 241
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v5

    int-to-long v10, v5

    .line 242
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    .line 243
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v5

    goto :goto_17

    .line 244
    :pswitch_39
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 245
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v5

    .line 246
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    .line 247
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    goto :goto_17

    .line 248
    :pswitch_3a
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 249
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/play_billing/F1;

    .line 250
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    .line 251
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/F1;->f()I

    move-result v5

    .line 252
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    :goto_1b
    add-int/2addr v10, v5

    add-int/2addr v0, v10

    goto/16 :goto_18

    .line 253
    :pswitch_3b
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v5, v12, 0x3

    .line 254
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v10

    .line 255
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v11

    sget v12, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 256
    check-cast v10, Lcom/google/android/gms/internal/play_billing/r1;

    .line 257
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v5

    .line 258
    invoke-virtual {v10, v11}, Lcom/google/android/gms/internal/play_billing/r1;->b(Lcom/google/android/gms/internal/play_billing/L2;)I

    move-result v10

    .line 259
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v11

    goto/16 :goto_7

    .line 260
    :pswitch_3c
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 261
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    instance-of v10, v5, Lcom/google/android/gms/internal/play_billing/F1;

    if-eqz v10, :cond_18

    .line 262
    check-cast v5, Lcom/google/android/gms/internal/play_billing/F1;

    .line 263
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    .line 264
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/F1;->f()I

    move-result v5

    .line 265
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    goto :goto_1b

    .line 266
    :cond_18
    check-cast v5, Ljava/lang/String;

    .line 267
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    .line 268
    sget v10, Lcom/google/android/gms/internal/play_billing/l3;->a:I

    .line 269
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/i3;->b(Ljava/lang/String;)I

    move-result v5

    .line 270
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v10

    goto :goto_1b

    .line 271
    :pswitch_3d
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 272
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    add-int/2addr v0, v15

    goto/16 :goto_18

    .line 273
    :pswitch_3e
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 274
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    goto/16 :goto_1a

    .line 275
    :pswitch_3f
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 276
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    goto/16 :goto_19

    .line 277
    :pswitch_40
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 278
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v5

    int-to-long v10, v5

    .line 279
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    .line 280
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v5

    goto/16 :goto_17

    .line 281
    :pswitch_41
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 282
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    .line 283
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    .line 284
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v5

    goto/16 :goto_17

    .line 285
    :pswitch_42
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 286
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    .line 287
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    .line 288
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/N1;->x(J)I

    move-result v5

    goto/16 :goto_17

    .line 289
    :pswitch_43
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_17

    shl-int/lit8 v0, v12, 0x3

    .line 290
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v0

    goto/16 :goto_1a

    .line 291
    :pswitch_44
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    shl-int/lit8 v1, v12, 0x3

    .line 292
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/N1;->w(I)I

    move-result v1

    add-int/lit8 v1, v1, 0x8

    add-int/2addr v9, v1

    :cond_19
    :goto_1c
    add-int/lit8 v2, v2, 0x3

    move-object/from16 v1, p1

    goto/16 :goto_0

    .line 293
    :cond_1a
    move-object/from16 v1, p1

    check-cast v1, Lcom/google/android/gms/internal/play_billing/c2;

    iget-object v1, v1, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 294
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a3;->a()I

    move-result v1

    add-int/2addr v9, v1

    iget-boolean v1, v0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    if-nez v1, :cond_1b

    return v9

    .line 295
    :cond_1b
    invoke-static/range {p1 .. p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    const/4 v1, 0x0

    throw v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->e:Lcom/google/android/gms/internal/play_billing/A2;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->u()Lcom/google/android/gms/internal/play_billing/c2;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final f(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 8

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/D2;->P(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    if-ge v0, v2, :cond_4

    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const v3, 0xfffff

    .line 18
    .line 19
    .line 20
    and-int/2addr v3, v2

    .line 21
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    aget v1, v1, v0

    .line 26
    .line 27
    int-to-long v3, v3

    .line 28
    packed-switch v2, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :pswitch_0
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->k(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :pswitch_1
    invoke-direct {p0, p2, v1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {p1, v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/g3;->p(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0, p1, v1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->m(Ljava/lang/Object;II)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_2

    .line 55
    .line 56
    :pswitch_2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->k(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_2

    .line 60
    .line 61
    :pswitch_3
    invoke-direct {p0, p2, v1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-static {p1, v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/g3;->p(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-direct {p0, p1, v1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->m(Ljava/lang/Object;II)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_2

    .line 78
    .line 79
    :pswitch_4
    sget v1, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 80
    .line 81
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/w2;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->p(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_2

    .line 97
    .line 98
    :pswitch_5
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Lcom/google/android/gms/internal/play_billing/h2;

    .line 103
    .line 104
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    check-cast v2, Lcom/google/android/gms/internal/play_billing/h2;

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    if-lez v5, :cond_1

    .line 119
    .line 120
    if-lez v6, :cond_1

    .line 121
    .line 122
    invoke-interface {v1}, Lcom/google/android/gms/internal/play_billing/h2;->g()Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    if-nez v7, :cond_0

    .line 127
    .line 128
    add-int/2addr v6, v5

    .line 129
    invoke-interface {v1, v6}, Lcom/google/android/gms/internal/play_billing/h2;->i(I)Lcom/google/android/gms/internal/play_billing/h2;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    :cond_0
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 134
    .line 135
    .line 136
    :cond_1
    if-gtz v5, :cond_2

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_2
    move-object v2, v1

    .line 140
    :goto_1
    invoke-static {p1, v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/g3;->p(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_2

    .line 144
    .line 145
    :pswitch_6
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->j(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 146
    .line 147
    .line 148
    goto/16 :goto_2

    .line 149
    .line 150
    :pswitch_7
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_3

    .line 155
    .line 156
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 157
    .line 158
    .line 159
    move-result-wide v1

    .line 160
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/play_billing/g3;->o(Ljava/lang/Object;JJ)V

    .line 161
    .line 162
    .line 163
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 164
    .line 165
    .line 166
    goto/16 :goto_2

    .line 167
    .line 168
    :pswitch_8
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-eqz v1, :cond_3

    .line 173
    .line 174
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->n(Ljava/lang/Object;JI)V

    .line 179
    .line 180
    .line 181
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 182
    .line 183
    .line 184
    goto/16 :goto_2

    .line 185
    .line 186
    :pswitch_9
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_3

    .line 191
    .line 192
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 193
    .line 194
    .line 195
    move-result-wide v1

    .line 196
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/play_billing/g3;->o(Ljava/lang/Object;JJ)V

    .line 197
    .line 198
    .line 199
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 200
    .line 201
    .line 202
    goto/16 :goto_2

    .line 203
    .line 204
    :pswitch_a
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-eqz v1, :cond_3

    .line 209
    .line 210
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->n(Ljava/lang/Object;JI)V

    .line 215
    .line 216
    .line 217
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_2

    .line 221
    .line 222
    :pswitch_b
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-eqz v1, :cond_3

    .line 227
    .line 228
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->n(Ljava/lang/Object;JI)V

    .line 233
    .line 234
    .line 235
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 236
    .line 237
    .line 238
    goto/16 :goto_2

    .line 239
    .line 240
    :pswitch_c
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    if-eqz v1, :cond_3

    .line 245
    .line 246
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->n(Ljava/lang/Object;JI)V

    .line 251
    .line 252
    .line 253
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 254
    .line 255
    .line 256
    goto/16 :goto_2

    .line 257
    .line 258
    :pswitch_d
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_3

    .line 263
    .line 264
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->p(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 272
    .line 273
    .line 274
    goto/16 :goto_2

    .line 275
    .line 276
    :pswitch_e
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->j(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 277
    .line 278
    .line 279
    goto/16 :goto_2

    .line 280
    .line 281
    :pswitch_f
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-eqz v1, :cond_3

    .line 286
    .line 287
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->p(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 295
    .line 296
    .line 297
    goto/16 :goto_2

    .line 298
    .line 299
    :pswitch_10
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    if-eqz v1, :cond_3

    .line 304
    .line 305
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->t(Ljava/lang/Object;J)Z

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->k(Ljava/lang/Object;JZ)V

    .line 310
    .line 311
    .line 312
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 313
    .line 314
    .line 315
    goto/16 :goto_2

    .line 316
    .line 317
    :pswitch_11
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 318
    .line 319
    .line 320
    move-result v1

    .line 321
    if-eqz v1, :cond_3

    .line 322
    .line 323
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->n(Ljava/lang/Object;JI)V

    .line 328
    .line 329
    .line 330
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 331
    .line 332
    .line 333
    goto :goto_2

    .line 334
    :pswitch_12
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    if-eqz v1, :cond_3

    .line 339
    .line 340
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 341
    .line 342
    .line 343
    move-result-wide v1

    .line 344
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/play_billing/g3;->o(Ljava/lang/Object;JJ)V

    .line 345
    .line 346
    .line 347
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 348
    .line 349
    .line 350
    goto :goto_2

    .line 351
    :pswitch_13
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    if-eqz v1, :cond_3

    .line 356
    .line 357
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 358
    .line 359
    .line 360
    move-result v1

    .line 361
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->n(Ljava/lang/Object;JI)V

    .line 362
    .line 363
    .line 364
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 365
    .line 366
    .line 367
    goto :goto_2

    .line 368
    :pswitch_14
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_3

    .line 373
    .line 374
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 375
    .line 376
    .line 377
    move-result-wide v1

    .line 378
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/play_billing/g3;->o(Ljava/lang/Object;JJ)V

    .line 379
    .line 380
    .line 381
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 382
    .line 383
    .line 384
    goto :goto_2

    .line 385
    :pswitch_15
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    if-eqz v1, :cond_3

    .line 390
    .line 391
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 392
    .line 393
    .line 394
    move-result-wide v1

    .line 395
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/play_billing/g3;->o(Ljava/lang/Object;JJ)V

    .line 396
    .line 397
    .line 398
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 399
    .line 400
    .line 401
    goto :goto_2

    .line 402
    :pswitch_16
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    if-eqz v1, :cond_3

    .line 407
    .line 408
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->b(Ljava/lang/Object;J)F

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    invoke-static {p1, v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/g3;->m(Ljava/lang/Object;JF)V

    .line 413
    .line 414
    .line 415
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 416
    .line 417
    .line 418
    goto :goto_2

    .line 419
    :pswitch_17
    invoke-direct {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/D2;->q(Ljava/lang/Object;I)Z

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    if-eqz v1, :cond_3

    .line 424
    .line 425
    invoke-static {p2, v3, v4}, Lcom/google/android/gms/internal/play_billing/g3;->a(Ljava/lang/Object;J)D

    .line 426
    .line 427
    .line 428
    move-result-wide v1

    .line 429
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/android/gms/internal/play_billing/g3;->l(Ljava/lang/Object;JD)V

    .line 430
    .line 431
    .line 432
    invoke-direct {p0, p1, v0}, Lcom/google/android/gms/internal/play_billing/D2;->l(Ljava/lang/Object;I)V

    .line 433
    .line 434
    .line 435
    :cond_3
    :goto_2
    add-int/lit8 v0, v0, 0x3

    .line 436
    .line 437
    goto/16 :goto_0

    .line 438
    .line 439
    :cond_4
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->j:Lcom/google/android/gms/internal/play_billing/Z2;

    .line 440
    .line 441
    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/play_billing/M2;->u(Lcom/google/android/gms/internal/play_billing/Z2;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    iget-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    .line 445
    .line 446
    if-eqz v0, :cond_5

    .line 447
    .line 448
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/D2;->k:Lcom/google/android/gms/internal/play_billing/T1;

    .line 449
    .line 450
    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/play_billing/M2;->t(Lcom/google/android/gms/internal/play_billing/T1;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    :cond_5
    return-void

    .line 454
    nop

    .line 455
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 4
    .line 5
    array-length v2, v2

    .line 6
    const v3, 0xfffff

    .line 7
    .line 8
    .line 9
    if-ge v1, v2, :cond_3

    .line 10
    .line 11
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    const/16 v5, 0x32

    .line 20
    .line 21
    if-le v4, v5, :cond_0

    .line 22
    .line 23
    const/16 v5, 0x45

    .line 24
    .line 25
    if-ge v4, v5, :cond_0

    .line 26
    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :cond_0
    and-int/2addr v2, v3

    .line 30
    int-to-long v2, v2

    .line 31
    packed-switch v4, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :pswitch_0
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->u(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/M2;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    goto/16 :goto_2

    .line 57
    .line 58
    :pswitch_1
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/M2;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    goto :goto_1

    .line 71
    :pswitch_2
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/M2;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    :goto_1
    if-nez v2, :cond_1

    .line 84
    .line 85
    goto/16 :goto_3

    .line 86
    .line 87
    :pswitch_3
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-eqz v4, :cond_2

    .line 92
    .line 93
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/M2;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_2

    .line 106
    .line 107
    goto/16 :goto_2

    .line 108
    .line 109
    :pswitch_4
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_2

    .line 114
    .line 115
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 116
    .line 117
    .line 118
    move-result-wide v4

    .line 119
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 120
    .line 121
    .line 122
    move-result-wide v2

    .line 123
    cmp-long v2, v4, v2

    .line 124
    .line 125
    if-nez v2, :cond_2

    .line 126
    .line 127
    goto/16 :goto_2

    .line 128
    .line 129
    :pswitch_5
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_2

    .line 134
    .line 135
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    if-ne v4, v2, :cond_2

    .line 144
    .line 145
    goto/16 :goto_2

    .line 146
    .line 147
    :pswitch_6
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-eqz v4, :cond_2

    .line 152
    .line 153
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 154
    .line 155
    .line 156
    move-result-wide v4

    .line 157
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 158
    .line 159
    .line 160
    move-result-wide v2

    .line 161
    cmp-long v2, v4, v2

    .line 162
    .line 163
    if-nez v2, :cond_2

    .line 164
    .line 165
    goto/16 :goto_2

    .line 166
    .line 167
    :pswitch_7
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-eqz v4, :cond_2

    .line 172
    .line 173
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 174
    .line 175
    .line 176
    move-result v4

    .line 177
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-ne v4, v2, :cond_2

    .line 182
    .line 183
    goto/16 :goto_2

    .line 184
    .line 185
    :pswitch_8
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    if-eqz v4, :cond_2

    .line 190
    .line 191
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-ne v4, v2, :cond_2

    .line 200
    .line 201
    goto/16 :goto_2

    .line 202
    .line 203
    :pswitch_9
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    if-eqz v4, :cond_2

    .line 208
    .line 209
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    if-ne v4, v2, :cond_2

    .line 218
    .line 219
    goto/16 :goto_2

    .line 220
    .line 221
    :pswitch_a
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    if-eqz v4, :cond_2

    .line 226
    .line 227
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/M2;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    if-eqz v2, :cond_2

    .line 240
    .line 241
    goto/16 :goto_2

    .line 242
    .line 243
    :pswitch_b
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 244
    .line 245
    .line 246
    move-result v4

    .line 247
    if-eqz v4, :cond_2

    .line 248
    .line 249
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/M2;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-eqz v2, :cond_2

    .line 262
    .line 263
    goto/16 :goto_2

    .line 264
    .line 265
    :pswitch_c
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 266
    .line 267
    .line 268
    move-result v4

    .line 269
    if-eqz v4, :cond_2

    .line 270
    .line 271
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/M2;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    if-eqz v2, :cond_2

    .line 284
    .line 285
    goto/16 :goto_2

    .line 286
    .line 287
    :pswitch_d
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 288
    .line 289
    .line 290
    move-result v4

    .line 291
    if-eqz v4, :cond_2

    .line 292
    .line 293
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->t(Ljava/lang/Object;J)Z

    .line 294
    .line 295
    .line 296
    move-result v4

    .line 297
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->t(Ljava/lang/Object;J)Z

    .line 298
    .line 299
    .line 300
    move-result v2

    .line 301
    if-ne v4, v2, :cond_2

    .line 302
    .line 303
    goto/16 :goto_2

    .line 304
    .line 305
    :pswitch_e
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 306
    .line 307
    .line 308
    move-result v4

    .line 309
    if-eqz v4, :cond_2

    .line 310
    .line 311
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 312
    .line 313
    .line 314
    move-result v4

    .line 315
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    if-ne v4, v2, :cond_2

    .line 320
    .line 321
    goto/16 :goto_2

    .line 322
    .line 323
    :pswitch_f
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    if-eqz v4, :cond_2

    .line 328
    .line 329
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 330
    .line 331
    .line 332
    move-result-wide v4

    .line 333
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 334
    .line 335
    .line 336
    move-result-wide v2

    .line 337
    cmp-long v2, v4, v2

    .line 338
    .line 339
    if-nez v2, :cond_2

    .line 340
    .line 341
    goto :goto_2

    .line 342
    :pswitch_10
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 343
    .line 344
    .line 345
    move-result v4

    .line 346
    if-eqz v4, :cond_2

    .line 347
    .line 348
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 349
    .line 350
    .line 351
    move-result v4

    .line 352
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->c(Ljava/lang/Object;J)I

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    if-ne v4, v2, :cond_2

    .line 357
    .line 358
    goto :goto_2

    .line 359
    :pswitch_11
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    if-eqz v4, :cond_2

    .line 364
    .line 365
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 366
    .line 367
    .line 368
    move-result-wide v4

    .line 369
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 370
    .line 371
    .line 372
    move-result-wide v2

    .line 373
    cmp-long v2, v4, v2

    .line 374
    .line 375
    if-nez v2, :cond_2

    .line 376
    .line 377
    goto :goto_2

    .line 378
    :pswitch_12
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 379
    .line 380
    .line 381
    move-result v4

    .line 382
    if-eqz v4, :cond_2

    .line 383
    .line 384
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 385
    .line 386
    .line 387
    move-result-wide v4

    .line 388
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->d(Ljava/lang/Object;J)J

    .line 389
    .line 390
    .line 391
    move-result-wide v2

    .line 392
    cmp-long v2, v4, v2

    .line 393
    .line 394
    if-nez v2, :cond_2

    .line 395
    .line 396
    goto :goto_2

    .line 397
    :pswitch_13
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 398
    .line 399
    .line 400
    move-result v4

    .line 401
    if-eqz v4, :cond_2

    .line 402
    .line 403
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->b(Ljava/lang/Object;J)F

    .line 404
    .line 405
    .line 406
    move-result v4

    .line 407
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 408
    .line 409
    .line 410
    move-result v4

    .line 411
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->b(Ljava/lang/Object;J)F

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-ne v4, v2, :cond_2

    .line 420
    .line 421
    goto :goto_2

    .line 422
    :pswitch_14
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/D2;->p(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 423
    .line 424
    .line 425
    move-result v4

    .line 426
    if-eqz v4, :cond_2

    .line 427
    .line 428
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->a(Ljava/lang/Object;J)D

    .line 429
    .line 430
    .line 431
    move-result-wide v4

    .line 432
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 433
    .line 434
    .line 435
    move-result-wide v4

    .line 436
    invoke-static {p2, v2, v3}, Lcom/google/android/gms/internal/play_billing/g3;->a(Ljava/lang/Object;J)D

    .line 437
    .line 438
    .line 439
    move-result-wide v2

    .line 440
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 441
    .line 442
    .line 443
    move-result-wide v2

    .line 444
    cmp-long v2, v4, v2

    .line 445
    .line 446
    if-nez v2, :cond_2

    .line 447
    .line 448
    :cond_1
    :goto_2
    add-int/lit8 v1, v1, 0x3

    .line 449
    .line 450
    goto/16 :goto_0

    .line 451
    .line 452
    :cond_2
    :goto_3
    return v0

    .line 453
    :cond_3
    iget v1, p0, Lcom/google/android/gms/internal/play_billing/D2;->i:I

    .line 454
    .line 455
    :goto_4
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/D2;->g:[I

    .line 456
    .line 457
    array-length v4, v2

    .line 458
    if-ge v1, v4, :cond_7

    .line 459
    .line 460
    aget v2, v2, v1

    .line 461
    .line 462
    invoke-direct {p0, p1, p2, v2}, Lcom/google/android/gms/internal/play_billing/D2;->u(Ljava/lang/Object;Ljava/lang/Object;I)Z

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    if-nez v4, :cond_4

    .line 467
    .line 468
    return v0

    .line 469
    :cond_4
    invoke-direct {p0, p1, v0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 470
    .line 471
    .line 472
    move-result v4

    .line 473
    if-eqz v4, :cond_5

    .line 474
    .line 475
    goto :goto_5

    .line 476
    :cond_5
    invoke-direct {p0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    and-int/2addr v2, v3

    .line 481
    int-to-long v4, v2

    .line 482
    invoke-static {p1, v4, v5}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    invoke-static {p2, v4, v5}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v4

    .line 490
    invoke-static {v2, v4}, Lcom/google/android/gms/internal/play_billing/M2;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v2

    .line 494
    if-nez v2, :cond_6

    .line 495
    .line 496
    return v0

    .line 497
    :cond_6
    :goto_5
    add-int/lit8 v1, v1, 0x1

    .line 498
    .line 499
    goto :goto_4

    .line 500
    :cond_7
    move-object v1, p1

    .line 501
    check-cast v1, Lcom/google/android/gms/internal/play_billing/c2;

    .line 502
    .line 503
    iget-object v1, v1, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 504
    .line 505
    check-cast p2, Lcom/google/android/gms/internal/play_billing/c2;

    .line 506
    .line 507
    iget-object p2, p2, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 508
    .line 509
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 510
    .line 511
    .line 512
    move-result p2

    .line 513
    if-nez p2, :cond_8

    .line 514
    .line 515
    return v0

    .line 516
    :cond_8
    iget-boolean p2, p0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    .line 517
    .line 518
    if-nez p2, :cond_9

    .line 519
    .line 520
    const/4 p1, 0x1

    .line 521
    return p1

    .line 522
    :cond_9
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    const/4 p1, 0x0

    .line 526
    throw p1

    .line 527
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final h(Ljava/lang/Object;)Z
    .locals 15

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const v7, 0xfffff

    .line 5
    .line 6
    .line 7
    move v2, v6

    .line 8
    move v8, v2

    .line 9
    move v0, v7

    .line 10
    :goto_0
    iget v3, p0, Lcom/google/android/gms/internal/play_billing/D2;->h:I

    .line 11
    .line 12
    const/4 v9, 0x0

    .line 13
    const/4 v4, 0x1

    .line 14
    if-ge v8, v3, :cond_c

    .line 15
    .line 16
    iget-object v3, p0, Lcom/google/android/gms/internal/play_billing/D2;->g:[I

    .line 17
    .line 18
    aget v3, v3, v8

    .line 19
    .line 20
    invoke-direct {p0, v3}, Lcom/google/android/gms/internal/play_billing/D2;->G(I)I

    .line 21
    .line 22
    .line 23
    move-result v10

    .line 24
    iget-object v11, p0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    .line 25
    .line 26
    add-int/lit8 v5, v3, 0x2

    .line 27
    .line 28
    aget v5, v11, v5

    .line 29
    .line 30
    and-int v12, v5, v7

    .line 31
    .line 32
    ushr-int/lit8 v5, v5, 0x14

    .line 33
    .line 34
    shl-int v5, v4, v5

    .line 35
    .line 36
    if-eq v12, v0, :cond_1

    .line 37
    .line 38
    if-eq v12, v7, :cond_0

    .line 39
    .line 40
    int-to-long v13, v12

    .line 41
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    .line 42
    .line 43
    invoke-virtual {v0, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    :cond_0
    move v4, v2

    .line 48
    move v0, v12

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move v4, v2

    .line 51
    :goto_1
    const/high16 v2, 0x10000000

    .line 52
    .line 53
    and-int/2addr v2, v10

    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    move v2, v3

    .line 57
    move v3, v0

    .line 58
    move-object v0, p0

    .line 59
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 60
    .line 61
    .line 62
    move-result v12

    .line 63
    if-nez v12, :cond_3

    .line 64
    .line 65
    return v6

    .line 66
    :cond_2
    move v2, v3

    .line 67
    move v3, v0

    .line 68
    :cond_3
    invoke-static {v10}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    .line 69
    .line 70
    .line 71
    move-result v12

    .line 72
    const/16 v13, 0x9

    .line 73
    .line 74
    if-eq v12, v13, :cond_a

    .line 75
    .line 76
    const/16 v13, 0x11

    .line 77
    .line 78
    if-eq v12, v13, :cond_a

    .line 79
    .line 80
    const/16 v5, 0x1b

    .line 81
    .line 82
    if-eq v12, v5, :cond_8

    .line 83
    .line 84
    const/16 v5, 0x3c

    .line 85
    .line 86
    if-eq v12, v5, :cond_7

    .line 87
    .line 88
    const/16 v5, 0x44

    .line 89
    .line 90
    if-eq v12, v5, :cond_7

    .line 91
    .line 92
    const/16 v5, 0x31

    .line 93
    .line 94
    if-eq v12, v5, :cond_8

    .line 95
    .line 96
    const/16 v5, 0x32

    .line 97
    .line 98
    if-eq v12, v5, :cond_4

    .line 99
    .line 100
    goto/16 :goto_3

    .line 101
    .line 102
    :cond_4
    and-int v5, v10, v7

    .line 103
    .line 104
    int-to-long v10, v5

    .line 105
    invoke-static {v1, v10, v11}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    check-cast v5, Lcom/google/android/gms/internal/play_billing/v2;

    .line 110
    .line 111
    invoke-interface {v5}, Ljava/util/Map;->isEmpty()Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-nez v10, :cond_b

    .line 116
    .line 117
    invoke-direct {p0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->L(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    check-cast v2, Lcom/google/android/gms/internal/play_billing/u2;

    .line 122
    .line 123
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/u2;->c()Lcom/google/android/gms/internal/play_billing/t2;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    iget-object v2, v2, Lcom/google/android/gms/internal/play_billing/t2;->c:Lcom/google/android/gms/internal/play_billing/p3;

    .line 128
    .line 129
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/p3;->a()Lcom/google/android/gms/internal/play_billing/q3;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    sget-object v10, Lcom/google/android/gms/internal/play_billing/q3;->y:Lcom/google/android/gms/internal/play_billing/q3;

    .line 134
    .line 135
    if-ne v2, v10, :cond_b

    .line 136
    .line 137
    invoke-interface {v5}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    :cond_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    if-eqz v5, :cond_b

    .line 150
    .line 151
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    if-nez v9, :cond_6

    .line 156
    .line 157
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/H2;->a()Lcom/google/android/gms/internal/play_billing/H2;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    move-result-object v10

    .line 165
    invoke-virtual {v9, v10}, Lcom/google/android/gms/internal/play_billing/H2;->b(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/L2;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    :cond_6
    invoke-interface {v9, v5}, Lcom/google/android/gms/internal/play_billing/L2;->h(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    if-nez v5, :cond_5

    .line 174
    .line 175
    return v6

    .line 176
    :cond_7
    aget v5, v11, v2

    .line 177
    .line 178
    invoke-direct {p0, v1, v5, v2}, Lcom/google/android/gms/internal/play_billing/D2;->v(Ljava/lang/Object;II)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_b

    .line 183
    .line 184
    invoke-direct {p0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-static {v1, v10, v2}, Lcom/google/android/gms/internal/play_billing/D2;->s(Ljava/lang/Object;ILcom/google/android/gms/internal/play_billing/L2;)Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-nez v2, :cond_b

    .line 193
    .line 194
    return v6

    .line 195
    :cond_8
    and-int v5, v10, v7

    .line 196
    .line 197
    int-to-long v9, v5

    .line 198
    invoke-static {v1, v9, v10}, Lcom/google/android/gms/internal/play_billing/g3;->f(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    check-cast v5, Ljava/util/List;

    .line 203
    .line 204
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 205
    .line 206
    .line 207
    move-result v9

    .line 208
    if-nez v9, :cond_b

    .line 209
    .line 210
    invoke-direct {p0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    move v9, v6

    .line 215
    :goto_2
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    if-ge v9, v10, :cond_b

    .line 220
    .line 221
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v10

    .line 225
    invoke-interface {v2, v10}, Lcom/google/android/gms/internal/play_billing/L2;->h(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    if-nez v10, :cond_9

    .line 230
    .line 231
    return v6

    .line 232
    :cond_9
    add-int/lit8 v9, v9, 0x1

    .line 233
    .line 234
    goto :goto_2

    .line 235
    :cond_a
    move-object v0, p0

    .line 236
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->r(Ljava/lang/Object;IIII)Z

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    if-eqz v5, :cond_b

    .line 241
    .line 242
    invoke-direct {p0, v2}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    invoke-static {v1, v10, v2}, Lcom/google/android/gms/internal/play_billing/D2;->s(Ljava/lang/Object;ILcom/google/android/gms/internal/play_billing/L2;)Z

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    if-nez v2, :cond_b

    .line 251
    .line 252
    return v6

    .line 253
    :cond_b
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 254
    .line 255
    move v0, v3

    .line 256
    move v2, v4

    .line 257
    goto/16 :goto_0

    .line 258
    .line 259
    :cond_c
    iget-boolean v2, p0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    .line 260
    .line 261
    if-nez v2, :cond_d

    .line 262
    .line 263
    return v4

    .line 264
    :cond_d
    invoke-static {v1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    throw v9
.end method

.method public final i(Ljava/lang/Object;[BIILcom/google/android/gms/internal/play_billing/u1;)V
    .locals 7

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/gms/internal/play_billing/D2;->z(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/play_billing/u1;)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method final z(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/play_billing/u1;)I
    .locals 34

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    .line 1
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/D2;->P(Ljava/lang/Object;)V

    sget-object v1, Lcom/google/android/gms/internal/play_billing/D2;->m:Lsun/misc/Unsafe;

    const/4 v11, 0x0

    move/from16 v5, p3

    move v8, v11

    move v14, v8

    move v15, v14

    const/4 v7, -0x1

    const v9, 0xfffff

    :goto_0
    const v16, 0xfffff

    :goto_1
    const-string v13, "Failed to parse the message."

    const/16 v17, 0x0

    if-ge v5, v4, :cond_86

    add-int/lit8 v15, v5, 0x1

    .line 2
    aget-byte v5, v3, v5

    if-gez v5, :cond_0

    .line 3
    invoke-static {v5, v3, v15, v6}, Lcom/google/android/gms/internal/play_billing/v1;->j(I[BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v15

    iget v5, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    :cond_0
    move v6, v15

    move v15, v5

    ushr-int/lit8 v5, v15, 0x3

    const/4 v12, 0x3

    if-le v5, v7, :cond_1

    div-int/2addr v8, v12

    iget v7, v0, Lcom/google/android/gms/internal/play_billing/D2;->c:I

    if-lt v5, v7, :cond_2

    iget v7, v0, Lcom/google/android/gms/internal/play_billing/D2;->d:I

    if-gt v5, v7, :cond_2

    .line 4
    invoke-direct {v0, v5, v8}, Lcom/google/android/gms/internal/play_billing/D2;->E(II)I

    move-result v7

    :goto_2
    const/4 v8, -0x1

    goto :goto_3

    .line 5
    :cond_1
    iget v7, v0, Lcom/google/android/gms/internal/play_billing/D2;->c:I

    if-lt v5, v7, :cond_2

    iget v7, v0, Lcom/google/android/gms/internal/play_billing/D2;->d:I

    if-gt v5, v7, :cond_2

    .line 6
    invoke-direct {v0, v5, v11}, Lcom/google/android/gms/internal/play_billing/D2;->E(II)I

    move-result v7

    goto :goto_2

    :cond_2
    const/4 v7, -0x1

    goto :goto_2

    :goto_3
    if-ne v7, v8, :cond_3

    move/from16 v10, p5

    move-object/from16 v4, p6

    move/from16 v18, v8

    move v8, v11

    move-object/from16 v26, v13

    move/from16 v21, v14

    move-object v11, v1

    move-object v14, v2

    move v13, v5

    move v5, v6

    goto/16 :goto_49

    :cond_3
    and-int/lit8 v8, v15, 0x7

    .line 7
    iget-object v11, v0, Lcom/google/android/gms/internal/play_billing/D2;->a:[I

    add-int/lit8 v19, v7, 0x1

    .line 8
    aget v12, v11, v19

    invoke-static {v12}, Lcom/google/android/gms/internal/play_billing/D2;->F(I)I

    move-result v3

    and-int v4, v12, v16

    move/from16 v19, v5

    int-to-long v4, v4

    move-wide/from16 v20, v4

    const-wide/16 v22, 0x0

    const/high16 v24, 0x20000000

    const-string v5, ""

    const-string v4, "CodedInputStream encountered an embedded string or message which claimed to have negative size."

    move-object/from16 v27, v11

    const/16 v28, 0x1

    const/16 v11, 0x11

    if-gt v3, v11, :cond_16

    add-int/lit8 v11, v7, 0x2

    .line 9
    aget v11, v27, v11

    ushr-int/lit8 v26, v11, 0x14

    shl-int v26, v28, v26

    and-int v11, v11, v16

    move/from16 v29, v6

    if-eq v11, v9, :cond_6

    move/from16 v6, v16

    move/from16 v30, v7

    if-eq v9, v6, :cond_4

    int-to-long v6, v9

    .line 10
    invoke-virtual {v1, v2, v6, v7, v14}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    const v6, 0xfffff

    :cond_4
    if-ne v11, v6, :cond_5

    const/4 v6, 0x0

    goto :goto_4

    :cond_5
    int-to-long v6, v11

    .line 11
    invoke-virtual {v1, v2, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v6

    :goto_4
    move v14, v6

    goto :goto_5

    :cond_6
    move/from16 v30, v7

    move v11, v9

    :goto_5
    packed-switch v3, :pswitch_data_0

    const/4 v3, 0x3

    if-ne v8, v3, :cond_7

    or-int v14, v14, v26

    move/from16 v7, v30

    .line 12
    invoke-direct {v0, v2, v7}, Lcom/google/android/gms/internal/play_billing/D2;->M(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v3

    shl-int/lit8 v4, v19, 0x3

    or-int/lit8 v8, v4, 0x4

    .line 13
    invoke-direct {v0, v7}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v4

    move-object/from16 v5, p2

    move-object/from16 v9, p6

    move v12, v7

    move/from16 v6, v29

    const/16 v18, -0x1

    move/from16 v7, p4

    .line 14
    invoke-static/range {v3 .. v9}, Lcom/google/android/gms/internal/play_billing/v1;->m(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;[BIIILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v4

    move-object v7, v5

    .line 15
    invoke-direct {v0, v2, v12, v3}, Lcom/google/android/gms/internal/play_billing/D2;->n(Ljava/lang/Object;ILjava/lang/Object;)V

    move v5, v4

    move-object v3, v7

    move-object v6, v9

    move v9, v11

    move v8, v12

    :goto_6
    move/from16 v7, v19

    :goto_7
    const/4 v11, 0x0

    const v16, 0xfffff

    move/from16 v4, p4

    goto/16 :goto_1

    :cond_7
    const/16 v18, -0x1

    move-object/from16 p3, v2

    move-object v2, v1

    move-object/from16 v1, p3

    move-object/from16 v7, p2

    move/from16 p3, v14

    move/from16 v20, v15

    move/from16 v6, v29

    move-object/from16 v15, p6

    goto/16 :goto_18

    :pswitch_0
    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move/from16 v4, v29

    move/from16 v12, v30

    const/16 v18, -0x1

    if-nez v8, :cond_8

    or-int v14, v14, v26

    .line 16
    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v8

    iget-wide v3, v9, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 17
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/J1;->b(J)J

    move-result-wide v5

    move-wide/from16 v3, v20

    .line 18
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v32, v2

    move-object v2, v1

    move-object/from16 v1, v32

    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move/from16 v4, p4

    move-object v3, v7

    move v5, v8

    :goto_8
    move-object v6, v9

    move v9, v11

    move v8, v12

    move/from16 v7, v19

    :goto_9
    const/4 v11, 0x0

    goto/16 :goto_0

    :cond_8
    move-object/from16 v32, v2

    move-object v2, v1

    move-object/from16 v1, v32

    :cond_9
    move v6, v4

    move/from16 v30, v12

    :goto_a
    move/from16 p3, v14

    move/from16 v20, v15

    move-object v15, v9

    goto/16 :goto_18

    :pswitch_1
    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move-wide/from16 v5, v20

    move/from16 v4, v29

    move/from16 v12, v30

    const/16 v18, -0x1

    if-nez v8, :cond_9

    or-int v14, v14, v26

    .line 19
    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v3

    iget v4, v9, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 20
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/J1;->a(I)I

    move-result v4

    .line 21
    invoke-virtual {v2, v1, v5, v6, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move-object v4, v2

    move-object v2, v1

    move-object v1, v4

    move/from16 v4, p4

    move v5, v3

    move-object v3, v7

    goto :goto_8

    :pswitch_2
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move-wide/from16 v5, v20

    move/from16 v4, v29

    move/from16 v3, v30

    const/16 v18, -0x1

    if-nez v8, :cond_c

    .line 22
    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v4

    iget v8, v9, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 23
    invoke-direct {v0, v3}, Lcom/google/android/gms/internal/play_billing/D2;->I(I)Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v13

    const/high16 v17, -0x80000000

    and-int v12, v12, v17

    if-eqz v12, :cond_b

    if-eqz v13, :cond_b

    invoke-interface {v13, v8}, Lcom/google/android/gms/internal/play_billing/f2;->y(I)Z

    move-result v12

    if-eqz v12, :cond_a

    goto :goto_c

    .line 24
    :cond_a
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/D2;->A(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/a3;

    move-result-object v5

    int-to-long v12, v8

    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v5, v15, v6}, Lcom/google/android/gms/internal/play_billing/a3;->j(ILjava/lang/Object;)V

    :goto_b
    move-object v5, v2

    move-object v2, v1

    move-object v1, v5

    move v8, v3

    move v5, v4

    move-object v3, v7

    move-object v6, v9

    move v9, v11

    goto/16 :goto_6

    :cond_b
    :goto_c
    or-int v14, v14, v26

    .line 25
    invoke-virtual {v2, v1, v5, v6, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_b

    :cond_c
    move/from16 v30, v3

    move v6, v4

    goto :goto_a

    :pswitch_3
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move-wide/from16 v5, v20

    move/from16 v4, v29

    move/from16 v3, v30

    const/4 v12, 0x2

    const/16 v18, -0x1

    if-ne v8, v12, :cond_c

    or-int v14, v14, v26

    .line 26
    invoke-static {v7, v4, v9}, Lcom/google/android/gms/internal/play_billing/v1;->a([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v4

    iget-object v8, v9, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 27
    invoke-virtual {v2, v1, v5, v6, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_b

    :pswitch_4
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object/from16 v7, p2

    move-object/from16 v9, p6

    move/from16 v4, v29

    move/from16 v3, v30

    const/4 v12, 0x2

    const/16 v18, -0x1

    if-ne v8, v12, :cond_d

    or-int v14, v14, v26

    move-object v5, v1

    .line 28
    invoke-direct {v0, v5, v3}, Lcom/google/android/gms/internal/play_billing/D2;->M(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v2

    .line 29
    invoke-direct {v0, v3}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v2

    move-object v8, v9

    move-object v9, v6

    move-object v6, v8

    move v8, v3

    move-object v3, v7

    move-object v7, v5

    move/from16 v5, p4

    .line 30
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/v1;->n(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;[BIILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    move-object v4, v1

    move-object v1, v3

    move-object v3, v6

    .line 31
    invoke-direct {v0, v7, v8, v4}, Lcom/google/android/gms/internal/play_billing/D2;->n(Ljava/lang/Object;ILjava/lang/Object;)V

    move/from16 v4, p4

    move v5, v2

    move-object v2, v7

    move/from16 v7, v19

    :goto_d
    const v16, 0xfffff

    :goto_e
    move-object v3, v1

    move-object v1, v9

    move v9, v11

    const/4 v11, 0x0

    goto/16 :goto_1

    :cond_d
    move-object v6, v7

    move-object v7, v1

    move-object v1, v6

    move v6, v4

    move-object/from16 p3, v7

    move-object v7, v1

    move-object/from16 v1, p3

    move/from16 v30, v3

    goto/16 :goto_a

    :pswitch_5
    move-object/from16 v3, p6

    move-object v9, v1

    move-object v7, v2

    move/from16 p3, v14

    move/from16 v6, v29

    const/4 v2, 0x2

    const/16 v18, -0x1

    move-object/from16 v1, p2

    move-wide/from16 v32, v20

    move/from16 v20, v15

    move-wide/from16 v14, v32

    if-ne v8, v2, :cond_11

    and-int v2, v12, v24

    if-eqz v2, :cond_e

    or-int v2, p3, v26

    .line 32
    invoke-static {v1, v6, v3}, Lcom/google/android/gms/internal/play_billing/v1;->g([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v4

    move v5, v4

    move v4, v2

    goto :goto_10

    .line 33
    :cond_e
    invoke-static {v1, v6, v3}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    iget v6, v3, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v6, :cond_10

    or-int v4, p3, v26

    if-nez v6, :cond_f

    .line 34
    iput-object v5, v3, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    :goto_f
    move v5, v2

    goto :goto_10

    :cond_f
    new-instance v5, Ljava/lang/String;

    .line 35
    sget-object v8, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v5, v1, v2, v6, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    iput-object v5, v3, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    add-int/2addr v2, v6

    goto :goto_f

    .line 36
    :goto_10
    iget-object v2, v3, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 37
    invoke-virtual {v9, v7, v14, v15, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object v6, v3

    move v14, v4

    move-object v2, v7

    move/from16 v7, v19

    move/from16 v15, v20

    move/from16 v8, v30

    const v16, 0xfffff

    move/from16 v4, p4

    goto :goto_e

    .line 38
    :cond_10
    new-instance v1, Lcom/google/android/gms/internal/play_billing/m2;

    .line 39
    invoke-direct {v1, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 40
    throw v1

    :cond_11
    move-object v2, v7

    move-object v7, v1

    move-object v1, v2

    move-object v15, v3

    :goto_11
    move-object v2, v9

    goto/16 :goto_18

    :pswitch_6
    move-object/from16 v3, p6

    move-object v9, v1

    move-object v7, v2

    move/from16 p3, v14

    move/from16 v6, v29

    const/16 v18, -0x1

    move-object/from16 v1, p2

    move-wide/from16 v32, v20

    move/from16 v20, v15

    move-wide/from16 v14, v32

    if-nez v8, :cond_11

    or-int v2, p3, v26

    .line 41
    invoke-static {v1, v6, v3}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v5

    iget-wide v12, v3, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    cmp-long v4, v12, v22

    if-eqz v4, :cond_12

    move/from16 v4, v28

    goto :goto_12

    :cond_12
    const/4 v4, 0x0

    .line 42
    :goto_12
    invoke-static {v7, v14, v15, v4}, Lcom/google/android/gms/internal/play_billing/g3;->k(Ljava/lang/Object;JZ)V

    :goto_13
    move/from16 v4, p4

    move v14, v2

    move-object v6, v3

    move-object v2, v7

    move/from16 v7, v19

    move/from16 v15, v20

    move/from16 v8, v30

    goto/16 :goto_d

    :pswitch_7
    move-object/from16 v3, p6

    move-object v9, v1

    move-object v7, v2

    move/from16 p3, v14

    move/from16 v6, v29

    const/4 v2, 0x5

    const/16 v18, -0x1

    move-object/from16 v1, p2

    move-wide/from16 v32, v20

    move/from16 v20, v15

    move-wide/from16 v14, v32

    if-ne v8, v2, :cond_11

    add-int/lit8 v5, v6, 0x4

    or-int v2, p3, v26

    .line 43
    invoke-static {v1, v6}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    move-result v4

    invoke-virtual {v9, v7, v14, v15, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_13

    :pswitch_8
    move-object/from16 v3, p6

    move-object v9, v1

    move-object v7, v2

    move/from16 p3, v14

    move/from16 v2, v28

    move/from16 v6, v29

    const/16 v18, -0x1

    move-object/from16 v1, p2

    move-wide/from16 v32, v20

    move/from16 v20, v15

    move-wide/from16 v14, v32

    if-ne v8, v2, :cond_13

    add-int/lit8 v8, v6, 0x8

    or-int v12, p3, v26

    .line 44
    invoke-static {v1, v6}, Lcom/google/android/gms/internal/play_billing/v1;->p([BI)J

    move-result-wide v5

    move-wide/from16 v32, v14

    move-object v15, v3

    move-wide/from16 v3, v32

    move-object v2, v7

    move-object v7, v1

    move-object v1, v9

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move/from16 v4, p4

    move-object v3, v7

    move v5, v8

    move v9, v11

    move v14, v12

    :goto_14
    move-object v6, v15

    move/from16 v7, v19

    move/from16 v15, v20

    move/from16 v8, v30

    goto/16 :goto_9

    :cond_13
    move-object v15, v3

    move-object v2, v7

    move-object v7, v1

    move-object v1, v2

    goto/16 :goto_11

    :pswitch_9
    move-object/from16 v7, p2

    move/from16 p3, v14

    move-wide/from16 v3, v20

    move/from16 v6, v29

    const/16 v18, -0x1

    move/from16 v20, v15

    move-object/from16 v15, p6

    if-nez v8, :cond_14

    or-int v14, p3, v26

    .line 45
    invoke-static {v7, v6, v15}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v5

    iget v6, v15, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 46
    invoke-virtual {v1, v2, v3, v4, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_15
    move/from16 v4, p4

    move-object v3, v7

    :goto_16
    move v9, v11

    goto :goto_14

    :cond_14
    move-object/from16 v32, v2

    move-object v2, v1

    move-object/from16 v1, v32

    goto/16 :goto_18

    :pswitch_a
    move-object/from16 v7, p2

    move/from16 p3, v14

    move-wide/from16 v3, v20

    move/from16 v6, v29

    const/16 v18, -0x1

    move/from16 v20, v15

    move-object/from16 v15, p6

    if-nez v8, :cond_14

    or-int v14, p3, v26

    .line 47
    invoke-static {v7, v6, v15}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v8

    iget-wide v5, v15, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 48
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v32, v2

    move-object v2, v1

    move-object/from16 v1, v32

    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move/from16 v4, p4

    move-object v3, v7

    move v5, v8

    goto :goto_16

    :pswitch_b
    move-object/from16 p3, v2

    move-object v2, v1

    move-object/from16 v1, p3

    move-object/from16 v7, p2

    move/from16 p3, v14

    move-wide/from16 v3, v20

    move/from16 v6, v29

    const/4 v5, 0x5

    const/16 v18, -0x1

    move/from16 v20, v15

    move-object/from16 v15, p6

    if-ne v8, v5, :cond_15

    add-int/lit8 v5, v6, 0x4

    or-int v14, p3, v26

    .line 49
    invoke-static {v7, v6}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    .line 50
    invoke-static {v1, v3, v4, v6}, Lcom/google/android/gms/internal/play_billing/g3;->m(Ljava/lang/Object;JF)V

    :goto_17
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    goto :goto_15

    :pswitch_c
    move-object/from16 p3, v2

    move-object v2, v1

    move-object/from16 v1, p3

    move-object/from16 v7, p2

    move/from16 p3, v14

    move-wide/from16 v3, v20

    move/from16 v5, v28

    move/from16 v6, v29

    const/16 v18, -0x1

    move/from16 v20, v15

    move-object/from16 v15, p6

    if-ne v8, v5, :cond_15

    add-int/lit8 v5, v6, 0x8

    or-int v14, p3, v26

    .line 51
    invoke-static {v7, v6}, Lcom/google/android/gms/internal/play_billing/v1;->p([BI)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v8

    .line 52
    invoke-static {v1, v3, v4, v8, v9}, Lcom/google/android/gms/internal/play_billing/g3;->l(Ljava/lang/Object;JD)V

    goto :goto_17

    :cond_15
    :goto_18
    move/from16 v21, p3

    move/from16 v10, p5

    move-object v14, v1

    move v5, v6

    move-object v3, v7

    move v9, v11

    move-object/from16 v26, v13

    move-object v4, v15

    move/from16 v13, v19

    move/from16 v15, v20

    move/from16 v8, v30

    move-object v11, v2

    goto/16 :goto_49

    :cond_16
    move-object v11, v2

    move-object v2, v1

    move-object v1, v11

    move/from16 v29, v6

    move/from16 v11, v19

    const/16 v18, -0x1

    move/from16 v19, v9

    move v9, v7

    move-wide/from16 v6, v20

    move/from16 v21, v14

    move/from16 v20, v15

    move-object/from16 v15, p6

    const/16 v14, 0x1b

    if-ne v3, v14, :cond_1a

    const/4 v14, 0x2

    if-ne v8, v14, :cond_19

    .line 53
    invoke-virtual {v2, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/play_billing/h2;

    .line 54
    invoke-interface {v3}, Lcom/google/android/gms/internal/play_billing/h2;->g()Z

    move-result v4

    if-nez v4, :cond_18

    .line 55
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    if-nez v4, :cond_17

    const/16 v4, 0xa

    goto :goto_19

    :cond_17
    add-int/2addr v4, v4

    .line 56
    :goto_19
    invoke-interface {v3, v4}, Lcom/google/android/gms/internal/play_billing/h2;->i(I)Lcom/google/android/gms/internal/play_billing/h2;

    move-result-object v3

    .line 57
    invoke-virtual {v2, v1, v6, v7, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_18
    move-object v6, v3

    .line 58
    invoke-direct {v0, v9}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v1

    move-object/from16 v14, p1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object v7, v15

    move/from16 v4, v29

    move-object v15, v2

    move/from16 v2, v20

    .line 59
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/play_billing/v1;->e(Lcom/google/android/gms/internal/play_billing/L2;I[BIILcom/google/android/gms/internal/play_billing/h2;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v1

    move/from16 v4, p4

    move-object/from16 v6, p6

    move v5, v1

    move v8, v9

    move v7, v11

    move-object v1, v15

    move/from16 v9, v19

    const/4 v11, 0x0

    const v16, 0xfffff

    move v15, v2

    move-object v2, v14

    move/from16 v14, v21

    goto/16 :goto_1

    :cond_19
    move-object v14, v1

    move-object v15, v2

    move-object/from16 v1, p2

    move-object/from16 v3, p6

    move-object v10, v13

    move-object v8, v15

    move/from16 v15, v20

    move v13, v9

    move-object v9, v0

    move/from16 v0, v29

    move/from16 v29, v11

    :goto_1a
    move/from16 v4, p4

    goto/16 :goto_3e

    :cond_1a
    move-object v14, v1

    move-object v15, v2

    move/from16 v2, v20

    const/16 v1, 0x31

    const-string v2, "Protocol message had invalid UTF-8."

    const-string v10, "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."

    if-gt v3, v1, :cond_6b

    move-object/from16 v26, v13

    int-to-long v12, v12

    .line 60
    invoke-virtual {v15, v14, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/play_billing/h2;

    .line 61
    invoke-interface {v1}, Lcom/google/android/gms/internal/play_billing/h2;->g()Z

    move-result v24

    if-nez v24, :cond_1b

    .line 62
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v24

    move-wide/from16 v30, v12

    add-int v12, v24, v24

    .line 63
    invoke-interface {v1, v12}, Lcom/google/android/gms/internal/play_billing/h2;->i(I)Lcom/google/android/gms/internal/play_billing/h2;

    move-result-object v1

    .line 64
    invoke-virtual {v15, v14, v6, v7, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_1b
    move-object v7, v1

    goto :goto_1c

    :cond_1b
    move-wide/from16 v30, v12

    goto :goto_1b

    :goto_1c
    packed-switch v3, :pswitch_data_1

    const/4 v3, 0x3

    if-ne v8, v3, :cond_1d

    and-int/lit8 v1, v20, -0x8

    or-int/lit8 v5, v1, 0x4

    .line 65
    invoke-direct {v0, v9}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    move/from16 v12, v20

    move/from16 v3, v29

    .line 66
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/v1;->c(Lcom/google/android/gms/internal/play_billing/L2;[BIIILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v8

    move v13, v3

    iget-object v3, v6, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 67
    invoke-interface {v7, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1d
    if-ge v8, v4, :cond_1c

    .line 68
    invoke-static {v2, v8, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v3

    iget v10, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ne v12, v10, :cond_1c

    .line 69
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/v1;->c(Lcom/google/android/gms/internal/play_billing/L2;[BIIILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v8

    move-object v3, v1

    move v1, v5

    move v5, v4

    iget-object v4, v6, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 70
    invoke-interface {v7, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v4, v5

    move v5, v1

    move-object v1, v3

    goto :goto_1d

    :cond_1c
    move v5, v4

    move-object v1, v2

    move v5, v8

    :goto_1e
    move/from16 v29, v11

    move v2, v13

    move-object/from16 v20, v15

    move-object v11, v6

    move v13, v9

    move v15, v12

    move-object v9, v0

    goto/16 :goto_39

    :cond_1d
    move/from16 v5, p4

    move/from16 v1, v20

    move-object/from16 v20, v15

    move v15, v1

    move-object/from16 v1, p2

    move v13, v9

    move/from16 v2, v29

    move-object v9, v0

    move/from16 v29, v11

    move-object/from16 v11, p6

    goto/16 :goto_38

    :pswitch_d
    move-object/from16 v2, p2

    move/from16 v5, p4

    move-object/from16 v6, p6

    move/from16 v12, v20

    move/from16 v13, v29

    const/4 v1, 0x2

    if-ne v8, v1, :cond_23

    .line 71
    sget v1, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 72
    invoke-static {v7}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 73
    invoke-static {v2, v13, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v1

    iget v3, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v3, :cond_22

    .line 74
    array-length v4, v2

    sub-int/2addr v4, v1

    if-gt v3, v4, :cond_21

    add-int/2addr v3, v1

    if-lt v1, v3, :cond_20

    if-ne v1, v3, :cond_1f

    :cond_1e
    :goto_1f
    move v5, v1

    move-object v1, v2

    goto :goto_1e

    .line 75
    :cond_1f
    new-instance v1, Lcom/google/android/gms/internal/play_billing/m2;

    .line 76
    invoke-direct {v1, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 77
    throw v1

    .line 78
    :cond_20
    invoke-static {v2, v1, v6}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    iget-wide v1, v6, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 79
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/J1;->b(J)J

    throw v17

    .line 80
    :cond_21
    new-instance v1, Lcom/google/android/gms/internal/play_billing/m2;

    .line 81
    invoke-direct {v1, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 82
    throw v1

    .line 83
    :cond_22
    new-instance v1, Lcom/google/android/gms/internal/play_billing/m2;

    .line 84
    invoke-direct {v1, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 85
    throw v1

    :cond_23
    if-eqz v8, :cond_25

    :cond_24
    move-object v1, v2

    move/from16 v29, v11

    move v2, v13

    move-object/from16 v20, v15

    move-object v11, v6

    move v13, v9

    move v15, v12

    move-object v9, v0

    goto/16 :goto_38

    .line 86
    :cond_25
    sget v1, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 87
    invoke-static {v7}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 88
    invoke-static {v2, v13, v6}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    iget-wide v1, v6, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 89
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/J1;->b(J)J

    throw v17

    :pswitch_e
    move-object/from16 v2, p2

    move/from16 v5, p4

    move-object/from16 v6, p6

    move/from16 v12, v20

    move/from16 v13, v29

    const/4 v1, 0x2

    if-ne v8, v1, :cond_2a

    .line 90
    sget v1, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 91
    check-cast v7, Lcom/google/android/gms/internal/play_billing/d2;

    .line 92
    invoke-static {v2, v13, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v1

    iget v3, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v3, :cond_29

    .line 93
    array-length v4, v2

    sub-int/2addr v4, v1

    if-gt v3, v4, :cond_28

    add-int/2addr v3, v1

    :goto_20
    if-ge v1, v3, :cond_26

    .line 94
    invoke-static {v2, v1, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v1

    iget v4, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 95
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/J1;->a(I)I

    move-result v4

    invoke-virtual {v7, v4}, Lcom/google/android/gms/internal/play_billing/d2;->c(I)V

    goto :goto_20

    :cond_26
    if-ne v1, v3, :cond_27

    goto :goto_1f

    .line 96
    :cond_27
    new-instance v1, Lcom/google/android/gms/internal/play_billing/m2;

    .line 97
    invoke-direct {v1, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 98
    throw v1

    .line 99
    :cond_28
    new-instance v1, Lcom/google/android/gms/internal/play_billing/m2;

    .line 100
    invoke-direct {v1, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 101
    throw v1

    .line 102
    :cond_29
    new-instance v1, Lcom/google/android/gms/internal/play_billing/m2;

    .line 103
    invoke-direct {v1, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 104
    throw v1

    :cond_2a
    if-nez v8, :cond_24

    .line 105
    sget v1, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 106
    check-cast v7, Lcom/google/android/gms/internal/play_billing/d2;

    .line 107
    invoke-static {v2, v13, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v1

    iget v3, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 108
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/J1;->a(I)I

    move-result v3

    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/play_billing/d2;->c(I)V

    :goto_21
    if-ge v1, v5, :cond_1e

    .line 109
    invoke-static {v2, v1, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v3

    iget v4, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ne v12, v4, :cond_1e

    .line 110
    invoke-static {v2, v3, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v1

    iget v3, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/J1;->a(I)I

    move-result v3

    .line 111
    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/play_billing/d2;->c(I)V

    goto :goto_21

    :pswitch_f
    move-object/from16 v2, p2

    move/from16 v5, p4

    move-object/from16 v6, p6

    move/from16 v12, v20

    move/from16 v13, v29

    const/4 v1, 0x2

    if-ne v8, v1, :cond_2b

    .line 112
    invoke-static {v2, v13, v7, v6}, Lcom/google/android/gms/internal/play_billing/v1;->f([BILcom/google/android/gms/internal/play_billing/h2;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v1

    move-object v3, v7

    move v7, v1

    move v1, v12

    move-object v12, v3

    move v3, v13

    goto :goto_22

    :cond_2b
    if-nez v8, :cond_33

    move v4, v5

    move-object v5, v7

    move v1, v12

    move v3, v13

    .line 113
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/v1;->k(I[BIILcom/google/android/gms/internal/play_billing/h2;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v7

    move-object v12, v5

    move v5, v4

    .line 114
    :goto_22
    invoke-direct {v0, v9}, Lcom/google/android/gms/internal/play_billing/D2;->I(I)Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v4

    iget-object v8, v0, Lcom/google/android/gms/internal/play_billing/D2;->j:Lcom/google/android/gms/internal/play_billing/Z2;

    .line 115
    sget v10, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    if-eqz v4, :cond_31

    if-eqz v12, :cond_2f

    .line 116
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v10

    move/from16 p3, v7

    move-object/from16 v20, v15

    move-object/from16 v15, v17

    const/4 v7, 0x0

    const/4 v13, 0x0

    :goto_23
    if-ge v13, v10, :cond_2e

    .line 117
    invoke-interface {v12, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v22

    move-object/from16 v0, v22

    check-cast v0, Ljava/lang/Integer;

    move/from16 v29, v9

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-interface {v4, v9}, Lcom/google/android/gms/internal/play_billing/f2;->y(I)Z

    move-result v22

    if-eqz v22, :cond_2d

    if-eq v13, v7, :cond_2c

    .line 118
    invoke-interface {v12, v7, v0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_2c
    add-int/lit8 v7, v7, 0x1

    goto :goto_24

    .line 119
    :cond_2d
    invoke-static {v14, v11, v9, v15, v8}, Lcom/google/android/gms/internal/play_billing/M2;->s(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/Z2;)Ljava/lang/Object;

    move-result-object v15

    :goto_24
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v0, p0

    move/from16 v9, v29

    goto :goto_23

    :cond_2e
    move/from16 v29, v9

    if-eq v7, v10, :cond_32

    .line 120
    invoke-interface {v12, v7, v10}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->clear()V

    goto :goto_26

    :cond_2f
    move/from16 p3, v7

    move/from16 v29, v9

    move-object/from16 v20, v15

    .line 121
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object/from16 v7, v17

    :cond_30
    :goto_25
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_32

    .line 122
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-interface {v4, v9}, Lcom/google/android/gms/internal/play_billing/f2;->y(I)Z

    move-result v10

    if-nez v10, :cond_30

    .line 123
    invoke-static {v14, v11, v9, v7, v8}, Lcom/google/android/gms/internal/play_billing/M2;->s(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/Z2;)Ljava/lang/Object;

    move-result-object v7

    .line 124
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_25

    :cond_31
    move/from16 p3, v7

    move/from16 v29, v9

    move-object/from16 v20, v15

    :cond_32
    :goto_26
    move-object/from16 v9, p0

    move/from16 v5, p3

    :goto_27
    move v15, v1

    move-object v1, v2

    move v2, v3

    move/from16 v13, v29

    :goto_28
    move/from16 v29, v11

    :goto_29
    move-object v11, v6

    goto/16 :goto_39

    :cond_33
    move-object/from16 v20, v15

    move-object v1, v2

    move/from16 v29, v11

    move v15, v12

    move v2, v13

    move-object v11, v6

    move v13, v9

    move-object/from16 v9, p0

    goto/16 :goto_38

    :pswitch_10
    move-object/from16 v2, p2

    move/from16 v5, p4

    move-object/from16 v6, p6

    move-object v12, v7

    move/from16 v1, v20

    move/from16 v3, v29

    const/4 v0, 0x2

    move/from16 v29, v9

    move-object/from16 v20, v15

    if-ne v8, v0, :cond_3b

    .line 125
    invoke-static {v2, v3, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v7, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v7, :cond_3a

    .line 126
    array-length v8, v2

    sub-int/2addr v8, v0

    if-gt v7, v8, :cond_39

    if-nez v7, :cond_34

    .line 127
    sget-object v7, Lcom/google/android/gms/internal/play_billing/F1;->r:Lcom/google/android/gms/internal/play_billing/F1;

    invoke-interface {v12, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2b

    .line 128
    :cond_34
    invoke-static {v2, v0, v7}, Lcom/google/android/gms/internal/play_billing/F1;->r([BII)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v8

    invoke-interface {v12, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2a
    add-int/2addr v0, v7

    :goto_2b
    if-ge v0, v5, :cond_38

    .line 129
    invoke-static {v2, v0, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v7

    iget v8, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ne v1, v8, :cond_38

    .line 130
    invoke-static {v2, v7, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v7, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v7, :cond_37

    .line 131
    array-length v8, v2

    sub-int/2addr v8, v0

    if-gt v7, v8, :cond_36

    if-nez v7, :cond_35

    .line 132
    sget-object v7, Lcom/google/android/gms/internal/play_billing/F1;->r:Lcom/google/android/gms/internal/play_billing/F1;

    .line 133
    invoke-interface {v12, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2b

    .line 134
    :cond_35
    invoke-static {v2, v0, v7}, Lcom/google/android/gms/internal/play_billing/F1;->r([BII)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v8

    invoke-interface {v12, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2a

    .line 135
    :cond_36
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 136
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 137
    throw v0

    .line 138
    :cond_37
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 139
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 140
    throw v0

    :cond_38
    move-object/from16 v9, p0

    move v5, v0

    goto :goto_27

    .line 141
    :cond_39
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 142
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 143
    throw v0

    .line 144
    :cond_3a
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 145
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 146
    throw v0

    :cond_3b
    move-object/from16 v9, p0

    move v15, v1

    move-object v1, v2

    move v2, v3

    move/from16 v13, v29

    :goto_2c
    move/from16 v29, v11

    move-object v11, v6

    goto/16 :goto_38

    :pswitch_11
    move-object/from16 v2, p2

    move/from16 v5, p4

    move-object/from16 v6, p6

    move-object v12, v7

    move/from16 v1, v20

    move/from16 v3, v29

    const/4 v0, 0x2

    move/from16 v29, v9

    move-object/from16 v20, v15

    if-ne v8, v0, :cond_3c

    move-object/from16 v9, p0

    move v2, v1

    move/from16 v13, v29

    .line 147
    invoke-direct {v9, v13}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v1

    move v4, v3

    move-object v7, v6

    move-object v6, v12

    move-object/from16 v3, p2

    .line 148
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/play_billing/v1;->e(Lcom/google/android/gms/internal/play_billing/L2;I[BIILcom/google/android/gms/internal/play_billing/h2;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    move-object v6, v7

    move v7, v5

    move v5, v0

    move v15, v2

    move-object v1, v3

    move v2, v4

    goto/16 :goto_28

    :cond_3c
    move-object/from16 v9, p0

    move v7, v5

    move/from16 v13, v29

    move v15, v1

    move-object v1, v2

    move v2, v3

    goto :goto_2c

    :pswitch_12
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v12, v7

    move v13, v9

    move/from16 v1, v20

    move/from16 v7, p4

    move-object v9, v0

    move-object/from16 v20, v15

    move/from16 v15, v29

    const/4 v0, 0x2

    if-ne v8, v0, :cond_4a

    const-wide/32 v24, 0x20000000

    and-long v24, v30, v24

    cmp-long v0, v24, v22

    if-nez v0, :cond_42

    .line 149
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v2, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v2, :cond_41

    if-nez v2, :cond_3d

    .line 150
    invoke-interface {v12, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2e

    .line 151
    :cond_3d
    new-instance v8, Ljava/lang/String;

    .line 152
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v8, v3, v0, v2, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 153
    invoke-interface {v12, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2d
    add-int/2addr v0, v2

    :goto_2e
    if-ge v0, v7, :cond_40

    .line 154
    invoke-static {v3, v0, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    iget v8, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ne v1, v8, :cond_40

    .line 155
    invoke-static {v3, v2, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v2, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v2, :cond_3f

    if-nez v2, :cond_3e

    .line 156
    invoke-interface {v12, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2e

    :cond_3e
    new-instance v8, Ljava/lang/String;

    .line 157
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v8, v3, v0, v2, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 158
    invoke-interface {v12, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2d

    .line 159
    :cond_3f
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 160
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 161
    throw v0

    :cond_40
    move v5, v0

    move/from16 v29, v11

    move v2, v15

    move v15, v1

    move-object v1, v3

    goto/16 :goto_29

    .line 162
    :cond_41
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 163
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 164
    throw v0

    .line 165
    :cond_42
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v8, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v8, :cond_49

    if-nez v8, :cond_43

    .line 166
    invoke-interface {v12, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move/from16 v29, v11

    goto :goto_30

    :cond_43
    add-int v10, v0, v8

    .line 167
    invoke-static {v3, v0, v10}, Lcom/google/android/gms/internal/play_billing/l3;->b([BII)Z

    move-result v22

    if-eqz v22, :cond_48

    move/from16 p3, v10

    .line 168
    new-instance v10, Ljava/lang/String;

    move/from16 v29, v11

    .line 169
    sget-object v11, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v10, v3, v0, v8, v11}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 170
    invoke-interface {v12, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2f
    move/from16 v0, p3

    :goto_30
    if-ge v0, v7, :cond_47

    .line 171
    invoke-static {v3, v0, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v8

    iget v10, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ne v1, v10, :cond_47

    .line 172
    invoke-static {v3, v8, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v8, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v8, :cond_46

    if-nez v8, :cond_44

    .line 173
    invoke-interface {v12, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_44
    add-int v10, v0, v8

    .line 174
    invoke-static {v3, v0, v10}, Lcom/google/android/gms/internal/play_billing/l3;->b([BII)Z

    move-result v11

    if-eqz v11, :cond_45

    .line 175
    new-instance v11, Ljava/lang/String;

    move/from16 p3, v10

    .line 176
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v11, v3, v0, v8, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 177
    invoke-interface {v12, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    .line 178
    :cond_45
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 179
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 180
    throw v0

    .line 181
    :cond_46
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 182
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 183
    throw v0

    :cond_47
    :goto_31
    move v5, v0

    :goto_32
    move-object v11, v6

    move v2, v15

    move v15, v1

    move-object v1, v3

    goto/16 :goto_39

    .line 184
    :cond_48
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 185
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 186
    throw v0

    .line 187
    :cond_49
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 188
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 189
    throw v0

    :cond_4a
    move/from16 v29, v11

    :cond_4b
    :goto_33
    move-object v11, v6

    move v2, v15

    move v15, v1

    move-object v1, v3

    goto/16 :goto_38

    :pswitch_13
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v12, v7

    move v13, v9

    move/from16 v1, v20

    move/from16 v7, p4

    move-object v9, v0

    move-object/from16 v20, v15

    move/from16 v15, v29

    const/4 v0, 0x2

    move/from16 v29, v11

    if-ne v8, v0, :cond_50

    .line 190
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 191
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 192
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v2, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v2, :cond_4f

    .line 193
    array-length v4, v3

    sub-int/2addr v4, v0

    if-gt v2, v4, :cond_4e

    add-int/2addr v2, v0

    if-lt v0, v2, :cond_4d

    if-ne v0, v2, :cond_4c

    goto :goto_31

    .line 194
    :cond_4c
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 195
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 196
    throw v0

    .line 197
    :cond_4d
    invoke-static {v3, v0, v6}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 198
    throw v17

    .line 199
    :cond_4e
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 200
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 201
    throw v0

    .line 202
    :cond_4f
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 203
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 204
    throw v0

    :cond_50
    if-eqz v8, :cond_51

    :goto_34
    goto :goto_33

    .line 205
    :cond_51
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 206
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 207
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    iget-wide v0, v6, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 208
    throw v17

    :pswitch_14
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v12, v7

    move v13, v9

    move/from16 v1, v20

    move/from16 v7, p4

    move-object v9, v0

    move-object/from16 v20, v15

    move/from16 v15, v29

    const/4 v0, 0x2

    move/from16 v29, v11

    if-ne v8, v0, :cond_56

    .line 209
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 210
    move-object v0, v12

    check-cast v0, Lcom/google/android/gms/internal/play_billing/d2;

    .line 211
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    iget v5, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v5, :cond_55

    .line 212
    array-length v4, v3

    sub-int/2addr v4, v2

    if-gt v5, v4, :cond_54

    add-int v4, v2, v5

    .line 213
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/d2;->size()I

    move-result v8

    shr-int/lit8 v5, v5, 0x2

    add-int/2addr v8, v5

    invoke-virtual {v0, v8}, Lcom/google/android/gms/internal/play_billing/d2;->n(I)V

    :goto_35
    if-ge v2, v4, :cond_52

    .line 214
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    move-result v5

    invoke-virtual {v0, v5}, Lcom/google/android/gms/internal/play_billing/d2;->c(I)V

    add-int/lit8 v2, v2, 0x4

    goto :goto_35

    :cond_52
    if-ne v2, v4, :cond_53

    move v5, v2

    goto/16 :goto_32

    .line 215
    :cond_53
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 216
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 217
    throw v0

    .line 218
    :cond_54
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 219
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 220
    throw v0

    .line 221
    :cond_55
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 222
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 223
    throw v0

    :cond_56
    const/4 v2, 0x5

    if-ne v8, v2, :cond_4b

    add-int/lit8 v0, v15, 0x4

    .line 224
    sget v2, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 225
    move-object v2, v12

    check-cast v2, Lcom/google/android/gms/internal/play_billing/d2;

    .line 226
    invoke-static {v3, v15}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    move-result v4

    invoke-virtual {v2, v4}, Lcom/google/android/gms/internal/play_billing/d2;->c(I)V

    :goto_36
    if-ge v0, v7, :cond_47

    .line 227
    invoke-static {v3, v0, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v4

    iget v5, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ne v1, v5, :cond_47

    .line 228
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    move-result v0

    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/play_billing/d2;->c(I)V

    add-int/lit8 v0, v4, 0x4

    goto :goto_36

    :pswitch_15
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v12, v7

    move v13, v9

    move/from16 v1, v20

    move/from16 v7, p4

    move-object v9, v0

    move-object/from16 v20, v15

    move/from16 v15, v29

    const/4 v0, 0x2

    move/from16 v29, v11

    if-ne v8, v0, :cond_59

    .line 229
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 230
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 231
    invoke-static {v3, v15, v6}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v1, v6, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v1, :cond_58

    .line 232
    array-length v2, v3

    sub-int/2addr v2, v0

    if-le v1, v2, :cond_57

    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 233
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 234
    throw v0

    .line 235
    :cond_57
    throw v17

    .line 236
    :cond_58
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 237
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 238
    throw v0

    :cond_59
    const/4 v2, 0x1

    if-eq v8, v2, :cond_5a

    goto/16 :goto_34

    .line 239
    :cond_5a
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 240
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 241
    invoke-static {v3, v15}, Lcom/google/android/gms/internal/play_billing/v1;->p([BI)J

    throw v17

    :pswitch_16
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v12, v7

    move v13, v9

    move/from16 v1, v20

    move/from16 v7, p4

    move-object v9, v0

    move-object/from16 v20, v15

    move/from16 v15, v29

    const/4 v0, 0x2

    move/from16 v29, v11

    if-ne v8, v0, :cond_5b

    .line 242
    invoke-static {v3, v15, v12, v6}, Lcom/google/android/gms/internal/play_billing/v1;->f([BILcom/google/android/gms/internal/play_billing/h2;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    goto/16 :goto_31

    :cond_5b
    if-nez v8, :cond_4b

    move-object v2, v3

    move v4, v7

    move-object v5, v12

    move v3, v15

    .line 243
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/v1;->k(I[BIILcom/google/android/gms/internal/play_billing/h2;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    move v15, v1

    move-object v1, v2

    move v2, v3

    move-object v11, v6

    :goto_37
    move v5, v0

    goto/16 :goto_39

    :pswitch_17
    move/from16 v1, v20

    move-object/from16 v20, v15

    move v15, v1

    move-object/from16 v1, p2

    move-object v12, v7

    move v13, v9

    move/from16 v2, v29

    move-object v9, v0

    move/from16 v29, v11

    const/4 v0, 0x2

    move-object/from16 v11, p6

    if-ne v8, v0, :cond_60

    .line 244
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 245
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 246
    invoke-static {v1, v2, v11}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v3, v11, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v3, :cond_5f

    .line 247
    array-length v4, v1

    sub-int/2addr v4, v0

    if-gt v3, v4, :cond_5e

    add-int/2addr v3, v0

    if-lt v0, v3, :cond_5d

    if-ne v0, v3, :cond_5c

    goto :goto_37

    .line 248
    :cond_5c
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 249
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 250
    throw v0

    .line 251
    :cond_5d
    invoke-static {v1, v0, v11}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    .line 252
    throw v17

    .line 253
    :cond_5e
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 254
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 255
    throw v0

    .line 256
    :cond_5f
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 257
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 258
    throw v0

    :cond_60
    if-eqz v8, :cond_61

    goto/16 :goto_38

    .line 259
    :cond_61
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 260
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 261
    invoke-static {v1, v2, v11}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    iget-wide v0, v11, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 262
    throw v17

    :pswitch_18
    move/from16 v1, v20

    move-object/from16 v20, v15

    move v15, v1

    move-object/from16 v1, p2

    move-object v12, v7

    move v13, v9

    move/from16 v2, v29

    move-object v9, v0

    move/from16 v29, v11

    const/4 v0, 0x2

    move-object/from16 v11, p6

    if-ne v8, v0, :cond_64

    .line 263
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 264
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 265
    invoke-static {v1, v2, v11}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v2, v11, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v2, :cond_63

    .line 266
    array-length v1, v1

    sub-int/2addr v1, v0

    if-le v2, v1, :cond_62

    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 267
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 268
    throw v0

    .line 269
    :cond_62
    throw v17

    .line 270
    :cond_63
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 271
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 272
    throw v0

    :cond_64
    const/4 v5, 0x5

    if-eq v8, v5, :cond_65

    goto :goto_38

    .line 273
    :cond_65
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 274
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 275
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 276
    throw v17

    :pswitch_19
    move/from16 v1, v20

    move-object/from16 v20, v15

    move v15, v1

    move-object/from16 v1, p2

    move-object v12, v7

    move v13, v9

    move/from16 v2, v29

    move-object v9, v0

    move/from16 v29, v11

    const/4 v0, 0x2

    move-object/from16 v11, p6

    if-ne v8, v0, :cond_68

    .line 277
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 278
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 279
    invoke-static {v1, v2, v11}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    iget v2, v11, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v2, :cond_67

    .line 280
    array-length v1, v1

    sub-int/2addr v1, v0

    if-le v2, v1, :cond_66

    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 281
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 282
    throw v0

    .line 283
    :cond_66
    throw v17

    .line 284
    :cond_67
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 285
    invoke-direct {v0, v4}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 286
    throw v0

    :cond_68
    const/4 v5, 0x1

    if-eq v8, v5, :cond_6a

    :goto_38
    move v5, v2

    :goto_39
    if-eq v5, v2, :cond_69

    move/from16 v4, p4

    move-object v3, v1

    move-object v0, v9

    move-object v6, v11

    move v8, v13

    move-object v2, v14

    move/from16 v9, v19

    move-object/from16 v1, v20

    move/from16 v14, v21

    move/from16 v7, v29

    goto/16 :goto_9

    :cond_69
    move/from16 v10, p5

    move-object v3, v1

    move-object v4, v11

    move v8, v13

    move/from16 v9, v19

    move-object/from16 v11, v20

    move/from16 v13, v29

    goto/16 :goto_49

    .line 287
    :cond_6a
    sget v0, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 288
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 289
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/v1;->p([BI)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 290
    throw v17

    :cond_6b
    move/from16 v1, v20

    move-object/from16 v20, v15

    move v15, v1

    move-object/from16 v1, p2

    move-object/from16 v26, v13

    move v13, v9

    move-object v9, v0

    move/from16 v0, v29

    move/from16 v29, v11

    move-object/from16 v11, p6

    const/16 v4, 0x32

    if-ne v3, v4, :cond_77

    const/4 v4, 0x2

    if-ne v8, v4, :cond_76

    .line 291
    invoke-direct {v9, v13}, Lcom/google/android/gms/internal/play_billing/D2;->L(I)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v8, v20

    .line 292
    invoke-virtual {v8, v14, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    .line 293
    move-object v4, v3

    check-cast v4, Lcom/google/android/gms/internal/play_billing/v2;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/v2;->h()Z

    move-result v4

    if-nez v4, :cond_6c

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/v2;->c()Lcom/google/android/gms/internal/play_billing/v2;

    move-result-object v4

    .line 294
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/v2;->d()Lcom/google/android/gms/internal/play_billing/v2;

    move-result-object v4

    .line 295
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/play_billing/w2;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    invoke-virtual {v8, v14, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object v3, v4

    .line 297
    :cond_6c
    check-cast v2, Lcom/google/android/gms/internal/play_billing/u2;

    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/u2;->c()Lcom/google/android/gms/internal/play_billing/t2;

    move-result-object v7

    .line 298
    move-object v12, v3

    check-cast v12, Lcom/google/android/gms/internal/play_billing/v2;

    .line 299
    invoke-static {v1, v0, v11}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    iget v3, v11, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-ltz v3, :cond_75

    sub-int v4, p4, v2

    if-gt v3, v4, :cond_75

    add-int v10, v2, v3

    .line 300
    iget-object v3, v7, Lcom/google/android/gms/internal/play_billing/t2;->b:Ljava/lang/Object;

    iget-object v4, v7, Lcom/google/android/gms/internal/play_billing/t2;->d:Ljava/lang/Object;

    move-object v5, v4

    :goto_3a
    if-ge v2, v10, :cond_72

    add-int/lit8 v6, v2, 0x1

    .line 301
    aget-byte v2, v1, v2

    if-gez v2, :cond_6d

    .line 302
    invoke-static {v2, v1, v6, v11}, Lcom/google/android/gms/internal/play_billing/v1;->j(I[BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v6

    iget v2, v11, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    :cond_6d
    ushr-int/lit8 v1, v2, 0x3

    move-object/from16 p3, v3

    and-int/lit8 v3, v2, 0x7

    move-object/from16 v20, v4

    const/4 v4, 0x1

    if-eq v1, v4, :cond_70

    const/4 v4, 0x2

    if-eq v1, v4, :cond_6e

    move-object/from16 v1, p2

    move/from16 v4, p4

    move-object v3, v11

    move-object/from16 v11, p3

    goto/16 :goto_3c

    .line 303
    :cond_6e
    iget-object v4, v7, Lcom/google/android/gms/internal/play_billing/t2;->c:Lcom/google/android/gms/internal/play_billing/p3;

    .line 304
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/p3;->c()I

    move-result v1

    if-ne v3, v1, :cond_6f

    .line 305
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    move-object/from16 v1, p2

    move/from16 v3, p4

    move v2, v6

    move-object v6, v11

    move-object/from16 v11, p3

    .line 306
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/D2;->x([BIILcom/google/android/gms/internal/play_billing/p3;Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    iget-object v5, v6, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    move-object v3, v11

    move-object/from16 v4, v20

    move-object v11, v6

    goto :goto_3a

    :cond_6f
    move v1, v6

    move-object v6, v11

    move-object/from16 v11, p3

    move/from16 v4, p4

    move-object v3, v6

    move v6, v1

    move-object/from16 v1, p2

    goto :goto_3c

    :cond_70
    move v1, v6

    move-object v6, v11

    move-object/from16 v11, p3

    iget-object v4, v7, Lcom/google/android/gms/internal/play_billing/t2;->a:Lcom/google/android/gms/internal/play_billing/p3;

    move/from16 p3, v1

    .line 307
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/p3;->c()I

    move-result v1

    if-ne v3, v1, :cond_71

    move-object v1, v5

    const/4 v5, 0x0

    move/from16 v2, p3

    move/from16 v3, p4

    move-object v11, v1

    move-object/from16 v1, p2

    .line 308
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/D2;->x([BIILcom/google/android/gms/internal/play_billing/p3;Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    move v4, v3

    move-object v3, v6

    iget-object v5, v3, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    move-object v4, v11

    move-object v11, v3

    move-object v3, v5

    move-object v5, v4

    :goto_3b
    move-object/from16 v4, v20

    goto :goto_3a

    :cond_71
    move-object/from16 v1, p2

    move/from16 v4, p4

    move-object v3, v6

    move/from16 v6, p3

    .line 309
    :goto_3c
    invoke-static {v2, v1, v6, v4, v3}, Lcom/google/android/gms/internal/play_billing/v1;->o(I[BIILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    move-object v4, v11

    move-object v11, v3

    move-object v3, v4

    goto :goto_3b

    :cond_72
    move-object v4, v11

    move-object v11, v3

    move-object v3, v4

    move/from16 v4, p4

    if-ne v2, v10, :cond_74

    .line 310
    invoke-interface {v12, v11, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eq v10, v0, :cond_73

    move-object v6, v3

    move-object v0, v9

    move v5, v10

    move-object v2, v14

    move/from16 v9, v19

    move/from16 v14, v21

    move/from16 v7, v29

    const/4 v11, 0x0

    const v16, 0xfffff

    move-object v3, v1

    move-object v1, v8

    move v8, v13

    goto/16 :goto_1

    :cond_73
    move-object v4, v3

    move-object v11, v8

    move v5, v10

    :goto_3d
    move v8, v13

    move/from16 v9, v19

    move/from16 v13, v29

    move/from16 v10, p5

    move-object v3, v1

    goto/16 :goto_49

    .line 311
    :cond_74
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    move-object/from16 v10, v26

    .line 312
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 313
    throw v0

    .line 314
    :cond_75
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 315
    invoke-direct {v0, v10}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 316
    throw v0

    :cond_76
    move-object v3, v11

    move-object/from16 v8, v20

    move-object/from16 v10, v26

    goto/16 :goto_1a

    :goto_3e
    move v5, v0

    move-object v4, v3

    move-object v11, v8

    move-object/from16 v26, v10

    goto :goto_3d

    :cond_77
    move/from16 v4, p4

    move-object/from16 v11, v20

    move-object/from16 v10, v26

    add-int/lit8 v20, v13, 0x2

    .line 317
    aget v20, v27, v20

    move/from16 v26, v0

    const v16, 0xfffff

    and-int v0, v20, v16

    int-to-long v0, v0

    packed-switch v3, :pswitch_data_2

    :cond_78
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    move-object/from16 v26, v10

    goto/16 :goto_47

    :pswitch_1a
    const/4 v3, 0x3

    if-ne v8, v3, :cond_78

    and-int/lit8 v0, v15, -0x8

    or-int/lit8 v6, v0, 0x4

    move/from16 v12, v29

    .line 318
    invoke-direct {v9, v14, v12, v13}, Lcom/google/android/gms/internal/play_billing/D2;->N(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v1

    .line 319
    invoke-direct {v9, v13}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v2

    move-object/from16 v3, p2

    move-object/from16 v7, p6

    move v5, v4

    move/from16 v4, v26

    .line 320
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/play_billing/v1;->m(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;[BIIILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    move-object v2, v3

    move-object v3, v7

    .line 321
    invoke-direct {v9, v14, v12, v13, v1}, Lcom/google/android/gms/internal/play_billing/D2;->o(Ljava/lang/Object;IILjava/lang/Object;)V

    move v5, v0

    :goto_3f
    move-object/from16 v26, v10

    move/from16 v30, v13

    move v13, v12

    move v12, v4

    move-object v4, v3

    move-object v3, v2

    goto/16 :goto_48

    :pswitch_1b
    move-object/from16 v2, p2

    move-object/from16 v3, p6

    move/from16 v4, v26

    move/from16 v12, v29

    if-nez v8, :cond_79

    .line 322
    invoke-static {v2, v4, v3}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v5

    iget-wide v8, v3, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 323
    invoke-static {v8, v9}, Lcom/google/android/gms/internal/play_billing/J1;->b(J)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v11, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 324
    invoke-virtual {v11, v14, v0, v1, v12}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_3f

    :cond_79
    :goto_40
    move-object/from16 v26, v10

    move/from16 v30, v13

    move v13, v12

    move v12, v4

    move-object v4, v3

    move-object v3, v2

    goto/16 :goto_47

    :pswitch_1c
    move-object/from16 v2, p2

    move-object/from16 v3, p6

    move/from16 v4, v26

    move/from16 v12, v29

    if-nez v8, :cond_79

    .line 325
    invoke-static {v2, v4, v3}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v5

    iget v8, v3, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 326
    invoke-static {v8}, Lcom/google/android/gms/internal/play_billing/J1;->a(I)I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v11, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 327
    invoke-virtual {v11, v14, v0, v1, v12}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_3f

    :pswitch_1d
    move-object/from16 v2, p2

    move-object/from16 v3, p6

    move/from16 v4, v26

    move/from16 v12, v29

    if-nez v8, :cond_7c

    .line 328
    invoke-static {v2, v4, v3}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v5

    iget v8, v3, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    move-object/from16 v9, p0

    move/from16 p3, v5

    .line 329
    invoke-direct {v9, v13}, Lcom/google/android/gms/internal/play_billing/D2;->I(I)Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v5

    if-eqz v5, :cond_7b

    invoke-interface {v5, v8}, Lcom/google/android/gms/internal/play_billing/f2;->y(I)Z

    move-result v5

    if-eqz v5, :cond_7a

    goto :goto_41

    .line 330
    :cond_7a
    invoke-static {v14}, Lcom/google/android/gms/internal/play_billing/D2;->A(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/a3;

    move-result-object v0

    int-to-long v5, v8

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v15, v1}, Lcom/google/android/gms/internal/play_billing/a3;->j(ILjava/lang/Object;)V

    goto :goto_42

    .line 331
    :cond_7b
    :goto_41
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 332
    invoke-virtual {v11, v14, v0, v1, v12}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_42
    move/from16 v5, p3

    goto/16 :goto_3f

    :cond_7c
    move-object/from16 v9, p0

    goto :goto_40

    :pswitch_1e
    move-object/from16 v2, p2

    move-object/from16 v3, p6

    move/from16 v4, v26

    move/from16 v12, v29

    const/4 v5, 0x2

    if-ne v8, v5, :cond_79

    .line 333
    invoke-static {v2, v4, v3}, Lcom/google/android/gms/internal/play_billing/v1;->a([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v5

    iget-object v8, v3, Lcom/google/android/gms/internal/play_billing/u1;->c:Ljava/lang/Object;

    .line 334
    invoke-virtual {v11, v14, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 335
    invoke-virtual {v11, v14, v0, v1, v12}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_3f

    :pswitch_1f
    move-object/from16 v2, p2

    move-object/from16 v3, p6

    move/from16 v4, v26

    move/from16 v12, v29

    const/4 v5, 0x2

    if-ne v8, v5, :cond_7d

    .line 336
    invoke-direct {v9, v14, v12, v13}, Lcom/google/android/gms/internal/play_billing/D2;->N(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v1

    .line 337
    invoke-direct {v9, v13}, Lcom/google/android/gms/internal/play_billing/D2;->J(I)Lcom/google/android/gms/internal/play_billing/L2;

    move-result-object v2

    move/from16 v5, p4

    move-object v6, v3

    move-object/from16 v3, p2

    .line 338
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/v1;->n(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/L2;[BIILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v0

    move/from16 v29, v4

    move-object v4, v6

    .line 339
    invoke-direct {v9, v14, v12, v13, v1}, Lcom/google/android/gms/internal/play_billing/D2;->o(Ljava/lang/Object;IILjava/lang/Object;)V

    move v5, v0

    move-object/from16 v26, v10

    move/from16 v30, v13

    move v13, v12

    move/from16 v12, v29

    goto/16 :goto_48

    :cond_7d
    move/from16 v29, v4

    move-object v4, v3

    move-object v3, v2

    move-object/from16 v26, v10

    move/from16 v30, v13

    move v13, v12

    move/from16 v12, v29

    goto/16 :goto_47

    :pswitch_20
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 p3, v12

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    move-object/from16 v26, v10

    const/4 v10, 0x2

    if-ne v8, v10, :cond_82

    .line 340
    invoke-static {v3, v12, v4}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v8

    iget v10, v4, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    if-nez v10, :cond_7e

    .line 341
    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_44

    :cond_7e
    and-int v5, p3, v24

    move/from16 p3, v5

    add-int v5, v8, v10

    if-eqz p3, :cond_80

    .line 342
    invoke-static {v3, v8, v5}, Lcom/google/android/gms/internal/play_billing/l3;->b([BII)Z

    move-result v20

    if-eqz v20, :cond_7f

    goto :goto_43

    :cond_7f
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 343
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 344
    throw v0

    :cond_80
    :goto_43
    new-instance v2, Ljava/lang/String;

    move/from16 p3, v5

    .line 345
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v2, v3, v8, v10, v5}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 346
    invoke-virtual {v11, v14, v6, v7, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move/from16 v8, p3

    .line 347
    :goto_44
    invoke-virtual {v11, v14, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move v5, v8

    goto/16 :goto_48

    :pswitch_21
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    move-object/from16 v26, v10

    if-nez v8, :cond_82

    .line 348
    invoke-static {v3, v12, v4}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    iget-wide v8, v4, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    cmp-long v5, v8, v22

    if-eqz v5, :cond_81

    const/16 v28, 0x1

    goto :goto_45

    :cond_81
    const/16 v28, 0x0

    .line 349
    :goto_45
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 350
    invoke-virtual {v11, v14, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_46
    move v5, v2

    goto/16 :goto_48

    :pswitch_22
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    const/4 v2, 0x5

    move-object/from16 v26, v10

    if-ne v8, v2, :cond_82

    add-int/lit8 v2, v12, 0x4

    .line 351
    invoke-static {v3, v12}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 352
    invoke-virtual {v11, v14, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_46

    :pswitch_23
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    const/4 v2, 0x1

    move-object/from16 v26, v10

    if-ne v8, v2, :cond_82

    add-int/lit8 v2, v12, 0x8

    .line 353
    invoke-static {v3, v12}, Lcom/google/android/gms/internal/play_billing/v1;->p([BI)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 354
    invoke-virtual {v11, v14, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_46

    :pswitch_24
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    move-object/from16 v26, v10

    if-nez v8, :cond_82

    .line 355
    invoke-static {v3, v12, v4}, Lcom/google/android/gms/internal/play_billing/v1;->i([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    iget v5, v4, Lcom/google/android/gms/internal/play_billing/u1;->a:I

    .line 356
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 357
    invoke-virtual {v11, v14, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_46

    :pswitch_25
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    move-object/from16 v26, v10

    if-nez v8, :cond_82

    .line 358
    invoke-static {v3, v12, v4}, Lcom/google/android/gms/internal/play_billing/v1;->l([BILcom/google/android/gms/internal/play_billing/u1;)I

    move-result v2

    iget-wide v8, v4, Lcom/google/android/gms/internal/play_billing/u1;->b:J

    .line 359
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 360
    invoke-virtual {v11, v14, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_46

    :pswitch_26
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    const/4 v2, 0x5

    move-object/from16 v26, v10

    if-ne v8, v2, :cond_82

    add-int/lit8 v2, v12, 0x4

    .line 361
    invoke-static {v3, v12}, Lcom/google/android/gms/internal/play_billing/v1;->b([BI)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    .line 362
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 363
    invoke-virtual {v11, v14, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_46

    :pswitch_27
    move-object/from16 v3, p2

    move-object/from16 v4, p6

    move/from16 v30, v13

    move/from16 v12, v26

    move/from16 v13, v29

    const/4 v2, 0x1

    move-object/from16 v26, v10

    if-ne v8, v2, :cond_82

    add-int/lit8 v2, v12, 0x8

    .line 364
    invoke-static {v3, v12}, Lcom/google/android/gms/internal/play_billing/v1;->p([BI)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v8

    .line 365
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    invoke-virtual {v11, v14, v6, v7, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 366
    invoke-virtual {v11, v14, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_46

    :cond_82
    :goto_47
    move v5, v12

    :goto_48
    if-eq v5, v12, :cond_83

    move-object/from16 v0, p0

    move-object v6, v4

    move-object v1, v11

    move v7, v13

    move-object v2, v14

    move/from16 v9, v19

    move/from16 v14, v21

    move/from16 v8, v30

    goto/16 :goto_7

    :cond_83
    move/from16 v10, p5

    move/from16 v9, v19

    move/from16 v8, v30

    :goto_49
    if-ne v15, v10, :cond_84

    if-eqz v10, :cond_84

    move-object/from16 v0, p0

    move/from16 v7, p4

    move-object v1, v11

    :goto_4a
    move v6, v5

    move/from16 v2, v21

    const v3, 0xfffff

    goto/16 :goto_4d

    :cond_84
    move-object/from16 v0, p0

    .line 367
    iget-boolean v1, v0, Lcom/google/android/gms/internal/play_billing/D2;->f:Z

    if-eqz v1, :cond_85

    iget-object v1, v4, Lcom/google/android/gms/internal/play_billing/u1;->d:Lcom/google/android/gms/internal/play_billing/S1;

    .line 368
    sget-object v2, Lcom/google/android/gms/internal/play_billing/S1;->b:Lcom/google/android/gms/internal/play_billing/S1;

    .line 369
    sget v2, Lcom/google/android/gms/internal/play_billing/t1;->a:I

    sget-object v2, Lcom/google/android/gms/internal/play_billing/S1;->b:Lcom/google/android/gms/internal/play_billing/S1;

    if-eq v1, v2, :cond_85

    iget-object v2, v0, Lcom/google/android/gms/internal/play_billing/D2;->e:Lcom/google/android/gms/internal/play_billing/A2;

    .line 370
    sget v6, Lcom/google/android/gms/internal/play_billing/v1;->b:I

    .line 371
    invoke-virtual {v1, v2, v13}, Lcom/google/android/gms/internal/play_billing/S1;->a(Lcom/google/android/gms/internal/play_billing/A2;I)Lcom/google/android/gms/internal/play_billing/b2;

    move v3, v5

    .line 372
    invoke-static {v14}, Lcom/google/android/gms/internal/play_billing/D2;->A(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/a3;

    move-result-object v5

    move-object/from16 v2, p2

    move-object v6, v4

    move v1, v15

    move/from16 v4, p4

    .line 373
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/v1;->h(I[BIILcom/google/android/gms/internal/play_billing/a3;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v3

    move/from16 v7, p4

    :goto_4b
    move v5, v3

    goto :goto_4c

    :cond_85
    move v3, v5

    move v1, v15

    .line 374
    invoke-static {v14}, Lcom/google/android/gms/internal/play_billing/D2;->A(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/a3;

    move-result-object v5

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    .line 375
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/v1;->h(I[BIILcom/google/android/gms/internal/play_billing/a3;Lcom/google/android/gms/internal/play_billing/u1;)I

    move-result v3

    move v7, v4

    goto :goto_4b

    :goto_4c
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move v15, v1

    move v4, v7

    move-object v1, v11

    move v7, v13

    move-object v2, v14

    move/from16 v14, v21

    goto/16 :goto_9

    :cond_86
    move/from16 v10, p5

    move v7, v4

    move/from16 v19, v9

    move-object/from16 v26, v13

    move/from16 v21, v14

    move-object v14, v2

    goto :goto_4a

    :goto_4d
    if-eq v9, v3, :cond_87

    int-to-long v3, v9

    .line 376
    invoke-virtual {v1, v14, v3, v4, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_87
    iget v1, v0, Lcom/google/android/gms/internal/play_billing/D2;->h:I

    move v8, v1

    move-object/from16 v3, v17

    :goto_4e
    iget v1, v0, Lcom/google/android/gms/internal/play_billing/D2;->i:I

    if-ge v8, v1, :cond_88

    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/D2;->g:[I

    iget-object v4, v0, Lcom/google/android/gms/internal/play_billing/D2;->j:Lcom/google/android/gms/internal/play_billing/Z2;

    .line 377
    aget v2, v1, v8

    move-object/from16 v5, p1

    move-object v1, v14

    .line 378
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/D2;->K(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/Z2;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/google/android/gms/internal/play_billing/a3;

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    goto :goto_4e

    :cond_88
    if-eqz v3, :cond_89

    .line 379
    move-object/from16 v0, p1

    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    iput-object v3, v0, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    :cond_89
    if-nez v10, :cond_8b

    if-ne v6, v7, :cond_8a

    goto :goto_4f

    :cond_8a
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    move-object/from16 v1, v26

    .line 380
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 381
    throw v0

    :cond_8b
    move-object/from16 v1, v26

    if-gt v6, v7, :cond_8c

    if-ne v15, v10, :cond_8c

    :goto_4f
    return v6

    :cond_8c
    new-instance v0, Lcom/google/android/gms/internal/play_billing/m2;

    .line 382
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/play_billing/m2;-><init>(Ljava/lang/String;)V

    .line 383
    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_2
        :pswitch_7
        :pswitch_8
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x12
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_16
        :pswitch_f
        :pswitch_14
        :pswitch_15
        :pswitch_e
        :pswitch_d
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_16
        :pswitch_f
        :pswitch_14
        :pswitch_15
        :pswitch_e
        :pswitch_d
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x33
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_24
        :pswitch_1d
        :pswitch_22
        :pswitch_23
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
    .end packed-switch
.end method
