.class public final Lv0/u;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lv0/s;

.field private final b:LK0/p;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lv0/s;LK0/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv0/u;->a:Lv0/s;

    .line 5
    .line 6
    iput-object p2, p0, Lv0/u;->b:LK0/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()LK0/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/u;->b:LK0/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lv0/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/u;->a:Lv0/s;

    .line 2
    .line 3
    return-object v0
.end method
