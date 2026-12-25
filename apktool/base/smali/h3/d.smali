.class public final Lh3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh3/d$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/nio/ByteBuffer;

.field private final b:Lq3/o;


# direct methods
.method public constructor <init>(Ljava/nio/ByteBuffer;Lq3/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh3/d;->a:Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    iput-object p2, p0, Lh3/d;->b:Lq3/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance p1, Lh3/o;

    .line 2
    .line 3
    iget-object v0, p0, Lh3/d;->a:Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    invoke-static {v0}, Lh3/e;->a(Ljava/nio/ByteBuffer;)LWc/a0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LWc/K;->d(LWc/a0;)LWc/j;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lh3/d;->b:Lq3/o;

    .line 14
    .line 15
    invoke-virtual {v1}, Lq3/o;->g()LWc/o;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lf3/h;

    .line 20
    .line 21
    iget-object v3, p0, Lh3/d;->a:Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    invoke-direct {v2, v3}, Lf3/h;-><init>(Ljava/nio/ByteBuffer;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v1, v2}, Lf3/x;->a(LWc/j;LWc/o;Lf3/w$a;)Lf3/w;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    sget-object v2, Lf3/j;->r:Lf3/j;

    .line 32
    .line 33
    invoke-direct {p1, v0, v1, v2}, Lh3/o;-><init>(Lf3/w;Ljava/lang/String;Lf3/j;)V

    .line 34
    .line 35
    .line 36
    return-object p1
.end method
