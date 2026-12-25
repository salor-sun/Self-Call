.class public final LB0/n;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB0/n$a;
    }
.end annotation


# static fields
.field public static final c:LB0/n$a;

.field public static final d:I

.field private static final e:LB0/o;

.field private static final f:Lxc/K;


# instance fields
.field private final a:LB0/e;

.field private b:Lxc/N;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LB0/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LB0/n$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LB0/n;->c:LB0/n$a;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LB0/n;->d:I

    .line 12
    .line 13
    new-instance v0, LB0/o;

    .line 14
    .line 15
    invoke-direct {v0}, LB0/o;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, LB0/n;->e:LB0/o;

    .line 19
    .line 20
    sget-object v0, Lxc/K;->n:Lxc/K$b;

    .line 21
    .line 22
    new-instance v1, LB0/n$b;

    .line 23
    .line 24
    invoke-direct {v1, v0}, LB0/n$b;-><init>(Lxc/K$b;)V

    .line 25
    .line 26
    .line 27
    sput-object v1, LB0/n;->f:Lxc/K;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(LB0/e;LQa/i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LB0/n;->a:LB0/e;

    .line 3
    sget-object p1, LB0/n;->f:Lxc/K;

    .line 4
    invoke-static {}, LF0/n;->a()Lxc/J;

    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, LQa/i;->R0(LQa/i;)LQa/i;

    move-result-object p1

    invoke-interface {p1, p2}, LQa/i;->R0(LQa/i;)LQa/i;

    move-result-object p1

    .line 6
    sget-object v0, Lxc/w0;->o:Lxc/w0$b;

    invoke-interface {p2, v0}, LQa/i;->m(LQa/i$c;)LQa/i$b;

    move-result-object p2

    check-cast p2, Lxc/w0;

    invoke-static {p2}, Lxc/Q0;->a(Lxc/w0;)Lxc/z;

    move-result-object p2

    .line 7
    invoke-interface {p1, p2}, LQa/i;->R0(LQa/i;)LQa/i;

    move-result-object p1

    .line 8
    invoke-static {p1}, Lxc/O;->a(LQa/i;)Lxc/N;

    move-result-object p1

    iput-object p1, p0, LB0/n;->b:Lxc/N;

    return-void
.end method

.method public synthetic constructor <init>(LB0/e;LQa/i;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 9
    new-instance p1, LB0/e;

    invoke-direct {p1}, LB0/e;-><init>()V

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    .line 10
    sget-object p2, LQa/j;->q:LQa/j;

    .line 11
    :cond_1
    invoke-direct {p0, p1, p2}, LB0/n;-><init>(LB0/e;LQa/i;)V

    return-void
.end method


# virtual methods
.method public a(LB0/E;LB0/w;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LB0/H;
    .locals 0

    .line 1
    invoke-virtual {p1}, LB0/E;->c()LB0/h;

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return-object p1
.end method
