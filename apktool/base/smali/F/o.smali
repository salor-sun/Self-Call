.class public abstract LF/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LG/W0;

.field private static final b:LF/f;

.field private static final c:LF/f;

.field private static final d:LF/f;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget-object v0, LF/o$a;->r:LF/o$a;

    .line 2
    .line 3
    invoke-static {v0}, LG/H;->j(Lab/a;)LG/W0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LF/o;->a:LG/W0;

    .line 8
    .line 9
    new-instance v0, LF/f;

    .line 10
    .line 11
    const v1, 0x3e23d70a    # 0.16f

    .line 12
    .line 13
    .line 14
    const v2, 0x3e75c28f    # 0.24f

    .line 15
    .line 16
    .line 17
    const v3, 0x3da3d70a    # 0.08f

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1, v2, v3, v2}, LF/f;-><init>(FFFF)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LF/o;->b:LF/f;

    .line 24
    .line 25
    new-instance v0, LF/f;

    .line 26
    .line 27
    const v1, 0x3df5c28f    # 0.12f

    .line 28
    .line 29
    .line 30
    const v2, 0x3d23d70a    # 0.04f

    .line 31
    .line 32
    .line 33
    invoke-direct {v0, v3, v1, v2, v1}, LF/f;-><init>(FFFF)V

    .line 34
    .line 35
    .line 36
    sput-object v0, LF/o;->c:LF/f;

    .line 37
    .line 38
    new-instance v0, LF/f;

    .line 39
    .line 40
    const v4, 0x3dcccccd    # 0.1f

    .line 41
    .line 42
    .line 43
    invoke-direct {v0, v3, v1, v2, v4}, LF/f;-><init>(FFFF)V

    .line 44
    .line 45
    .line 46
    sput-object v0, LF/o;->d:LF/f;

    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic a()LF/f;
    .locals 1

    .line 1
    sget-object v0, LF/o;->d:LF/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b()LF/f;
    .locals 1

    .line 1
    sget-object v0, LF/o;->b:LF/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic c()LF/f;
    .locals 1

    .line 1
    sget-object v0, LF/o;->c:LF/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final d()LG/W0;
    .locals 1

    .line 1
    sget-object v0, LF/o;->a:LG/W0;

    .line 2
    .line 3
    return-object v0
.end method
