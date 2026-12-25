.class public final Llb/f1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Llb/f1;

.field private static final b:LQb/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Llb/f1;

    .line 2
    .line 3
    invoke-direct {v0}, Llb/f1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Llb/f1;->a:Llb/f1;

    .line 7
    .line 8
    sget-object v0, LQb/b;->d:LQb/b$a;

    .line 9
    .line 10
    new-instance v1, LQb/c;

    .line 11
    .line 12
    const-string v2, "java.lang.Void"

    .line 13
    .line 14
    invoke-direct {v1, v2}, LQb/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, LQb/b$a;->c(LQb/c;)LQb/b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Llb/f1;->b:LQb/b;

    .line 22
    .line 23
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final a(Ljava/lang/Class;)Lob/l;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->isPrimitive()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, LZb/e;->f(Ljava/lang/String;)LZb/e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, LZb/e;->l()Lob/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method private final b(Lrb/z;)Z
    .locals 3

    .line 1
    invoke-static {p1}, LUb/h;->p(Lrb/z;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    invoke-static {p1}, LUb/h;->q(Lrb/z;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-interface {p1}, Lrb/J;->getName()LQb/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v2, Lqb/a;->e:Lqb/a$a;

    .line 20
    .line 21
    invoke-virtual {v2}, Lqb/a$a;->a()LQb/f;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v0, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {p1}, Lrb/a;->k()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    return v1

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :cond_2
    :goto_0
    return v1
.end method

.method private final d(Lrb/z;)Llb/n$e;
    .locals 6

    .line 1
    new-instance v0, Llb/n$e;

    .line 2
    .line 3
    new-instance v1, LPb/d$b;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Llb/f1;->e(Lrb/b;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-static {p1, v5, v5, v3, v4}, LJb/C;->c(Lrb/z;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v1, v2, p1}, LPb/d$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1}, Llb/n$e;-><init>(LPb/d$b;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method private final e(Lrb/b;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p1}, LAb/T;->e(Lrb/b;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    instance-of v0, p1, Lrb/a0;

    .line 8
    .line 9
    const-string v1, "asString(...)"

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, LYb/e;->w(Lrb/b;)Lrb/b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Lrb/J;->getName()LQb/f;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, LQb/f;->f()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, LAb/H;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    instance-of v0, p1, Lrb/b0;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-static {p1}, LYb/e;->w(Lrb/b;)Lrb/b;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p1}, Lrb/J;->getName()LQb/f;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, LQb/f;->f()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1}, LAb/H;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_1
    invoke-interface {p1}, Lrb/J;->getName()LQb/f;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, LQb/f;->f()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p1, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-object p1

    .line 69
    :cond_2
    return-object v0
.end method


# virtual methods
.method public final c(Ljava/lang/Class;)LQb/b;
    .locals 2

    .line 1
    const-string v0, "klass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "getComponentType(...)"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p1}, Llb/f1;->a(Ljava/lang/Class;)Lob/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    new-instance v0, LQb/b;

    .line 28
    .line 29
    sget-object v1, Lob/o;->A:LQb/c;

    .line 30
    .line 31
    invoke-virtual {p1}, Lob/l;->l()LQb/f;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {v0, v1, p1}, LQb/b;-><init>(LQb/c;LQb/f;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    sget-object p1, LQb/b;->d:LQb/b$a;

    .line 40
    .line 41
    sget-object v0, Lob/o$a;->i:LQb/d;

    .line 42
    .line 43
    invoke-virtual {v0}, LQb/d;->m()LQb/c;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, LQb/b$a;->c(LQb/c;)LQb/b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_1
    sget-object v0, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 53
    .line 54
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    sget-object p1, Llb/f1;->b:LQb/b;

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_2
    invoke-direct {p0, p1}, Llb/f1;->a(Ljava/lang/Class;)Lob/l;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    new-instance p1, LQb/b;

    .line 70
    .line 71
    sget-object v1, Lob/o;->A:LQb/c;

    .line 72
    .line 73
    invoke-virtual {v0}, Lob/l;->n()LQb/f;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-direct {p1, v1, v0}, LQb/b;-><init>(LQb/c;LQb/f;)V

    .line 78
    .line 79
    .line 80
    return-object p1

    .line 81
    :cond_3
    invoke-static {p1}, Lxb/f;->e(Ljava/lang/Class;)LQb/b;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, LQb/b;->i()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_4

    .line 90
    .line 91
    sget-object v0, Lqb/c;->a:Lqb/c;

    .line 92
    .line 93
    invoke-virtual {p1}, LQb/b;->a()LQb/c;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, Lqb/c;->m(LQb/c;)LQb/b;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    if-eqz v0, :cond_4

    .line 102
    .line 103
    return-object v0

    .line 104
    :cond_4
    return-object p1
.end method

.method public final f(Lrb/Z;)Llb/p;
    .locals 6

    .line 1
    const-string v0, "possiblyOverriddenProperty"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LUb/i;->L(Lrb/b;)Lrb/b;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lrb/Z;

    .line 11
    .line 12
    invoke-interface {p1}, Lrb/Z;->a()Lrb/Z;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string p1, "getOriginal(...)"

    .line 17
    .line 18
    invoke-static {v1, p1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of p1, v1, Lgc/N;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    move-object p1, v1

    .line 27
    check-cast p1, Lgc/N;

    .line 28
    .line 29
    invoke-virtual {p1}, Lgc/N;->m1()LLb/o;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, LOb/a;->d:LSb/i$f;

    .line 34
    .line 35
    const-string v4, "propertySignature"

    .line 36
    .line 37
    invoke-static {v3, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v2, v3}, LNb/f;->a(LSb/i$d;LSb/i$f;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, LOb/a$d;

    .line 45
    .line 46
    if-eqz v3, :cond_a

    .line 47
    .line 48
    new-instance v0, Llb/p$c;

    .line 49
    .line 50
    invoke-virtual {p1}, Lgc/N;->N()LNb/d;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {p1}, Lgc/N;->K()LNb/h;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-direct/range {v0 .. v5}, Llb/p$c;-><init>(Lrb/Z;LLb/o;LOb/a$d;LNb/d;LNb/h;)V

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_0
    instance-of p1, v1, LCb/f;

    .line 63
    .line 64
    if-eqz p1, :cond_a

    .line 65
    .line 66
    move-object p1, v1

    .line 67
    check-cast p1, LCb/f;

    .line 68
    .line 69
    invoke-virtual {p1}, Lub/n;->m()Lrb/h0;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    instance-of v3, v2, LGb/a;

    .line 74
    .line 75
    if-eqz v3, :cond_1

    .line 76
    .line 77
    check-cast v2, LGb/a;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    move-object v2, v0

    .line 81
    :goto_0
    if-eqz v2, :cond_2

    .line 82
    .line 83
    invoke-interface {v2}, LGb/a;->c()LHb/l;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    move-object v2, v0

    .line 89
    :goto_1
    instance-of v3, v2, Lxb/w;

    .line 90
    .line 91
    if-eqz v3, :cond_3

    .line 92
    .line 93
    new-instance p1, Llb/p$a;

    .line 94
    .line 95
    check-cast v2, Lxb/w;

    .line 96
    .line 97
    invoke-virtual {v2}, Lxb/w;->X()Ljava/lang/reflect/Field;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-direct {p1, v0}, Llb/p$a;-><init>(Ljava/lang/reflect/Field;)V

    .line 102
    .line 103
    .line 104
    return-object p1

    .line 105
    :cond_3
    instance-of v3, v2, Lxb/z;

    .line 106
    .line 107
    if-eqz v3, :cond_9

    .line 108
    .line 109
    new-instance v1, Llb/p$b;

    .line 110
    .line 111
    check-cast v2, Lxb/z;

    .line 112
    .line 113
    invoke-virtual {v2}, Lxb/z;->X()Ljava/lang/reflect/Method;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {p1}, Lub/K;->j()Lrb/b0;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_4

    .line 122
    .line 123
    invoke-interface {p1}, Lrb/p;->m()Lrb/h0;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    goto :goto_2

    .line 128
    :cond_4
    move-object p1, v0

    .line 129
    :goto_2
    instance-of v3, p1, LGb/a;

    .line 130
    .line 131
    if-eqz v3, :cond_5

    .line 132
    .line 133
    check-cast p1, LGb/a;

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_5
    move-object p1, v0

    .line 137
    :goto_3
    if-eqz p1, :cond_6

    .line 138
    .line 139
    invoke-interface {p1}, LGb/a;->c()LHb/l;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    goto :goto_4

    .line 144
    :cond_6
    move-object p1, v0

    .line 145
    :goto_4
    instance-of v3, p1, Lxb/z;

    .line 146
    .line 147
    if-eqz v3, :cond_7

    .line 148
    .line 149
    check-cast p1, Lxb/z;

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_7
    move-object p1, v0

    .line 153
    :goto_5
    if-eqz p1, :cond_8

    .line 154
    .line 155
    invoke-virtual {p1}, Lxb/z;->X()Ljava/lang/reflect/Method;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    :cond_8
    invoke-direct {v1, v2, v0}, Llb/p$b;-><init>(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    .line 160
    .line 161
    .line 162
    return-object v1

    .line 163
    :cond_9
    new-instance p1, Llb/Y0;

    .line 164
    .line 165
    new-instance v0, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string v3, "Incorrect resolution sequence for Java field "

    .line 171
    .line 172
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string v1, " (source = "

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const/16 v1, 0x29

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-direct {p1, v0}, Llb/Y0;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p1

    .line 199
    :cond_a
    invoke-interface {v1}, Lrb/Z;->h()Lrb/a0;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    invoke-direct {p0, p1}, Llb/f1;->d(Lrb/z;)Llb/n$e;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    invoke-interface {v1}, Lrb/Z;->j()Lrb/b0;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    if-eqz v1, :cond_b

    .line 215
    .line 216
    invoke-direct {p0, v1}, Llb/f1;->d(Lrb/z;)Llb/n$e;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    :cond_b
    new-instance v1, Llb/p$d;

    .line 221
    .line 222
    invoke-direct {v1, p1, v0}, Llb/p$d;-><init>(Llb/n$e;Llb/n$e;)V

    .line 223
    .line 224
    .line 225
    return-object v1
.end method

.method public final g(Lrb/z;)Llb/n;
    .locals 8

    .line 1
    const-string v0, "possiblySubstitutedFunction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LUb/i;->L(Lrb/b;)Lrb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lrb/z;

    .line 11
    .line 12
    invoke-interface {v0}, Lrb/z;->a()Lrb/z;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "getOriginal(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of v1, v0, Lgc/b;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_9

    .line 25
    .line 26
    move-object v1, v0

    .line 27
    check-cast v1, Lgc/t;

    .line 28
    .line 29
    invoke-interface {v1}, Lgc/t;->k0()LSb/p;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    instance-of v4, v3, LLb/j;

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    sget-object v4, LPb/h;->a:LPb/h;

    .line 38
    .line 39
    move-object v5, v3

    .line 40
    check-cast v5, LLb/j;

    .line 41
    .line 42
    invoke-interface {v1}, Lgc/t;->N()LNb/d;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-interface {v1}, Lgc/t;->K()LNb/h;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    invoke-virtual {v4, v5, v6, v7}, LPb/h;->e(LLb/j;LNb/d;LNb/h;)LPb/d$b;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    if-eqz v4, :cond_0

    .line 55
    .line 56
    new-instance p1, Llb/n$e;

    .line 57
    .line 58
    invoke-direct {p1, v4}, Llb/n$e;-><init>(LPb/d$b;)V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_0
    instance-of v4, v3, LLb/e;

    .line 63
    .line 64
    if-eqz v4, :cond_8

    .line 65
    .line 66
    sget-object v4, LPb/h;->a:LPb/h;

    .line 67
    .line 68
    check-cast v3, LLb/e;

    .line 69
    .line 70
    invoke-interface {v1}, Lgc/t;->N()LNb/d;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-interface {v1}, Lgc/t;->K()LNb/h;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v4, v3, v5, v1}, LPb/h;->b(LLb/e;LNb/d;LNb/h;)LPb/d$b;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_8

    .line 83
    .line 84
    invoke-interface {p1}, Lrb/z;->b()Lrb/m;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v3, "getContainingDeclaration(...)"

    .line 89
    .line 90
    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-static {v0}, LUb/k;->b(Lrb/m;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_1

    .line 98
    .line 99
    new-instance p1, Llb/n$e;

    .line 100
    .line 101
    invoke-direct {p1, v1}, Llb/n$e;-><init>(LPb/d$b;)V

    .line 102
    .line 103
    .line 104
    return-object p1

    .line 105
    :cond_1
    invoke-interface {p1}, Lrb/z;->b()Lrb/m;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v0}, LUb/k;->d(Lrb/m;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    check-cast p1, Lrb/l;

    .line 119
    .line 120
    invoke-interface {p1}, Lrb/l;->h0()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    const-string v3, ")V"

    .line 125
    .line 126
    const-string v4, "constructor-impl"

    .line 127
    .line 128
    const-string v5, "Invalid signature: "

    .line 129
    .line 130
    const/4 v6, 0x2

    .line 131
    const/4 v7, 0x0

    .line 132
    if-eqz v0, :cond_3

    .line 133
    .line 134
    invoke-virtual {v1}, LPb/d$b;->e()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-static {p1, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_2

    .line 143
    .line 144
    invoke-virtual {v1}, LPb/d$b;->d()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-static {p1, v3, v7, v6, v2}, Lvc/q;->x(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_2

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw v0

    .line 180
    :cond_3
    invoke-virtual {v1}, LPb/d$b;->e()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-static {v0, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_6

    .line 189
    .line 190
    invoke-interface {p1}, Lrb/l;->i0()Lrb/e;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    const-string v0, "getConstructedClass(...)"

    .line 195
    .line 196
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {p1}, Lmb/o;->u(Lrb/h;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-virtual {v1}, LPb/d$b;->d()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {v0, v3, v7, v6, v2}, Lvc/q;->x(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_4

    .line 212
    .line 213
    new-instance v0, Ljava/lang/StringBuilder;

    .line 214
    .line 215
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1}, LPb/d$b;->d()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    const-string v4, "V"

    .line 223
    .line 224
    invoke-static {v3, v4}, Lvc/q;->A0(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    const/4 v0, 0x1

    .line 239
    invoke-static {v1, v2, p1, v0, v2}, LPb/d$b;->c(LPb/d$b;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)LPb/d$b;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    goto :goto_0

    .line 244
    :cond_4
    invoke-virtual {v1}, LPb/d$b;->d()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-static {v0, p1, v7, v6, v2}, Lvc/q;->x(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result p1

    .line 252
    if-eqz p1, :cond_5

    .line 253
    .line 254
    :goto_0
    new-instance p1, Llb/n$e;

    .line 255
    .line 256
    invoke-direct {p1, v1}, Llb/n$e;-><init>(LPb/d$b;)V

    .line 257
    .line 258
    .line 259
    return-object p1

    .line 260
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 261
    .line 262
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 276
    .line 277
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    throw v0

    .line 285
    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 301
    .line 302
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw v0

    .line 310
    :cond_7
    new-instance p1, Llb/n$d;

    .line 311
    .line 312
    invoke-direct {p1, v1}, Llb/n$d;-><init>(LPb/d$b;)V

    .line 313
    .line 314
    .line 315
    return-object p1

    .line 316
    :cond_8
    invoke-direct {p0, v0}, Llb/f1;->d(Lrb/z;)Llb/n$e;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    return-object p1

    .line 321
    :cond_9
    instance-of p1, v0, LCb/e;

    .line 322
    .line 323
    if-eqz p1, :cond_e

    .line 324
    .line 325
    move-object p1, v0

    .line 326
    check-cast p1, LCb/e;

    .line 327
    .line 328
    invoke-virtual {p1}, Lub/n;->m()Lrb/h0;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    instance-of v1, p1, LGb/a;

    .line 333
    .line 334
    if-eqz v1, :cond_a

    .line 335
    .line 336
    check-cast p1, LGb/a;

    .line 337
    .line 338
    goto :goto_1

    .line 339
    :cond_a
    move-object p1, v2

    .line 340
    :goto_1
    if-eqz p1, :cond_b

    .line 341
    .line 342
    invoke-interface {p1}, LGb/a;->c()LHb/l;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    goto :goto_2

    .line 347
    :cond_b
    move-object p1, v2

    .line 348
    :goto_2
    instance-of v1, p1, Lxb/z;

    .line 349
    .line 350
    if-eqz v1, :cond_c

    .line 351
    .line 352
    move-object v2, p1

    .line 353
    check-cast v2, Lxb/z;

    .line 354
    .line 355
    :cond_c
    if-eqz v2, :cond_d

    .line 356
    .line 357
    invoke-virtual {v2}, Lxb/z;->X()Ljava/lang/reflect/Method;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    if-eqz p1, :cond_d

    .line 362
    .line 363
    new-instance v0, Llb/n$c;

    .line 364
    .line 365
    invoke-direct {v0, p1}, Llb/n$c;-><init>(Ljava/lang/reflect/Method;)V

    .line 366
    .line 367
    .line 368
    return-object v0

    .line 369
    :cond_d
    new-instance p1, Llb/Y0;

    .line 370
    .line 371
    new-instance v1, Ljava/lang/StringBuilder;

    .line 372
    .line 373
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 374
    .line 375
    .line 376
    const-string v2, "Incorrect resolution sequence for Java method "

    .line 377
    .line 378
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-direct {p1, v0}, Llb/Y0;-><init>(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    throw p1

    .line 392
    :cond_e
    instance-of p1, v0, LCb/b;

    .line 393
    .line 394
    const/16 v1, 0x29

    .line 395
    .line 396
    const-string v3, " ("

    .line 397
    .line 398
    if-eqz p1, :cond_13

    .line 399
    .line 400
    move-object p1, v0

    .line 401
    check-cast p1, LCb/b;

    .line 402
    .line 403
    invoke-virtual {p1}, Lub/n;->m()Lrb/h0;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    instance-of v4, p1, LGb/a;

    .line 408
    .line 409
    if-eqz v4, :cond_f

    .line 410
    .line 411
    check-cast p1, LGb/a;

    .line 412
    .line 413
    goto :goto_3

    .line 414
    :cond_f
    move-object p1, v2

    .line 415
    :goto_3
    if-eqz p1, :cond_10

    .line 416
    .line 417
    invoke-interface {p1}, LGb/a;->c()LHb/l;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    :cond_10
    instance-of p1, v2, Lxb/t;

    .line 422
    .line 423
    if-eqz p1, :cond_11

    .line 424
    .line 425
    new-instance p1, Llb/n$b;

    .line 426
    .line 427
    check-cast v2, Lxb/t;

    .line 428
    .line 429
    invoke-virtual {v2}, Lxb/t;->X()Ljava/lang/reflect/Constructor;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    invoke-direct {p1, v0}, Llb/n$b;-><init>(Ljava/lang/reflect/Constructor;)V

    .line 434
    .line 435
    .line 436
    return-object p1

    .line 437
    :cond_11
    instance-of p1, v2, Lxb/q;

    .line 438
    .line 439
    if-eqz p1, :cond_12

    .line 440
    .line 441
    move-object p1, v2

    .line 442
    check-cast p1, Lxb/q;

    .line 443
    .line 444
    invoke-virtual {p1}, Lxb/q;->r()Z

    .line 445
    .line 446
    .line 447
    move-result v4

    .line 448
    if-eqz v4, :cond_12

    .line 449
    .line 450
    new-instance v0, Llb/n$a;

    .line 451
    .line 452
    invoke-virtual {p1}, Lxb/q;->b0()Ljava/lang/Class;

    .line 453
    .line 454
    .line 455
    move-result-object p1

    .line 456
    invoke-direct {v0, p1}, Llb/n$a;-><init>(Ljava/lang/Class;)V

    .line 457
    .line 458
    .line 459
    return-object v0

    .line 460
    :cond_12
    new-instance p1, Llb/Y0;

    .line 461
    .line 462
    new-instance v4, Ljava/lang/StringBuilder;

    .line 463
    .line 464
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 465
    .line 466
    .line 467
    const-string v5, "Incorrect resolution sequence for Java constructor "

    .line 468
    .line 469
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 479
    .line 480
    .line 481
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    invoke-direct {p1, v0}, Llb/Y0;-><init>(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    throw p1

    .line 492
    :cond_13
    invoke-direct {p0, v0}, Llb/f1;->b(Lrb/z;)Z

    .line 493
    .line 494
    .line 495
    move-result p1

    .line 496
    if-eqz p1, :cond_14

    .line 497
    .line 498
    invoke-direct {p0, v0}, Llb/f1;->d(Lrb/z;)Llb/n$e;

    .line 499
    .line 500
    .line 501
    move-result-object p1

    .line 502
    return-object p1

    .line 503
    :cond_14
    new-instance p1, Llb/Y0;

    .line 504
    .line 505
    new-instance v2, Ljava/lang/StringBuilder;

    .line 506
    .line 507
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 508
    .line 509
    .line 510
    const-string v4, "Unknown origin of "

    .line 511
    .line 512
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    .line 518
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    invoke-direct {p1, v0}, Llb/Y0;-><init>(Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    throw p1
.end method
