.class public final LS/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS/f;
.implements LH/f;
.implements LQa/i$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS/h$a;
    }
.end annotation


# static fields
.field public static final r:LS/h$a;

.field public static final s:I


# instance fields
.field private final q:LG/s;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LS/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LS/h$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LS/h;->r:LS/h$a;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LS/h;->s:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(LG/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/h;->q:LG/s;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic d(LS/h;Ljava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LS/h;->f(LS/h;Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static final f(LS/h;Ljava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LS/h;->q:LG/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/s;->v1(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public a(Ljava/lang/Throwable;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    new-instance v0, LS/g;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, LS/g;-><init>(LS/h;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, LS/d;->c(Ljava/lang/Throwable;Lab/a;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public c(Ljava/lang/Integer;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p1, p0, LS/h;->q:LG/s;

    .line 2
    .line 3
    invoke-virtual {p1}, LG/s;->c1()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getKey()LQa/i$c;
    .locals 1

    .line 1
    sget-object v0, LS/h;->r:LS/h$a;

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
