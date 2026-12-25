.class public final LI1/p$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI1/f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI1/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:LI1/x;

.field private b:LI1/B;

.field private c:La8/m;

.field private d:Ljava/lang/String;

.field private e:I

.field private f:I

.field private g:Z

.field private h:Z

.field private i:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LI1/x;

    .line 5
    .line 6
    invoke-direct {v0}, LI1/x;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LI1/p$b;->a:LI1/x;

    .line 10
    .line 11
    const/16 v0, 0x1f40

    .line 12
    .line 13
    iput v0, p0, LI1/p$b;->e:I

    .line 14
    .line 15
    iput v0, p0, LI1/p$b;->f:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public bridge synthetic a()LI1/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI1/p$b;->b()LI1/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b()LI1/p;
    .locals 10

    .line 1
    new-instance v0, LI1/p;

    .line 2
    .line 3
    iget-object v1, p0, LI1/p$b;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, LI1/p$b;->e:I

    .line 6
    .line 7
    iget v3, p0, LI1/p$b;->f:I

    .line 8
    .line 9
    iget-boolean v4, p0, LI1/p$b;->g:Z

    .line 10
    .line 11
    iget-boolean v5, p0, LI1/p$b;->h:Z

    .line 12
    .line 13
    iget-object v6, p0, LI1/p$b;->a:LI1/x;

    .line 14
    .line 15
    iget-object v7, p0, LI1/p$b;->c:La8/m;

    .line 16
    .line 17
    iget-boolean v8, p0, LI1/p$b;->i:Z

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    invoke-direct/range {v0 .. v9}, LI1/p;-><init>(Ljava/lang/String;IIZZLI1/x;La8/m;ZLI1/p$a;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LI1/p$b;->b:LI1/B;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0, v1}, LI1/b;->i(LI1/B;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-object v0
.end method

.method public c(Ljava/lang/String;)LI1/p$b;
    .locals 0

    .line 1
    iput-object p1, p0, LI1/p$b;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
