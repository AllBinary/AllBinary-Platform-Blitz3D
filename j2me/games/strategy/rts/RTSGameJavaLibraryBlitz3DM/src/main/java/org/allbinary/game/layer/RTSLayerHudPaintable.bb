; jpackage org.allbinary.game.layer
; jclass RTSLayerHudPaintable extends SelectionHudPaintable implements UpdateMyFontInterface
; jfield RTSLayerHudPaintable weaponProperties rtsLayer costY costY1 fontHeight
Global RTSLayerHudPaintable__sinit% = 0
Global RTSLayerHudPaintable__sv_instance% = 0
Function RTSLayerHudPaintable__sget_instance%()
    RTSLayerHudPaintable__clinit()
    Return RTSLayerHudPaintable__sv_instance
    Return 0
End Function
Function RTSLayerHudPaintable__sset_instance%(v%)
    RTSLayerHudPaintable__clinit()
    RTSLayerHudPaintable__sv_instance = v
    Return v
    Return 0
End Function
Function RTSLayerHudPaintable__clinit%()
    If (RTSLayerHudPaintable__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerHudPaintable__sinit = 1
    SelectionHudPaintable__clinit()
    RTSLayerHudPaintable__sv_instance = RTSLayerHudPaintable__new_0()
    Return 0
    Return 0
End Function
Function RTSLayerHudPaintable__initFields%(this%)
    RTSLayerHudPaintable__uset_weaponProperties(this, jm_getArrayInstance_0(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerHudPaintable__uset_rtsLayer(this, CollidableDestroyableDamageableLayer__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerHudPaintable__s_getInstance_0%()
    RTSLayerHudPaintable__clinit()
    Return RTSLayerHudPaintable__sget_instance()
    Return 0
    Return 0
End Function
Function RTSLayerHudPaintable__init_0%(this%)
    SelectionHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerHudPaintable__initFields(this)
    Return 0
    Return 0
End Function
Function RTSLayerHudPaintable__new_0%()
    Local this%
    RTSLayerHudPaintable__clinit()
    this = jnew(jcid_RTSLayerHudPaintable, jsize_RTSLayerHudPaintable)
    RTSLayerHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerHudPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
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
    RTSLayerHudPaintable__uset_fontHeight(this, jm_getHeight_0(l_font))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerHudPaintable__uset_costY1(this, ((RTSLayerHudPaintable__uget_y(this) + ((((jr_alen(RTSLayerHudPaintable__uget_weaponProperties(this)) + 1)) * RTSLayerHudPaintable__uget_fontHeight(this))))))
    If (AndroidUtil__s_isAndroid_0() = 0) Then
        RTSLayerHudPaintable__uset_costY(this, RTSLayerHudPaintable__uget_costY1(this))
    Else
        RTSLayerHudPaintable__uset_costY(this, ((RTSLayerHudPaintable__uget_y(this) + ((((jr_alen(RTSLayerHudPaintable__uget_weaponProperties(this)) + 2)) * RTSLayerHudPaintable__uget_fontHeight(this))))))
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerHudPaintable__m_updateSelectionInfo_0%(this%)
    Local l_partInterface%
    jm_setName_1__hS(this, jm_getName_0(jm_getRtsLayer_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_partInterface = jr_aget(jm_getPartInterfaceArray_0(jm_getRtsLayer_0(this)), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerHudPaintable__uset_weaponProperties(this, jm_toStringArray_0(jm_getWeaponProperties_0(l_partInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerHudPaintable__uset_myFontProcessor(this, RTSLayerHudPaintable__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function RTSLayerHudPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_size%, l_index%, jfirst_N77873%
    l_graphics = p_graphics
    SelectionHudPaintable__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(RTSLayerHudPaintable__uget_weaponProperties(this))
    l_index = 0
    jfirst_N77873 = 1
    Repeat
        If (Not jfirst_N77873) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77873 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_drawString_4__hSUUI(l_graphics, jr_aget(RTSLayerHudPaintable__uget_weaponProperties(this), l_index), RTSLayerHudPaintable__uget_textX(this), (RTSLayerHudPaintable__uget_y(this) + ((((l_index + 1)) * RTSLayerHudPaintable__uget_fontHeight(this)))), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerHudPaintable__m_setRtsLayer_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    RTSLayerHudPaintable__uset_rtsLayer(this, l_rtsLayer)
    Return 0
    Return 0
End Function
Function RTSLayerHudPaintable__m_getRtsLayer_0%(this%)
    Return RTSLayerHudPaintable__uget_rtsLayer(this)
    Return 0
    Return 0
End Function

