.class Lic/o;
.super Ljava/lang/Object;

# interfaces
.implements Lab/a;


# instance fields
.field private final q:Lic/p$a;

.field private final r:Lic/p;


# direct methods
.method public constructor <init>(Lic/p$a;Lic/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lic/o;->q:Lic/p$a;

    .line 5
    .line 6
    iput-object p2, p0, Lic/o;->r:Lic/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lic/o;->q:Lic/p$a;

    .line 2
    .line 3
    iget-object v1, p0, Lic/o;->r:Lic/p;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lic/p$a;->c(Lic/p$a;Lic/p;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
