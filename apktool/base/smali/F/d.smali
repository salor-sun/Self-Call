.class public final LF/d;
.super LF/e;
.source "SourceFile"


# direct methods
.method private constructor <init>(ZFLG/c2;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, LF/e;-><init>(ZFLG/c2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public synthetic constructor <init>(ZFLG/c2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LF/d;-><init>(ZFLG/c2;)V

    return-void
.end method

.method private final d(LG/m;I)Landroid/view/ViewGroup;
    .locals 2

    .line 1
    const p2, 0x23d9b470

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Landroidx/compose/ui/platform/N;->h()LG/W0;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p1, p2}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    :goto_0
    instance-of v0, p2, Landroid/view/ViewGroup;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    move-object v0, p2

    .line 20
    check-cast v0, Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v1, v0, Landroid/view/View;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    const-string p2, "parent"

    .line 31
    .line 32
    invoke-static {v0, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object p2, v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v0, "Couldn\'t find a valid parent for "

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p2, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p2

    .line 69
    :cond_1
    check-cast p2, Landroid/view/ViewGroup;

    .line 70
    .line 71
    invoke-interface {p1}, LG/m;->V()V

    .line 72
    .line 73
    .line 74
    return-object p2
.end method


# virtual methods
.method public c(Lw/i;ZFLG/c2;LG/c2;LG/m;I)LF/l;
    .locals 7

    .line 1
    const-string v0, "interactionSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "color"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "rippleAlpha"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v0, 0x61f2435b

    .line 17
    .line 18
    .line 19
    invoke-interface {p6, v0}, LG/m;->B(I)V

    .line 20
    .line 21
    .line 22
    shr-int/lit8 p7, p7, 0xf

    .line 23
    .line 24
    and-int/lit8 p7, p7, 0xe

    .line 25
    .line 26
    invoke-direct {p0, p6, p7}, LF/d;->d(LG/m;I)Landroid/view/ViewGroup;

    .line 27
    .line 28
    .line 29
    move-result-object p7

    .line 30
    invoke-virtual {p7}, Landroid/view/View;->isInEditMode()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const p7, 0x61f244ed

    .line 37
    .line 38
    .line 39
    invoke-interface {p6, p7}, LG/m;->B(I)V

    .line 40
    .line 41
    .line 42
    const p7, -0x384098

    .line 43
    .line 44
    .line 45
    invoke-interface {p6, p7}, LG/m;->B(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p6, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-interface {p6, p0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p7

    .line 56
    or-int/2addr p1, p7

    .line 57
    invoke-interface {p6}, LG/m;->C()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p7

    .line 61
    if-nez p1, :cond_0

    .line 62
    .line 63
    sget-object p1, LG/m;->a:LG/m$a;

    .line 64
    .line 65
    invoke-virtual {p1}, LG/m$a;->a()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p7, p1, :cond_1

    .line 70
    .line 71
    :cond_0
    new-instance v0, LF/b;

    .line 72
    .line 73
    const/4 v5, 0x0

    .line 74
    move v1, p2

    .line 75
    move v2, p3

    .line 76
    move-object v3, p4

    .line 77
    move-object v4, p5

    .line 78
    invoke-direct/range {v0 .. v5}, LF/b;-><init>(ZFLG/c2;LG/c2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p6, v0}, LG/m;->u(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    move-object p7, v0

    .line 85
    :cond_1
    invoke-interface {p6}, LG/m;->V()V

    .line 86
    .line 87
    .line 88
    check-cast p7, LF/b;

    .line 89
    .line 90
    invoke-interface {p6}, LG/m;->V()V

    .line 91
    .line 92
    .line 93
    invoke-interface {p6}, LG/m;->V()V

    .line 94
    .line 95
    .line 96
    return-object p7

    .line 97
    :cond_2
    move v1, p2

    .line 98
    move v2, p3

    .line 99
    move-object v3, p4

    .line 100
    move-object v4, p5

    .line 101
    const p2, 0x61f24591

    .line 102
    .line 103
    .line 104
    invoke-interface {p6, p2}, LG/m;->B(I)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p6}, LG/m;->V()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p7}, Landroid/view/ViewGroup;->getChildCount()I

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-lez p2, :cond_5

    .line 115
    .line 116
    const/4 p3, 0x0

    .line 117
    :goto_0
    add-int/lit8 p4, p3, 0x1

    .line 118
    .line 119
    invoke-virtual {p7, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    instance-of p5, p3, LF/i;

    .line 124
    .line 125
    if-eqz p5, :cond_3

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_3
    if-lt p4, p2, :cond_4

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_4
    move p3, p4

    .line 132
    goto :goto_0

    .line 133
    :cond_5
    :goto_1
    const/4 p3, 0x0

    .line 134
    :goto_2
    if-nez p3, :cond_6

    .line 135
    .line 136
    new-instance p3, LF/i;

    .line 137
    .line 138
    invoke-virtual {p7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    const-string p4, "view.context"

    .line 143
    .line 144
    invoke-static {p2, p4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-direct {p3, p2}, LF/i;-><init>(Landroid/content/Context;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p7, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 151
    .line 152
    .line 153
    sget-object p2, LMa/D;->a:LMa/D;

    .line 154
    .line 155
    :cond_6
    const p2, -0x383ecf

    .line 156
    .line 157
    .line 158
    invoke-interface {p6, p2}, LG/m;->B(I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {p6, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    invoke-interface {p6, p0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    or-int/2addr p1, p2

    .line 170
    invoke-interface {p6, p3}, LG/m;->W(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    or-int/2addr p1, p2

    .line 175
    invoke-interface {p6}, LG/m;->C()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    if-nez p1, :cond_7

    .line 180
    .line 181
    sget-object p1, LG/m;->a:LG/m$a;

    .line 182
    .line 183
    invoke-virtual {p1}, LG/m$a;->a()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    if-ne p2, p1, :cond_8

    .line 188
    .line 189
    :cond_7
    new-instance v0, LF/a;

    .line 190
    .line 191
    move-object v5, p3

    .line 192
    check-cast v5, LF/i;

    .line 193
    .line 194
    const/4 v6, 0x0

    .line 195
    invoke-direct/range {v0 .. v6}, LF/a;-><init>(ZFLG/c2;LG/c2;LF/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 196
    .line 197
    .line 198
    invoke-interface {p6, v0}, LG/m;->u(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    move-object p2, v0

    .line 202
    :cond_8
    invoke-interface {p6}, LG/m;->V()V

    .line 203
    .line 204
    .line 205
    check-cast p2, LF/a;

    .line 206
    .line 207
    invoke-interface {p6}, LG/m;->V()V

    .line 208
    .line 209
    .line 210
    return-object p2
.end method
