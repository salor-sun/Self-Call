.class public abstract LE/U;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(ILG/m;I)Ljava/lang/String;
    .locals 2

    .line 1
    const p2, -0x32667688    # -3.219904E8f

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Landroidx/compose/ui/platform/N;->f()LG/W0;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p1, p2}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Landroidx/compose/ui/platform/N;->g()LG/W0;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-interface {p1, p2}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    sget-object v0, LE/T;->a:LE/T$a;

    .line 29
    .line 30
    invoke-virtual {v0}, LE/T$a;->d()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-static {p0, v1}, LE/T;->f(II)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    sget p0, LT/k;->f:I

    .line 41
    .line 42
    invoke-virtual {p2, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const-string p2, "resources.getString(R.string.navigation_menu)"

    .line 47
    .line 48
    invoke-static {p0, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {v0}, LE/T$a;->a()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-static {p0, v1}, LE/T;->f(II)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    sget p0, LT/k;->a:I

    .line 63
    .line 64
    invoke-virtual {p2, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    const-string p2, "resources.getString(R.string.close_drawer)"

    .line 69
    .line 70
    invoke-static {p0, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-virtual {v0}, LE/T$a;->b()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-static {p0, v1}, LE/T;->f(II)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    sget p0, LT/k;->b:I

    .line 85
    .line 86
    invoke-virtual {p2, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    const-string p2, "resources.getString(R.string.close_sheet)"

    .line 91
    .line 92
    invoke-static {p0, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    invoke-virtual {v0}, LE/T$a;->c()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-static {p0, v0}, LE/T;->f(II)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-eqz p0, :cond_3

    .line 105
    .line 106
    sget p0, LT/k;->c:I

    .line 107
    .line 108
    invoke-virtual {p2, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    const-string p2, "resources.getString(R.string.default_error_message)"

    .line 113
    .line 114
    invoke-static {p0, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_3
    const-string p0, ""

    .line 119
    .line 120
    :goto_0
    invoke-interface {p1}, LG/m;->V()V

    .line 121
    .line 122
    .line 123
    return-object p0
.end method
