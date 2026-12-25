.class Lic/U;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final q:Lic/v0;

.field private final r:Ljava/util/List;

.field private final s:Lic/r0;

.field private final t:Z

.field private final u:Lbc/k;


# direct methods
.method public constructor <init>(Lic/v0;Ljava/util/List;Lic/r0;ZLbc/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lic/U;->q:Lic/v0;

    .line 5
    .line 6
    iput-object p2, p0, Lic/U;->r:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lic/U;->s:Lic/r0;

    .line 9
    .line 10
    iput-boolean p4, p0, Lic/U;->t:Z

    .line 11
    .line 12
    iput-object p5, p0, Lic/U;->u:Lbc/k;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lic/U;->q:Lic/v0;

    .line 2
    .line 3
    iget-object v1, p0, Lic/U;->r:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lic/U;->s:Lic/r0;

    .line 6
    .line 7
    iget-boolean v3, p0, Lic/U;->t:Z

    .line 8
    .line 9
    iget-object v4, p0, Lic/U;->u:Lbc/k;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Ljc/g;

    .line 13
    .line 14
    invoke-static/range {v0 .. v5}, Lic/V;->b(Lic/v0;Ljava/util/List;Lic/r0;ZLbc/k;Ljc/g;)Lic/d0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
