.class public Llb/E0;
.super Llb/K0;
.source "SourceFile"

# interfaces
.implements Lib/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llb/E0$a;
    }
.end annotation


# instance fields
.field private final E:Lkotlin/Lazy;

.field private final F:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Llb/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Llb/K0;-><init>(Llb/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    sget-object p1, LMa/m;->r:LMa/m;

    new-instance p2, Llb/C0;

    invoke-direct {p2, p0}, Llb/C0;-><init>(Llb/E0;)V

    invoke-static {p1, p2}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, Llb/E0;->E:Lkotlin/Lazy;

    .line 3
    new-instance p2, Llb/D0;

    invoke-direct {p2, p0}, Llb/D0;-><init>(Llb/E0;)V

    invoke-static {p1, p2}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Llb/E0;->F:Lkotlin/Lazy;

    return-void
.end method

.method public constructor <init>(Llb/d0;Lrb/Z;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2}, Llb/K0;-><init>(Llb/d0;Lrb/Z;)V

    .line 5
    sget-object p1, LMa/m;->r:LMa/m;

    new-instance p2, Llb/C0;

    invoke-direct {p2, p0}, Llb/C0;-><init>(Llb/E0;)V

    invoke-static {p1, p2}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, Llb/E0;->E:Lkotlin/Lazy;

    .line 6
    new-instance p2, Llb/D0;

    invoke-direct {p2, p0}, Llb/D0;-><init>(Llb/E0;)V

    invoke-static {p1, p2}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Llb/E0;->F:Lkotlin/Lazy;

    return-void
.end method

.method private static final u0(Llb/E0;)Llb/E0$a;
    .locals 1

    .line 1
    new-instance v0, Llb/E0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Llb/E0$a;-><init>(Llb/E0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method static synthetic v0(Llb/E0;)Llb/E0$a;
    .locals 0

    .line 1
    invoke-static {p0}, Llb/E0;->u0(Llb/E0;)Llb/E0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic w0(Llb/E0;)Ljava/lang/reflect/Member;
    .locals 0

    .line 1
    invoke-static {p0}, Llb/E0;->x0(Llb/E0;)Ljava/lang/reflect/Member;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final x0(Llb/E0;)Ljava/lang/reflect/Member;
    .locals 0

    .line 1
    invoke-virtual {p0}, Llb/K0;->n0()Ljava/lang/reflect/Member;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Llb/E0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/E0;->y0()Llb/E0$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Llb/A;->t([Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic h()Lib/k$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/E0;->y0()Llb/E0$a;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic h()Lib/m$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, Llb/E0;->y0()Llb/E0$a;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic r0()Llb/K0$c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llb/E0;->y0()Llb/E0$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public y0()Llb/E0$a;
    .locals 1

    .line 1
    iget-object v0, p0, Llb/E0;->E:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llb/E0$a;

    .line 8
    .line 9
    return-object v0
.end method
