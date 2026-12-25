.class final Lz2/e$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz2/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Lz2/e;


# direct methods
.method private constructor <init>(Lz2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz2/e$b;->a:Lz2/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lz2/e;Lz2/e$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lz2/e$b;-><init>(Lz2/e;)V

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/e$b;->a:Lz2/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz2/e;->r(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(ID)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/e$b;->a:Lz2/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lz2/e;->u(ID)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(IILh2/q;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/e$b;->a:Lz2/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lz2/e;->o(IILh2/q;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(IJ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/e$b;->a:Lz2/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lz2/e;->A(IJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/e$b;->a:Lz2/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz2/e;->x(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public f(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/e$b;->a:Lz2/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz2/e;->C(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g(ILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/e$b;->a:Lz2/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lz2/e;->J(ILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h(IJJ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lz2/e$b;->a:Lz2/e;

    .line 2
    .line 3
    move v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lz2/e;->I(IJJ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
