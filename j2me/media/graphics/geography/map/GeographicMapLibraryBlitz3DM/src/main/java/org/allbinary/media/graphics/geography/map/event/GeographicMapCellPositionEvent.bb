; jpackage org.allbinary.media.graphics.geography.map.event
; jclass GeographicMapCellPositionEvent extends AllBinaryEventObject
; jfield GeographicMapCellPositionEvent geographicMapCellPosition
Global GeographicMapCellPositionEvent__sinit% = 0
Function GeographicMapCellPositionEvent__clinit%()
    If (GeographicMapCellPositionEvent__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEvent__initFields%(this%)
    GeographicMapCellPositionEvent__uset_geographicMapCellPosition(this, jgetf_NONE(CellPositionFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEvent__init_2%(this%, p_anyType%, p_geographicMapCellPosition%)
    Local l_anyType%, l_geographicMapCellPosition%
    l_anyType = p_anyType
    l_geographicMapCellPosition = p_geographicMapCellPosition
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionEvent__initFields(this)
    GeographicMapCellPositionEvent__uset_geographicMapCellPosition(this, l_geographicMapCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEvent__new_2%(p_anyType%, p_geographicMapCellPosition%)
    Local this%
    GeographicMapCellPositionEvent__clinit()
    this = jnew(jcid_GeographicMapCellPositionEvent, jsize_GeographicMapCellPositionEvent)
    GeographicMapCellPositionEvent__init_2(this, p_anyType, p_geographicMapCellPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPositionEvent__m_init_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_setSource_1__hO__xAny(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEvent__m_setGeographicMapCellPosition_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    GeographicMapCellPositionEvent__uset_geographicMapCellPosition(this, l_geographicMapCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEvent__m_getGeographicMapCellPosition_0%(this%)
    Return GeographicMapCellPositionEvent__uget_geographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_69656a1391e4b3ce))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fbfcf81730918f16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), jm_getGeographicMapCellPosition_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_69656a1391e4b3ce "CellPositionEvent: "
; jstr jls_fbfcf81730918f16 "~000AGeographicMapCellPosition: "

