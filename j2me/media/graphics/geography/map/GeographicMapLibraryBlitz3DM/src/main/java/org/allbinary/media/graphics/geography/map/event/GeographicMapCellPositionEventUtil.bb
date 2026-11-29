; jpackage org.allbinary.media.graphics.geography.map.event
; jclass GeographicMapCellPositionEventUtil extends Object
; jfield GeographicMapCellPositionEventUtil geographicMapCellPositionEvent geographicMapCellPositionEventHandler
Global GeographicMapCellPositionEventUtil__sinit% = 0
Function GeographicMapCellPositionEventUtil__clinit%()
    If (GeographicMapCellPositionEventUtil__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionEventUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventUtil__initFields%(this%)
    GeographicMapCellPositionEventUtil__uset_geographicMapCellPositionEventHandler(this, GeographicMapCellPositionEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventUtil__init_1%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionEventUtil__initFields(this)
    GeographicMapCellPositionEventUtil__uset_geographicMapCellPositionEvent(this, GeographicMapCellPositionEvent__new_2(l_anyType, jgetf_NONE(CellPositionFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventUtil__new_1%(p_anyType%)
    Local this%
    GeographicMapCellPositionEventUtil__clinit()
    this = jnew(jcid_GeographicMapCellPositionEventUtil, jsize_GeographicMapCellPositionEventUtil)
    GeographicMapCellPositionEventUtil__init_1(this, p_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPositionEventUtil__m_update_1__pO%(this%, p_geographicMapCellPositionTracking%)
    Local l_geographicMapCellPositionTracking%
    l_geographicMapCellPositionTracking = p_geographicMapCellPositionTracking
    jm_setGeographicMapCellPosition_1__hU(GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEvent(this), jm_getCurrentGeographicMapCellPosition_0(l_geographicMapCellPositionTracking))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO(GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEventHandler(this), GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionEventUtil__m_remove_1__pO%(this%, p_geographicMapCellPositionTracking%)
    Local l_geographicMapCellPositionTracking%
    l_geographicMapCellPositionTracking = p_geographicMapCellPositionTracking
    jm_setGeographicMapCellPosition_1__hU(GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEvent(this), jm_getCurrentGeographicMapCellPosition_0(l_geographicMapCellPositionTracking))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireRemoveEvent_1__hO(GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEventHandler(this), GeographicMapCellPositionEventUtil__uget_geographicMapCellPositionEvent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

