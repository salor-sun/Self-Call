.class public final Lf3/g$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf3/m$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf3/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final a:LGc/h;

.field private final b:Lf3/s;


# direct methods
.method public constructor <init>(LGc/h;Lf3/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf3/g$c;->a:LGc/h;

    .line 5
    .line 6
    iput-object p2, p0, Lf3/g$c;->b:Lf3/s;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lh3/o;Lq3/o;Le3/r;)Lf3/m;
    .locals 2

    .line 1
    new-instance p3, Lf3/g;

    .line 2
    .line 3
    invoke-virtual {p1}, Lh3/o;->c()Lf3/w;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lf3/g$c;->a:LGc/h;

    .line 8
    .line 9
    iget-object v1, p0, Lf3/g$c;->b:Lf3/s;

    .line 10
    .line 11
    invoke-direct {p3, p1, p2, v0, v1}, Lf3/g;-><init>(Lf3/w;Lq3/o;LGc/h;Lf3/s;)V

    .line 12
    .line 13
    .line 14
    return-object p3
.end method
