.class public final Lrb/X;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lrb/i;

.field private final b:Ljava/util/List;

.field private final c:Lrb/X;


# direct methods
.method public constructor <init>(Lrb/i;Ljava/util/List;Lrb/X;)V
    .locals 1

    .line 1
    const-string v0, "classifierDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "arguments"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lrb/X;->a:Lrb/i;

    .line 15
    .line 16
    iput-object p2, p0, Lrb/X;->b:Ljava/util/List;

    .line 17
    .line 18
    iput-object p3, p0, Lrb/X;->c:Lrb/X;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lrb/X;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lrb/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lrb/X;->a:Lrb/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Lrb/X;
    .locals 1

    .line 1
    iget-object v0, p0, Lrb/X;->c:Lrb/X;

    .line 2
    .line 3
    return-object v0
.end method
