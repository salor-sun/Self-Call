.class public final LI0/o$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI0/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:LI0/o$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LI0/o$a;

    .line 2
    .line 3
    invoke-direct {v0}, LI0/o$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LI0/o$a;->a:LI0/o$a;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(La0/P;F)LI0/o;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LI0/o$b;->b:LI0/o$b;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    instance-of v0, p1, La0/v0;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    new-instance v0, LI0/b;

    .line 11
    .line 12
    check-cast p1, La0/v0;

    .line 13
    .line 14
    invoke-direct {v0, p1, p2}, LI0/b;-><init>(La0/v0;F)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    new-instance p1, LMa/n;

    .line 19
    .line 20
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public final b(J)LI0/o;
    .locals 2

    .line 1
    const-wide/16 v0, 0x10

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LI0/c;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p1, p2, v1}, LI0/c;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object p1, LI0/o$b;->b:LI0/o$b;

    .line 15
    .line 16
    return-object p1
.end method
