.class final Ljc/u;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lic/S;

.field private final b:Ljc/u;


# direct methods
.method public constructor <init>(Lic/S;Ljc/u;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ljc/u;->a:Lic/S;

    .line 10
    .line 11
    iput-object p2, p0, Ljc/u;->b:Ljc/u;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Ljc/u;
    .locals 1

    .line 1
    iget-object v0, p0, Ljc/u;->b:Ljc/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lic/S;
    .locals 1

    .line 1
    iget-object v0, p0, Ljc/u;->a:Lic/S;

    .line 2
    .line 3
    return-object v0
.end method
