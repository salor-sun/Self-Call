.class public final Lcom/facebook/react/views/virtualview/c;
.super Lcom/facebook/react/views/view/g;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/views/scroll/o$i;
.implements Lcom/facebook/react/views/scroll/o$f;
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/virtualview/c$a;
    }
.end annotation


# instance fields
.field private L:Lcom/facebook/react/views/virtualview/f;

.field private M:Lcom/facebook/react/views/virtualview/i;

.field private N:Lcom/facebook/react/views/virtualview/a;

.field private O:D

.field private final P:Z

.field private final Q:Z

.field private final R:Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;

.field private S:Landroid/view/View;

.field private final T:Landroid/graphics/Rect;

.field private final U:Landroid/graphics/Rect;

.field private final V:Landroid/graphics/Rect;

.field private W:I

.field private a0:I

.field private b0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/facebook/react/views/view/g;-><init>(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/facebook/react/views/virtualview/i;->r:Lcom/facebook/react/views/virtualview/i;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->M:Lcom/facebook/react/views/virtualview/i;

    .line 12
    .line 13
    invoke-static {}, LQ5/b;->B()D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/facebook/react/views/virtualview/c;->O:D

    .line 18
    .line 19
    invoke-static {}, LQ5/b;->q()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput-boolean p1, p0, Lcom/facebook/react/views/virtualview/c;->P:Z

    .line 24
    .line 25
    invoke-static {}, LQ5/b;->s()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput-boolean p1, p0, Lcom/facebook/react/views/virtualview/c;->Q:Z

    .line 30
    .line 31
    new-instance p1, Lcom/facebook/react/views/virtualview/b;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lcom/facebook/react/views/virtualview/b;-><init>(Lcom/facebook/react/views/virtualview/c;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->R:Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;

    .line 37
    .line 38
    new-instance p1, Landroid/graphics/Rect;

    .line 39
    .line 40
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->T:Landroid/graphics/Rect;

    .line 44
    .line 45
    new-instance p1, Landroid/graphics/Rect;

    .line 46
    .line 47
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 51
    .line 52
    new-instance p1, Landroid/graphics/Rect;

    .line 53
    .line 54
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 58
    .line 59
    return-void
.end method

.method public static synthetic L(Lcom/facebook/react/views/virtualview/c;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/views/virtualview/c;->S(Lcom/facebook/react/views/virtualview/c;Z)V

    return-void
.end method

.method private final M()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/facebook/react/views/virtualview/c;->U(Z)Landroid/view/ViewGroup;

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private final N(Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->N:Lcom/facebook/react/views/virtualview/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->S:Landroid/view/View;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_1
    iget-boolean v1, p0, Lcom/facebook/react/views/virtualview/c;->b0:Z

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/facebook/react/views/virtualview/c;->V()V

    .line 18
    .line 19
    .line 20
    :cond_2
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iget v3, p0, Lcom/facebook/react/views/virtualview/c;->W:I

    .line 27
    .line 28
    add-int/2addr v2, v3

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    iget v4, p0, Lcom/facebook/react/views/virtualview/c;->a0:I

    .line 34
    .line 35
    add-int/2addr v3, v4

    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getRight()I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    iget v5, p0, Lcom/facebook/react/views/virtualview/c;->W:I

    .line 41
    .line 42
    add-int/2addr v4, v5

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    iget v6, p0, Lcom/facebook/react/views/virtualview/c;->a0:I

    .line 48
    .line 49
    add-int/2addr v5, v6

    .line 50
    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const-string v1, "dispatchOnModeChangeIfNeeded"

    .line 65
    .line 66
    const-string v2, " threshold="

    .line 67
    .line 68
    const-string v3, "]"

    .line 69
    .line 70
    const-string v4, "]["

    .line 71
    .line 72
    const-string v5, " ["

    .line 73
    .line 74
    const-string v6, "ReactVirtualView:"

    .line 75
    .line 76
    if-nez v0, :cond_3

    .line 77
    .line 78
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    :cond_3
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 87
    .line 88
    invoke-virtual {v0}, Landroid/graphics/Rect;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    :cond_4
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getDebugLogEnabled$ReactAndroid_release()Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_11

    .line 99
    .line 100
    invoke-static {}, Lcom/facebook/react/views/virtualview/d;->a()Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    const-string v0, "empty rects target="

    .line 105
    .line 106
    if-eqz p1, :cond_5

    .line 107
    .line 108
    new-instance p1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 124
    .line 125
    invoke-virtual {v1}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    iget-object v6, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 130
    .line 131
    invoke-virtual {v6}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    new-instance v7, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    new-instance v6, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-static {p1, v0}, Lk4/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 211
    .line 212
    invoke-virtual {v1}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    iget-object v6, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 217
    .line 218
    invoke-virtual {v6}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    new-instance v7, Ljava/lang/StringBuilder;

    .line 223
    .line 224
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    new-instance v6, Ljava/lang/StringBuilder;

    .line 252
    .line 253
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-static {p1, v0}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    :cond_6
    if-eqz p1, :cond_9

    .line 283
    .line 284
    iget-object p1, p0, Lcom/facebook/react/views/virtualview/c;->T:Landroid/graphics/Rect;

    .line 285
    .line 286
    invoke-virtual {p1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 287
    .line 288
    .line 289
    move-result p1

    .line 290
    if-nez p1, :cond_8

    .line 291
    .line 292
    iget-object p1, p0, Lcom/facebook/react/views/virtualview/c;->T:Landroid/graphics/Rect;

    .line 293
    .line 294
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 295
    .line 296
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result p1

    .line 300
    if-eqz p1, :cond_8

    .line 301
    .line 302
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getDebugLogEnabled$ReactAndroid_release()Z

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    if-eqz p1, :cond_11

    .line 307
    .line 308
    invoke-static {}, Lcom/facebook/react/views/virtualview/d;->a()Z

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    const-string v0, "no rect change"

    .line 313
    .line 314
    if-eqz p1, :cond_7

    .line 315
    .line 316
    new-instance p1, Ljava/lang/StringBuilder;

    .line 317
    .line 318
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    new-instance v6, Ljava/lang/StringBuilder;

    .line 340
    .line 341
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-static {p1, v0}, Lk4/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    return-void

    .line 370
    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 371
    .line 372
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 373
    .line 374
    .line 375
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    new-instance v6, Ljava/lang/StringBuilder;

    .line 394
    .line 395
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 414
    .line 415
    .line 416
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    invoke-static {p1, v0}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    return-void

    .line 424
    :cond_8
    iget-object p1, p0, Lcom/facebook/react/views/virtualview/c;->T:Landroid/graphics/Rect;

    .line 425
    .line 426
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 427
    .line 428
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 429
    .line 430
    .line 431
    :cond_9
    iget-object p1, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 432
    .line 433
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 434
    .line 435
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/views/virtualview/c;->T(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z

    .line 436
    .line 437
    .line 438
    move-result p1

    .line 439
    if-eqz p1, :cond_c

    .line 440
    .line 441
    iget-boolean p1, p0, Lcom/facebook/react/views/virtualview/c;->Q:Z

    .line 442
    .line 443
    if-eqz p1, :cond_b

    .line 444
    .line 445
    invoke-virtual {p0}, Landroid/view/View;->hasWindowFocus()Z

    .line 446
    .line 447
    .line 448
    move-result p1

    .line 449
    if-eqz p1, :cond_a

    .line 450
    .line 451
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->r:Lcom/facebook/react/views/virtualview/f;

    .line 452
    .line 453
    goto :goto_1

    .line 454
    :cond_a
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->s:Lcom/facebook/react/views/virtualview/f;

    .line 455
    .line 456
    goto :goto_1

    .line 457
    :cond_b
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->r:Lcom/facebook/react/views/virtualview/f;

    .line 458
    .line 459
    goto :goto_1

    .line 460
    :cond_c
    iget-wide v7, p0, Lcom/facebook/react/views/virtualview/c;->O:D

    .line 461
    .line 462
    const-wide/16 v9, 0x0

    .line 463
    .line 464
    cmpl-double p1, v7, v9

    .line 465
    .line 466
    if-lez p1, :cond_d

    .line 467
    .line 468
    iget-object p1, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 469
    .line 470
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 471
    .line 472
    .line 473
    move-result v0

    .line 474
    neg-int v0, v0

    .line 475
    int-to-double v7, v0

    .line 476
    iget-wide v9, p0, Lcom/facebook/react/views/virtualview/c;->O:D

    .line 477
    .line 478
    mul-double/2addr v7, v9

    .line 479
    double-to-int v0, v7

    .line 480
    iget-object v7, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 481
    .line 482
    invoke-virtual {v7}, Landroid/graphics/Rect;->height()I

    .line 483
    .line 484
    .line 485
    move-result v7

    .line 486
    neg-int v7, v7

    .line 487
    int-to-double v7, v7

    .line 488
    iget-wide v9, p0, Lcom/facebook/react/views/virtualview/c;->O:D

    .line 489
    .line 490
    mul-double/2addr v7, v9

    .line 491
    double-to-int v7, v7

    .line 492
    invoke-virtual {p1, v0, v7}, Landroid/graphics/Rect;->inset(II)V

    .line 493
    .line 494
    .line 495
    iget-object p1, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 496
    .line 497
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 498
    .line 499
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/views/virtualview/c;->T(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z

    .line 500
    .line 501
    .line 502
    move-result p1

    .line 503
    goto :goto_0

    .line 504
    :cond_d
    const/4 p1, 0x0

    .line 505
    :goto_0
    if-eqz p1, :cond_e

    .line 506
    .line 507
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->s:Lcom/facebook/react/views/virtualview/f;

    .line 508
    .line 509
    goto :goto_1

    .line 510
    :cond_e
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->t:Lcom/facebook/react/views/virtualview/f;

    .line 511
    .line 512
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 513
    .line 514
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 515
    .line 516
    .line 517
    :goto_1
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getDebugLogEnabled$ReactAndroid_release()Z

    .line 518
    .line 519
    .line 520
    move-result v0

    .line 521
    if-eqz v0, :cond_10

    .line 522
    .line 523
    invoke-static {}, Lcom/facebook/react/views/virtualview/d;->a()Z

    .line 524
    .line 525
    .line 526
    move-result v0

    .line 527
    const-string v7, " target="

    .line 528
    .line 529
    const-string v8, "mode="

    .line 530
    .line 531
    if-eqz v0, :cond_f

    .line 532
    .line 533
    new-instance v0, Ljava/lang/StringBuilder;

    .line 534
    .line 535
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 536
    .line 537
    .line 538
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 539
    .line 540
    .line 541
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->L:Lcom/facebook/react/views/virtualview/f;

    .line 549
    .line 550
    iget-object v6, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 551
    .line 552
    invoke-virtual {v6}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v6

    .line 556
    iget-object v9, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 557
    .line 558
    invoke-virtual {v9}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v9

    .line 562
    new-instance v10, Ljava/lang/StringBuilder;

    .line 563
    .line 564
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 571
    .line 572
    .line 573
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 574
    .line 575
    .line 576
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 577
    .line 578
    .line 579
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 580
    .line 581
    .line 582
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v1

    .line 589
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 590
    .line 591
    .line 592
    move-result v2

    .line 593
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v6

    .line 597
    new-instance v7, Ljava/lang/StringBuilder;

    .line 598
    .line 599
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 606
    .line 607
    .line 608
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 609
    .line 610
    .line 611
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 612
    .line 613
    .line 614
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 615
    .line 616
    .line 617
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 618
    .line 619
    .line 620
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v1

    .line 624
    invoke-static {v0, v1}, Lk4/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    goto :goto_2

    .line 628
    :cond_f
    new-instance v0, Ljava/lang/StringBuilder;

    .line 629
    .line 630
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 631
    .line 632
    .line 633
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 634
    .line 635
    .line 636
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 637
    .line 638
    .line 639
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object v0

    .line 643
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->L:Lcom/facebook/react/views/virtualview/f;

    .line 644
    .line 645
    iget-object v6, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 646
    .line 647
    invoke-virtual {v6}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v6

    .line 651
    iget-object v9, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 652
    .line 653
    invoke-virtual {v9}, Landroid/graphics/Rect;->toShortString()Ljava/lang/String;

    .line 654
    .line 655
    .line 656
    move-result-object v9

    .line 657
    new-instance v10, Ljava/lang/StringBuilder;

    .line 658
    .line 659
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 663
    .line 664
    .line 665
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 666
    .line 667
    .line 668
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 669
    .line 670
    .line 671
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 672
    .line 673
    .line 674
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 675
    .line 676
    .line 677
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v1

    .line 684
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 685
    .line 686
    .line 687
    move-result v2

    .line 688
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object v6

    .line 692
    new-instance v7, Ljava/lang/StringBuilder;

    .line 693
    .line 694
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 698
    .line 699
    .line 700
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 701
    .line 702
    .line 703
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 704
    .line 705
    .line 706
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 707
    .line 708
    .line 709
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 710
    .line 711
    .line 712
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 713
    .line 714
    .line 715
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v1

    .line 719
    invoke-static {v0, v1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    :cond_10
    :goto_2
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->L:Lcom/facebook/react/views/virtualview/f;

    .line 723
    .line 724
    if-ne p1, v0, :cond_12

    .line 725
    .line 726
    :cond_11
    :goto_3
    return-void

    .line 727
    :cond_12
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->L:Lcom/facebook/react/views/virtualview/f;

    .line 728
    .line 729
    invoke-direct {p0, v0, p1}, Lcom/facebook/react/views/virtualview/c;->R(Lcom/facebook/react/views/virtualview/f;Lcom/facebook/react/views/virtualview/f;)V

    .line 730
    .line 731
    .line 732
    return-void
.end method

.method private final P(Lcom/facebook/react/views/virtualview/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->N:Lcom/facebook/react/views/virtualview/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-interface {v0, p1, v1, v2, v3}, Lcom/facebook/react/views/virtualview/a;->a(Lcom/facebook/react/views/virtualview/f;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private final Q(Lcom/facebook/react/views/virtualview/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->N:Lcom/facebook/react/views/virtualview/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->U:Landroid/graphics/Rect;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/facebook/react/views/virtualview/c;->V:Landroid/graphics/Rect;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-interface {v0, p1, v1, v2, v3}, Lcom/facebook/react/views/virtualview/a;->a(Lcom/facebook/react/views/virtualview/f;Landroid/graphics/Rect;Landroid/graphics/Rect;Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private final R(Lcom/facebook/react/views/virtualview/f;Lcom/facebook/react/views/virtualview/f;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getDebugLogEnabled$ReactAndroid_release()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/facebook/react/views/virtualview/d;->a()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, "]"

    .line 12
    .line 13
    const-string v2, "]["

    .line 14
    .line 15
    const-string v3, " ["

    .line 16
    .line 17
    const-string v4, "->"

    .line 18
    .line 19
    const-string v5, "ReactVirtualView:"

    .line 20
    .line 21
    const-string v6, "Mode change"

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v5, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    new-instance v7, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-static {v0, v1}, Lk4/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    new-instance v5, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    new-instance v7, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-static {v0, v1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    new-instance v1, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    .line 176
    .line 177
    const-string v2, "VirtualView::mode change "

    .line 178
    .line 179
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string v2, " -> "

    .line 186
    .line 187
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string v2, ", nativeID="

    .line 194
    .line 195
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    const-wide/16 v1, 0x0

    .line 206
    .line 207
    invoke-static {v1, v2, v0}, LE6/a;->c(JLjava/lang/String;)V

    .line 208
    .line 209
    .line 210
    sget-object v0, Lcom/facebook/react/views/virtualview/c$a;->a:[I

    .line 211
    .line 212
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 213
    .line 214
    .line 215
    move-result p2

    .line 216
    aget p2, v0, p2

    .line 217
    .line 218
    const/4 v0, 0x1

    .line 219
    if-eq p2, v0, :cond_4

    .line 220
    .line 221
    const/4 v0, 0x2

    .line 222
    if-eq p2, v0, :cond_3

    .line 223
    .line 224
    const/4 p1, 0x3

    .line 225
    if-ne p2, p1, :cond_2

    .line 226
    .line 227
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->t:Lcom/facebook/react/views/virtualview/f;

    .line 228
    .line 229
    invoke-direct {p0, p1}, Lcom/facebook/react/views/virtualview/c;->P(Lcom/facebook/react/views/virtualview/f;)V

    .line 230
    .line 231
    .line 232
    goto :goto_1

    .line 233
    :cond_2
    new-instance p1, LMa/n;

    .line 234
    .line 235
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 236
    .line 237
    .line 238
    throw p1

    .line 239
    :cond_3
    sget-object p2, Lcom/facebook/react/views/virtualview/f;->r:Lcom/facebook/react/views/virtualview/f;

    .line 240
    .line 241
    if-eq p1, p2, :cond_7

    .line 242
    .line 243
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->s:Lcom/facebook/react/views/virtualview/f;

    .line 244
    .line 245
    invoke-direct {p0, p1}, Lcom/facebook/react/views/virtualview/c;->P(Lcom/facebook/react/views/virtualview/f;)V

    .line 246
    .line 247
    .line 248
    goto :goto_1

    .line 249
    :cond_4
    iget-object p2, p0, Lcom/facebook/react/views/virtualview/c;->M:Lcom/facebook/react/views/virtualview/i;

    .line 250
    .line 251
    sget-object v0, Lcom/facebook/react/views/virtualview/i;->r:Lcom/facebook/react/views/virtualview/i;

    .line 252
    .line 253
    if-ne p2, v0, :cond_5

    .line 254
    .line 255
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->r:Lcom/facebook/react/views/virtualview/f;

    .line 256
    .line 257
    invoke-direct {p0, p1}, Lcom/facebook/react/views/virtualview/c;->Q(Lcom/facebook/react/views/virtualview/f;)V

    .line 258
    .line 259
    .line 260
    goto :goto_1

    .line 261
    :cond_5
    sget-object v0, Lcom/facebook/react/views/virtualview/f;->s:Lcom/facebook/react/views/virtualview/f;

    .line 262
    .line 263
    if-ne p1, v0, :cond_6

    .line 264
    .line 265
    sget-object p1, Lcom/facebook/react/views/virtualview/i;->s:Lcom/facebook/react/views/virtualview/i;

    .line 266
    .line 267
    if-ne p2, p1, :cond_6

    .line 268
    .line 269
    goto :goto_1

    .line 270
    :cond_6
    sget-object p1, Lcom/facebook/react/views/virtualview/f;->r:Lcom/facebook/react/views/virtualview/f;

    .line 271
    .line 272
    invoke-direct {p0, p1}, Lcom/facebook/react/views/virtualview/c;->Q(Lcom/facebook/react/views/virtualview/f;)V

    .line 273
    .line 274
    .line 275
    :cond_7
    :goto_1
    invoke-static {v1, v2}, LE6/a;->i(J)V

    .line 276
    .line 277
    .line 278
    return-void
.end method

.method private static final S(Lcom/facebook/react/views/virtualview/c;Z)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/facebook/react/views/virtualview/c;->N(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private final T(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z
    .locals 3

    .line 1
    iget v0, p1, Landroid/graphics/Rect;->top:I

    .line 2
    .line 3
    iget v1, p2, Landroid/graphics/Rect;->bottom:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_2

    .line 7
    .line 8
    iget v0, p2, Landroid/graphics/Rect;->top:I

    .line 9
    .line 10
    iget v1, p1, Landroid/graphics/Rect;->bottom:I

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 16
    .line 17
    iget v1, p2, Landroid/graphics/Rect;->right:I

    .line 18
    .line 19
    if-ge v0, v1, :cond_2

    .line 20
    .line 21
    iget p2, p2, Landroid/graphics/Rect;->left:I

    .line 22
    .line 23
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 24
    .line 25
    if-lt p2, p1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_2
    :goto_0
    return v2
.end method

.method private final U(Z)Landroid/view/ViewGroup;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    instance-of v2, v0, Lcom/facebook/react/views/scroll/h;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    check-cast v0, Landroid/view/ViewGroup;

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    instance-of v2, v0, Lcom/facebook/react/views/scroll/g;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    check-cast v0, Landroid/view/ViewGroup;

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_1
    instance-of v2, v0, Lcom/facebook/react/uimanager/V;

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_2
    instance-of v1, v0, Landroid/view/View;

    .line 28
    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    move-object v1, v0

    .line 32
    check-cast v1, Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 35
    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {v1, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    goto :goto_0

    .line 47
    :cond_4
    return-object v1
.end method

.method private final V()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->S:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    iput v1, p0, Lcom/facebook/react/views/virtualview/c;->W:I

    .line 8
    .line 9
    iput v1, p0, Lcom/facebook/react/views/virtualview/c;->a0:I

    .line 10
    .line 11
    iput-boolean v1, p0, Lcom/facebook/react/views/virtualview/c;->b0:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :goto_0
    if-eqz v1, :cond_2

    .line 18
    .line 19
    invoke-static {v1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    instance-of v2, v1, Landroid/view/View;

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    iget v2, p0, Lcom/facebook/react/views/virtualview/c;->W:I

    .line 30
    .line 31
    move-object v3, v1

    .line 32
    check-cast v3, Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    add-int/2addr v2, v4

    .line 39
    iput v2, p0, Lcom/facebook/react/views/virtualview/c;->W:I

    .line 40
    .line 41
    iget v2, p0, Lcom/facebook/react/views/virtualview/c;->a0:I

    .line 42
    .line 43
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    add-int/2addr v2, v3

    .line 48
    iput v2, p0, Lcom/facebook/react/views/virtualview/c;->a0:I

    .line 49
    .line 50
    :cond_1
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    :goto_1
    return-void
.end method

.method private final getParentScrollView()Landroid/view/ViewGroup;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/facebook/react/views/virtualview/c;->U(Z)Landroid/view/ViewGroup;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method


# virtual methods
.method public final O()V
    .locals 8

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/views/virtualview/c;->getParentScrollView()Landroid/view/ViewGroup;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/facebook/react/views/virtualview/c;->b0:Z

    .line 9
    .line 10
    invoke-static {p0}, Lcom/facebook/react/views/scroll/o;->f(Lcom/facebook/react/views/scroll/o$i;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0}, Lcom/facebook/react/views/scroll/o;->e(Lcom/facebook/react/views/scroll/o$f;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-object v0, p0, Lcom/facebook/react/views/virtualview/c;->S:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getDebugLogEnabled$ReactAndroid_release()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lcom/facebook/react/views/virtualview/d;->a()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const-string v1, "]"

    .line 31
    .line 32
    const-string v2, "]["

    .line 33
    .line 34
    const-string v3, " ["

    .line 35
    .line 36
    const-string v4, ""

    .line 37
    .line 38
    const-string v5, "ReactVirtualView:"

    .line 39
    .line 40
    const-string v6, "onAttachedToWindow"

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    new-instance v7, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-static {v0, v1}, Lk4/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->getNativeId$ReactAndroid_release()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    new-instance v7, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {v0, v1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :cond_2
    :goto_1
    iget-boolean v0, p0, Lcom/facebook/react/views/virtualview/c;->Q:Z

    .line 152
    .line 153
    if-eqz v0, :cond_3

    .line 154
    .line 155
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->R:Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 162
    .line 163
    .line 164
    :cond_3
    const/4 v0, 0x0

    .line 165
    invoke-direct {p0, v0}, Lcom/facebook/react/views/virtualview/c;->N(Z)V

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public d(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->S:Landroid/view/View;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lcom/facebook/react/views/virtualview/c;->N(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public f(Landroid/view/ViewGroup;Lcom/facebook/react/views/scroll/q;FF)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/facebook/react/views/virtualview/c;->S:Landroid/view/View;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lcom/facebook/react/views/virtualview/c;->N(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final getDebugLogEnabled$ReactAndroid_release()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/views/virtualview/c;->P:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getDetectWindowFocus$ReactAndroid_release()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/views/virtualview/c;->Q:Z

    .line 2
    .line 3
    return v0
.end method

.method public final getMode$ReactAndroid_release()Lcom/facebook/react/views/virtualview/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->L:Lcom/facebook/react/views/virtualview/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getModeChangeEmitter$ReactAndroid_release()Lcom/facebook/react/views/virtualview/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->N:Lcom/facebook/react/views/virtualview/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getNativeId$ReactAndroid_release()Ljava/lang/String;
    .locals 2

    .line 1
    sget v0, Lcom/facebook/react/l;->H:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public final getPrerenderRatio$ReactAndroid_release()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/views/virtualview/c;->O:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getRenderState$ReactAndroid_release()Lcom/facebook/react/views/virtualview/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->M:Lcom/facebook/react/views/virtualview/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    const-string v0, "scrollView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/c;->S:Landroid/view/View;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lcom/facebook/react/views/virtualview/c;->b0:Z

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Lcom/facebook/react/views/virtualview/c;->N(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/facebook/react/views/view/g;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/facebook/react/views/virtualview/c;->O()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/facebook/react/views/scroll/o;->B(Lcom/facebook/react/views/scroll/o$i;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lcom/facebook/react/views/scroll/o;->y(Lcom/facebook/react/views/scroll/o$f;)V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/facebook/react/views/virtualview/c;->Q:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->R:Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-direct {p0}, Lcom/facebook/react/views/virtualview/c;->M()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/facebook/react/views/view/g;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    iput-boolean p2, p1, Lcom/facebook/react/views/virtualview/c;->b0:Z

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-direct {p0, p2}, Lcom/facebook/react/views/virtualview/c;->N(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/facebook/react/views/virtualview/c;->b0:Z

    .line 2
    .line 3
    const/4 p4, 0x1

    .line 4
    if-nez p1, :cond_1

    .line 5
    .line 6
    if-ne p6, p2, :cond_1

    .line 7
    .line 8
    if-eq p7, p3, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    :goto_0
    move p1, p4

    .line 14
    :goto_1
    iput-boolean p1, p0, Lcom/facebook/react/views/virtualview/c;->b0:Z

    .line 15
    .line 16
    invoke-direct {p0, p4}, Lcom/facebook/react/views/virtualview/c;->N(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final setMode$ReactAndroid_release(Lcom/facebook/react/views/virtualview/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->L:Lcom/facebook/react/views/virtualview/f;

    .line 2
    .line 3
    return-void
.end method

.method public final setModeChangeEmitter$ReactAndroid_release(Lcom/facebook/react/views/virtualview/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->N:Lcom/facebook/react/views/virtualview/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setPrerenderRatio$ReactAndroid_release(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/views/virtualview/c;->O:D

    .line 2
    .line 3
    return-void
.end method

.method public final setRenderState$ReactAndroid_release(Lcom/facebook/react/views/virtualview/i;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/facebook/react/views/virtualview/c;->M:Lcom/facebook/react/views/virtualview/i;

    .line 7
    .line 8
    return-void
.end method

.method public x()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/facebook/react/views/scroll/o;->B(Lcom/facebook/react/views/scroll/o$i;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/facebook/react/views/scroll/o;->y(Lcom/facebook/react/views/scroll/o$f;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/facebook/react/views/virtualview/c;->M()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/facebook/react/views/virtualview/c;->L:Lcom/facebook/react/views/virtualview/f;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/facebook/react/views/virtualview/c;->N:Lcom/facebook/react/views/virtualview/a;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/facebook/react/views/virtualview/c;->T:Landroid/graphics/Rect;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/graphics/Rect;->setEmpty()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/facebook/react/views/virtualview/c;->S:Landroid/view/View;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput v0, p0, Lcom/facebook/react/views/virtualview/c;->W:I

    .line 24
    .line 25
    iput v0, p0, Lcom/facebook/react/views/virtualview/c;->a0:I

    .line 26
    .line 27
    iput-boolean v0, p0, Lcom/facebook/react/views/virtualview/c;->b0:Z

    .line 28
    .line 29
    return-void
.end method
