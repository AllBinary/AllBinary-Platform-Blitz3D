; jpackage org.allbinary.game.layer
; jclass RTSLayerInfoPaintable extends InitUpdatePaintable
; jfield RTSLayerInfoPaintable initUpdatePaintable
Global RTSLayerInfoPaintable__sinit% = 0
Function RTSLayerInfoPaintable__clinit%()
    If (RTSLayerInfoPaintable__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerInfoPaintable__sinit = 1
    InitUpdatePaintable__clinit()
    Return 0
    Return 0
End Function
Function RTSLayerInfoPaintable__initFields%(this%)
    RTSLayerInfoPaintable__uset_initUpdatePaintable(this, NullInitUpdatePaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerInfoPaintable__init_0%(this%)
    InitUpdatePaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerInfoPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function RTSLayerInfoPaintable__new_0%()
    Local this%
    RTSLayerInfoPaintable__clinit()
    this = jnew(jcid_RTSLayerInfoPaintable, jsize_RTSLayerInfoPaintable)
    RTSLayerInfoPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerInfoPaintable__m_update_0%(this%)
    jm_update_0(RTSLayerInfoPaintable__uget_initUpdatePaintable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerInfoPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(RTSLayerInfoPaintable__uget_initUpdatePaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerInfoPaintable__m_updateRTSLayerInfoInit_1__pO%(this%, p_hudPaintable%)
    Local l_hudPaintable%
    l_hudPaintable = p_hudPaintable
    RTSLayerInfoPaintable__uset_initUpdatePaintable(this, l_hudPaintable)
    Return 0
    Return 0
End Function
Function RTSLayerInfoPaintable__m_updateRTSLayerInfoSelection_1__pO%(this%, p_hudPaintable%)
    Local l_hudPaintable%
    l_hudPaintable = p_hudPaintable
    jm_updateSelectionInfo_0(l_hudPaintable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerInfoPaintable__uset_initUpdatePaintable(this, l_hudPaintable)
    Return 0
    Return 0
End Function

