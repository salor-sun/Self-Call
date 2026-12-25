.class abstract synthetic LG/R1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LO/p;

.field private static final b:LO/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO/p;

    .line 2
    .line 3
    invoke-direct {v0}, LO/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/R1;->a:LO/p;

    .line 7
    .line 8
    new-instance v0, LO/p;

    .line 9
    .line 10
    invoke-direct {v0}, LO/p;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LG/R1;->b:LO/p;

    .line 14
    .line 15
    return-void
.end method

.method public static final synthetic a()LO/p;
    .locals 1

    .line 1
    sget-object v0, LG/R1;->a:LO/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final b()LI/c;
    .locals 4

    .line 1
    sget-object v0, LG/R1;->b:LO/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LO/p;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LI/c;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, LI/c;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    new-array v3, v2, [LG/V;

    .line 15
    .line 16
    invoke-direct {v1, v3, v2}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, LO/p;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-object v1
.end method

.method public static final c(Lab/a;)LG/c2;
    .locals 2

    .line 1
    new-instance v0, LG/T;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LG/T;-><init>(Lab/a;LG/P1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
