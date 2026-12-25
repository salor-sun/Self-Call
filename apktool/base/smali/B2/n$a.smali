.class final LB2/n$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB2/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field public final a:LB2/t;

.field public final b:LB2/w;

.field public final c:Lh2/O;

.field public final d:Lh2/P;

.field public e:I


# direct methods
.method public constructor <init>(LB2/t;LB2/w;Lh2/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB2/n$a;->a:LB2/t;

    .line 5
    .line 6
    iput-object p2, p0, LB2/n$a;->b:LB2/w;

    .line 7
    .line 8
    iput-object p3, p0, LB2/n$a;->c:Lh2/O;

    .line 9
    .line 10
    iget-object p1, p1, LB2/t;->g:LD1/v;

    .line 11
    .line 12
    iget-object p1, p1, LD1/v;->o:Ljava/lang/String;

    .line 13
    .line 14
    const-string p2, "audio/true-hd"

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    new-instance p1, Lh2/P;

    .line 23
    .line 24
    invoke-direct {p1}, Lh2/P;-><init>()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    :goto_0
    iput-object p1, p0, LB2/n$a;->d:Lh2/P;

    .line 30
    .line 31
    return-void
.end method
