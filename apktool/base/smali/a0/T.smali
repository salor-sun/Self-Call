.class public final La0/T;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:La0/D;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, La0/D;

    .line 5
    .line 6
    invoke-direct {v0}, La0/D;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, La0/T;->a:La0/D;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()La0/D;
    .locals 1

    .line 1
    iget-object v0, p0, La0/T;->a:La0/D;

    .line 2
    .line 3
    return-object v0
.end method
