.class final Lg3/e$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg3/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg3/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:Lg3/c$b;


# direct methods
.method public constructor <init>(Lg3/c$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg3/e$b;->a:Lg3/c$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lg3/e$b;->a:Lg3/c$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lg3/c$b;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic b()Lg3/a$c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lg3/e$b;->d()Lg3/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()LWc/Q;
    .locals 2

    .line 1
    iget-object v0, p0, Lg3/e$b;->a:Lg3/c$b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lg3/c$b;->f(I)LWc/Q;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public d()Lg3/e$c;
    .locals 2

    .line 1
    iget-object v0, p0, Lg3/e$b;->a:Lg3/c$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lg3/c$b;->c()Lg3/c$d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v1, Lg3/e$c;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lg3/e$c;-><init>(Lg3/c$d;)V

    .line 12
    .line 13
    .line 14
    return-object v1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method public getMetadata()LWc/Q;
    .locals 2

    .line 1
    iget-object v0, p0, Lg3/e$b;->a:Lg3/c$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lg3/c$b;->f(I)LWc/Q;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method
