; jpackage org.allbinary.game.terrain
; jclass TerrainEvent extends AllBinaryEventObject
; jfield TerrainEvent basicTerrainInfo
Global TerrainEvent__sinit% = 0
Function TerrainEvent__clinit%()
    If (TerrainEvent__sinit <> 0) Then
        Return 0
    EndIf
    TerrainEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function TerrainEvent__initFields%(this%)
    TerrainEvent__uset_basicTerrainInfo(this, BasicTerrainInfo__sget_NULL_BASIC_TERRAIN_INFO())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEvent__init_1%(this%, p_basicTerrainInfo%)
    Local l_basicTerrainInfo%
    l_basicTerrainInfo = p_basicTerrainInfo
    AllBinaryEventObject__init_1(this, l_basicTerrainInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TerrainEvent__initFields(this)
    jm_setBasicTerrainInfo_1__hO(this, TerrainEvent__uget_basicTerrainInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TerrainEvent__new_1%(p_basicTerrainInfo%)
    Local this%
    TerrainEvent__clinit()
    this = jnew(jcid_TerrainEvent, jsize_TerrainEvent)
    TerrainEvent__init_1(this, p_basicTerrainInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TerrainEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_415ad4da53baec63))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f53fc928687a8a73))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(TerrainEvent__uget_basicTerrainInfo(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function TerrainEvent__m_getBasicTerrainInfo_0%(this%)
    Return TerrainEvent__uget_basicTerrainInfo(this)
    Return 0
    Return 0
End Function
Function TerrainEvent__m_setBasicTerrainInfo_1__pO%(this%, p_basicTerrainInfo%)
    Local l_basicTerrainInfo%
    l_basicTerrainInfo = p_basicTerrainInfo
    TerrainEvent__uset_basicTerrainInfo(this, l_basicTerrainInfo)
    Return 0
    Return 0
End Function
Function TerrainEvent__m_setBasicTerrainInfoForCircularStaticPool_1__pO%(this%, p_basicTerrainInfo%)
    Local l_basicTerrainInfo%
    l_basicTerrainInfo = p_basicTerrainInfo
    TerrainEvent__uset_basicTerrainInfo(this, l_basicTerrainInfo)
    Return 0
    Return 0
End Function
; jstr jls_415ad4da53baec63 "TerrainEvent: ~000A"
; jstr jls_f53fc928687a8a73 "LayerInterface: "

