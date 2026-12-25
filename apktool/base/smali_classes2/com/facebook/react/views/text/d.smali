.class public abstract Lcom/facebook/react/views/text/d;
.super Lcom/facebook/react/uimanager/y;
.source "SourceFile"


# instance fields
.field protected A:Lcom/facebook/react/views/text/o;

.field protected B:Lcom/facebook/react/views/text/s;

.field protected C:Z

.field protected D:I

.field protected E:Z

.field protected F:I

.field protected G:Lcom/facebook/react/uimanager/L$d;

.field protected H:Lcom/facebook/react/uimanager/L$e;

.field protected I:I

.field protected J:I

.field protected K:I

.field protected L:I

.field protected M:I

.field protected N:F

.field protected O:F

.field protected P:F

.field protected Q:I

.field protected R:Z

.field protected S:Z

.field protected T:Z

.field protected U:Z

.field protected V:F

.field protected W:I

.field protected X:I

.field protected Y:Ljava/lang/String;

.field protected Z:Ljava/lang/String;

.field protected a0:Z

.field protected b0:Ljava/util/Map;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/facebook/react/views/text/d;-><init>(Lcom/facebook/react/views/text/o;)V

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/views/text/o;)V
    .locals 6

    .line 2
    invoke-direct {p0}, Lcom/facebook/react/uimanager/y;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->C:Z

    .line 4
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->E:Z

    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lcom/facebook/react/views/text/d;->G:Lcom/facebook/react/uimanager/L$d;

    .line 6
    iput-object v1, p0, Lcom/facebook/react/views/text/d;->H:Lcom/facebook/react/uimanager/L$e;

    const/4 v2, -0x1

    .line 7
    iput v2, p0, Lcom/facebook/react/views/text/d;->I:I

    .line 8
    iput v0, p0, Lcom/facebook/react/views/text/d;->J:I

    const/4 v3, 0x1

    .line 9
    iput v3, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 10
    iput v0, p0, Lcom/facebook/react/views/text/d;->L:I

    .line 11
    iput v0, p0, Lcom/facebook/react/views/text/d;->M:I

    const/4 v4, 0x0

    .line 12
    iput v4, p0, Lcom/facebook/react/views/text/d;->N:F

    .line 13
    iput v4, p0, Lcom/facebook/react/views/text/d;->O:F

    .line 14
    iput v4, p0, Lcom/facebook/react/views/text/d;->P:F

    const/high16 v5, 0x55000000

    .line 15
    iput v5, p0, Lcom/facebook/react/views/text/d;->Q:I

    .line 16
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->R:Z

    .line 17
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->S:Z

    .line 18
    iput-boolean v3, p0, Lcom/facebook/react/views/text/d;->T:Z

    .line 19
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->U:Z

    .line 20
    iput v4, p0, Lcom/facebook/react/views/text/d;->V:F

    .line 21
    iput v2, p0, Lcom/facebook/react/views/text/d;->W:I

    .line 22
    iput v2, p0, Lcom/facebook/react/views/text/d;->X:I

    .line 23
    iput-object v1, p0, Lcom/facebook/react/views/text/d;->Y:Ljava/lang/String;

    .line 24
    iput-object v1, p0, Lcom/facebook/react/views/text/d;->Z:Ljava/lang/String;

    .line 25
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->a0:Z

    .line 26
    new-instance v0, Lcom/facebook/react/views/text/s;

    invoke-direct {v0}, Lcom/facebook/react/views/text/s;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 27
    iput-object p1, p0, Lcom/facebook/react/views/text/d;->A:Lcom/facebook/react/views/text/o;

    return-void
.end method

.method private static w1(Lcom/facebook/react/views/text/d;Landroid/text/SpannableStringBuilder;Ljava/util/List;Lcom/facebook/react/views/text/s;ZLjava/util/Map;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v8, p3

    .line 6
    .line 7
    move/from16 v9, p6

    .line 8
    .line 9
    if-eqz v8, :cond_0

    .line 10
    .line 11
    iget-object v1, v0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 12
    .line 13
    invoke-virtual {v8, v1}, Lcom/facebook/react/views/text/s;->a(Lcom/facebook/react/views/text/s;)Lcom/facebook/react/views/text/s;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :goto_0
    move-object v4, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object v1, v0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :goto_1
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/Y;->c()I

    .line 23
    .line 24
    .line 25
    move-result v10

    .line 26
    const/4 v1, 0x0

    .line 27
    move v11, v1

    .line 28
    :goto_2
    if-ge v11, v10, :cond_8

    .line 29
    .line 30
    invoke-virtual {v0, v11}, Lcom/facebook/react/uimanager/Y;->h0(I)Lcom/facebook/react/uimanager/Y;

    .line 31
    .line 32
    .line 33
    move-result-object v12

    .line 34
    instance-of v1, v12, Lcom/facebook/react/views/text/e;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    move-object v1, v12

    .line 39
    check-cast v1, Lcom/facebook/react/views/text/e;

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/facebook/react/views/text/e;->v1()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    iget-object v3, v4, Lcom/facebook/react/views/text/s;->f:Lcom/facebook/react/views/text/u;

    .line 48
    .line 49
    invoke-static {v1, v3}, Lcom/facebook/react/views/text/u;->f(Ljava/lang/String;Lcom/facebook/react/views/text/u;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v2, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 54
    .line 55
    .line 56
    :cond_1
    move-object/from16 v3, p2

    .line 57
    .line 58
    goto/16 :goto_5

    .line 59
    .line 60
    :cond_2
    instance-of v1, v12, Lcom/facebook/react/views/text/d;

    .line 61
    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    move-object v1, v12

    .line 65
    check-cast v1, Lcom/facebook/react/views/text/d;

    .line 66
    .line 67
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    move-object/from16 v3, p2

    .line 72
    .line 73
    move/from16 v5, p4

    .line 74
    .line 75
    move-object/from16 v6, p5

    .line 76
    .line 77
    invoke-static/range {v1 .. v7}, Lcom/facebook/react/views/text/d;->w1(Lcom/facebook/react/views/text/d;Landroid/text/SpannableStringBuilder;Ljava/util/List;Lcom/facebook/react/views/text/s;ZLjava/util/Map;I)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :cond_3
    move-object/from16 v3, p2

    .line 83
    .line 84
    instance-of v1, v12, Lz6/a;

    .line 85
    .line 86
    const-string v5, "0"

    .line 87
    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 91
    .line 92
    .line 93
    new-instance v1, LA6/n;

    .line 94
    .line 95
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    add-int/lit8 v5, v5, -0x1

    .line 100
    .line 101
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    move-object v7, v12

    .line 106
    check-cast v7, Lz6/a;

    .line 107
    .line 108
    invoke-virtual {v7}, Lz6/a;->w1()LA6/p;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    invoke-direct {v1, v5, v6, v7}, LA6/n;-><init>(IILA6/i;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_4
    if-eqz p4, :cond_7

    .line 120
    .line 121
    invoke-interface {v12}, Lcom/facebook/react/uimanager/X;->N()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    invoke-interface {v12}, Lcom/facebook/react/uimanager/X;->s()Lcom/facebook/yoga/YogaValue;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-interface {v12}, Lcom/facebook/react/uimanager/X;->L()Lcom/facebook/yoga/YogaValue;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    iget-object v13, v6, Lcom/facebook/yoga/YogaValue;->b:Lcom/facebook/yoga/w;

    .line 134
    .line 135
    sget-object v14, Lcom/facebook/yoga/w;->s:Lcom/facebook/yoga/w;

    .line 136
    .line 137
    if-ne v13, v14, :cond_6

    .line 138
    .line 139
    iget-object v13, v7, Lcom/facebook/yoga/YogaValue;->b:Lcom/facebook/yoga/w;

    .line 140
    .line 141
    if-eq v13, v14, :cond_5

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_5
    iget v6, v6, Lcom/facebook/yoga/YogaValue;->a:F

    .line 145
    .line 146
    iget v7, v7, Lcom/facebook/yoga/YogaValue;->a:F

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_6
    :goto_3
    invoke-interface {v12}, Lcom/facebook/react/uimanager/X;->P()V

    .line 150
    .line 151
    .line 152
    invoke-interface {v12}, Lcom/facebook/react/uimanager/X;->e0()F

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    invoke-interface {v12}, Lcom/facebook/react/uimanager/X;->h()F

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    :goto_4
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 161
    .line 162
    .line 163
    new-instance v5, LA6/n;

    .line 164
    .line 165
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 166
    .line 167
    .line 168
    move-result v13

    .line 169
    add-int/lit8 v13, v13, -0x1

    .line 170
    .line 171
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 172
    .line 173
    .line 174
    move-result v14

    .line 175
    new-instance v15, LA6/q;

    .line 176
    .line 177
    float-to-int v6, v6

    .line 178
    float-to-int v7, v7

    .line 179
    invoke-direct {v15, v1, v6, v7}, LA6/q;-><init>(III)V

    .line 180
    .line 181
    .line 182
    invoke-direct {v5, v13, v14, v15}, LA6/n;-><init>(IILA6/i;)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    invoke-static/range {p5 .. p5}, LA5/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    check-cast v5, Ljava/util/Map;

    .line 193
    .line 194
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-interface {v5, v1, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    :goto_5
    invoke-interface {v12}, Lcom/facebook/react/uimanager/X;->d()V

    .line 202
    .line 203
    .line 204
    add-int/lit8 v11, v11, 0x1

    .line 205
    .line 206
    goto/16 :goto_2

    .line 207
    .line 208
    :cond_7
    new-instance v0, Lcom/facebook/react/uimanager/u;

    .line 209
    .line 210
    new-instance v1, Ljava/lang/StringBuilder;

    .line 211
    .line 212
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 213
    .line 214
    .line 215
    const-string v2, "Unexpected view type nested under a <Text> or <TextInput> node: "

    .line 216
    .line 217
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/u;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    throw v0

    .line 235
    :cond_8
    move-object/from16 v3, p2

    .line 236
    .line 237
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-lt v1, v9, :cond_19

    .line 242
    .line 243
    iget-boolean v2, v0, Lcom/facebook/react/views/text/d;->C:Z

    .line 244
    .line 245
    if-eqz v2, :cond_9

    .line 246
    .line 247
    new-instance v2, LA6/n;

    .line 248
    .line 249
    new-instance v5, LA6/g;

    .line 250
    .line 251
    iget v6, v0, Lcom/facebook/react/views/text/d;->D:I

    .line 252
    .line 253
    invoke-direct {v5, v6}, LA6/g;-><init>(I)V

    .line 254
    .line 255
    .line 256
    invoke-direct {v2, v9, v1, v5}, LA6/n;-><init>(IILA6/i;)V

    .line 257
    .line 258
    .line 259
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    :cond_9
    iget-boolean v2, v0, Lcom/facebook/react/views/text/d;->E:Z

    .line 263
    .line 264
    if-eqz v2, :cond_a

    .line 265
    .line 266
    new-instance v2, LA6/n;

    .line 267
    .line 268
    new-instance v5, LA6/e;

    .line 269
    .line 270
    iget v6, v0, Lcom/facebook/react/views/text/d;->F:I

    .line 271
    .line 272
    invoke-direct {v5, v6}, LA6/e;-><init>(I)V

    .line 273
    .line 274
    .line 275
    invoke-direct {v2, v9, v1, v5}, LA6/n;-><init>(IILA6/i;)V

    .line 276
    .line 277
    .line 278
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    :cond_a
    iget-object v2, v0, Lcom/facebook/react/views/text/d;->H:Lcom/facebook/react/uimanager/L$e;

    .line 282
    .line 283
    if-eqz v2, :cond_b

    .line 284
    .line 285
    sget-object v5, Lcom/facebook/react/uimanager/L$e;->N:Lcom/facebook/react/uimanager/L$e;

    .line 286
    .line 287
    if-ne v2, v5, :cond_c

    .line 288
    .line 289
    goto :goto_6

    .line 290
    :cond_b
    iget-object v2, v0, Lcom/facebook/react/views/text/d;->G:Lcom/facebook/react/uimanager/L$d;

    .line 291
    .line 292
    sget-object v5, Lcom/facebook/react/uimanager/L$d;->u:Lcom/facebook/react/uimanager/L$d;

    .line 293
    .line 294
    if-ne v2, v5, :cond_c

    .line 295
    .line 296
    :goto_6
    new-instance v2, LA6/n;

    .line 297
    .line 298
    new-instance v5, LA6/f;

    .line 299
    .line 300
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/Y;->N()I

    .line 301
    .line 302
    .line 303
    move-result v6

    .line 304
    invoke-direct {v5, v6}, LA6/f;-><init>(I)V

    .line 305
    .line 306
    .line 307
    invoke-direct {v2, v9, v1, v5}, LA6/n;-><init>(IILA6/i;)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    :cond_c
    invoke-virtual {v4}, Lcom/facebook/react/views/text/s;->d()F

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 318
    .line 319
    .line 320
    move-result v5

    .line 321
    if-nez v5, :cond_e

    .line 322
    .line 323
    if-eqz v8, :cond_d

    .line 324
    .line 325
    invoke-virtual {v8}, Lcom/facebook/react/views/text/s;->d()F

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    cmpl-float v5, v5, v2

    .line 330
    .line 331
    if-eqz v5, :cond_e

    .line 332
    .line 333
    :cond_d
    new-instance v5, LA6/n;

    .line 334
    .line 335
    new-instance v6, LA6/a;

    .line 336
    .line 337
    invoke-direct {v6, v2}, LA6/a;-><init>(F)V

    .line 338
    .line 339
    .line 340
    invoke-direct {v5, v9, v1, v6}, LA6/n;-><init>(IILA6/i;)V

    .line 341
    .line 342
    .line 343
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    :cond_e
    invoke-virtual {v4}, Lcom/facebook/react/views/text/s;->c()I

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v8, :cond_f

    .line 351
    .line 352
    invoke-virtual {v8}, Lcom/facebook/react/views/text/s;->c()I

    .line 353
    .line 354
    .line 355
    move-result v5

    .line 356
    if-eq v5, v2, :cond_10

    .line 357
    .line 358
    :cond_f
    new-instance v5, LA6/n;

    .line 359
    .line 360
    new-instance v6, LA6/d;

    .line 361
    .line 362
    invoke-direct {v6, v2}, LA6/d;-><init>(I)V

    .line 363
    .line 364
    .line 365
    invoke-direct {v5, v9, v1, v6}, LA6/n;-><init>(IILA6/i;)V

    .line 366
    .line 367
    .line 368
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    :cond_10
    iget v2, v0, Lcom/facebook/react/views/text/d;->W:I

    .line 372
    .line 373
    const/4 v5, -0x1

    .line 374
    if-ne v2, v5, :cond_11

    .line 375
    .line 376
    iget v2, v0, Lcom/facebook/react/views/text/d;->X:I

    .line 377
    .line 378
    if-ne v2, v5, :cond_11

    .line 379
    .line 380
    iget-object v2, v0, Lcom/facebook/react/views/text/d;->Y:Ljava/lang/String;

    .line 381
    .line 382
    if-eqz v2, :cond_12

    .line 383
    .line 384
    :cond_11
    new-instance v2, LA6/n;

    .line 385
    .line 386
    new-instance v10, LA6/c;

    .line 387
    .line 388
    iget v11, v0, Lcom/facebook/react/views/text/d;->W:I

    .line 389
    .line 390
    iget v12, v0, Lcom/facebook/react/views/text/d;->X:I

    .line 391
    .line 392
    iget-object v13, v0, Lcom/facebook/react/views/text/d;->Z:Ljava/lang/String;

    .line 393
    .line 394
    iget-object v14, v0, Lcom/facebook/react/views/text/d;->Y:Ljava/lang/String;

    .line 395
    .line 396
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/Y;->T()Lcom/facebook/react/uimanager/m0;

    .line 397
    .line 398
    .line 399
    move-result-object v5

    .line 400
    invoke-virtual {v5}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 401
    .line 402
    .line 403
    move-result-object v15

    .line 404
    invoke-direct/range {v10 .. v15}, LA6/c;-><init>(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    .line 405
    .line 406
    .line 407
    invoke-direct {v2, v9, v1, v10}, LA6/n;-><init>(IILA6/i;)V

    .line 408
    .line 409
    .line 410
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    :cond_12
    iget-boolean v2, v0, Lcom/facebook/react/views/text/d;->R:Z

    .line 414
    .line 415
    if-eqz v2, :cond_13

    .line 416
    .line 417
    new-instance v2, LA6/n;

    .line 418
    .line 419
    new-instance v5, LA6/m;

    .line 420
    .line 421
    invoke-direct {v5}, LA6/m;-><init>()V

    .line 422
    .line 423
    .line 424
    invoke-direct {v2, v9, v1, v5}, LA6/n;-><init>(IILA6/i;)V

    .line 425
    .line 426
    .line 427
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    :cond_13
    iget-boolean v2, v0, Lcom/facebook/react/views/text/d;->S:Z

    .line 431
    .line 432
    if-eqz v2, :cond_14

    .line 433
    .line 434
    new-instance v2, LA6/n;

    .line 435
    .line 436
    new-instance v5, LA6/j;

    .line 437
    .line 438
    invoke-direct {v5}, LA6/j;-><init>()V

    .line 439
    .line 440
    .line 441
    invoke-direct {v2, v9, v1, v5}, LA6/n;-><init>(IILA6/i;)V

    .line 442
    .line 443
    .line 444
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    :cond_14
    iget v2, v0, Lcom/facebook/react/views/text/d;->N:F

    .line 448
    .line 449
    const/4 v5, 0x0

    .line 450
    cmpl-float v2, v2, v5

    .line 451
    .line 452
    if-nez v2, :cond_15

    .line 453
    .line 454
    iget v2, v0, Lcom/facebook/react/views/text/d;->O:F

    .line 455
    .line 456
    cmpl-float v2, v2, v5

    .line 457
    .line 458
    if-nez v2, :cond_15

    .line 459
    .line 460
    iget v2, v0, Lcom/facebook/react/views/text/d;->P:F

    .line 461
    .line 462
    cmpl-float v2, v2, v5

    .line 463
    .line 464
    if-eqz v2, :cond_16

    .line 465
    .line 466
    :cond_15
    iget v2, v0, Lcom/facebook/react/views/text/d;->Q:I

    .line 467
    .line 468
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 469
    .line 470
    .line 471
    move-result v2

    .line 472
    if-eqz v2, :cond_16

    .line 473
    .line 474
    new-instance v2, LA6/n;

    .line 475
    .line 476
    new-instance v5, LA6/o;

    .line 477
    .line 478
    iget v6, v0, Lcom/facebook/react/views/text/d;->N:F

    .line 479
    .line 480
    iget v7, v0, Lcom/facebook/react/views/text/d;->O:F

    .line 481
    .line 482
    iget v10, v0, Lcom/facebook/react/views/text/d;->P:F

    .line 483
    .line 484
    iget v11, v0, Lcom/facebook/react/views/text/d;->Q:I

    .line 485
    .line 486
    invoke-direct {v5, v6, v7, v10, v11}, LA6/o;-><init>(FFFI)V

    .line 487
    .line 488
    .line 489
    invoke-direct {v2, v9, v1, v5}, LA6/n;-><init>(IILA6/i;)V

    .line 490
    .line 491
    .line 492
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    :cond_16
    invoke-virtual {v4}, Lcom/facebook/react/views/text/s;->e()F

    .line 496
    .line 497
    .line 498
    move-result v2

    .line 499
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 500
    .line 501
    .line 502
    move-result v4

    .line 503
    if-nez v4, :cond_18

    .line 504
    .line 505
    if-eqz v8, :cond_17

    .line 506
    .line 507
    invoke-virtual {v8}, Lcom/facebook/react/views/text/s;->e()F

    .line 508
    .line 509
    .line 510
    move-result v4

    .line 511
    cmpl-float v4, v4, v2

    .line 512
    .line 513
    if-eqz v4, :cond_18

    .line 514
    .line 515
    :cond_17
    new-instance v4, LA6/n;

    .line 516
    .line 517
    new-instance v5, LA6/b;

    .line 518
    .line 519
    invoke-direct {v5, v2}, LA6/b;-><init>(F)V

    .line 520
    .line 521
    .line 522
    invoke-direct {v4, v9, v1, v5}, LA6/n;-><init>(IILA6/i;)V

    .line 523
    .line 524
    .line 525
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    :cond_18
    new-instance v2, LA6/n;

    .line 529
    .line 530
    new-instance v4, LA6/k;

    .line 531
    .line 532
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/Y;->N()I

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    invoke-direct {v4, v0}, LA6/k;-><init>(I)V

    .line 537
    .line 538
    .line 539
    invoke-direct {v2, v9, v1, v4}, LA6/n;-><init>(IILA6/i;)V

    .line 540
    .line 541
    .line 542
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 543
    .line 544
    .line 545
    :cond_19
    return-void
.end method


# virtual methods
.method public setAccessibilityRole(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ll6/a;
        name = "accessibilityRole"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->Q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/facebook/react/uimanager/L$d;->g(Ljava/lang/String;)Lcom/facebook/react/uimanager/L$d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/facebook/react/views/text/d;->G:Lcom/facebook/react/uimanager/L$d;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setAdjustFontSizeToFit(Z)V
    .locals 1
    .annotation runtime Ll6/a;
        name = "adjustsFontSizeToFit"
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/views/text/d;->U:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/facebook/react/views/text/d;->U:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setAllowFontScaling(Z)V
    .locals 1
    .annotation runtime Ll6/a;
        defaultBoolean = true
        name = "allowFontScaling"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/views/text/s;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/facebook/react/views/text/s;->h(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setBackgroundColor(Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime Ll6/a;
        customType = "Color"
        name = "backgroundColor"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->Q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->E:Z

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/facebook/react/views/text/d;->F:I

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public setColor(Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime Ll6/a;
        customType = "Color"
        name = "color"
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->C:Z

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lcom/facebook/react/views/text/d;->D:I

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public setFontFamily(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ll6/a;
        name = "fontFamily"
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/facebook/react/views/text/d;->Y:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFontSize(F)V
    .locals 1
    .annotation runtime Ll6/a;
        defaultFloat = NaNf
        name = "fontSize"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/facebook/react/views/text/s;->i(F)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setFontStyle(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ll6/a;
        name = "fontStyle"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/facebook/react/views/text/p;->b(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget v0, p0, Lcom/facebook/react/views/text/d;->W:I

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    iput p1, p0, Lcom/facebook/react/views/text/d;->W:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setFontVariant(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime Ll6/a;
        name = "fontVariant"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/facebook/react/views/text/p;->c(Lcom/facebook/react/bridge/ReadableArray;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->Z:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iput-object p1, p0, Lcom/facebook/react/views/text/d;->Z:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public setFontWeight(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ll6/a;
        name = "fontWeight"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/facebook/react/views/text/p;->d(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget v0, p0, Lcom/facebook/react/views/text/d;->X:I

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    iput p1, p0, Lcom/facebook/react/views/text/d;->X:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setIncludeFontPadding(Z)V
    .locals 0
    .annotation runtime Ll6/a;
        defaultBoolean = true
        name = "includeFontPadding"
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/facebook/react/views/text/d;->T:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLetterSpacing(F)V
    .locals 1
    .annotation runtime Ll6/a;
        defaultFloat = 0.0f
        name = "letterSpacing"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/facebook/react/views/text/s;->k(F)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setLineHeight(F)V
    .locals 1
    .annotation runtime Ll6/a;
        defaultFloat = NaNf
        name = "lineHeight"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/facebook/react/views/text/s;->l(F)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setMaxFontSizeMultiplier(F)V
    .locals 1
    .annotation runtime Ll6/a;
        defaultFloat = NaNf
        name = "maxFontSizeMultiplier"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/views/text/s;->g()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    cmpl-float v0, p1, v0

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/facebook/react/views/text/s;->m(F)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public setMinimumFontScale(F)V
    .locals 1
    .annotation runtime Ll6/a;
        name = "minimumFontScale"
    .end annotation

    .line 1
    iget v0, p0, Lcom/facebook/react/views/text/d;->V:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/facebook/react/views/text/d;->V:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setNumberOfLines(I)V
    .locals 0
    .annotation runtime Ll6/a;
        defaultInt = -0x1
        name = "numberOfLines"
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, -0x1

    .line 4
    :cond_0
    iput p1, p0, Lcom/facebook/react/views/text/d;->I:I

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setRole(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ll6/a;
        name = "role"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->Q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/facebook/react/uimanager/L$e;->f(Ljava/lang/String;)Lcom/facebook/react/uimanager/L$e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/facebook/react/views/text/d;->H:Lcom/facebook/react/uimanager/L$e;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setTextAlign(Ljava/lang/String;)V
    .locals 5
    .annotation runtime Ll6/a;
        name = "textAlign"
    .end annotation

    .line 1
    const-string v0, "justify"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x3

    .line 8
    const/4 v2, 0x1

    .line 9
    const/16 v3, 0x1a

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    if-lt p1, v3, :cond_0

    .line 16
    .line 17
    iput v2, p0, Lcom/facebook/react/views/text/d;->M:I

    .line 18
    .line 19
    :cond_0
    iput v1, p0, Lcom/facebook/react/views/text/d;->J:I

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    if-lt v0, v3, :cond_2

    .line 26
    .line 27
    iput v4, p0, Lcom/facebook/react/views/text/d;->M:I

    .line 28
    .line 29
    :cond_2
    if-eqz p1, :cond_7

    .line 30
    .line 31
    const-string v0, "auto"

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    const-string v0, "left"

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_4

    .line 47
    .line 48
    iput v1, p0, Lcom/facebook/react/views/text/d;->J:I

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    const-string v0, "right"

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    const/4 p1, 0x5

    .line 60
    iput p1, p0, Lcom/facebook/react/views/text/d;->J:I

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_5
    const-string v0, "center"

    .line 64
    .line 65
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_6

    .line 70
    .line 71
    iput v2, p0, Lcom/facebook/react/views/text/d;->J:I

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v1, "Invalid textAlign: "

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string v0, "ReactNative"

    .line 92
    .line 93
    invoke-static {v0, p1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iput v4, p0, Lcom/facebook/react/views/text/d;->J:I

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_7
    :goto_0
    iput v4, p0, Lcom/facebook/react/views/text/d;->J:I

    .line 100
    .line 101
    :goto_1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public setTextBreakStrategy(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Ll6/a;
        name = "textBreakStrategy"
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    const-string v1, "highQuality"

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v1, "simple"

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput p1, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const-string v1, "balanced"

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/4 p1, 0x2

    .line 34
    iput p1, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v2, "Invalid textBreakStrategy: "

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v1, "ReactNative"

    .line 55
    .line 56
    invoke-static {v1, p1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iput v0, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    :goto_0
    iput v0, p0, Lcom/facebook/react/views/text/d;->K:I

    .line 63
    .line 64
    :goto_1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public setTextDecorationLine(Ljava/lang/String;)V
    .locals 5
    .annotation runtime Ll6/a;
        name = "textDecorationLine"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->R:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/facebook/react/views/text/d;->S:Z

    .line 5
    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const-string v1, " "

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    array-length v1, p1

    .line 15
    :goto_0
    if-ge v0, v1, :cond_2

    .line 16
    .line 17
    aget-object v2, p1, v0

    .line 18
    .line 19
    const-string v3, "underline"

    .line 20
    .line 21
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v4, 0x1

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    iput-boolean v4, p0, Lcom/facebook/react/views/text/d;->R:Z

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    const-string v3, "line-through"

    .line 32
    .line 33
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    iput-boolean v4, p0, Lcom/facebook/react/views/text/d;->S:Z

    .line 40
    .line 41
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public setTextShadowColor(I)V
    .locals 1
    .annotation runtime Ll6/a;
        customType = "Color"
        defaultInt = 0x55000000
        name = "textShadowColor"
    .end annotation

    .line 1
    iget v0, p0, Lcom/facebook/react/views/text/d;->Q:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/facebook/react/views/text/d;->Q:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setTextShadowOffset(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Ll6/a;
        name = "textShadowOffset"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/facebook/react/views/text/d;->N:F

    .line 3
    .line 4
    iput v0, p0, Lcom/facebook/react/views/text/d;->O:F

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    const-string v0, "width"

    .line 9
    .line 10
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    invoke-static {v0, v1}, Lcom/facebook/react/uimanager/J;->h(D)F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lcom/facebook/react/views/text/d;->N:F

    .line 31
    .line 32
    :cond_0
    const-string v0, "height"

    .line 33
    .line 34
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    invoke-static {v0, v1}, Lcom/facebook/react/uimanager/J;->h(D)F

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    iput p1, p0, Lcom/facebook/react/views/text/d;->O:F

    .line 55
    .line 56
    :cond_1
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public setTextShadowRadius(F)V
    .locals 1
    .annotation runtime Ll6/a;
        defaultInt = 0x1
        name = "textShadowRadius"
    .end annotation

    .line 1
    iget v0, p0, Lcom/facebook/react/views/text/d;->P:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/facebook/react/views/text/d;->P:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setTextTransform(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Ll6/a;
        name = "textTransform"
    .end annotation

    .line 1
    sget-object v0, Lcom/facebook/react/views/text/u;->v:Lcom/facebook/react/views/text/u;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v1, "none"

    .line 7
    .line 8
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/facebook/react/views/text/u;->r:Lcom/facebook/react/views/text/u;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const-string v1, "uppercase"

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    sget-object v0, Lcom/facebook/react/views/text/u;->s:Lcom/facebook/react/views/text/u;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const-string v1, "lowercase"

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    sget-object v0, Lcom/facebook/react/views/text/u;->t:Lcom/facebook/react/views/text/u;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    const-string v1, "capitalize"

    .line 40
    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    sget-object v0, Lcom/facebook/react/views/text/u;->u:Lcom/facebook/react/views/text/u;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v2, "Invalid textTransform: "

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v1, "ReactNative"

    .line 68
    .line 69
    invoke-static {v1, p1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    iget-object p1, p0, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 73
    .line 74
    iput-object v0, p1, Lcom/facebook/react/views/text/s;->f:Lcom/facebook/react/views/text/u;

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/Y;->y0()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method protected x1(Lcom/facebook/react/views/text/d;Ljava/lang/String;ZLcom/facebook/react/uimanager/G;)Landroid/text/Spannable;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p3, :cond_1

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v2, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    :goto_0
    move v2, v1

    .line 11
    :goto_1
    const-string v3, "nativeViewHierarchyOptimizer is required when inline views are supported"

    .line 12
    .line 13
    invoke-static {v2, v3}, LA5/a;->b(ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v5, Landroid/text/SpannableStringBuilder;

    .line 17
    .line 18
    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v6, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    if-eqz p3, :cond_2

    .line 27
    .line 28
    new-instance v2, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    :goto_2
    move-object v9, v2

    .line 34
    goto :goto_3

    .line 35
    :cond_2
    const/4 v2, 0x0

    .line 36
    goto :goto_2

    .line 37
    :goto_3
    if-eqz p2, :cond_3

    .line 38
    .line 39
    iget-object v2, p1, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 40
    .line 41
    iget-object v2, v2, Lcom/facebook/react/views/text/s;->f:Lcom/facebook/react/views/text/u;

    .line 42
    .line 43
    invoke-static {p2, v2}, Lcom/facebook/react/views/text/u;->f(Ljava/lang/String;Lcom/facebook/react/views/text/u;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {v5, p2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 48
    .line 49
    .line 50
    :cond_3
    const/4 v7, 0x0

    .line 51
    const/4 v10, 0x0

    .line 52
    move-object v4, p1

    .line 53
    move v8, p3

    .line 54
    invoke-static/range {v4 .. v10}, Lcom/facebook/react/views/text/d;->w1(Lcom/facebook/react/views/text/d;Landroid/text/SpannableStringBuilder;Ljava/util/List;Lcom/facebook/react/views/text/s;ZLjava/util/Map;I)V

    .line 55
    .line 56
    .line 57
    iput-boolean v0, v4, Lcom/facebook/react/views/text/d;->a0:Z

    .line 58
    .line 59
    iput-object v9, v4, Lcom/facebook/react/views/text/d;->b0:Ljava/util/Map;

    .line 60
    .line 61
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 62
    .line 63
    :goto_4
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-ge v0, p2, :cond_8

    .line 68
    .line 69
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    sub-int/2addr p2, v0

    .line 74
    sub-int/2addr p2, v1

    .line 75
    invoke-interface {v6, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    check-cast p2, LA6/n;

    .line 80
    .line 81
    iget-object p3, p2, LA6/n;->c:LA6/i;

    .line 82
    .line 83
    instance-of v2, p3, LA6/p;

    .line 84
    .line 85
    if-nez v2, :cond_4

    .line 86
    .line 87
    instance-of v3, p3, LA6/q;

    .line 88
    .line 89
    if-eqz v3, :cond_7

    .line 90
    .line 91
    :cond_4
    if-eqz v2, :cond_5

    .line 92
    .line 93
    check-cast p3, LA6/p;

    .line 94
    .line 95
    invoke-virtual {p3}, LA6/p;->b()I

    .line 96
    .line 97
    .line 98
    move-result p3

    .line 99
    iput-boolean v1, v4, Lcom/facebook/react/views/text/d;->a0:Z

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_5
    check-cast p3, LA6/q;

    .line 103
    .line 104
    invoke-virtual {p3}, LA6/q;->a()I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    invoke-static {v9}, LA5/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    check-cast v3, Ljava/util/Map;

    .line 113
    .line 114
    invoke-virtual {p3}, LA6/q;->b()I

    .line 115
    .line 116
    .line 117
    move-result p3

    .line 118
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object p3

    .line 122
    invoke-interface {v3, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    check-cast p3, Lcom/facebook/react/uimanager/X;

    .line 127
    .line 128
    invoke-static {p3}, LA5/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    invoke-static {p4}, LA5/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    invoke-virtual {p4, p3}, Lcom/facebook/react/uimanager/G;->h(Lcom/facebook/react/uimanager/X;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {p3, v4}, Lcom/facebook/react/uimanager/X;->x(Lcom/facebook/react/uimanager/X;)V

    .line 138
    .line 139
    .line 140
    move p3, v2

    .line 141
    :goto_5
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-nez v2, :cond_6

    .line 146
    .line 147
    int-to-float v2, p3

    .line 148
    cmpl-float v2, v2, p1

    .line 149
    .line 150
    if-lez v2, :cond_7

    .line 151
    .line 152
    :cond_6
    int-to-float p1, p3

    .line 153
    :cond_7
    invoke-virtual {p2, v5, v0}, LA6/n;->a(Landroid/text/SpannableStringBuilder;I)V

    .line 154
    .line 155
    .line 156
    add-int/lit8 v0, v0, 0x1

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_8
    iget-object p2, v4, Lcom/facebook/react/views/text/d;->B:Lcom/facebook/react/views/text/s;

    .line 160
    .line 161
    invoke-virtual {p2, p1}, Lcom/facebook/react/views/text/s;->j(F)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/facebook/react/views/text/d;->A:Lcom/facebook/react/views/text/o;

    .line 165
    .line 166
    if-eqz p1, :cond_9

    .line 167
    .line 168
    invoke-interface {p1, v5}, Lcom/facebook/react/views/text/o;->onPostProcessSpannable(Landroid/text/Spannable;)V

    .line 169
    .line 170
    .line 171
    :cond_9
    return-object v5
.end method
