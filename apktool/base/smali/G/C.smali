.class public abstract LG/C;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ljava/lang/Object;

.field private static final b:LG/M;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/C;->a:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, LG/C$a;

    .line 9
    .line 10
    invoke-direct {v0}, LG/C$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LG/C;->b:LG/M;

    .line 14
    .line 15
    return-void
.end method

.method public static final a(LG/d;LG/y;)LG/x;
    .locals 6

    .line 1
    new-instance v0, LG/B;

    .line 2
    .line 3
    const/4 v4, 0x4

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v2, p0

    .line 7
    move-object v1, p1

    .line 8
    invoke-direct/range {v0 .. v5}, LG/B;-><init>(LG/y;LG/d;LQa/i;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final b(LG/d;LG/y;)LG/t1;
    .locals 6

    .line 1
    new-instance v0, LG/B;

    .line 2
    .line 3
    const/4 v4, 0x4

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v2, p0

    .line 7
    move-object v1, p1

    .line 8
    invoke-direct/range {v0 .. v5}, LG/B;-><init>(LG/y;LG/d;LQa/i;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, LG/C;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
