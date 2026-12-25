.class public abstract LP/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:I = 0x24


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic a(LP/d;LP/i;LP/e;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LP/b;->e(LP/d;LP/i;LP/e;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic b(LP/e;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LP/b;->f(LP/e;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p0, " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable()."

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final d([Ljava/lang/Object;LP/i;Ljava/lang/String;Lab/a;LG/m;II)Ljava/lang/Object;
    .locals 7

    .line 1
    and-int/lit8 v0, p6, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LP/l;->f()LP/i;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    move-object v1, p1

    .line 10
    and-int/lit8 p1, p6, 0x4

    .line 11
    .line 12
    const/4 p6, 0x0

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    move-object p2, p6

    .line 16
    :cond_1
    invoke-static {}, LG/w;->L()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    const/4 p1, -0x1

    .line 23
    const-string v0, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:79)"

    .line 24
    .line 25
    const v2, 0x1a56bfab

    .line 26
    .line 27
    .line 28
    invoke-static {v2, p5, p1, v0}, LG/w;->U(IIILjava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    const/4 p1, 0x0

    .line 32
    invoke-static {p4, p1}, LG/h;->b(LG/m;I)J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    if-eqz p2, :cond_4

    .line 37
    .line 38
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    move-object v3, p2

    .line 46
    goto :goto_2

    .line 47
    :cond_4
    :goto_1
    sget p2, LP/b;->a:I

    .line 48
    .line 49
    invoke-static {p2}, Lvc/a;->a(I)I

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    invoke-static {v2, v3, p2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    const-string v0, "toString(...)"

    .line 58
    .line 59
    invoke-static {p2, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :goto_2
    const-string p2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>"

    .line 64
    .line 65
    invoke-static {v1, p2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, LP/h;->g()LG/W0;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-interface {p4, p2}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    move-object v2, p2

    .line 77
    check-cast v2, LP/e;

    .line 78
    .line 79
    invoke-interface {p4}, LG/m;->C()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    sget-object v6, LG/m;->a:LG/m$a;

    .line 84
    .line 85
    invoke-virtual {v6}, LG/m$a;->a()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-ne p2, v0, :cond_7

    .line 90
    .line 91
    if-eqz v2, :cond_5

    .line 92
    .line 93
    invoke-interface {v2, v3}, LP/e;->c(Ljava/lang/String;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    if-eqz p2, :cond_5

    .line 98
    .line 99
    invoke-interface {v1, p2}, LP/i;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p6

    .line 103
    :cond_5
    if-nez p6, :cond_6

    .line 104
    .line 105
    invoke-interface {p3}, Lab/a;->invoke()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p6

    .line 109
    :cond_6
    move-object v4, p6

    .line 110
    new-instance v0, LP/d;

    .line 111
    .line 112
    move-object v5, p0

    .line 113
    invoke-direct/range {v0 .. v5}, LP/d;-><init>(LP/i;LP/e;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p4, v0}, LG/m;->u(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    move-object p2, v0

    .line 120
    goto :goto_3

    .line 121
    :cond_7
    move-object v5, p0

    .line 122
    :goto_3
    check-cast p2, LP/d;

    .line 123
    .line 124
    invoke-virtual {p2, v5}, LP/d;->e([Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    if-nez p0, :cond_8

    .line 129
    .line 130
    invoke-interface {p3}, Lab/a;->invoke()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    :cond_8
    invoke-interface {p4, p2}, LG/m;->E(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result p3

    .line 138
    and-int/lit8 p6, p5, 0x70

    .line 139
    .line 140
    xor-int/lit8 p6, p6, 0x30

    .line 141
    .line 142
    const/16 v0, 0x20

    .line 143
    .line 144
    if-le p6, v0, :cond_9

    .line 145
    .line 146
    invoke-interface {p4, v1}, LG/m;->E(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result p6

    .line 150
    if-nez p6, :cond_a

    .line 151
    .line 152
    :cond_9
    and-int/lit8 p5, p5, 0x30

    .line 153
    .line 154
    if-ne p5, v0, :cond_b

    .line 155
    .line 156
    :cond_a
    const/4 p5, 0x1

    .line 157
    goto :goto_4

    .line 158
    :cond_b
    move p5, p1

    .line 159
    :goto_4
    or-int/2addr p3, p5

    .line 160
    invoke-interface {p4, v2}, LG/m;->E(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result p5

    .line 164
    or-int/2addr p3, p5

    .line 165
    invoke-interface {p4, v3}, LG/m;->W(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p5

    .line 169
    or-int/2addr p3, p5

    .line 170
    invoke-interface {p4, p0}, LG/m;->E(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result p5

    .line 174
    or-int/2addr p3, p5

    .line 175
    invoke-interface {p4, v5}, LG/m;->E(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result p5

    .line 179
    or-int/2addr p3, p5

    .line 180
    invoke-interface {p4}, LG/m;->C()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p5

    .line 184
    if-nez p3, :cond_d

    .line 185
    .line 186
    invoke-virtual {v6}, LG/m$a;->a()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p3

    .line 190
    if-ne p5, p3, :cond_c

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_c
    move-object v5, p0

    .line 194
    goto :goto_6

    .line 195
    :cond_d
    :goto_5
    new-instance v0, LP/a;

    .line 196
    .line 197
    move-object v4, v3

    .line 198
    move-object v6, v5

    .line 199
    move-object v5, p0

    .line 200
    move-object v3, v2

    .line 201
    move-object v2, v1

    .line 202
    move-object v1, p2

    .line 203
    invoke-direct/range {v0 .. v6}, LP/a;-><init>(LP/d;LP/i;LP/e;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    invoke-interface {p4, v0}, LG/m;->u(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    move-object p5, v0

    .line 210
    :goto_6
    check-cast p5, Lab/a;

    .line 211
    .line 212
    invoke-static {p5, p4, p1}, LG/b0;->e(Lab/a;LG/m;I)V

    .line 213
    .line 214
    .line 215
    invoke-static {}, LG/w;->L()Z

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    if-eqz p0, :cond_e

    .line 220
    .line 221
    invoke-static {}, LG/w;->T()V

    .line 222
    .line 223
    .line 224
    :cond_e
    return-object v5
.end method

.method private static final e(LP/d;LP/i;LP/e;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)LMa/D;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LP/d;->g(LP/i;LP/e;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final f(LP/e;Ljava/lang/Object;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p0, p1}, LP/e;->a(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_2

    .line 8
    .line 9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    instance-of v0, p1, LQ/B;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p1, LQ/B;

    .line 16
    .line 17
    invoke-interface {p1}, LQ/B;->c()LG/P1;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, LG/Q1;->g()LG/P1;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eq v0, v1, :cond_0

    .line 26
    .line 27
    invoke-interface {p1}, LQ/B;->c()LG/P1;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {}, LG/Q1;->k()LG/P1;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eq v0, v1, :cond_0

    .line 36
    .line 37
    invoke-interface {p1}, LQ/B;->c()LG/P1;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {}, LG/Q1;->h()LG/P1;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eq v0, v1, :cond_0

    .line 46
    .line 47
    const-string p1, "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver"

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v1, "MutableState containing "

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-interface {p1}, LG/z0;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p1, " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable()."

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    invoke-static {p1}, LP/b;->c(Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :goto_0
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_2
    return-void
.end method
