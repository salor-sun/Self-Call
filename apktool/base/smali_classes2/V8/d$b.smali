.class final LV8/d$b;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV8/d;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:I

.field final synthetic w:LV8/d;


# direct methods
.method constructor <init>(ILV8/d;LQa/e;)V
    .locals 0

    .line 1
    iput p1, p0, LV8/d$b;->v:I

    .line 2
    .line 3
    iput-object p2, p0, LV8/d$b;->w:LV8/d;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, LV8/d$b;

    .line 2
    .line 3
    iget v0, p0, LV8/d$b;->v:I

    .line 4
    .line 5
    iget-object v1, p0, LV8/d$b;->w:LV8/d;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, LV8/d$b;-><init>(ILV8/d;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, LV8/d$b;->u:I

    .line 5
    .line 6
    if-nez v0, :cond_a

    .line 7
    .line 8
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget p1, p0, LV8/d$b;->v:I

    .line 12
    .line 13
    const/4 v0, -0x3

    .line 14
    const/4 v1, 0x1

    .line 15
    const-string v2, "<get-values>(...)"

    .line 16
    .line 17
    if-eq p1, v0, :cond_5

    .line 18
    .line 19
    const/4 v0, -0x2

    .line 20
    const/4 v3, 0x0

    .line 21
    if-eq p1, v0, :cond_3

    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    if-eq p1, v0, :cond_2

    .line 25
    .line 26
    if-eq p1, v1, :cond_0

    .line 27
    .line 28
    goto/16 :goto_6

    .line 29
    .line 30
    :cond_0
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 31
    .line 32
    invoke-static {p1, v1}, LV8/d;->H(LV8/d;Z)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 36
    .line 37
    invoke-static {p1}, LV8/d;->w(LV8/d;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast p1, Ljava/lang/Iterable;

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_9

    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lexpo/modules/audio/AudioPlayer;

    .line 65
    .line 66
    invoke-virtual {v0}, Lexpo/modules/audio/AudioPlayer;->d1()F

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-static {v1}, LSa/b;->b(F)Ljava/lang/Float;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Lexpo/modules/audio/AudioPlayer;->v1(Ljava/lang/Float;)Lxc/w0;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Lexpo/modules/audio/AudioPlayer;->g1()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_1

    .line 82
    .line 83
    invoke-virtual {v0, v3}, Lexpo/modules/audio/AudioPlayer;->r1(Z)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 91
    .line 92
    invoke-interface {v0}, LD1/N;->i()V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 97
    .line 98
    invoke-static {p1, v3}, LV8/d;->H(LV8/d;Z)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 102
    .line 103
    invoke-static {p1}, LV8/d;->w(LV8/d;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-static {p1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    check-cast p1, Ljava/lang/Iterable;

    .line 115
    .line 116
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_9

    .line 125
    .line 126
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Lexpo/modules/audio/AudioPlayer;

    .line 131
    .line 132
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 137
    .line 138
    invoke-interface {v0}, LD1/N;->pause()V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_3
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 143
    .line 144
    invoke-static {p1, v3}, LV8/d;->H(LV8/d;Z)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 148
    .line 149
    invoke-static {p1}, LV8/d;->w(LV8/d;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-static {p1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    check-cast p1, Ljava/lang/Iterable;

    .line 161
    .line 162
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_9

    .line 171
    .line 172
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Lexpo/modules/audio/AudioPlayer;

    .line 177
    .line 178
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    check-cast v2, Landroidx/media3/exoplayer/ExoPlayer;

    .line 183
    .line 184
    invoke-interface {v2}, LD1/N;->v0()Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    if-eqz v2, :cond_4

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Lexpo/modules/audio/AudioPlayer;->r1(Z)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 198
    .line 199
    invoke-interface {v0}, LD1/N;->pause()V

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_5
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 204
    .line 205
    invoke-static {p1}, LV8/d;->v(LV8/d;)Lexpo/modules/audio/InterruptionMode;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    sget-object v0, Lexpo/modules/audio/InterruptionMode;->DUCK_OTHERS:Lexpo/modules/audio/InterruptionMode;

    .line 210
    .line 211
    if-ne p1, v0, :cond_7

    .line 212
    .line 213
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 214
    .line 215
    invoke-static {p1}, LV8/d;->w(LV8/d;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    invoke-static {p1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    check-cast p1, Ljava/lang/Iterable;

    .line 227
    .line 228
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_9

    .line 237
    .line 238
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    check-cast v0, Lexpo/modules/audio/AudioPlayer;

    .line 243
    .line 244
    invoke-virtual {v0}, Lexpo/modules/audio/AudioPlayer;->d1()F

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    check-cast v2, Landroidx/media3/exoplayer/ExoPlayer;

    .line 253
    .line 254
    invoke-interface {v2}, LD1/N;->g0()F

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    cmpg-float v1, v1, v2

    .line 259
    .line 260
    if-nez v1, :cond_6

    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_6
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 268
    .line 269
    invoke-interface {v1}, LD1/N;->g0()F

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    invoke-virtual {v0, v1}, Lexpo/modules/audio/AudioPlayer;->t1(F)V

    .line 274
    .line 275
    .line 276
    :goto_4
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer;

    .line 281
    .line 282
    invoke-virtual {v0}, Lexpo/modules/audio/AudioPlayer;->d1()F

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    const/high16 v2, 0x3f000000    # 0.5f

    .line 287
    .line 288
    mul-float/2addr v0, v2

    .line 289
    invoke-interface {v1, v0}, LD1/N;->m(F)V

    .line 290
    .line 291
    .line 292
    goto :goto_3

    .line 293
    :cond_7
    iget-object p1, p0, LV8/d$b;->w:LV8/d;

    .line 294
    .line 295
    invoke-static {p1}, LV8/d;->w(LV8/d;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    invoke-static {p1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    check-cast p1, Ljava/lang/Iterable;

    .line 307
    .line 308
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    :cond_8
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    if-eqz v0, :cond_9

    .line 317
    .line 318
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    check-cast v0, Lexpo/modules/audio/AudioPlayer;

    .line 323
    .line 324
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    check-cast v2, Landroidx/media3/exoplayer/ExoPlayer;

    .line 329
    .line 330
    invoke-interface {v2}, LD1/N;->v0()Z

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    if-eqz v2, :cond_8

    .line 335
    .line 336
    invoke-virtual {v0, v1}, Lexpo/modules/audio/AudioPlayer;->r1(Z)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0}, Lexpo/modules/kotlin/sharedobjects/SharedRef;->U()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    check-cast v0, Landroidx/media3/exoplayer/ExoPlayer;

    .line 344
    .line 345
    invoke-interface {v0}, LD1/N;->pause()V

    .line 346
    .line 347
    .line 348
    goto :goto_5

    .line 349
    :cond_9
    :goto_6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 350
    .line 351
    return-object p1

    .line 352
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 353
    .line 354
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 355
    .line 356
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LV8/d$b;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LV8/d$b;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LV8/d$b;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LV8/d$b;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
