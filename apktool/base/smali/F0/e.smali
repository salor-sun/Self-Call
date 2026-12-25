.class public final LF0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly0/x;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ly0/R0;

.field private final c:Ljava/util/List;

.field private final d:Ljava/util/List;

.field private final e:LB0/h$b;

.field private final f:LK0/d;

.field private final g:LF0/i;

.field private final h:Ljava/lang/CharSequence;

.field private final i:Lz0/I;

.field private j:LF0/t;

.field private final k:Z

.field private final l:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ly0/R0;Ljava/util/List;Ljava/util/List;LB0/h$b;LK0/d;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF0/e;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LF0/e;->b:Ly0/R0;

    .line 7
    .line 8
    iput-object p3, p0, LF0/e;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LF0/e;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, LF0/e;->e:LB0/h$b;

    .line 13
    .line 14
    iput-object p6, p0, LF0/e;->f:LK0/d;

    .line 15
    .line 16
    new-instance p1, LF0/i;

    .line 17
    .line 18
    invoke-interface {p6}, LK0/d;->getDensity()F

    .line 19
    .line 20
    .line 21
    move-result p4

    .line 22
    const/4 p5, 0x1

    .line 23
    invoke-direct {p1, p5, p4}, LF0/i;-><init>(IF)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LF0/e;->g:LF0/i;

    .line 27
    .line 28
    invoke-static {p2}, LF0/f;->b(Ly0/R0;)Z

    .line 29
    .line 30
    .line 31
    move-result p4

    .line 32
    const/4 v0, 0x0

    .line 33
    if-nez p4, :cond_0

    .line 34
    .line 35
    move p4, v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object p4, LF0/o;->a:LF0/o;

    .line 38
    .line 39
    invoke-virtual {p4}, LF0/o;->a()LG/c2;

    .line 40
    .line 41
    .line 42
    move-result-object p4

    .line 43
    invoke-interface {p4}, LG/c2;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p4

    .line 47
    check-cast p4, Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result p4

    .line 53
    :goto_0
    iput-boolean p4, p0, LF0/e;->k:Z

    .line 54
    .line 55
    invoke-virtual {p2}, Ly0/R0;->B()I

    .line 56
    .line 57
    .line 58
    move-result p4

    .line 59
    invoke-virtual {p2}, Ly0/R0;->u()LE0/e;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {p4, v1}, LF0/f;->d(ILE0/e;)I

    .line 64
    .line 65
    .line 66
    move-result p4

    .line 67
    iput p4, p0, LF0/e;->l:I

    .line 68
    .line 69
    new-instance v7, LF0/d;

    .line 70
    .line 71
    invoke-direct {v7, p0}, LF0/d;-><init>(LF0/e;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Ly0/R0;->E()LI0/r;

    .line 75
    .line 76
    .line 77
    move-result-object p4

    .line 78
    invoke-static {p1, p4}, LG0/e;->e(LF0/i;LI0/r;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2}, Ly0/R0;->M()Ly0/H0;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-interface {p3}, Ljava/util/Collection;->size()I

    .line 86
    .line 87
    .line 88
    move-result p4

    .line 89
    move v1, v0

    .line 90
    :goto_1
    if-ge v1, p4, :cond_2

    .line 91
    .line 92
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    move-object v3, v2

    .line 97
    check-cast v3, Ly0/d$d;

    .line 98
    .line 99
    invoke-virtual {v3}, Ly0/d$d;->g()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    instance-of v3, v3, Ly0/H0;

    .line 104
    .line 105
    if-eqz v3, :cond_1

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    const/4 v2, 0x0

    .line 112
    :goto_2
    if-eqz v2, :cond_3

    .line 113
    .line 114
    move p3, p5

    .line 115
    goto :goto_3

    .line 116
    :cond_3
    move p3, v0

    .line 117
    :goto_3
    invoke-static {p1, p2, v7, p6, p3}, LG0/e;->a(LF0/i;Ly0/H0;Lab/p;LK0/d;Z)Ly0/H0;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_6

    .line 122
    .line 123
    iget-object p2, p0, LF0/e;->c:Ljava/util/List;

    .line 124
    .line 125
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    add-int/2addr p2, p5

    .line 130
    new-instance p3, Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-direct {p3, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 133
    .line 134
    .line 135
    move p4, v0

    .line 136
    :goto_4
    if-ge p4, p2, :cond_5

    .line 137
    .line 138
    if-nez p4, :cond_4

    .line 139
    .line 140
    new-instance p5, Ly0/d$d;

    .line 141
    .line 142
    iget-object p6, p0, LF0/e;->a:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {p6}, Ljava/lang/String;->length()I

    .line 145
    .line 146
    .line 147
    move-result p6

    .line 148
    invoke-direct {p5, p1, v0, p6}, Ly0/d$d;-><init>(Ljava/lang/Object;II)V

    .line 149
    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_4
    iget-object p5, p0, LF0/e;->c:Ljava/util/List;

    .line 153
    .line 154
    add-int/lit8 p6, p4, -0x1

    .line 155
    .line 156
    invoke-interface {p5, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p5

    .line 160
    check-cast p5, Ly0/d$d;

    .line 161
    .line 162
    :goto_5
    invoke-virtual {p3, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    add-int/lit8 p4, p4, 0x1

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_5
    :goto_6
    move-object v4, p3

    .line 169
    goto :goto_7

    .line 170
    :cond_6
    iget-object p3, p0, LF0/e;->c:Ljava/util/List;

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :goto_7
    iget-object v1, p0, LF0/e;->a:Ljava/lang/String;

    .line 174
    .line 175
    iget-object p1, p0, LF0/e;->g:LF0/i;

    .line 176
    .line 177
    invoke-virtual {p1}, Landroid/graphics/Paint;->getTextSize()F

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    iget-object v3, p0, LF0/e;->b:Ly0/R0;

    .line 182
    .line 183
    iget-object v5, p0, LF0/e;->d:Ljava/util/List;

    .line 184
    .line 185
    iget-object v6, p0, LF0/e;->f:LK0/d;

    .line 186
    .line 187
    iget-boolean v8, p0, LF0/e;->k:Z

    .line 188
    .line 189
    invoke-static/range {v1 .. v8}, LF0/c;->a(Ljava/lang/String;FLy0/R0;Ljava/util/List;Ljava/util/List;LK0/d;Lab/p;Z)Ljava/lang/CharSequence;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iput-object p1, p0, LF0/e;->h:Ljava/lang/CharSequence;

    .line 194
    .line 195
    new-instance p2, Lz0/I;

    .line 196
    .line 197
    iget-object p3, p0, LF0/e;->g:LF0/i;

    .line 198
    .line 199
    iget p4, p0, LF0/e;->l:I

    .line 200
    .line 201
    invoke-direct {p2, p1, p3, p4}, Lz0/I;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V

    .line 202
    .line 203
    .line 204
    iput-object p2, p0, LF0/e;->i:Lz0/I;

    .line 205
    .line 206
    return-void
.end method

.method public static synthetic d(LF0/e;LB0/h;LB0/r;LB0/p;LB0/q;)Landroid/graphics/Typeface;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LF0/e;->e(LF0/e;LB0/h;LB0/r;LB0/p;LB0/q;)Landroid/graphics/Typeface;

    move-result-object p0

    return-object p0
.end method

.method private static final e(LF0/e;LB0/h;LB0/r;LB0/p;LB0/q;)Landroid/graphics/Typeface;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/e;->e:LB0/h$b;

    .line 2
    .line 3
    invoke-virtual {p3}, LB0/p;->i()I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    invoke-virtual {p4}, LB0/q;->h()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    invoke-interface {v0, p1, p2, p3, p4}, LB0/h$b;->b(LB0/h;LB0/r;II)LG/c2;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    instance-of p2, p1, LB0/H$a;

    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    new-instance p2, LF0/t;

    .line 20
    .line 21
    iget-object p3, p0, LF0/e;->j:LF0/t;

    .line 22
    .line 23
    invoke-direct {p2, p1, p3}, LF0/t;-><init>(LG/c2;LF0/t;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, LF0/e;->j:LF0/t;

    .line 27
    .line 28
    invoke-virtual {p2}, LF0/t;->a()Landroid/graphics/Typeface;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    check-cast p1, LB0/H$a;

    .line 34
    .line 35
    invoke-virtual {p1}, LB0/H$a;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string p1, "null cannot be cast to non-null type android.graphics.Typeface"

    .line 40
    .line 41
    invoke-static {p0, p1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast p0, Landroid/graphics/Typeface;

    .line 45
    .line 46
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 2

    .line 1
    iget-object v0, p0, LF0/e;->j:LF0/t;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LF0/t;->b()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-boolean v0, p0, LF0/e;->k:Z

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, LF0/e;->b:Ly0/R0;

    .line 19
    .line 20
    invoke-static {v0}, LF0/f;->b(Ly0/R0;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget-object v0, LF0/o;->a:LF0/o;

    .line 27
    .line 28
    invoke-virtual {v0}, LF0/o;->a()LG/c2;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    return v1

    .line 46
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 47
    return v0
.end method

.method public b()F
    .locals 1

    .line 1
    iget-object v0, p0, LF0/e;->i:Lz0/I;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/I;->i()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c()F
    .locals 1

    .line 1
    iget-object v0, p0, LF0/e;->i:Lz0/I;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/I;->j()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final f()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/e;->h:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Lz0/I;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/e;->i:Lz0/I;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Ly0/R0;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/e;->b:Ly0/R0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()I
    .locals 1

    .line 1
    iget v0, p0, LF0/e;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public final j()LF0/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF0/e;->g:LF0/i;

    .line 2
    .line 3
    return-object v0
.end method
