; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellPositionBaseFactory extends Object
Global GeographicMapCellPositionBaseFactory__sinit% = 0
Function GeographicMapCellPositionBaseFactory__clinit%()
    If (GeographicMapCellPositionBaseFactory__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionBaseFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionBaseFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionBaseFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeographicMapCellPositionBaseFactory__initFields(this)
    Return 0
End Function
Function GeographicMapCellPositionBaseFactory__new_0%()
    Local this%
    GeographicMapCellPositionBaseFactory__clinit()
    this = jnew(jcid_GeographicMapCellPositionBaseFactory, jsize_GeographicMapCellPositionBaseFactory)
    GeographicMapCellPositionBaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPositionBaseFactory__m_getInstance_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    Return BasicGeographicMapCellPositionFactory__new_1(l_geographicMapInterface)
    Return 0
    Return 0
End Function

