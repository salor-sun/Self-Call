.class public final LH1/h$k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation


# instance fields
.field public final a:LH1/h$b;

.field public final b:Lb8/u;

.field public final c:LH1/h$d;

.field public final d:LH1/h$f;

.field public final e:LH1/h$j;


# direct methods
.method public constructor <init>(LH1/h$b;Ljava/util/List;LH1/h$d;LH1/h$f;LH1/h$j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH1/h$k;->a:LH1/h$b;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-static {p2}, Lb8/u;->z(Ljava/util/Collection;)Lb8/u;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lb8/u;->F()Lb8/u;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    iput-object p1, p0, LH1/h$k;->b:Lb8/u;

    .line 18
    .line 19
    iput-object p3, p0, LH1/h$k;->c:LH1/h$d;

    .line 20
    .line 21
    iput-object p4, p0, LH1/h$k;->d:LH1/h$f;

    .line 22
    .line 23
    iput-object p5, p0, LH1/h$k;->e:LH1/h$j;

    .line 24
    .line 25
    return-void
.end method
