.class public abstract Lq3/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Le3/l$c;

.field private static final b:Le3/l$c;

.field private static final c:Le3/l$c;

.field private static final d:Le3/l$c;

.field private static final e:Le3/l$c;

.field private static final f:Le3/l$c;

.field private static final g:Le3/l$c;

.field private static final h:Le3/l$c;

.field private static final i:Le3/l$c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Le3/l$c;

    .line 2
    .line 3
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lq3/i;->a:Le3/l$c;

    .line 11
    .line 12
    new-instance v0, Le3/l$c;

    .line 13
    .line 14
    sget-object v1, Lv3/b;->b:Lv3/b;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lq3/i;->b:Le3/l$c;

    .line 20
    .line 21
    new-instance v0, Le3/l$c;

    .line 22
    .line 23
    invoke-static {}, Lw3/F;->a()Landroid/graphics/Bitmap$Config;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lq3/i;->c:Le3/l$c;

    .line 31
    .line 32
    new-instance v0, Le3/l$c;

    .line 33
    .line 34
    invoke-static {}, Lw3/F;->c()Landroid/graphics/ColorSpace;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lq3/i;->d:Le3/l$c;

    .line 42
    .line 43
    new-instance v0, Le3/l$c;

    .line 44
    .line 45
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lq3/i;->e:Le3/l$c;

    .line 51
    .line 52
    new-instance v0, Le3/l$c;

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    invoke-direct {v0, v2}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sput-object v0, Lq3/i;->f:Le3/l$c;

    .line 59
    .line 60
    new-instance v0, Le3/l$c;

    .line 61
    .line 62
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lq3/i;->g:Le3/l$c;

    .line 66
    .line 67
    new-instance v0, Le3/l$c;

    .line 68
    .line 69
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sput-object v0, Lq3/i;->h:Le3/l$c;

    .line 73
    .line 74
    new-instance v0, Le3/l$c;

    .line 75
    .line 76
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-direct {v0, v1}, Le3/l$c;-><init>(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lq3/i;->i:Le3/l$c;

    .line 82
    .line 83
    return-void
.end method

.method public static final a(Lq3/f;)Z
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->g:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->a(Lq3/f;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final b(Lq3/f;)Z
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->h:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->a(Lq3/f;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final c(Le3/l$c$a;)Le3/l$c;
    .locals 0

    .line 1
    sget-object p0, Lq3/i;->i:Le3/l$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final d(Lq3/f;)Z
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->i:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->a(Lq3/f;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final e(Lq3/o;)Z
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->i:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->b(Lq3/o;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final f(Lq3/f;)Landroid/graphics/Bitmap$Config;
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->c:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->a(Lq3/f;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/graphics/Bitmap$Config;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final g(Lq3/o;)Landroid/graphics/Bitmap$Config;
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->c:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->b(Lq3/o;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/graphics/Bitmap$Config;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final h(Le3/l$c$a;)Le3/l$c;
    .locals 0

    .line 1
    sget-object p0, Lq3/i;->c:Le3/l$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final i(Lq3/o;)Landroid/graphics/ColorSpace;
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->d:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->b(Lq3/o;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lq3/h;->a(Ljava/lang/Object;)Landroid/graphics/ColorSpace;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final j(Lq3/f;)Landroidx/lifecycle/k;
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->f:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->a(Lq3/f;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/k;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final k(Lq3/o;)Z
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->e:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->b(Lq3/o;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final l(Lq3/f;)Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lq3/i;->a:Le3/l$c;

    .line 2
    .line 3
    invoke-static {p0, v0}, Le3/m;->a(Lq3/f;Le3/l$c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method
