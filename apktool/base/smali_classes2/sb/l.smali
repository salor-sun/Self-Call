.class public final Lsb/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lsb/c;


# instance fields
.field private final a:Lob/i;

.field private final b:LQb/c;

.field private final c:Ljava/util/Map;

.field private final d:Z

.field private final e:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Lob/i;LQb/c;Ljava/util/Map;Z)V
    .locals 1

    const-string v0, "builtIns"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "allValueArguments"

    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lsb/l;->a:Lob/i;

    .line 3
    iput-object p2, p0, Lsb/l;->b:LQb/c;

    .line 4
    iput-object p3, p0, Lsb/l;->c:Ljava/util/Map;

    .line 5
    iput-boolean p4, p0, Lsb/l;->d:Z

    .line 6
    sget-object p1, LMa/m;->r:LMa/m;

    new-instance p2, Lsb/k;

    invoke-direct {p2, p0}, Lsb/k;-><init>(Lsb/l;)V

    invoke-static {p1, p2}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lsb/l;->e:Lkotlin/Lazy;

    return-void
.end method

.method public synthetic constructor <init>(Lob/i;LQb/c;Ljava/util/Map;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lsb/l;-><init>(Lob/i;LQb/c;Ljava/util/Map;Z)V

    return-void
.end method

.method static synthetic b(Lsb/l;)Lic/d0;
    .locals 0

    .line 1
    invoke-static {p0}, Lsb/l;->d(Lsb/l;)Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Lsb/l;)Lic/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lsb/l;->a:Lob/i;

    .line 2
    .line 3
    invoke-virtual {p0}, Lsb/l;->f()LQb/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Lob/i;->p(LQb/c;)Lrb/e;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Lrb/e;->r()Lic/d0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lsb/l;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()LQb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lsb/l;->b:LQb/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Lic/S;
    .locals 2

    .line 1
    iget-object v0, p0, Lsb/l;->e:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getValue(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lic/S;

    .line 13
    .line 14
    return-object v0
.end method

.method public m()Lrb/h0;
    .locals 2

    .line 1
    sget-object v0, Lrb/h0;->a:Lrb/h0;

    .line 2
    .line 3
    const-string v1, "NO_SOURCE"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
