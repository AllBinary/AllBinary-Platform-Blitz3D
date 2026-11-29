; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass CustomMapGeneratorBase extends Object
Global CustomMapGeneratorBase__sinit% = 0
Function CustomMapGeneratorBase__clinit%()
    If (CustomMapGeneratorBase__sinit <> 0) Then
        Return 0
    EndIf
    CustomMapGeneratorBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomMapGeneratorBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomMapGeneratorBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomMapGeneratorBase__initFields(this)
    Return 0
End Function
Function CustomMapGeneratorBase__new_0%()
    Local this%
    CustomMapGeneratorBase__clinit()
    this = jnew(jcid_CustomMapGeneratorBase, jsize_CustomMapGeneratorBase)
    CustomMapGeneratorBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomMapGeneratorBase__m_copyMapIntoCustomMap_0%(this%)
    Return 0
    Return 0
End Function
Function CustomMapGeneratorBase__m_getCustomMapArray_0%(this%)
    Return jgetf_NULL_INT_ARRAY_ARRAY(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function CustomMapGeneratorBase__m_getCustomType_3__pIII%(this%, p_column%, p_row%, p_currentType%)
    Local l_column%, l_row%, l_currentType%
    l_column = p_column
    l_row = p_row
    l_currentType = p_currentType
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function

