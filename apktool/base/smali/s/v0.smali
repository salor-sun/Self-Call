.class public final Ls/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls/t0;


# instance fields
.field private final synthetic a:Ls/u0;

.field private final b:F

.field private final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(FFLs/q;)V
    .locals 0

    .line 5
    invoke-static {p3, p1, p2}, Ls/r0;->a(Ls/q;FF)Ls/s;

    move-result-object p3

    .line 6
    invoke-direct {p0, p1, p2, p3}, Ls/v0;-><init>(FFLs/s;)V

    return-void
.end method

.method private constructor <init>(FFLs/s;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ls/u0;

    invoke-direct {v0, p3}, Ls/u0;-><init>(Ls/s;)V

    iput-object v0, p0, Ls/v0;->a:Ls/u0;

    .line 3
    iput p1, p0, Ls/v0;->b:F

    .line 4
    iput p2, p0, Ls/v0;->c:F

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ls/v0;->a:Ls/u0;

    .line 2
    .line 3
    invoke-interface {v0}, Ls/t0;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b(Ls/q;Ls/q;Ls/q;)J
    .locals 1

    .line 1
    iget-object v0, p0, Ls/v0;->a:Ls/u0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Ls/u0;->b(Ls/q;Ls/q;Ls/q;)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public c(JLs/q;Ls/q;Ls/q;)Ls/q;
    .locals 6

    .line 1
    iget-object v0, p0, Ls/v0;->a:Ls/u0;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    invoke-virtual/range {v0 .. v5}, Ls/u0;->c(JLs/q;Ls/q;Ls/q;)Ls/q;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public d(JLs/q;Ls/q;Ls/q;)Ls/q;
    .locals 6

    .line 1
    iget-object v0, p0, Ls/v0;->a:Ls/u0;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    invoke-virtual/range {v0 .. v5}, Ls/u0;->d(JLs/q;Ls/q;Ls/q;)Ls/q;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public g(Ls/q;Ls/q;Ls/q;)Ls/q;
    .locals 1

    .line 1
    iget-object v0, p0, Ls/v0;->a:Ls/u0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Ls/u0;->g(Ls/q;Ls/q;Ls/q;)Ls/q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
