; jpackage org.allbinary.game.layer
; jclass NullVehicleLayer extends Object implements VehicleLayerInterface
Global NullVehicleLayer__sinit% = 0
Global NullVehicleLayer__sv_NULL_VEHICLE_LAYER% = 0
Function NullVehicleLayer__sget_NULL_VEHICLE_LAYER%()
    NullVehicleLayer__clinit()
    Return NullVehicleLayer__sv_NULL_VEHICLE_LAYER
    Return 0
End Function
Function NullVehicleLayer__sset_NULL_VEHICLE_LAYER%(v%)
    NullVehicleLayer__clinit()
    NullVehicleLayer__sv_NULL_VEHICLE_LAYER = v
    Return v
    Return 0
End Function
Function NullVehicleLayer__clinit%()
    If (NullVehicleLayer__sinit <> 0) Then
        Return 0
    EndIf
    NullVehicleLayer__sinit = 1
    Object__clinit()
    NullVehicleLayer__sv_NULL_VEHICLE_LAYER = NullVehicleLayer__new_0()
    Return 0
    Return 0
End Function
Function NullVehicleLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullVehicleLayer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullVehicleLayer__initFields(this)
    Return 0
End Function
Function NullVehicleLayer__new_0%()
    Local this%
    NullVehicleLayer__clinit()
    this = jnew(jcid_NullVehicleLayer, jsize_NullVehicleLayer)
    NullVehicleLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullVehicleLayer__m_getName_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getGroupInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_setPosition_3__pIII%(this%, p_x%, p_y%, p_z%)
    Local l_x%, l_y%, l_z%
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getHeight_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getWidth_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getHalfHeight_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getHalfWidth_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getXP_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getYP_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getZP_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getX2_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getY2_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getZ2_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_isVisible_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_moveDXYZ_3__pIII%(this%, p_dx%, p_dy%, p_dz%)
    Local l_dx%, l_dy%, l_dz%
    l_dx = p_dx
    l_dy = p_dy
    l_dz = p_dz
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_setVisible_1__pZ%(this%, p_visible%)
    Local l_visible%
    l_visible = p_visible
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_implmentsTickableInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_implmentsCollidableInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_implmentsGameInputInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_implmentsArtificialIntelligenceCompositeInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getType_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getVehicleProperties_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getGameKeyEventList_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getSpeedBasicDecimal_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_isReadyForExplosion_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getRotationAnimationInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_setRotationAnimationInterface_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_isDestroyed_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_isFinish_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getFinalPosition_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_handleFinish_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getGeographicMapCellPositionTracking_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_getGeographicMapCellHistoryArray_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_setGeographicMapCellHistoryArray_1__pA%(this%, p_geographicMapCellHistory%)
    Local l_geographicMapCellHistory%
    l_geographicMapCellHistory = p_geographicMapCellHistory
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function NullVehicleLayer__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

