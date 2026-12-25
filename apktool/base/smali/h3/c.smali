.class public final Lh3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh3/c$a;
    }
.end annotation


# instance fields
.field private final a:[B

.field private final b:Lq3/o;


# direct methods
.method public constructor <init>([BLq3/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh3/c;->a:[B

    .line 5
    .line 6
    iput-object p2, p0, Lh3/c;->b:Lq3/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance p1, LWc/h;

    .line 2
    .line 3
    invoke-direct {p1}, LWc/h;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh3/c;->a:[B

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LWc/h;->N0([B)LWc/h;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lh3/c;->b:Lq3/o;

    .line 12
    .line 13
    invoke-virtual {v0}, Lq3/o;->g()LWc/o;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x4

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-static {p1, v0, v2, v1, v2}, Lf3/x;->c(LWc/j;LWc/o;Lf3/w$a;ILjava/lang/Object;)Lf3/w;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Lf3/j;->r:Lf3/j;

    .line 24
    .line 25
    new-instance v1, Lh3/o;

    .line 26
    .line 27
    invoke-direct {v1, p1, v2, v0}, Lh3/o;-><init>(Lf3/w;Ljava/lang/String;Lf3/j;)V

    .line 28
    .line 29
    .line 30
    return-object v1
.end method
