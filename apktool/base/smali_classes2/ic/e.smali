.class Lic/e;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final q:Ljava/util/Collection;

.field private final r:Lic/u0;

.field private final s:Lmc/r;

.field private final t:Lmc/j;


# direct methods
.method public constructor <init>(Ljava/util/Collection;Lic/u0;Lmc/r;Lmc/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lic/e;->q:Ljava/util/Collection;

    .line 5
    .line 6
    iput-object p2, p0, Lic/e;->r:Lic/u0;

    .line 7
    .line 8
    iput-object p3, p0, Lic/e;->s:Lmc/r;

    .line 9
    .line 10
    iput-object p4, p0, Lic/e;->t:Lmc/j;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lic/e;->q:Ljava/util/Collection;

    .line 2
    .line 3
    iget-object v1, p0, Lic/e;->r:Lic/u0;

    .line 4
    .line 5
    iget-object v2, p0, Lic/e;->s:Lmc/r;

    .line 6
    .line 7
    iget-object v3, p0, Lic/e;->t:Lmc/j;

    .line 8
    .line 9
    check-cast p1, Lic/u0$a;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Lic/g;->a(Ljava/util/Collection;Lic/u0;Lmc/r;Lmc/j;Lic/u0$a;)LMa/D;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
