; jpackage org.allbinary.game.terrain
; jclass TerrainEventFactory extends Object implements AllBinaryEventObjectFactoryInterface
Global TerrainEventFactory__sinit% = 0
Function TerrainEventFactory__clinit%()
    If (TerrainEventFactory__sinit <> 0) Then
        Return 0
    EndIf
    TerrainEventFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TerrainEventFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TerrainEventFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TerrainEventFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TerrainEventFactory__new_0%()
    Local this%
    TerrainEventFactory__clinit()
    this = jnew(jcid_TerrainEventFactory, jsize_TerrainEventFactory)
    TerrainEventFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TerrainEventFactory__m_getInstance_0%(this%)
    Return TerrainEvent__new_1(jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function

