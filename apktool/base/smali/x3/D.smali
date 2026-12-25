.class public final Lx3/D;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx3/D$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Z


# direct methods
.method synthetic constructor <init>(Lx3/D$a;Lx3/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lx3/D$a;->c(Lx3/D$a;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    iput-object p2, p0, Lx3/D;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {p1}, Lx3/D$a;->d(Lx3/D$a;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput-boolean p1, p0, Lx3/D;->b:Z

    .line 15
    .line 16
    return-void
.end method

.method public static b()Lx3/D$a;
    .locals 2

    .line 1
    new-instance v0, Lx3/D$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lx3/D$a;-><init>(Lx3/X;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx3/D;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx3/D;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
