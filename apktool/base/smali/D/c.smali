.class public abstract LD/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LG/W0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LD/b;

    .line 2
    .line 3
    invoke-direct {v0}, LD/b;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v2, v0, v1, v2}, LG/H;->h(LG/P1;Lab/a;ILjava/lang/Object;)LG/W0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, LD/c;->a:LG/W0;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a()LD/a;
    .locals 1

    .line 1
    invoke-static {}, LD/c;->b()LD/a;

    const/4 v0, 0x0

    return-object v0
.end method

.method private static final b()LD/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public static final c()LG/W0;
    .locals 1

    .line 1
    sget-object v0, LD/c;->a:LG/W0;

    .line 2
    .line 3
    return-object v0
.end method
