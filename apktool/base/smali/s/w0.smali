.class public final Ls/w0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls/s0;


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Ls/w;

.field private final d:Ls/u0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(IILs/w;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ls/w0;->a:I

    .line 5
    .line 6
    iput p2, p0, Ls/w0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Ls/w0;->c:Ls/w;

    .line 9
    .line 10
    new-instance p1, Ls/u0;

    .line 11
    .line 12
    new-instance p2, Ls/B;

    .line 13
    .line 14
    invoke-virtual {p0}, Ls/w0;->f()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0}, Ls/w0;->e()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-direct {p2, v0, v1, p3}, Ls/B;-><init>(IILs/w;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p1, p2}, Ls/u0;-><init>(Ls/z;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Ls/w0;->d:Ls/u0;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public c(JLs/q;Ls/q;Ls/q;)Ls/q;
    .locals 6

    .line 1
    iget-object v0, p0, Ls/w0;->d:Ls/u0;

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
    iget-object v0, p0, Ls/w0;->d:Ls/u0;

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

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, Ls/w0;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Ls/w0;->a:I

    .line 2
    .line 3
    return v0
.end method
