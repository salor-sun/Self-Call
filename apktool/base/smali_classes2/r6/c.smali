.class public abstract Lr6/c;
.super Lr6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr6/c$a;,
        Lr6/c$b;
    }
.end annotation


# static fields
.field private static final g:Lr6/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lr6/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lr6/c$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lr6/c;->g:Lr6/c$a;

    .line 8
    .line 9
    const-string v0, "BaseLayoutAnimation"

    .line 10
    .line 11
    sget-object v1, LG5/a;->r:LG5/a;

    .line 12
    .line 13
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr6/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c(Landroid/view/View;IIII)Landroid/view/animation/Animation;
    .locals 9

    .line 1
    const-string p2, "view"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lr6/a;->d()Lr6/b;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    if-eqz p2, :cond_c

    .line 11
    .line 12
    sget-object p3, Lr6/c$b;->a:[I

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    aget p2, p3, p2

    .line 19
    .line 20
    const/4 p3, 0x1

    .line 21
    const/4 p4, 0x0

    .line 22
    if-eq p2, p3, :cond_9

    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    const/high16 p3, 0x3f800000    # 1.0f

    .line 26
    .line 27
    if-eq p2, p1, :cond_6

    .line 28
    .line 29
    const/4 p1, 0x3

    .line 30
    if-eq p2, p1, :cond_3

    .line 31
    .line 32
    const/4 p1, 0x4

    .line 33
    if-ne p2, p1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Lr6/c;->i()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    move v3, p3

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v3, p4

    .line 44
    :goto_0
    invoke-virtual {p0}, Lr6/c;->i()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    move v4, p4

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move v4, p3

    .line 53
    :goto_1
    new-instance v0, Landroid/view/animation/ScaleAnimation;

    .line 54
    .line 55
    const/4 v7, 0x1

    .line 56
    const/high16 v8, 0x3f000000    # 0.5f

    .line 57
    .line 58
    const/high16 v1, 0x3f800000    # 1.0f

    .line 59
    .line 60
    const/high16 v2, 0x3f800000    # 1.0f

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    const/4 v6, 0x0

    .line 64
    invoke-direct/range {v0 .. v8}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFIFIF)V

    .line 65
    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_2
    new-instance p1, LMa/n;

    .line 69
    .line 70
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :cond_3
    invoke-virtual {p0}, Lr6/c;->i()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    move v1, p3

    .line 81
    goto :goto_2

    .line 82
    :cond_4
    move v1, p4

    .line 83
    :goto_2
    invoke-virtual {p0}, Lr6/c;->i()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_5

    .line 88
    .line 89
    move v2, p4

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    move v2, p3

    .line 92
    :goto_3
    new-instance v0, Landroid/view/animation/ScaleAnimation;

    .line 93
    .line 94
    const/4 v7, 0x1

    .line 95
    const/4 v8, 0x0

    .line 96
    const/high16 v3, 0x3f800000    # 1.0f

    .line 97
    .line 98
    const/high16 v4, 0x3f800000    # 1.0f

    .line 99
    .line 100
    const/4 v5, 0x1

    .line 101
    const/high16 v6, 0x3f000000    # 0.5f

    .line 102
    .line 103
    invoke-direct/range {v0 .. v8}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFIFIF)V

    .line 104
    .line 105
    .line 106
    return-object v0

    .line 107
    :cond_6
    invoke-virtual {p0}, Lr6/c;->i()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_7

    .line 112
    .line 113
    move v1, p3

    .line 114
    goto :goto_4

    .line 115
    :cond_7
    move v1, p4

    .line 116
    :goto_4
    invoke-virtual {p0}, Lr6/c;->i()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_8

    .line 121
    .line 122
    move v2, p4

    .line 123
    goto :goto_5

    .line 124
    :cond_8
    move v2, p3

    .line 125
    :goto_5
    new-instance v0, Landroid/view/animation/ScaleAnimation;

    .line 126
    .line 127
    const/4 v7, 0x1

    .line 128
    const/high16 v8, 0x3f000000    # 0.5f

    .line 129
    .line 130
    const/4 v5, 0x1

    .line 131
    const/high16 v6, 0x3f000000    # 0.5f

    .line 132
    .line 133
    move v3, v1

    .line 134
    move v4, v2

    .line 135
    invoke-direct/range {v0 .. v8}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFIFIF)V

    .line 136
    .line 137
    .line 138
    return-object v0

    .line 139
    :cond_9
    invoke-virtual {p0}, Lr6/c;->i()Z

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    if-eqz p2, :cond_a

    .line 144
    .line 145
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 146
    .line 147
    .line 148
    move-result p2

    .line 149
    goto :goto_6

    .line 150
    :cond_a
    move p2, p4

    .line 151
    :goto_6
    invoke-virtual {p0}, Lr6/c;->i()Z

    .line 152
    .line 153
    .line 154
    move-result p3

    .line 155
    if-eqz p3, :cond_b

    .line 156
    .line 157
    goto :goto_7

    .line 158
    :cond_b
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 159
    .line 160
    .line 161
    move-result p4

    .line 162
    :goto_7
    new-instance p3, Lr6/m;

    .line 163
    .line 164
    invoke-direct {p3, p1, p2, p4}, Lr6/m;-><init>(Landroid/view/View;FF)V

    .line 165
    .line 166
    .line 167
    return-object p3

    .line 168
    :cond_c
    new-instance p1, Lcom/facebook/react/uimanager/u;

    .line 169
    .line 170
    const-string p2, "Missing animated property from animation config"

    .line 171
    .line 172
    invoke-direct {p1, p2}, Lcom/facebook/react/uimanager/u;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw p1
.end method

.method public g()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr6/a;->e()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lr6/a;->d()Lr6/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public abstract i()Z
.end method
