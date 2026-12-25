.class LR2/D3;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR2/D3$e;,
        LR2/D3$c;,
        LR2/D3$b;,
        LR2/D3$d;
    }
.end annotation


# static fields
.field private static final G:LR2/S6;


# instance fields
.field private A:J

.field private B:Z

.field private C:Lb8/u;

.field private D:Lb8/u;

.field private E:Landroid/os/Bundle;

.field private F:LD1/L;

.field private final a:Ljava/lang/Object;

.field private final b:Landroid/net/Uri;

.field private final c:LR2/D3$c;

.field private final d:LR2/D3$b;

.field private final e:LR2/c3$d;

.field private final f:Landroid/content/Context;

.field private final g:LR2/D6;

.field private final h:LR2/H4;

.field private final i:Ljava/lang/String;

.field private final j:LR2/T6;

.field private final k:LR2/c3;

.field private final l:Landroid/os/Handler;

.field private final m:LG1/g;

.field private final n:Ljava/lang/Runnable;

.field private final o:Landroid/os/Handler;

.field private final p:Z

.field private final q:Z

.field private final r:Lb8/u;

.field private s:LR2/H6;

.field private t:LR2/I6;

.field private u:Landroid/app/PendingIntent;

.field private v:LR2/D3$d;

.field private w:LR2/c3$h;

.field private x:LR2/c3$g;

.field private y:LR2/V4;

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LR2/S6;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LR2/S6;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LR2/D3;->G:LR2/S6;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LR2/c3;Landroid/content/Context;Ljava/lang/String;LD1/N;Landroid/app/PendingIntent;Lb8/u;Lb8/u;Lb8/u;LR2/c3$d;Landroid/os/Bundle;Landroid/os/Bundle;LG1/g;ZZ)V
    .locals 12

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LR2/D3;->a:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "Init "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, " ["

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v1, "AndroidXMedia3/1.8.0"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, "] ["

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    sget-object v1, LG1/Y;->e:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, "]"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "MediaSessionImpl"

    .line 62
    .line 63
    invoke-static {v1, v0}, LG1/v;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, LR2/D3;->k:LR2/c3;

    .line 67
    .line 68
    iput-object p2, p0, LR2/D3;->f:Landroid/content/Context;

    .line 69
    .line 70
    iput-object p3, p0, LR2/D3;->i:Ljava/lang/String;

    .line 71
    .line 72
    move-object/from16 v0, p5

    .line 73
    .line 74
    iput-object v0, p0, LR2/D3;->u:Landroid/app/PendingIntent;

    .line 75
    .line 76
    move-object/from16 v6, p6

    .line 77
    .line 78
    iput-object v6, p0, LR2/D3;->C:Lb8/u;

    .line 79
    .line 80
    move-object/from16 v7, p7

    .line 81
    .line 82
    iput-object v7, p0, LR2/D3;->D:Lb8/u;

    .line 83
    .line 84
    move-object/from16 v0, p8

    .line 85
    .line 86
    iput-object v0, p0, LR2/D3;->r:Lb8/u;

    .line 87
    .line 88
    move-object/from16 v0, p9

    .line 89
    .line 90
    iput-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 91
    .line 92
    move-object/from16 v10, p11

    .line 93
    .line 94
    iput-object v10, p0, LR2/D3;->E:Landroid/os/Bundle;

    .line 95
    .line 96
    move-object/from16 v0, p12

    .line 97
    .line 98
    iput-object v0, p0, LR2/D3;->m:LG1/g;

    .line 99
    .line 100
    move/from16 v5, p13

    .line 101
    .line 102
    iput-boolean v5, p0, LR2/D3;->p:Z

    .line 103
    .line 104
    move/from16 v0, p14

    .line 105
    .line 106
    iput-boolean v0, p0, LR2/D3;->q:Z

    .line 107
    .line 108
    new-instance v11, LR2/D6;

    .line 109
    .line 110
    invoke-direct {v11, p0}, LR2/D6;-><init>(LR2/D3;)V

    .line 111
    .line 112
    .line 113
    iput-object v11, p0, LR2/D3;->g:LR2/D6;

    .line 114
    .line 115
    new-instance v0, Landroid/os/Handler;

    .line 116
    .line 117
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 122
    .line 123
    .line 124
    iput-object v0, p0, LR2/D3;->o:Landroid/os/Handler;

    .line 125
    .line 126
    invoke-interface/range {p4 .. p4}, LD1/N;->O0()Landroid/os/Looper;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    new-instance v3, Landroid/os/Handler;

    .line 131
    .line 132
    invoke-direct {v3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 133
    .line 134
    .line 135
    iput-object v3, p0, LR2/D3;->l:Landroid/os/Handler;

    .line 136
    .line 137
    sget-object v1, LR2/H6;->F:LR2/H6;

    .line 138
    .line 139
    iput-object v1, p0, LR2/D3;->s:LR2/H6;

    .line 140
    .line 141
    new-instance v1, LR2/D3$c;

    .line 142
    .line 143
    invoke-direct {v1, p0, v0}, LR2/D3$c;-><init>(LR2/D3;Landroid/os/Looper;)V

    .line 144
    .line 145
    .line 146
    iput-object v1, p0, LR2/D3;->c:LR2/D3$c;

    .line 147
    .line 148
    new-instance v1, LR2/D3$b;

    .line 149
    .line 150
    invoke-direct {v1, p0, v0}, LR2/D3$b;-><init>(LR2/D3;Landroid/os/Looper;)V

    .line 151
    .line 152
    .line 153
    iput-object v1, p0, LR2/D3;->d:LR2/D3$b;

    .line 154
    .line 155
    new-instance v0, Landroid/net/Uri$Builder;

    .line 156
    .line 157
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 158
    .line 159
    .line 160
    const-class v1, LR2/D3;

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v0, p3}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 175
    .line 176
    .line 177
    move-result-wide v0

    .line 178
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {p3, v0}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 183
    .line 184
    .line 185
    move-result-object p3

    .line 186
    invoke-virtual {p3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    iput-object v2, p0, LR2/D3;->b:Landroid/net/Uri;

    .line 191
    .line 192
    new-instance p3, LR2/c3$e$a;

    .line 193
    .line 194
    invoke-direct {p3, p1}, LR2/c3$e$a;-><init>(LR2/c3;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p3}, LR2/c3$e$a;->a()LR2/c3$e;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    new-instance v0, LR2/H4;

    .line 202
    .line 203
    iget-object v8, p1, LR2/c3$e;->b:LR2/P6;

    .line 204
    .line 205
    iget-object v9, p1, LR2/c3$e;->c:LD1/N$b;

    .line 206
    .line 207
    move-object v1, p0

    .line 208
    move-object/from16 v4, p10

    .line 209
    .line 210
    invoke-direct/range {v0 .. v10}, LR2/H4;-><init>(LR2/D3;Landroid/net/Uri;Landroid/os/Handler;Landroid/os/Bundle;ZLb8/u;Lb8/u;LR2/P6;LD1/N$b;Landroid/os/Bundle;)V

    .line 211
    .line 212
    .line 213
    move-object p3, v3

    .line 214
    iput-object v0, p0, LR2/D3;->h:LR2/H4;

    .line 215
    .line 216
    invoke-virtual {v0}, LR2/H4;->G0()LS2/n;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {v0}, LS2/n;->e()LS2/n$j;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {v0}, LS2/n$j;->e()Landroid/media/session/MediaSession$Token;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    new-instance v0, LR2/T6;

    .line 229
    .line 230
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    const/4 v4, 0x5

    .line 235
    invoke-virtual {p2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    const/4 v2, 0x0

    .line 240
    const v3, 0x3c14dd2c

    .line 241
    .line 242
    .line 243
    move-object/from16 v7, p10

    .line 244
    .line 245
    move-object v6, v11

    .line 246
    invoke-direct/range {v0 .. v8}, LR2/T6;-><init>(IIIILjava/lang/String;LR2/r;Landroid/os/Bundle;Landroid/media/session/MediaSession$Token;)V

    .line 247
    .line 248
    .line 249
    iput-object v0, p0, LR2/D3;->j:LR2/T6;

    .line 250
    .line 251
    new-instance p2, LR2/I6;

    .line 252
    .line 253
    move-object/from16 v0, p4

    .line 254
    .line 255
    invoke-direct {p2, v0}, LR2/I6;-><init>(LD1/N;)V

    .line 256
    .line 257
    .line 258
    iput-object p2, p0, LR2/D3;->t:LR2/I6;

    .line 259
    .line 260
    new-instance v0, LR2/u3;

    .line 261
    .line 262
    invoke-direct {v0, p0, p2}, LR2/u3;-><init>(LR2/D3;LR2/I6;)V

    .line 263
    .line 264
    .line 265
    invoke-static {p3, v0}, LG1/Y;->f1(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 266
    .line 267
    .line 268
    const-wide/16 v0, 0xbb8

    .line 269
    .line 270
    iput-wide v0, p0, LR2/D3;->A:J

    .line 271
    .line 272
    new-instance p2, LR2/v3;

    .line 273
    .line 274
    invoke-direct {p2, p0}, LR2/v3;-><init>(LR2/D3;)V

    .line 275
    .line 276
    .line 277
    iput-object p2, p0, LR2/D3;->n:Ljava/lang/Runnable;

    .line 278
    .line 279
    new-instance p2, LR2/w3;

    .line 280
    .line 281
    invoke-direct {p2, p0}, LR2/w3;-><init>(LR2/D3;)V

    .line 282
    .line 283
    .line 284
    invoke-static {p3, p2}, LG1/Y;->f1(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 285
    .line 286
    .line 287
    return-void
.end method

.method static synthetic A(LR2/D3;LR2/H6;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LR2/D3;->S(LR2/H6;ZZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic B(LR2/D3;)LR2/H6;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/D3;->s:LR2/H6;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic C(LR2/D3;LR2/H6;)LR2/H6;
    .locals 0

    .line 1
    iput-object p1, p0, LR2/D3;->s:LR2/H6;

    .line 2
    .line 3
    return-object p1
.end method

.method static synthetic D(LR2/D3;)LR2/D3$c;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/D3;->c:LR2/D3$c;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic E(LR2/D3;LR2/D3$e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR2/D3;->U(LR2/D3$e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic F(LR2/D3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LR2/D3;->N0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic G(LR2/D3;LD1/N$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR2/D3;->o0(LD1/N$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic H(LR2/D3;)LR2/D6;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic I(LR2/D3;Landroid/view/KeyEvent;ZZ)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LR2/D3;->K(Landroid/view/KeyEvent;ZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic J(LR2/D3;)LR2/H4;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/D3;->h:LR2/H4;

    .line 2
    .line 3
    return-object p0
.end method

.method private K(Landroid/view/KeyEvent;ZZ)Z
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->k:LR2/c3;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/c3;->h()LR2/c3$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LR2/c3$g;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/16 v1, 0x55

    .line 18
    .line 19
    if-eq p1, v1, :cond_0

    .line 20
    .line 21
    const/16 v1, 0x4f

    .line 22
    .line 23
    if-ne p1, v1, :cond_1

    .line 24
    .line 25
    :cond_0
    if-eqz p2, :cond_1

    .line 26
    .line 27
    const/16 p1, 0x57

    .line 28
    .line 29
    :cond_1
    const/16 p2, 0x7e

    .line 30
    .line 31
    if-eq p1, p2, :cond_6

    .line 32
    .line 33
    const/16 p2, 0x7f

    .line 34
    .line 35
    if-eq p1, p2, :cond_5

    .line 36
    .line 37
    const/16 p2, 0x110

    .line 38
    .line 39
    if-eq p1, p2, :cond_4

    .line 40
    .line 41
    const/16 p2, 0x111

    .line 42
    .line 43
    if-eq p1, p2, :cond_3

    .line 44
    .line 45
    packed-switch p1, :pswitch_data_0

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    return p1

    .line 50
    :pswitch_0
    new-instance p1, LR2/h3;

    .line 51
    .line 52
    invoke-direct {p1, p0, v0}, LR2/h3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :pswitch_1
    new-instance p1, LR2/i3;

    .line 57
    .line 58
    invoke-direct {p1, p0, v0}, LR2/i3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :pswitch_2
    new-instance p1, LR2/j3;

    .line 63
    .line 64
    invoke-direct {p1, p0, v0}, LR2/j3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :pswitch_3
    invoke-virtual {p0}, LR2/D3;->j0()LR2/I6;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, LR2/I6;->a0()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_2

    .line 77
    .line 78
    new-instance p1, LR2/y3;

    .line 79
    .line 80
    invoke-direct {p1, p0, v0}, LR2/y3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    new-instance p1, LR2/z3;

    .line 85
    .line 86
    invoke-direct {p1, p0, v0}, LR2/z3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    :pswitch_4
    new-instance p1, LR2/g3;

    .line 91
    .line 92
    invoke-direct {p1, p0, v0}, LR2/g3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    :pswitch_5
    new-instance p1, LR2/f3;

    .line 97
    .line 98
    invoke-direct {p1, p0, v0}, LR2/f3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_5
    new-instance p1, LR2/B3;

    .line 103
    .line 104
    invoke-direct {p1, p0, v0}, LR2/B3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_6
    new-instance p1, LR2/A3;

    .line 109
    .line 110
    invoke-direct {p1, p0, v0}, LR2/A3;-><init>(LR2/D3;LR2/c3$g;)V

    .line 111
    .line 112
    .line 113
    :goto_0
    invoke-virtual {p0}, LR2/D3;->X()Landroid/os/Handler;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    new-instance v1, LR2/k3;

    .line 118
    .line 119
    invoke-direct {v1, p0, p3, v0, p1}, LR2/k3;-><init>(LR2/D3;ZLR2/c3$g;Ljava/lang/Runnable;)V

    .line 120
    .line 121
    .line 122
    invoke-static {p2, v1}, LG1/Y;->f1(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 123
    .line 124
    .line 125
    const/4 p1, 0x1

    .line 126
    return p1

    .line 127
    :pswitch_data_0
    .packed-switch 0x55
        :pswitch_3
        :pswitch_2
        :pswitch_5
        :pswitch_4
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private K0(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LR2/D3;->X()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, LG1/Y;->f1(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private N0()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/D3;->l:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, LR2/D3;->n:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, LR2/D3;->q:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-wide v0, p0, LR2/D3;->A:J

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    cmp-long v0, v0, v2

    .line 17
    .line 18
    if-lez v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, LR2/D3;->t:LR2/I6;

    .line 21
    .line 22
    invoke-virtual {v0}, LR2/I6;->v0()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, LR2/D3;->t:LR2/I6;

    .line 29
    .line 30
    invoke-virtual {v0}, LR2/I6;->d()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, LR2/D3;->l:Landroid/os/Handler;

    .line 37
    .line 38
    iget-object v1, p0, LR2/D3;->n:Ljava/lang/Runnable;

    .line 39
    .line 40
    iget-wide v2, p0, LR2/D3;->A:J

    .line 41
    .line 42
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method static P(LD1/N$b;)LD1/N$b;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    sget-object v0, LD1/N$b;->b:LD1/N$b;

    .line 6
    .line 7
    invoke-virtual {v0}, LD1/N$b;->b()LD1/N$b$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x10

    .line 12
    .line 13
    invoke-virtual {p0, v1}, LD1/N$b;->c(I)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 20
    .line 21
    .line 22
    :cond_1
    const/16 v1, 0x11

    .line 23
    .line 24
    invoke-virtual {p0, v1}, LD1/N$b;->c(I)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0, v1}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 31
    .line 32
    .line 33
    :cond_2
    const/16 v1, 0x12

    .line 34
    .line 35
    invoke-virtual {p0, v1}, LD1/N$b;->c(I)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0, v1}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 42
    .line 43
    .line 44
    :cond_3
    const/16 v1, 0x15

    .line 45
    .line 46
    invoke-virtual {p0, v1}, LD1/N$b;->c(I)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    invoke-virtual {v0, v1}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 53
    .line 54
    .line 55
    :cond_4
    const/16 v1, 0x16

    .line 56
    .line 57
    invoke-virtual {p0, v1}, LD1/N$b;->c(I)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    invoke-virtual {v0, v1}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 64
    .line 65
    .line 66
    :cond_5
    const/16 v1, 0x17

    .line 67
    .line 68
    invoke-virtual {p0, v1}, LD1/N$b;->c(I)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    invoke-virtual {v0, v1}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 75
    .line 76
    .line 77
    :cond_6
    const/16 v1, 0x1e

    .line 78
    .line 79
    invoke-virtual {p0, v1}, LD1/N$b;->c(I)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    invoke-virtual {v0, v1}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 86
    .line 87
    .line 88
    :cond_7
    const/16 v1, 0x20

    .line 89
    .line 90
    invoke-virtual {p0, v1}, LD1/N$b;->c(I)Z

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-eqz p0, :cond_8

    .line 95
    .line 96
    invoke-virtual {v0, v1}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 97
    .line 98
    .line 99
    :cond_8
    invoke-virtual {v0}, LD1/N$b$a;->f()LD1/N$b;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0
.end method

.method static Q(LR2/H6;LD1/L;)LR2/H6;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    invoke-virtual {v0, v1, v2}, LR2/H6;->l(ILD1/L;)LR2/H6;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, LR2/R6;

    .line 11
    .line 12
    iget-object v0, v0, LR2/H6;->c:LR2/R6;

    .line 13
    .line 14
    iget-object v3, v0, LR2/R6;->a:LD1/N$e;

    .line 15
    .line 16
    iget-boolean v4, v0, LR2/R6;->b:Z

    .line 17
    .line 18
    iget-wide v5, v0, LR2/R6;->c:J

    .line 19
    .line 20
    iget-wide v7, v0, LR2/R6;->d:J

    .line 21
    .line 22
    iget-wide v14, v0, LR2/R6;->h:J

    .line 23
    .line 24
    iget-wide v9, v0, LR2/R6;->i:J

    .line 25
    .line 26
    const-wide/16 v18, 0x0

    .line 27
    .line 28
    move-wide/from16 v16, v9

    .line 29
    .line 30
    const-wide/16 v9, 0x0

    .line 31
    .line 32
    const/4 v11, 0x0

    .line 33
    const-wide/16 v12, 0x0

    .line 34
    .line 35
    invoke-direct/range {v2 .. v19}, LR2/R6;-><init>(LD1/N$e;ZJJJIJJJJ)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, LR2/H6;->s(LR2/R6;)LR2/H6;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method private R(LR2/R6;)V
    .locals 7

    .line 1
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D6;->N3()LR2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LR2/g;->j()Lb8/u;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_1

    .line 17
    .line 18
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, LR2/c3$g;

    .line 23
    .line 24
    invoke-virtual {v0, v3}, LR2/g;->l(LR2/c3$g;)LD1/L;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    const/16 v4, 0x10

    .line 32
    .line 33
    invoke-virtual {v0, v3, v4}, LR2/g;->q(LR2/c3$g;I)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/16 v5, 0x11

    .line 38
    .line 39
    invoke-virtual {v0, v3, v5}, LR2/g;->q(LR2/c3$g;I)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    new-instance v6, LR2/l3;

    .line 44
    .line 45
    invoke-direct {v6, p1, v4, v5, v3}, LR2/l3;-><init>(LR2/R6;ZZLR2/c3$g;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v3, v6}, LR2/D3;->V(LR2/c3$g;LR2/D3$e;)V

    .line 49
    .line 50
    .line 51
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    :try_start_0
    iget-object v0, p0, LR2/D3;->h:LR2/H4;

    .line 55
    .line 56
    invoke-virtual {v0}, LR2/H4;->D0()LR2/c3$f;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const/4 v5, 0x1

    .line 61
    const/4 v6, 0x0

    .line 62
    const/4 v2, 0x0

    .line 63
    const/4 v4, 0x1

    .line 64
    move-object v3, p1

    .line 65
    invoke-interface/range {v1 .. v6}, LR2/c3$f;->v(ILR2/R6;ZZI)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :catch_0
    move-exception v0

    .line 70
    move-object p1, v0

    .line 71
    const-string v0, "MediaSessionImpl"

    .line 72
    .line 73
    const-string v1, "Exception in using media1 API"

    .line 74
    .line 75
    invoke-static {v0, v1, p1}, LG1/v;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private R0(LR2/I6;LR2/I6;)V
    .locals 1

    .line 1
    iput-object p2, p0, LR2/D3;->t:LR2/I6;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LR2/D3;->v:LR2/D3$d;

    .line 6
    .line 7
    invoke-static {v0}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LD1/N$d;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LR2/I6;->O(LD1/N$d;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    new-instance v0, LR2/D3$d;

    .line 17
    .line 18
    invoke-direct {v0, p0, p2}, LR2/D3$d;-><init>(LR2/D3;LR2/I6;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v0}, LR2/I6;->D(LD1/N$d;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LR2/D3;->v:LR2/D3$d;

    .line 25
    .line 26
    new-instance v0, LR2/x3;

    .line 27
    .line 28
    invoke-direct {v0, p1, p2}, LR2/x3;-><init>(LR2/I6;LR2/I6;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0, v0}, LR2/D3;->U(LR2/D3$e;)V

    .line 32
    .line 33
    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, LR2/D3;->h:LR2/H4;

    .line 37
    .line 38
    invoke-virtual {p1}, LR2/H4;->X0()V

    .line 39
    .line 40
    .line 41
    :cond_1
    invoke-virtual {p2}, LR2/I6;->S0()LR2/H6;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LR2/D3;->s:LR2/H6;

    .line 46
    .line 47
    invoke-virtual {p2}, LR2/I6;->Z()LD1/N$b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {p0, p1}, LR2/D3;->o0(LD1/N$b;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private S(LR2/H6;ZZ)V
    .locals 12

    .line 1
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LR2/D6;->L3(LR2/H6;)LR2/H6;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 8
    .line 9
    invoke-virtual {v0}, LR2/D6;->N3()LR2/g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LR2/g;->j()Lb8/u;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-ge v3, v0, :cond_5

    .line 24
    .line 25
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    move-object v4, v0

    .line 30
    check-cast v4, LR2/c3$g;

    .line 31
    .line 32
    :try_start_0
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 33
    .line 34
    invoke-virtual {v0}, LR2/D6;->N3()LR2/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, v4}, LR2/g;->n(LR2/c3$g;)LR2/N6;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    invoke-virtual {v5}, LR2/N6;->c()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    move v7, v5

    .line 49
    goto :goto_1

    .line 50
    :catch_0
    move-exception v0

    .line 51
    move v10, p2

    .line 52
    move v11, p3

    .line 53
    goto :goto_4

    .line 54
    :catch_1
    move v10, p2

    .line 55
    move v11, p3

    .line 56
    goto :goto_5

    .line 57
    :cond_0
    invoke-virtual {p0, v4}, LR2/D3;->q0(LR2/c3$g;)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-nez v5, :cond_1

    .line 62
    .line 63
    goto/16 :goto_7

    .line 64
    .line 65
    :cond_1
    move v7, v2

    .line 66
    :goto_1
    invoke-virtual {v0, v4}, LR2/g;->m(LR2/c3$g;)LR2/H6;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    if-eqz v5, :cond_2

    .line 71
    .line 72
    move v10, p2

    .line 73
    move v11, p3

    .line 74
    goto :goto_6

    .line 75
    :cond_2
    invoke-virtual {v0, v4}, LR2/g;->l(LR2/c3$g;)LD1/L;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    if-eqz v6, :cond_3

    .line 80
    .line 81
    invoke-static {p1, v6}, LR2/D3;->Q(LR2/H6;LD1/L;)LR2/H6;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v0, v4, v5}, LR2/g;->w(LR2/c3$g;LR2/H6;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    invoke-virtual {v0, v4}, LR2/g;->i(LR2/c3$g;)LD1/N$b;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p0}, LR2/D3;->j0()LR2/I6;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {v6}, LR2/I6;->Z()LD1/N$b;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-static {v0, v6}, LR2/G6;->f(LD1/N$b;LD1/N$b;)LD1/N$b;

    .line 101
    .line 102
    .line 103
    move-result-object v9

    .line 104
    invoke-virtual {v4}, LR2/c3$g;->c()LR2/c3$f;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    move-object v6, v0

    .line 113
    check-cast v6, LR2/c3$f;
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 114
    .line 115
    if-nez v5, :cond_4

    .line 116
    .line 117
    move-object v8, p1

    .line 118
    :goto_2
    move v10, p2

    .line 119
    move v11, p3

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    move-object v8, v5

    .line 122
    goto :goto_2

    .line 123
    :goto_3
    :try_start_1
    invoke-interface/range {v6 .. v11}, LR2/c3$f;->h(ILR2/H6;LD1/N$b;ZZ)V
    :try_end_1
    .catch Landroid/os/DeadObjectException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    .line 124
    .line 125
    .line 126
    goto :goto_6

    .line 127
    :catch_2
    move-exception v0

    .line 128
    :goto_4
    new-instance p2, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string p3, "Exception in "

    .line 134
    .line 135
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    const-string p3, "MediaSessionImpl"

    .line 146
    .line 147
    invoke-static {p3, p2, v0}, LG1/v;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 148
    .line 149
    .line 150
    goto :goto_6

    .line 151
    :catch_3
    :goto_5
    invoke-direct {p0, v4}, LR2/D3;->z0(LR2/c3$g;)V

    .line 152
    .line 153
    .line 154
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 155
    .line 156
    move p2, v10

    .line 157
    move p3, v11

    .line 158
    goto/16 :goto_0

    .line 159
    .line 160
    :cond_5
    :goto_7
    return-void
.end method

.method private T(LR2/c3$g;LR2/D3$e;)Lcom/google/common/util/concurrent/o;
    .locals 4

    .line 1
    const/16 v0, -0x64

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LR2/D3;->g:LR2/D6;

    .line 4
    .line 5
    invoke-virtual {v1}, LR2/D6;->N3()LR2/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, LR2/g;->n(LR2/c3$g;)LR2/N6;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object v2, LR2/D3;->G:LR2/S6;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, LR2/N6;->a(Ljava/lang/Object;)LR2/N6$a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, LR2/N6$a;->K()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {p0, p1}, LR2/D3;->q0(LR2/c3$g;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    new-instance p2, LR2/S6;

    .line 35
    .line 36
    invoke-direct {p2, v0}, LR2/S6;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {p2}, Lcom/google/common/util/concurrent/i;->d(Ljava/lang/Object;)Lcom/google/common/util/concurrent/o;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_1
    new-instance v1, LR2/S6;

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-direct {v1, v2}, LR2/S6;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {v1}, Lcom/google/common/util/concurrent/i;->d(Ljava/lang/Object;)Lcom/google/common/util/concurrent/o;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :goto_0
    invoke-virtual {p1}, LR2/c3$g;->c()LR2/c3$f;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    invoke-interface {p2, v3, v2}, LR2/D3$e;->a(LR2/c3$f;I)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    :cond_2
    return-object v1

    .line 64
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v1, "Exception in "

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const-string v0, "MediaSessionImpl"

    .line 82
    .line 83
    invoke-static {v0, p1, p2}, LG1/v;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    new-instance p1, LR2/S6;

    .line 87
    .line 88
    const/4 p2, -0x1

    .line 89
    invoke-direct {p1, p2}, LR2/S6;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-static {p1}, Lcom/google/common/util/concurrent/i;->d(Ljava/lang/Object;)Lcom/google/common/util/concurrent/o;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1

    .line 97
    :catch_1
    invoke-direct {p0, p1}, LR2/D3;->z0(LR2/c3$g;)V

    .line 98
    .line 99
    .line 100
    new-instance p1, LR2/S6;

    .line 101
    .line 102
    invoke-direct {p1, v0}, LR2/S6;-><init>(I)V

    .line 103
    .line 104
    .line 105
    invoke-static {p1}, Lcom/google/common/util/concurrent/i;->d(Ljava/lang/Object;)Lcom/google/common/util/concurrent/o;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    return-object p1
.end method

.method private U(LR2/D3$e;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LR2/D3;->h:LR2/H4;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/H4;->D0()LR2/c3$f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {p1, v0, v1}, LR2/D3$e;->a(LR2/c3$f;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_0
    move-exception p1

    .line 13
    const-string v0, "MediaSessionImpl"

    .line 14
    .line 15
    const-string v1, "Exception in using media1 API"

    .line 16
    .line 17
    invoke-static {v0, v1, p1}, LG1/v;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private U0()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LR2/D3;->l:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v1, "Player callback method is called from a wrong thread. See javadoc of MediaSession for details."

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public static synthetic a(LR2/O6;Landroid/os/Bundle;LR2/c3$f;I)V
    .locals 0

    .line 1
    invoke-interface {p2, p3, p0, p1}, LR2/c3$f;->d(ILR2/O6;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LR2/D3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LR2/D3;->N0()V

    return-void
.end method

.method public static synthetic c(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->T3(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic d(LR2/D3;LR2/c3$f;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LR2/D3;->s:LR2/H6;

    .line 2
    .line 3
    iget-object p0, p0, LR2/H6;->q:LD1/o;

    .line 4
    .line 5
    invoke-interface {p1, p2, p0}, LR2/c3$f;->m(ILD1/o;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic e(LR2/D3;ZLR2/c3$g;Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    new-instance p1, LR2/O6;

    .line 7
    .line 8
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 9
    .line 10
    const-string v1, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"

    .line 11
    .line 12
    invoke-direct {p1, v1, v0}, LR2/O6;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, p1, v0}, LR2/D3;->O0(LR2/c3$g;LR2/O6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/o;

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 22
    .line 23
    invoke-virtual {p0}, LR2/D6;->N3()LR2/g;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, p2}, LR2/g;->h(LR2/c3$g;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic f(LR2/I6;LR2/I6;LR2/c3$f;I)V
    .locals 0

    .line 1
    invoke-interface {p2, p3, p0, p1}, LR2/c3$f;->y(ILR2/I6;LR2/I6;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->S3(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic h(LR2/D3;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->v:LR2/D3$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LR2/D3;->t:LR2/I6;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LR2/I6;->O(LD1/N$d;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static synthetic i(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->X3(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic j(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->Z3(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic k(LR2/D3;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->w:LR2/c3$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LR2/D3;->k:LR2/c3;

    .line 6
    .line 7
    invoke-interface {v0, p0}, LR2/c3$h;->a(LR2/c3;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static synthetic l(LD1/N$b;LR2/c3$f;I)V
    .locals 0

    .line 1
    invoke-interface {p1, p2, p0}, LR2/c3$f;->r(ILD1/N$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(LR2/D3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LR2/D3;->v0()V

    return-void
.end method

.method public static synthetic n(LR2/D3;Lcom/google/common/util/concurrent/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LR2/D3;->D0()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1, p0}, Lcom/google/common/util/concurrent/v;->E(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic o(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->S3(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private o0(LD1/N$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->c:LR2/D3$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, v1}, LR2/D3$c;->b(ZZ)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LR2/m3;

    .line 8
    .line 9
    invoke-direct {v0, p1}, LR2/m3;-><init>(LD1/N$b;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LR2/D3;->W(LR2/D3$e;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, LR2/n3;

    .line 16
    .line 17
    invoke-direct {p1, p0}, LR2/n3;-><init>(LR2/D3;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, p1}, LR2/D3;->U(LR2/D3$e;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic p(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->a4(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic q(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->h4(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic r(LR2/D3;LR2/c3$g;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/D3;->x:LR2/c3$g;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, LR2/D3;->x:LR2/c3$g;

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic s(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->Y3(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic t(LR2/D3;LR2/I6;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1}, LR2/D3;->R0(LR2/I6;LR2/I6;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static synthetic u(Lb8/u;LR2/c3$f;I)V
    .locals 0

    .line 1
    invoke-interface {p1, p2, p0}, LR2/c3$f;->k(ILjava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(LR2/R6;ZZLR2/c3$g;LR2/c3$f;I)V
    .locals 1

    .line 1
    invoke-virtual {p3}, LR2/c3$g;->e()I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    move v0, p2

    .line 6
    move-object p2, p0

    .line 7
    move-object p0, p4

    .line 8
    move p4, v0

    .line 9
    move v0, p3

    .line 10
    move p3, p1

    .line 11
    move p1, p5

    .line 12
    move p5, v0

    .line 13
    invoke-interface/range {p0 .. p5}, LR2/c3$f;->v(ILR2/R6;ZZI)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private v0()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, LR2/D3;->z:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    iget-object v0, p0, LR2/D3;->t:LR2/I6;

    .line 14
    .line 15
    invoke-virtual {v0}, LR2/I6;->U0()LR2/R6;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, LR2/D3;->c:LR2/D3$c;

    .line 20
    .line 21
    invoke-virtual {v1}, LR2/D3$c;->a()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    iget-object v1, p0, LR2/D3;->s:LR2/H6;

    .line 28
    .line 29
    iget-object v1, v1, LR2/H6;->c:LR2/R6;

    .line 30
    .line 31
    invoke-static {v0, v1}, LR2/G6;->b(LR2/R6;LR2/R6;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-direct {p0, v0}, LR2/D3;->R(LR2/R6;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-direct {p0}, LR2/D3;->N0()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    throw v1
.end method

.method public static synthetic w(LR2/D3;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR2/D3;->K0(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic x(LR2/D3;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, LR2/D6;->T3(LR2/c3$g;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method static synthetic y(LR2/D3;)LR2/I6;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/D3;->t:LR2/I6;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic z(LR2/D3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LR2/D3;->U0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private z0(LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D6;->N3()LR2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LR2/g;->t(LR2/c3$g;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public A0(LR2/c3$g;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LR2/D3;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->u0(LR2/c3$g;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, LR2/D3;->r0(LR2/c3$g;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, LR2/D3;->B:Z

    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 22
    .line 23
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, LR2/c3$d;->h(LR2/c3;LR2/c3$g;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method B0(LR2/c3$g;Landroid/content/Intent;)Z
    .locals 8

    .line 1
    invoke-static {p2}, LR2/n;->c(Landroid/content/Intent;)Landroid/view/KeyEvent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, "android.intent.action.MEDIA_BUTTON"

    .line 14
    .line 15
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz v2, :cond_b

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, LR2/D3;->f:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_b

    .line 39
    .line 40
    :cond_0
    if-eqz v0, :cond_b

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getAction()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    goto/16 :goto_3

    .line 49
    .line 50
    :cond_1
    invoke-direct {p0}, LR2/D3;->U0()V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, LR2/D3;->e:LR2/c3$d;

    .line 54
    .line 55
    iget-object v2, p0, LR2/D3;->k:LR2/c3;

    .line 56
    .line 57
    invoke-interface {v1, v2, p1, p2}, LR2/c3$d;->l(LR2/c3;LR2/c3$g;Landroid/content/Intent;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    const/4 v2, 0x1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    return v2

    .line 65
    :cond_2
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    iget-object v4, p0, LR2/D3;->f:Landroid/content/Context;

    .line 70
    .line 71
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    const-string v5, "android.software.leanback"

    .line 76
    .line 77
    invoke-virtual {v4, v5}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    const/16 v5, 0x55

    .line 82
    .line 83
    const/16 v6, 0x4f

    .line 84
    .line 85
    if-eq v1, v6, :cond_3

    .line 86
    .line 87
    if-eq v1, v5, :cond_3

    .line 88
    .line 89
    iget-object v4, p0, LR2/D3;->d:LR2/D3$b;

    .line 90
    .line 91
    invoke-virtual {v4}, LR2/D3$b;->c()V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    if-nez v4, :cond_6

    .line 96
    .line 97
    invoke-virtual {p1}, LR2/c3$g;->d()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_6

    .line 102
    .line 103
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_4

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_4
    iget-object v4, p0, LR2/D3;->d:LR2/D3$b;

    .line 111
    .line 112
    invoke-virtual {v4}, LR2/D3$b;->d()Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_5

    .line 117
    .line 118
    iget-object v4, p0, LR2/D3;->d:LR2/D3$b;

    .line 119
    .line 120
    invoke-virtual {v4}, LR2/D3$b;->b()Ljava/lang/Runnable;

    .line 121
    .line 122
    .line 123
    move v4, v2

    .line 124
    goto :goto_2

    .line 125
    :cond_5
    iget-object p2, p0, LR2/D3;->d:LR2/D3$b;

    .line 126
    .line 127
    invoke-virtual {p2, p1, v0}, LR2/D3$b;->e(LR2/c3$g;Landroid/view/KeyEvent;)V

    .line 128
    .line 129
    .line 130
    return v2

    .line 131
    :cond_6
    :goto_0
    iget-object v4, p0, LR2/D3;->d:LR2/D3$b;

    .line 132
    .line 133
    invoke-virtual {v4}, LR2/D3$b;->c()V

    .line 134
    .line 135
    .line 136
    :goto_1
    move v4, v3

    .line 137
    :goto_2
    invoke-virtual {p0}, LR2/D3;->s0()Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-nez v7, :cond_a

    .line 142
    .line 143
    if-eq v1, v5, :cond_7

    .line 144
    .line 145
    if-ne v1, v6, :cond_8

    .line 146
    .line 147
    :cond_7
    if-eqz v4, :cond_8

    .line 148
    .line 149
    iget-object p1, p0, LR2/D3;->h:LR2/H4;

    .line 150
    .line 151
    invoke-virtual {p1}, LR2/H4;->z()V

    .line 152
    .line 153
    .line 154
    return v2

    .line 155
    :cond_8
    invoke-virtual {p1}, LR2/c3$g;->d()I

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_9

    .line 160
    .line 161
    iget-object p1, p0, LR2/D3;->h:LR2/H4;

    .line 162
    .line 163
    invoke-virtual {p1}, LR2/H4;->G0()LS2/n;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, LS2/n;->b()LS2/j;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1, v0}, LS2/j;->c(Landroid/view/KeyEvent;)Z

    .line 172
    .line 173
    .line 174
    return v2

    .line 175
    :cond_9
    return v3

    .line 176
    :cond_a
    const-string p1, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"

    .line 177
    .line 178
    invoke-virtual {p2, p1, v3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    invoke-direct {p0, v0, v4, p1}, LR2/D3;->K(Landroid/view/KeyEvent;ZZ)Z

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    return p1

    .line 187
    :cond_b
    :goto_3
    return v3
.end method

.method C0()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->o:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LR2/q3;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LR2/q3;-><init>(LR2/D3;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, LG1/Y;->f1(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method D0()Z
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/google/common/util/concurrent/v;->I()Lcom/google/common/util/concurrent/v;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LR2/D3;->o:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance v2, LR2/t3;

    .line 18
    .line 19
    invoke-direct {v2, p0, v0}, LR2/t3;-><init>(LR2/D3;Lcom/google/common/util/concurrent/v;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :try_start_0
    invoke-virtual {v0}, Lcom/google/common/util/concurrent/v;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    return v0

    .line 36
    :catch_0
    move-exception v0

    .line 37
    goto :goto_0

    .line 38
    :catch_1
    move-exception v0

    .line 39
    :goto_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    throw v1

    .line 45
    :cond_0
    iget-object v0, p0, LR2/D3;->w:LR2/c3$h;

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 50
    .line 51
    invoke-interface {v0, v1}, LR2/c3$h;->b(LR2/c3;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    return v0

    .line 56
    :cond_1
    const/4 v0, 0x1

    .line 57
    return v0
.end method

.method public E0(LR2/c3$g;I)I
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 2
    .line 3
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->M0(LR2/c3$g;)LR2/c3$g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, v1, p1, p2}, LR2/c3$d;->m(LR2/c3;LR2/c3$g;I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected F0(LR2/c3$g;LD1/N$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 2
    .line 3
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->M0(LR2/c3$g;)LR2/c3$g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, v1, p1, p2}, LR2/c3$d;->c(LR2/c3;LR2/c3$g;LD1/N$b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public G0(LR2/c3$g;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LR2/D3;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->u0(LR2/c3$g;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 13
    .line 14
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 15
    .line 16
    invoke-interface {v0, v1, p1}, LR2/c3$d;->k(LR2/c3;LR2/c3$g;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method protected H0(LR2/c3$g;Ljava/util/List;IJ)Lcom/google/common/util/concurrent/o;
    .locals 7

    .line 1
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 2
    .line 3
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->M0(LR2/c3$g;)LR2/c3$g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-wide v5, p4

    .line 12
    invoke-interface/range {v0 .. v6}, LR2/c3$d;->g(LR2/c3;LR2/c3$g;Ljava/util/List;IJ)Lcom/google/common/util/concurrent/o;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string p2, "Callback.onSetMediaItems must return a non-null future"

    .line 17
    .line 18
    invoke-static {p1, p2}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/google/common/util/concurrent/o;

    .line 23
    .line 24
    return-object p1
.end method

.method public I0(LR2/c3$g;LD1/O;)Lcom/google/common/util/concurrent/o;
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 2
    .line 3
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->M0(LR2/c3$g;)LR2/c3$g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, v1, p1, p2}, LR2/c3$d;->i(LR2/c3;LR2/c3$g;LD1/O;)Lcom/google/common/util/concurrent/o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "Callback.onSetRating must return non-null future"

    .line 14
    .line 15
    invoke-static {p1, p2}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/common/util/concurrent/o;

    .line 20
    .line 21
    return-object p1
.end method

.method public J0(LR2/c3$g;Ljava/lang/String;LD1/O;)Lcom/google/common/util/concurrent/o;
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 2
    .line 3
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->M0(LR2/c3$g;)LR2/c3$g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, v1, p1, p2, p3}, LR2/c3$d;->b(LR2/c3;LR2/c3$g;Ljava/lang/String;LD1/O;)Lcom/google/common/util/concurrent/o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "Callback.onSetRating must return non-null future"

    .line 14
    .line 15
    invoke-static {p1, p2}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/common/util/concurrent/o;

    .line 20
    .line 21
    return-object p1
.end method

.method public L(LR2/c3$g;Ljava/lang/Runnable;)Ljava/lang/Runnable;
    .locals 1

    .line 1
    new-instance v0, LR2/s3;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LR2/s3;-><init>(LR2/D3;LR2/c3$g;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public L0()V
    .locals 3

    .line 1
    const-string v0, "MediaSessionImpl"

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Release "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, " ["

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v2, "AndroidXMedia3/1.8.0"

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, "] ["

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    sget-object v2, LG1/Y;->e:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, "] ["

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-static {}, LD1/F;->b()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v2, "]"

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v0, v1}, LG1/v;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, LR2/D3;->a:Ljava/lang/Object;

    .line 69
    .line 70
    monitor-enter v0

    .line 71
    :try_start_0
    iget-boolean v1, p0, LR2/D3;->z:Z

    .line 72
    .line 73
    if-eqz v1, :cond_0

    .line 74
    .line 75
    monitor-exit v0

    .line 76
    return-void

    .line 77
    :catchall_0
    move-exception v1

    .line 78
    goto :goto_1

    .line 79
    :cond_0
    const/4 v1, 0x1

    .line 80
    iput-boolean v1, p0, LR2/D3;->z:Z

    .line 81
    .line 82
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    iget-object v0, p0, LR2/D3;->d:LR2/D3$b;

    .line 84
    .line 85
    invoke-virtual {v0}, LR2/D3$b;->b()Ljava/lang/Runnable;

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, LR2/D3;->l:Landroid/os/Handler;

    .line 89
    .line 90
    const/4 v1, 0x0

    .line 91
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :try_start_1
    iget-object v0, p0, LR2/D3;->l:Landroid/os/Handler;

    .line 95
    .line 96
    new-instance v1, LR2/e3;

    .line 97
    .line 98
    invoke-direct {v1, p0}, LR2/e3;-><init>(LR2/D3;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v0, v1}, LG1/Y;->f1(Landroid/os/Handler;Ljava/lang/Runnable;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :catch_0
    move-exception v0

    .line 106
    const-string v1, "MediaSessionImpl"

    .line 107
    .line 108
    const-string v2, "Exception thrown while closing"

    .line 109
    .line 110
    invoke-static {v1, v2, v0}, LG1/v;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 111
    .line 112
    .line 113
    :goto_0
    iget-object v0, p0, LR2/D3;->h:LR2/H4;

    .line 114
    .line 115
    invoke-virtual {v0}, LR2/H4;->O0()V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 119
    .line 120
    invoke-virtual {v0}, LR2/D6;->W3()V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 125
    throw v1
.end method

.method M()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LR2/D3;->w:LR2/c3$h;

    .line 3
    .line 4
    return-void
.end method

.method protected M0(LR2/c3$g;)LR2/c3$g;
    .locals 1

    .line 1
    iget-boolean v0, p0, LR2/D3;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->u0(LR2/c3$g;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LR2/D3;->f0()LR2/c3$g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, LR2/c3$g;

    .line 20
    .line 21
    :cond_0
    return-object p1
.end method

.method public N(LR2/q;LR2/c3$g;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LR2/D6;->H3(LR2/q;LR2/c3$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected O(LS2/n$j;)LR2/V4;
    .locals 1

    .line 1
    new-instance v0, LR2/V4;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LR2/V4;-><init>(LR2/D3;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LR2/V4;->v(LS2/n$j;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public O0(LR2/c3$g;LR2/O6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/o;
    .locals 1

    .line 1
    new-instance v0, LR2/o3;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3}, LR2/o3;-><init>(LR2/O6;Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, LR2/D3;->T(LR2/c3$g;LR2/D3$e;)Lcom/google/common/util/concurrent/o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public P0(Lb8/u;)V
    .locals 1

    .line 1
    iput-object p1, p0, LR2/D3;->C:Lb8/u;

    .line 2
    .line 3
    iget-object v0, p0, LR2/D3;->h:LR2/H4;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LR2/H4;->T0(Lb8/u;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LR2/p3;

    .line 9
    .line 10
    invoke-direct {v0, p1}, LR2/p3;-><init>(Lb8/u;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, LR2/D3;->W(LR2/D3$e;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method Q0(LR2/c3$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/D3;->w:LR2/c3$h;

    .line 2
    .line 3
    return-void
.end method

.method public S0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LR2/D3;->p:Z

    .line 2
    .line 3
    return v0
.end method

.method T0()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->c:LR2/D3$c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1, v1}, LR2/D3$c;->b(ZZ)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method protected V(LR2/c3$g;LR2/D3$e;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D6;->N3()LR2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LR2/g;->n(LR2/c3$g;)LR2/N6;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, LR2/N6;->c()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p2

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {p0, p1}, LR2/D3;->q0(LR2/c3$g;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    :goto_0
    invoke-virtual {p1}, LR2/c3$g;->c()LR2/c3$f;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-interface {p2, v1, v0}, LR2/D3$e;->a(LR2/c3$f;I)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v1, "Exception in "

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string v0, "MediaSessionImpl"

    .line 56
    .line 57
    invoke-static {v0, p1, p2}, LG1/v;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :catch_1
    invoke-direct {p0, p1}, LR2/D3;->z0(LR2/c3$g;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    :goto_2
    return-void
.end method

.method protected W(LR2/D3$e;)V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D6;->N3()LR2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LR2/g;->j()Lb8/u;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    move v2, v1

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_0

    .line 18
    .line 19
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, LR2/c3$g;

    .line 24
    .line 25
    invoke-virtual {p0, v3, p1}, LR2/D3;->V(LR2/c3$g;LR2/D3$e;)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    :try_start_0
    iget-object v0, p0, LR2/D3;->h:LR2/H4;

    .line 32
    .line 33
    invoke-virtual {v0}, LR2/H4;->D0()LR2/c3$f;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p1, v0, v1}, LR2/D3$e;->a(LR2/c3$f;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception p1

    .line 42
    const-string v0, "MediaSessionImpl"

    .line 43
    .line 44
    const-string v1, "Exception in using media1 API"

    .line 45
    .line 46
    invoke-static {v0, v1, p1}, LG1/v;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method protected X()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->l:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public Y()LG1/g;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->m:LG1/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public Z()Lb8/u;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->r:Lb8/u;

    .line 2
    .line 3
    return-object v0
.end method

.method protected a0()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->f:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public b0()Lb8/u;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->C:Lb8/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public c0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method protected d0()Landroid/os/IBinder;
    .locals 3

    .line 1
    iget-object v0, p0, LR2/D3;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LR2/D3;->y:LR2/V4;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, LR2/D3;->h:LR2/H4;

    .line 9
    .line 10
    invoke-virtual {v1}, LR2/H4;->G0()LS2/n;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, LS2/n;->e()LS2/n$j;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, LR2/D3;->O(LS2/n$j;)LR2/V4;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, p0, LR2/D3;->y:LR2/V4;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    iget-object v1, p0, LR2/D3;->y:LR2/V4;

    .line 28
    .line 29
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    new-instance v0, Landroid/content/Intent;

    .line 31
    .line 32
    const-string v2, "android.media.browse.MediaBrowserService"

    .line 33
    .line 34
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, LS2/g;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0

    .line 42
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw v1
.end method

.method public e0()Lb8/u;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->D:Lb8/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public f0()LR2/c3$g;
    .locals 4

    .line 1
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D6;->N3()LR2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LR2/g;->j()Lb8/u;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, LR2/c3$g;

    .line 23
    .line 24
    invoke-virtual {p0, v2}, LR2/D3;->r0(LR2/c3$g;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    return-object v2

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    return-object v0
.end method

.method public g0()Landroid/media/session/MediaSession$Token;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->h:LR2/H4;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/H4;->G0()LS2/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LS2/n;->e()LS2/n$j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LS2/n$j;->e()Landroid/media/session/MediaSession$Token;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public h0()LD1/L;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->F:LD1/L;

    .line 2
    .line 3
    return-object v0
.end method

.method public i0()LR2/H6;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->s:LR2/H6;

    .line 2
    .line 3
    return-object v0
.end method

.method public j0()LR2/I6;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->t:LR2/I6;

    .line 2
    .line 3
    return-object v0
.end method

.method protected k0()Landroid/app/PendingIntent;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->u:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object v0
.end method

.method public l0()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->E:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public m0()LR2/T6;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->j:LR2/T6;

    .line 2
    .line 3
    return-object v0
.end method

.method public n0()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->b:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method p0(LR2/c3$g;Z)V
    .locals 5

    .line 1
    invoke-virtual {p0}, LR2/D3;->D0()Z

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
    iget-object v0, p0, LR2/D3;->t:LR2/I6;

    .line 10
    .line 11
    const/16 v1, 0x10

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LR2/I6;->M0(I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x1

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, LR2/D3;->t:LR2/I6;

    .line 22
    .line 23
    invoke-virtual {v0}, LR2/I6;->K0()LD1/A;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    move v0, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move v0, v1

    .line 32
    :goto_0
    iget-object v3, p0, LR2/D3;->t:LR2/I6;

    .line 33
    .line 34
    const/16 v4, 0x1f

    .line 35
    .line 36
    invoke-virtual {v3, v4}, LR2/I6;->M0(I)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    iget-object v3, p0, LR2/D3;->t:LR2/I6;

    .line 43
    .line 44
    const/16 v4, 0x14

    .line 45
    .line 46
    invoke-virtual {v3, v4}, LR2/I6;->M0(I)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    :cond_2
    move v1, v2

    .line 53
    :cond_3
    invoke-virtual {p0, p1}, LR2/D3;->M0(LR2/c3$g;)LR2/c3$g;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance v3, LD1/N$b$a;

    .line 58
    .line 59
    invoke-direct {v3}, LD1/N$b$a;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, v2}, LD1/N$b$a;->a(I)LD1/N$b$a;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2}, LD1/N$b$a;->f()LD1/N$b;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez v0, :cond_5

    .line 71
    .line 72
    if-nez v1, :cond_4

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 76
    .line 77
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 78
    .line 79
    invoke-interface {v0, v1, p1}, LR2/c3$d;->e(LR2/c3;LR2/c3$g;)Lcom/google/common/util/concurrent/o;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v1, "Callback.onPlaybackResumption must return a non-null future"

    .line 84
    .line 85
    invoke-static {v0, v1}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lcom/google/common/util/concurrent/o;

    .line 90
    .line 91
    new-instance v1, LR2/D3$a;

    .line 92
    .line 93
    invoke-direct {v1, p0, p1, p2, v2}, LR2/D3$a;-><init>(LR2/D3;LR2/c3$g;ZLD1/N$b;)V

    .line 94
    .line 95
    .line 96
    new-instance p1, LR2/r3;

    .line 97
    .line 98
    invoke-direct {p1, p0}, LR2/r3;-><init>(LR2/D3;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v0, v1, p1}, Lcom/google/common/util/concurrent/i;->a(Lcom/google/common/util/concurrent/o;Lcom/google/common/util/concurrent/h;Ljava/util/concurrent/Executor;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_5
    :goto_1
    if-nez v0, :cond_6

    .line 106
    .line 107
    const-string v0, "MediaSessionImpl"

    .line 108
    .line 109
    const-string v1, "Play requested without current MediaItem, but playback resumption prevented by missing available commands"

    .line 110
    .line 111
    invoke-static {v0, v1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :cond_6
    iget-object v0, p0, LR2/D3;->t:LR2/I6;

    .line 115
    .line 116
    invoke-static {v0}, LG1/Y;->A0(LD1/N;)Z

    .line 117
    .line 118
    .line 119
    if-eqz p2, :cond_7

    .line 120
    .line 121
    invoke-virtual {p0, p1, v2}, LR2/D3;->F0(LR2/c3$g;LD1/N$b;)V

    .line 122
    .line 123
    .line 124
    :cond_7
    :goto_2
    return-void
.end method

.method public q0(LR2/c3$g;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LR2/D3;->g:LR2/D6;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/D6;->N3()LR2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LR2/g;->p(LR2/c3$g;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, LR2/D3;->h:LR2/H4;

    .line 14
    .line 15
    invoke-virtual {v0}, LR2/H4;->C0()LR2/g;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p1}, LR2/g;->p(LR2/c3$g;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 29
    return p1
.end method

.method public r0(LR2/c3$g;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, LR2/c3$g;->f()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LR2/D3;->f:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, LR2/c3$g;->d()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, LR2/c3$g;->b()Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "androidx.media3.session.MediaNotificationManager"

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_0
    return v1
.end method

.method protected s0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LR2/D3;->B:Z

    .line 2
    .line 3
    return v0
.end method

.method protected t0()Z
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, LR2/D3;->z:Z

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method protected u0(LR2/c3$g;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, LR2/c3$g;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "com.android.systemui"

    .line 8
    .line 9
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method protected w0(LR2/c3$g;Ljava/util/List;)Lcom/google/common/util/concurrent/o;
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 2
    .line 3
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->M0(LR2/c3$g;)LR2/c3$g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, v1, p1, p2}, LR2/c3$d;->d(LR2/c3;LR2/c3$g;Ljava/util/List;)Lcom/google/common/util/concurrent/o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "Callback.onAddMediaItems must return a non-null future"

    .line 14
    .line 15
    invoke-static {p1, p2}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/common/util/concurrent/o;

    .line 20
    .line 21
    return-object p1
.end method

.method public x0(LR2/c3$g;)LR2/c3$e;
    .locals 3

    .line 1
    iget-boolean v0, p0, LR2/D3;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->u0(LR2/c3$g;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LR2/D3;->h:LR2/H4;

    .line 12
    .line 13
    iget-object v0, p0, LR2/D3;->k:LR2/c3;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LR2/H4;->E0(LR2/c3;)LR2/c3$e;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 21
    .line 22
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, LR2/c3$d;->a(LR2/c3;LR2/c3$g;)LR2/c3$e;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "Callback.onConnect must return non-null future"

    .line 29
    .line 30
    invoke-static {v0, v1}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, LR2/c3$e;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, LR2/D3;->r0(LR2/c3$g;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_4

    .line 41
    .line 42
    iget-boolean p1, v0, LR2/c3$e;->a:Z

    .line 43
    .line 44
    if-eqz p1, :cond_4

    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    iput-boolean p1, p0, LR2/D3;->B:Z

    .line 48
    .line 49
    iget-object p1, v0, LR2/c3$e;->e:Lb8/u;

    .line 50
    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget-object p1, p0, LR2/D3;->k:LR2/c3;

    .line 55
    .line 56
    invoke-virtual {p1}, LR2/c3;->g()Lb8/u;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :goto_0
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    iget-object p1, p0, LR2/D3;->h:LR2/H4;

    .line 67
    .line 68
    iget-object v1, v0, LR2/c3$e;->d:Lb8/u;

    .line 69
    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 74
    .line 75
    invoke-virtual {v1}, LR2/c3;->c()Lb8/u;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    :goto_1
    invoke-virtual {p1, v1}, LR2/H4;->T0(Lb8/u;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    iget-object v1, p0, LR2/D3;->h:LR2/H4;

    .line 84
    .line 85
    invoke-virtual {v1, p1}, LR2/H4;->U0(Lb8/u;)V

    .line 86
    .line 87
    .line 88
    :goto_2
    iget-object p1, p0, LR2/D3;->h:LR2/H4;

    .line 89
    .line 90
    iget-object v1, v0, LR2/c3$e;->b:LR2/P6;

    .line 91
    .line 92
    iget-object v2, v0, LR2/c3$e;->c:LD1/N$b;

    .line 93
    .line 94
    invoke-virtual {p1, v1, v2}, LR2/H4;->Q0(LR2/P6;LD1/N$b;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    return-object v0
.end method

.method public y0(LR2/c3$g;LR2/O6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/o;
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D3;->e:LR2/c3$d;

    .line 2
    .line 3
    iget-object v1, p0, LR2/D3;->k:LR2/c3;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LR2/D3;->M0(LR2/c3$g;)LR2/c3$g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, v1, p1, p2, p3}, LR2/c3$d;->f(LR2/c3;LR2/c3$g;LR2/O6;Landroid/os/Bundle;)Lcom/google/common/util/concurrent/o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "Callback.onCustomCommandOnHandler must return non-null future"

    .line 14
    .line 15
    invoke-static {p1, p2}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/google/common/util/concurrent/o;

    .line 20
    .line 21
    return-object p1
.end method
