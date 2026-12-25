.class public final LWb/z;
.super LWb/b;
.source "SourceFile"


# instance fields
.field private final c:Lic/S;


# direct methods
.method public constructor <init>(Ljava/util/List;Lic/S;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LWb/y;

    .line 12
    .line 13
    invoke-direct {v0, p2}, LWb/y;-><init>(Lic/S;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, v0}, LWb/b;-><init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, LWb/z;->c:Lic/S;

    .line 20
    .line 21
    return-void
.end method

.method private static final c(Lic/S;Lrb/H;)Lic/S;
    .locals 1

    .line 1
    const-string v0, "it"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method static synthetic d(Lic/S;Lrb/H;)Lic/S;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LWb/z;->c(Lic/S;Lrb/H;)Lic/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final e()Lic/S;
    .locals 1

    .line 1
    iget-object v0, p0, LWb/z;->c:Lic/S;

    .line 2
    .line 3
    return-object v0
.end method
