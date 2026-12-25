.class public final LO8/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:LM8/P0;

.field private final b:Lxc/N;

.field private final c:LAc/t;

.field private final d:LAc/G;

.field private final e:LAc/t;

.field private final f:LAc/G;

.field private final g:LAc/t;

.field private final h:LAc/G;

.field private final i:LAc/t;

.field private final j:LAc/G;

.field private final k:LAc/t;

.field private final l:LAc/G;

.field private final m:LAc/t;

.field private final n:LAc/G;

.field private final o:Ljava/util/Set;

.field private p:Ljava/lang/String;

.field private final q:Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;

.field private final r:Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;

.field private final s:Lkotlin/jvm/functions/Function2;

.field private final t:Lkotlin/jvm/functions/Function1;

.field private final u:Lkotlin/jvm/functions/Function2;

.field private final v:Lkotlin/jvm/functions/Function2;

.field private final w:Lkotlin/jvm/functions/Function2;

.field private final x:Lab/o;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LM8/P0;)V
    .locals 11

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LO8/g;->a:LM8/P0;

    .line 10
    .line 11
    sget-object v0, LM8/V;->a:LM8/V;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "Initialized with module: "

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "OpenIapStore"

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lxc/c0;->c()Lxc/G0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x1

    .line 48
    const/4 v2, 0x0

    .line 49
    invoke-static {v2, v1, v2}, Lxc/Q0;->b(Lxc/w0;ILjava/lang/Object;)Lxc/z;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, LQa/a;->R0(LQa/i;)LQa/i;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Lxc/O;->a(LQa/i;)Lxc/N;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, LO8/g;->b:Lxc/N;

    .line 62
    .line 63
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-static {v0}, LAc/I;->a(Ljava/lang/Object;)LAc/t;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, LO8/g;->c:LAc/t;

    .line 70
    .line 71
    invoke-static {v0}, LAc/e;->a(LAc/t;)LAc/G;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, LO8/g;->d:LAc/G;

    .line 76
    .line 77
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, LAc/I;->a(Ljava/lang/Object;)LAc/t;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, LO8/g;->e:LAc/t;

    .line 86
    .line 87
    invoke-static {v0}, LAc/e;->a(LAc/t;)LAc/G;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iput-object v0, p0, LO8/g;->f:LAc/G;

    .line 92
    .line 93
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {v0}, LAc/I;->a(Ljava/lang/Object;)LAc/t;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p0, LO8/g;->g:LAc/t;

    .line 102
    .line 103
    invoke-static {v0}, LAc/e;->a(LAc/t;)LAc/G;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, p0, LO8/g;->h:LAc/G;

    .line 108
    .line 109
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {v0}, LAc/I;->a(Ljava/lang/Object;)LAc/t;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    iput-object v0, p0, LO8/g;->i:LAc/t;

    .line 118
    .line 119
    invoke-static {v0}, LAc/e;->a(LAc/t;)LAc/G;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iput-object v0, p0, LO8/g;->j:LAc/G;

    .line 124
    .line 125
    invoke-static {v2}, LAc/I;->a(Ljava/lang/Object;)LAc/t;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    iput-object v0, p0, LO8/g;->k:LAc/t;

    .line 130
    .line 131
    invoke-static {v0}, LAc/e;->a(LAc/t;)LAc/G;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iput-object v0, p0, LO8/g;->l:LAc/G;

    .line 136
    .line 137
    new-instance v3, LO8/c;

    .line 138
    .line 139
    const/16 v9, 0x1f

    .line 140
    .line 141
    const/4 v10, 0x0

    .line 142
    const/4 v4, 0x0

    .line 143
    const/4 v5, 0x0

    .line 144
    const/4 v6, 0x0

    .line 145
    const/4 v7, 0x0

    .line 146
    const/4 v8, 0x0

    .line 147
    invoke-direct/range {v3 .. v10}, LO8/c;-><init>(LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v3}, LAc/I;->a(Ljava/lang/Object;)LAc/t;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iput-object v0, p0, LO8/g;->m:LAc/t;

    .line 155
    .line 156
    invoke-static {v0}, LAc/e;->a(LAc/t;)LAc/G;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    iput-object v0, p0, LO8/g;->n:LAc/G;

    .line 161
    .line 162
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 163
    .line 164
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 165
    .line 166
    .line 167
    iput-object v0, p0, LO8/g;->o:Ljava/util/Set;

    .line 168
    .line 169
    new-instance v0, LO8/e;

    .line 170
    .line 171
    invoke-direct {v0, p0}, LO8/e;-><init>(LO8/g;)V

    .line 172
    .line 173
    .line 174
    iput-object v0, p0, LO8/g;->q:Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;

    .line 175
    .line 176
    new-instance v1, LO8/f;

    .line 177
    .line 178
    invoke-direct {v1, p0}, LO8/f;-><init>(LO8/g;)V

    .line 179
    .line 180
    .line 181
    iput-object v1, p0, LO8/g;->r:Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;

    .line 182
    .line 183
    invoke-interface {p1, v0}, LM8/P0;->e(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {p1, v1}, LM8/P0;->c(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V

    .line 187
    .line 188
    .line 189
    new-instance p1, LO8/g$e;

    .line 190
    .line 191
    invoke-direct {p1, p0, v2}, LO8/g$e;-><init>(LO8/g;LQa/e;)V

    .line 192
    .line 193
    .line 194
    iput-object p1, p0, LO8/g;->s:Lkotlin/jvm/functions/Function2;

    .line 195
    .line 196
    new-instance p1, LO8/g$a;

    .line 197
    .line 198
    invoke-direct {p1, p0, v2}, LO8/g$a;-><init>(LO8/g;LQa/e;)V

    .line 199
    .line 200
    .line 201
    iput-object p1, p0, LO8/g;->t:Lkotlin/jvm/functions/Function1;

    .line 202
    .line 203
    new-instance p1, LO8/g$b;

    .line 204
    .line 205
    invoke-direct {p1, p0, v2}, LO8/g$b;-><init>(LO8/g;LQa/e;)V

    .line 206
    .line 207
    .line 208
    iput-object p1, p0, LO8/g;->u:Lkotlin/jvm/functions/Function2;

    .line 209
    .line 210
    new-instance p1, LO8/g$d;

    .line 211
    .line 212
    invoke-direct {p1, p0, v2}, LO8/g$d;-><init>(LO8/g;LQa/e;)V

    .line 213
    .line 214
    .line 215
    iput-object p1, p0, LO8/g;->v:Lkotlin/jvm/functions/Function2;

    .line 216
    .line 217
    new-instance p1, LO8/g$g;

    .line 218
    .line 219
    invoke-direct {p1, p0, v2}, LO8/g$g;-><init>(LO8/g;LQa/e;)V

    .line 220
    .line 221
    .line 222
    iput-object p1, p0, LO8/g;->w:Lkotlin/jvm/functions/Function2;

    .line 223
    .line 224
    new-instance p1, LO8/g$c;

    .line 225
    .line 226
    invoke-direct {p1, p0, v2}, LO8/g$c;-><init>(LO8/g;LQa/e;)V

    .line 227
    .line 228
    .line 229
    iput-object p1, p0, LO8/g;->x:Lab/o;

    .line 230
    .line 231
    return-void
.end method

.method private final A(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, LO8/g;->m:LAc/t;

    .line 2
    .line 3
    invoke-interface {v0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LO8/c;

    .line 9
    .line 10
    invoke-virtual {v1}, LO8/c;->c()LO8/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, LO8/d;->c()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-static {v0}, LNa/u;->X0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    invoke-interface {v6, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LO8/g;->m:LAc/t;

    .line 28
    .line 29
    invoke-virtual {v1}, LO8/c;->c()LO8/d;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v7, 0x7

    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v3, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static/range {v2 .. v8}, LO8/d;->b(LO8/d;ZZZLjava/util/Set;ILjava/lang/Object;)LO8/d;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/16 v7, 0x1e

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    const/4 v4, 0x0

    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    invoke-static/range {v1 .. v8}, LO8/c;->b(LO8/c;LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILjava/lang/Object;)LO8/c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {p1, v0}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private final B(Ljava/lang/String;)V
    .locals 12

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string v0, "Operation failed"

    .line 4
    .line 5
    move-object v2, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object v2, p1

    .line 8
    :goto_0
    sget-object v3, LO8/o;->s:LO8/o;

    .line 9
    .line 10
    const/16 v7, 0x1c

    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x0

    .line 16
    move-object v1, p0

    .line 17
    invoke-static/range {v1 .. v8}, LO8/g;->E(LO8/g;Ljava/lang/String;LO8/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, v1, LO8/g;->m:LAc/t;

    .line 21
    .line 22
    invoke-interface {v0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    move-object v3, v2

    .line 27
    check-cast v3, LO8/c;

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    new-instance v4, LO8/a;

    .line 32
    .line 33
    const/16 v10, 0xc

    .line 34
    .line 35
    const/4 v11, 0x0

    .line 36
    const-string v5, "ERROR"

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    const-wide/16 v8, 0x0

    .line 40
    .line 41
    move-object v6, p1

    .line 42
    invoke-direct/range {v4 .. v11}, LO8/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    move-object v6, v4

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    const/4 v4, 0x0

    .line 48
    goto :goto_1

    .line 49
    :goto_2
    const/16 v9, 0x1b

    .line 50
    .line 51
    const/4 v10, 0x0

    .line 52
    const/4 v4, 0x0

    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v8, 0x0

    .line 56
    invoke-static/range {v3 .. v10}, LO8/c;->b(LO8/c;LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILjava/lang/Object;)LO8/c;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {v0, p1}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method private final C(Lkotlin/jvm/functions/Function1;)V
    .locals 9

    .line 1
    iget-object v0, p0, LO8/g;->m:LAc/t;

    .line 2
    .line 3
    invoke-interface {v0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LO8/c;

    .line 9
    .line 10
    invoke-virtual {v1}, LO8/c;->c()LO8/d;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/16 v7, 0xf

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    invoke-static/range {v2 .. v8}, LO8/d;->b(LO8/d;ZZZLjava/util/Set;ILjava/lang/Object;)LO8/d;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LO8/g;->m:LAc/t;

    .line 29
    .line 30
    const/16 v7, 0x1e

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-static/range {v1 .. v8}, LO8/c;->b(LO8/c;LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILjava/lang/Object;)LO8/c;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p1, v0}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private final D(Ljava/lang/String;LO8/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 13

    .line 1
    iget-object v0, p0, LO8/g;->m:LAc/t;

    .line 2
    .line 3
    invoke-interface {v0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, LO8/c;

    .line 9
    .line 10
    new-instance v3, LO8/n;

    .line 11
    .line 12
    const/16 v11, 0x20

    .line 13
    .line 14
    const/4 v12, 0x0

    .line 15
    const-wide/16 v9, 0x0

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    move-object v7, p2

    .line 19
    move-object/from16 v4, p3

    .line 20
    .line 21
    move-object/from16 v5, p4

    .line 22
    .line 23
    move-object/from16 v8, p5

    .line 24
    .line 25
    invoke-direct/range {v3 .. v12}, LO8/n;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LO8/o;Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 26
    .line 27
    .line 28
    const/16 v8, 0x1d

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    move-object v4, v3

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    invoke-static/range {v2 .. v9}, LO8/c;->b(LO8/c;LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILjava/lang/Object;)LO8/c;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {v0, p1}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method static synthetic E(LO8/g;Ljava/lang/String;LO8/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x8

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    move-object p4, v0

    .line 12
    :cond_1
    and-int/lit8 p6, p6, 0x10

    .line 13
    .line 14
    if-eqz p6, :cond_2

    .line 15
    .line 16
    move-object p5, v0

    .line 17
    :cond_2
    invoke-direct/range {p0 .. p5}, LO8/g;->D(Ljava/lang/String;LO8/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic a(LO8/g;LM8/T;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LO8/g;->w(LO8/g;LM8/T;)V

    return-void
.end method

.method public static synthetic b(LO8/g;LM8/h1;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LO8/g;->x(LO8/g;LM8/h1;)V

    return-void
.end method

.method public static final synthetic c(LO8/g;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LO8/g;->p(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(LO8/g;)LM8/P0;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/g;->a:LM8/P0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LO8/g;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/g;->o:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LO8/g;)Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/g;->r:Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LO8/g;)Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/g;->q:Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LO8/g;)LAc/t;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/g;->i:LAc/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(LO8/g;)LAc/t;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/g;->c:LAc/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(LO8/g;)LAc/t;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/g;->e:LAc/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(LO8/g;)LAc/t;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/g;->g:LAc/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic l(LO8/g;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LO8/g;->A(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic m(LO8/g;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LO8/g;->B(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n(LO8/g;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LO8/g;->C(Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic o(LO8/g;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/g;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method private final p(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, LO8/g;->m:LAc/t;

    .line 2
    .line 3
    invoke-interface {v0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LO8/c;

    .line 9
    .line 10
    invoke-virtual {v1}, LO8/c;->c()LO8/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, LO8/d;->c()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-static {v0}, LNa/u;->X0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    invoke-interface {v6, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LO8/g;->m:LAc/t;

    .line 28
    .line 29
    invoke-virtual {v1}, LO8/c;->c()LO8/d;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v7, 0x7

    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v3, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static/range {v2 .. v8}, LO8/d;->b(LO8/d;ZZZLjava/util/Set;ILjava/lang/Object;)LO8/d;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/16 v7, 0x1e

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    const/4 v4, 0x0

    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    invoke-static/range {v1 .. v8}, LO8/c;->b(LO8/c;LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILjava/lang/Object;)LO8/c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {p1, v0}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private static final w(LO8/g;LM8/T;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "error"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    instance-of v2, v1, LM8/T$D;

    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    if-nez v2, :cond_4

    .line 14
    .line 15
    instance-of v2, v1, LM8/T$r;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    sget-object v2, LM8/T;->t:LM8/T$c;

    .line 21
    .line 22
    invoke-virtual {v2, v1}, LM8/T$c;->d(LM8/T;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-virtual {v1}, LM8/T;->getMessage()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v1, v8

    .line 40
    :goto_0
    if-nez v1, :cond_3

    .line 41
    .line 42
    :cond_2
    invoke-virtual {v2, v5}, LM8/T$c;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :cond_3
    sget-object v2, LO8/o;->s:LO8/o;

    .line 47
    .line 48
    iget-object v3, v0, LO8/g;->p:Ljava/lang/String;

    .line 49
    .line 50
    const/16 v6, 0x8

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    invoke-static/range {v0 .. v7}, LO8/g;->E(LO8/g;Ljava/lang/String;LO8/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v2, v0, LO8/g;->m:LAc/t;

    .line 58
    .line 59
    invoke-interface {v2}, LAc/t;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, LO8/c;

    .line 64
    .line 65
    new-instance v9, LO8/a;

    .line 66
    .line 67
    const/16 v15, 0xc

    .line 68
    .line 69
    const/16 v16, 0x0

    .line 70
    .line 71
    const/4 v12, 0x0

    .line 72
    const-wide/16 v13, 0x0

    .line 73
    .line 74
    move-object v11, v1

    .line 75
    move-object v10, v5

    .line 76
    invoke-direct/range {v9 .. v16}, LO8/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 77
    .line 78
    .line 79
    const/16 v15, 0x1b

    .line 80
    .line 81
    const/4 v10, 0x0

    .line 82
    const/4 v11, 0x0

    .line 83
    const/4 v13, 0x0

    .line 84
    const/4 v14, 0x0

    .line 85
    move-object v12, v9

    .line 86
    move-object v9, v3

    .line 87
    invoke-static/range {v9 .. v16}, LO8/c;->b(LO8/c;LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILjava/lang/Object;)LO8/c;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-interface {v2, v1}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iput-object v8, v0, LO8/g;->p:Ljava/lang/String;

    .line 95
    .line 96
    return-void

    .line 97
    :cond_4
    :goto_1
    sget-object v2, LM8/T;->t:LM8/T$c;

    .line 98
    .line 99
    invoke-virtual {v2, v1}, LM8/T$c;->d(LM8/T;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-virtual {v2, v5}, LM8/T$c;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    sget-object v2, LO8/o;->r:LO8/o;

    .line 108
    .line 109
    iget-object v3, v0, LO8/g;->p:Ljava/lang/String;

    .line 110
    .line 111
    const/16 v6, 0x8

    .line 112
    .line 113
    const/4 v7, 0x0

    .line 114
    const/4 v4, 0x0

    .line 115
    invoke-static/range {v0 .. v7}, LO8/g;->E(LO8/g;Ljava/lang/String;LO8/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget-object v1, v0, LO8/g;->m:LAc/t;

    .line 119
    .line 120
    invoke-interface {v1}, LAc/t;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    move-object v9, v2

    .line 125
    check-cast v9, LO8/c;

    .line 126
    .line 127
    const/16 v15, 0x1b

    .line 128
    .line 129
    const/16 v16, 0x0

    .line 130
    .line 131
    const/4 v10, 0x0

    .line 132
    const/4 v11, 0x0

    .line 133
    const/4 v12, 0x0

    .line 134
    const/4 v13, 0x0

    .line 135
    const/4 v14, 0x0

    .line 136
    invoke-static/range {v9 .. v16}, LO8/c;->b(LO8/c;LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILjava/lang/Object;)LO8/c;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-interface {v1, v2}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iput-object v8, v0, LO8/g;->p:Ljava/lang/String;

    .line 144
    .line 145
    return-void
.end method

.method private static final x(LO8/g;LM8/h1;)V
    .locals 10

    .line 1
    const-string v0, "purchase"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO8/g;->k:LAc/t;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sget-object v3, LO8/o;->q:LO8/o;

    .line 12
    .line 13
    invoke-interface {p1}, LM8/j1;->b()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-interface {p1}, LM8/j1;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const/16 v7, 0x10

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    const-string v2, "Purchase successful"

    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    move-object v1, p0

    .line 28
    invoke-static/range {v1 .. v8}, LO8/g;->E(LO8/g;Ljava/lang/String;LO8/o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, v1, LO8/g;->m:LAc/t;

    .line 32
    .line 33
    invoke-interface {p0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    move-object v2, p1

    .line 38
    check-cast v2, LO8/c;

    .line 39
    .line 40
    const/16 v8, 0x1b

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    invoke-static/range {v2 .. v9}, LO8/c;->b(LO8/c;LO8/d;LO8/n;LO8/a;LO8/b;Ljava/util/List;ILjava/lang/Object;)LO8/c;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p0, p1}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    iput-object p0, v1, LO8/g;->p:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v0, v1, LO8/g;->b:Lxc/N;

    .line 58
    .line 59
    new-instance v3, LO8/g$f;

    .line 60
    .line 61
    invoke-direct {v3, v1, p0}, LO8/g$f;-><init>(LO8/g;LQa/e;)V

    .line 62
    .line 63
    .line 64
    const/4 v4, 0x3

    .line 65
    const/4 v1, 0x0

    .line 66
    const/4 v2, 0x0

    .line 67
    invoke-static/range {v0 .. v5}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 68
    .line 69
    .line 70
    return-void
.end method


# virtual methods
.method public final F(Landroid/app/Activity;LM8/k;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, LM8/P0;->i(Landroid/app/Activity;LM8/k;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final G(Landroid/app/Activity;LM8/J;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, LM8/P0;->k(Landroid/app/Activity;LM8/J;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final q()V
    .locals 3

    .line 1
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 2
    .line 3
    iget-object v1, p0, LO8/g;->q:Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LM8/P0;->h(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 9
    .line 10
    iget-object v1, p0, LO8/g;->r:Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;

    .line 11
    .line 12
    invoke-interface {v0, v1}, LM8/P0;->a(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LO8/g;->o:Ljava/util/Set;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, LO8/g;->p:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p0, LO8/g;->b:Lxc/N;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-static {v1, v0, v2, v0}, Lxc/O;->d(Lxc/N;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final r(LM8/i;LM8/q;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, LM8/P0;->l(LM8/i;LM8/q;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final s(LM8/E;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LM8/P0;->j(LM8/E;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final t(LM8/i;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LM8/P0;->o(LM8/i;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final u()LAc/G;
    .locals 1

    .line 1
    iget-object v0, p0, LO8/g;->d:LAc/G;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v(Landroid/app/Activity;LM8/O;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, LM8/P0;->g(Landroid/app/Activity;LM8/O;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final y(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LM8/P0;->a(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final z(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO8/g;->a:LM8/P0;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LM8/P0;->h(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
