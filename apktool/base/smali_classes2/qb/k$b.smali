.class public final Lqb/k$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lqb/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Lrb/H;

.field private final b:Z


# direct methods
.method public constructor <init>(Lrb/H;Z)V
    .locals 1

    .line 1
    const-string v0, "ownerModuleDescriptor"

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
    iput-object p1, p0, Lqb/k$b;->a:Lrb/H;

    .line 10
    .line 11
    iput-boolean p2, p0, Lqb/k$b;->b:Z

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Lrb/H;
    .locals 1

    .line 1
    iget-object v0, p0, Lqb/k$b;->a:Lrb/H;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lqb/k$b;->b:Z

    .line 2
    .line 3
    return v0
.end method
