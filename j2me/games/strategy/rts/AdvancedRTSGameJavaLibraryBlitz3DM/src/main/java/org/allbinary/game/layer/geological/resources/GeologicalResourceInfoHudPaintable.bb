; jpackage org.allbinary.game.layer.geological.resources
; jclass GeologicalResourceInfoHudPaintable extends WaypointInfoHudPaintable
; jfield GeologicalResourceInfoHudPaintable keyvalueDrawString fontHeight
Global GeologicalResourceInfoHudPaintable__sinit% = 0
Global GeologicalResourceInfoHudPaintable__sv_RESOURCES% = 0
Function GeologicalResourceInfoHudPaintable__sget_RESOURCES%()
    GeologicalResourceInfoHudPaintable__clinit()
    Return GeologicalResourceInfoHudPaintable__sv_RESOURCES
    Return 0
End Function
Function GeologicalResourceInfoHudPaintable__sset_RESOURCES%(v%)
    GeologicalResourceInfoHudPaintable__clinit()
    GeologicalResourceInfoHudPaintable__sv_RESOURCES = v
    Return v
    Return 0
End Function
Function GeologicalResourceInfoHudPaintable__clinit%()
    If (GeologicalResourceInfoHudPaintable__sinit <> 0) Then
        Return 0
    EndIf
    GeologicalResourceInfoHudPaintable__sinit = 1
    WaypointInfoHudPaintable__clinit()
    GeologicalResourceInfoHudPaintable__sv_RESOURCES = jr_str(jls_869692c8d3860c45)
    Return 0
    Return 0
End Function
Function GeologicalResourceInfoHudPaintable__initFields%(this%)
    GeologicalResourceInfoHudPaintable__uset_fontHeight(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeologicalResourceInfoHudPaintable__init_0%(this%)
    WaypointInfoHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeologicalResourceInfoHudPaintable__initFields(this)
    GeologicalResourceInfoHudPaintable__uset_keyvalueDrawString(this, KeyValueDrawCharArray__new_2(GeologicalResourceInfoHudPaintable__sget_RESOURCES(), GeologicalResourceInfoHudPaintable__uget_textX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeologicalResourceInfoHudPaintable__new_0%()
    Local this%
    GeologicalResourceInfoHudPaintable__clinit()
    this = jnew(jcid_GeologicalResourceInfoHudPaintable, jsize_GeologicalResourceInfoHudPaintable)
    GeologicalResourceInfoHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeologicalResourceInfoHudPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    WaypointInfoHudPaintable__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeologicalResourceInfoHudPaintable__uset_fontHeight(this, ((2 * jm_getHeight_0(l_font))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeologicalResourceInfoHudPaintable__m_updateSelectionInfo_0%(this%)
    Local l_rtsLayer%, l_list%, l_total%, l_index%, jfirst_N77138%, l_geographicMapCellPosition%
    WaypointInfoHudPaintable__m_updateSelectionInfo_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rtsLayer = GeologicalResourceInfoHudPaintable__uget_rtsLayerP(this)
    l_list = jm_getOccupyingGeographicMapCellPositionList_0(jgetf_geographicMapCellPositionAreaBase(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_total = 0
    l_index = jm_size_0(l_list)
    jfirst_N77138 = 1
    Repeat
        jfirst_N77138 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_total = (l_total + jm_getTotal_0(jm_getGeologicalResource_0(l_geographicMapCellPosition)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_2__hUI(GeologicalResourceInfoHudPaintable__uget_keyvalueDrawString(this), jm_getCharArray_1__hI(jm_getPrimitiveLongUtil_0(this), l_total), jm_getCurrentTotalDigits_0(jm_getPrimitiveLongUtil_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeologicalResourceInfoHudPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    WaypointInfoHudPaintable__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_2__hOU(GeologicalResourceInfoHudPaintable__uget_keyvalueDrawString(this), l_graphics, ((GeologicalResourceInfoHudPaintable__uget_y(this) + GeologicalResourceInfoHudPaintable__uget_fontHeight(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_869692c8d3860c45 "Resources: "

