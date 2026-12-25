.class public abstract Lic/G;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lic/I0;

.field private final b:Ljava/util/Set;

.field private final c:Lic/d0;


# direct methods
.method public constructor <init>(Lic/I0;Ljava/util/Set;Lic/d0;)V
    .locals 1

    .line 1
    const-string v0, "howThisTypeIsUsed"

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
    iput-object p1, p0, Lic/G;->a:Lic/I0;

    .line 10
    .line 11
    iput-object p2, p0, Lic/G;->b:Ljava/util/Set;

    .line 12
    .line 13
    iput-object p3, p0, Lic/G;->c:Lic/d0;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract a()Lic/d0;
.end method

.method public abstract b()Lic/I0;
.end method

.method public abstract c()Ljava/util/Set;
.end method

.method public abstract d(Lrb/m0;)Lic/G;
.end method

.method public abstract hashCode()I
.end method
