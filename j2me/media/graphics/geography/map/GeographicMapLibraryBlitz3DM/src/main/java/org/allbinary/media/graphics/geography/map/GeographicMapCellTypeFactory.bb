; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellTypeFactory extends Object
; jfield GeographicMapCellTypeFactory logUtil geographicMapCellTypeArray
Global GeographicMapCellTypeFactory__sinit% = 0
Global GeographicMapCellTypeFactory__sv_instance% = 0
Function GeographicMapCellTypeFactory__sget_instance%()
    GeographicMapCellTypeFactory__clinit()
    Return GeographicMapCellTypeFactory__sv_instance
    Return 0
End Function
Function GeographicMapCellTypeFactory__sset_instance%(v%)
    GeographicMapCellTypeFactory__clinit()
    GeographicMapCellTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GeographicMapCellTypeFactory__clinit%()
    If (GeographicMapCellTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellTypeFactory__sinit = 1
    Object__clinit()
    GeographicMapCellTypeFactory__sv_instance = GeographicMapCellTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function GeographicMapCellTypeFactory__initFields%(this%)
    GeographicMapCellTypeFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellTypeFactory__uset_geographicMapCellTypeArray(this, jr_newArray(512))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeographicMapCellTypeFactory__initFields(this)
    Return 0
End Function
Function GeographicMapCellTypeFactory__new_0%()
    Local this%
    GeographicMapCellTypeFactory__clinit()
    this = jnew(jcid_GeographicMapCellTypeFactory, jsize_GeographicMapCellTypeFactory)
    GeographicMapCellTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellTypeFactory__s_getInstance_0%()
    GeographicMapCellTypeFactory__clinit()
    Return GeographicMapCellTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GeographicMapCellTypeFactory__m_get_1__pI%(this%, p_type%)
    Local l_type%
    l_type = p_type
    Return jr_aget(GeographicMapCellTypeFactory__uget_geographicMapCellTypeArray(this), l_type)
    Return 0
    Return 0
End Function
Function GeographicMapCellTypeFactory__m_getGeographicMapCellTypeArray_0%(this%)
    Return GeographicMapCellTypeFactory__uget_geographicMapCellTypeArray(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellTypeFactory__m_getStartType_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellTypeFactory__m_getEndType_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellTypeFactory__m_getEmptyType_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellTypeFactory__m_isPath_1__pO%(this%, p_cellType%)
    Local l_cellType%
    l_cellType = p_cellType
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

