.class public abstract LS/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LG/W0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LS/n;

    .line 2
    .line 3
    invoke-direct {v0}, LS/n;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LG/H;->j(Lab/a;)LG/W0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LS/o;->a:LG/W0;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a()Ljava/util/Set;
    .locals 1

    .line 1
    invoke-static {}, LS/o;->b()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method private static final b()Ljava/util/Set;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public static final c()LG/W0;
    .locals 1

    .line 1
    sget-object v0, LS/o;->a:LG/W0;

    .line 2
    .line 3
    return-object v0
.end method
