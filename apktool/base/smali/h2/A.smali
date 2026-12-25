.class public abstract Lh2/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh2/J;


# instance fields
.field private final a:Lh2/J;


# direct methods
.method public constructor <init>(Lh2/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh2/A;->a:Lh2/J;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public f(J)Lh2/J$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lh2/A;->a:Lh2/J;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lh2/J;->f(J)Lh2/J$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public j()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh2/A;->a:Lh2/J;

    .line 2
    .line 3
    invoke-interface {v0}, Lh2/J;->j()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m()J
    .locals 2

    .line 1
    iget-object v0, p0, Lh2/A;->a:Lh2/J;

    .line 2
    .line 3
    invoke-interface {v0}, Lh2/J;->m()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
