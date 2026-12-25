.class final LG/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQa/i$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG/f$a;
    }
.end annotation


# static fields
.field public static final q:LG/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LG/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LG/f$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LG/f;->q:LG/f$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public M0(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LQa/i$b$a;->a(LQa/i$b;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public R0(LQa/i;)LQa/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LQa/i$b$a;->d(LQa/i$b;LQa/i;)LQa/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getKey()LQa/i$c;
    .locals 1

    .line 1
    sget-object v0, LG/f;->q:LG/f$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public m(LQa/i$c;)LQa/i$b;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LQa/i$b$a;->b(LQa/i$b;LQa/i$c;)LQa/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p0(LQa/i$c;)LQa/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LQa/i$b$a;->c(LQa/i$b;LQa/i$c;)LQa/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
