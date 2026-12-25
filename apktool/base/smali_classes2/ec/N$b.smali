.class public final Lec/N$b;
.super Lec/N;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lec/N;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final d:LQb/c;


# direct methods
.method public constructor <init>(LQb/c;LNb/d;LNb/h;Lrb/h0;)V
    .locals 1

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "typeTable"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p0, p2, p3, p4, v0}, Lec/N;-><init>(LNb/d;LNb/h;Lrb/h0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lec/N$b;->d:LQb/c;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public a()LQb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lec/N$b;->d:LQb/c;

    .line 2
    .line 3
    return-object v0
.end method
