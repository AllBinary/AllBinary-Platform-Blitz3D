; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointInfoHudPaintable extends SelectionHudPaintable
; jfield WaypointInfoHudPaintable keyvalueDrawString rtsLayerP textLine2Y
Global WaypointInfoHudPaintable__sinit% = 0
Function WaypointInfoHudPaintable__clinit%()
    If (WaypointInfoHudPaintable__sinit <> 0) Then
        Return 0
    EndIf
    WaypointInfoHudPaintable__sinit = 1
    SelectionHudPaintable__clinit()
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintable__initFields%(this%)
    WaypointInfoHudPaintable__uset_rtsLayerP(this, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintable__init_0%(this%)
    SelectionHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointInfoHudPaintable__initFields(this)
    WaypointInfoHudPaintable__uset_keyvalueDrawString(this, KeyValueDrawString__new_2(jr_str(jls_4b4828d89b9244a9), WaypointInfoHudPaintable__uget_textX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintable__new_0%()
    Local this%
    WaypointInfoHudPaintable__clinit()
    this = jnew(jcid_WaypointInfoHudPaintable, jsize_WaypointInfoHudPaintable)
    WaypointInfoHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointInfoHudPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    SelectionHudPaintable__m_updateMeasurement_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointInfoHudPaintable__uset_textLine2Y(this, ((WaypointInfoHudPaintable__uget_y(this) + jm_getHeight_0(l_font))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintable__m_updateSelectionInfo_0%(this%)
    Local l_rtsLayer%
    l_rtsLayer = WaypointInfoHudPaintable__uget_rtsLayerP(this)
    jm_setName_1__hS(this, jm_getName_0(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAnimationInterface_1__hU(this, jm_getVerticleBuildAnimationInterface_0(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_1__hS(WaypointInfoHudPaintable__uget_keyvalueDrawString(this), jm_getName_0(jm_getParentLayer_0(l_rtsLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintable__m_setRtsLayer_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    WaypointInfoHudPaintable__uset_rtsLayerP(this, l_rtsLayer)
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintable__m_getRtsLayer_0%(this%)
    Return WaypointInfoHudPaintable__uget_rtsLayerP(this)
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    SelectionHudPaintable__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_2__hOI__xGraphics_int(WaypointInfoHudPaintable__uget_keyvalueDrawString(this), l_graphics, WaypointInfoHudPaintable__uget_textLine2Y(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOUU(jm_getAnimationInterface_0(this), l_graphics, WaypointInfoHudPaintable__uget_imageX(this), WaypointInfoHudPaintable__uget_y(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4b4828d89b9244a9 "Owner: "

