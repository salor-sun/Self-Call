.class public final LE/m$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/m$a;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LQ/F;


# direct methods
.method public constructor <init>(LQ/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/m$a$a;->q:LQ/F;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lw/h;

    .line 2
    .line 3
    instance-of p2, p1, Lw/n;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, LE/m$a$a;->q:LQ/F;

    .line 8
    .line 9
    invoke-virtual {p2, p1}, LQ/F;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of p2, p1, Lw/o;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    iget-object p2, p0, LE/m$a$a;->q:LQ/F;

    .line 18
    .line 19
    check-cast p1, Lw/o;

    .line 20
    .line 21
    invoke-virtual {p1}, Lw/o;->a()Lw/n;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2, p1}, LQ/F;->remove(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    instance-of p2, p1, Lw/m;

    .line 30
    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    iget-object p2, p0, LE/m$a$a;->q:LQ/F;

    .line 34
    .line 35
    check-cast p1, Lw/m;

    .line 36
    .line 37
    invoke-virtual {p1}, Lw/m;->a()Lw/n;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p2, p1}, LQ/F;->remove(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 45
    .line 46
    return-object p1
.end method
