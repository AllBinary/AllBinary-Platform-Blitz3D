; jpackage org.allbinary.game.health
; jclass HealthBar extends Paintable implements HealthListenerInterface
; jfield HealthBar animationInterface healthInterface allbinaryLayer
Global HealthBar__sinit% = 0
Function HealthBar__clinit%()
    If (HealthBar__sinit <> 0) Then
        Return 0
    EndIf
    HealthBar__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function HealthBar__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealthBar__init_4%(this%, p_layerInterface%, p_healthInterface%, p_animationInterface%, p_direction%)
    Local l_layerInterface%, l_healthInterface%, l_animationInterface%, l_direction%
    l_layerInterface = p_layerInterface
    l_healthInterface = p_healthInterface
    l_animationInterface = p_animationInterface
    l_direction = p_direction
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthBar__initFields(this)
    HealthBar__uset_allbinaryLayer(this, l_layerInterface)
    HealthBar__uset_animationInterface(this, l_animationInterface)
    HealthBar__uset_healthInterface(this, l_healthInterface)
    jm_addListener_1__hO(HealthBar__uget_healthInterface(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onHealthChange_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthBar__new_4%(p_layerInterface%, p_healthInterface%, p_animationInterface%, p_direction%)
    Local this%
    HealthBar__clinit()
    this = jnew(jcid_HealthBar, jsize_HealthBar)
    HealthBar__init_4(this, p_layerInterface, p_healthInterface, p_animationInterface, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthBar__m_onHealthChange_0%(this%)
    jm_onHealthChange_1__hI(HealthBar__uget_animationInterface(this), jidiv((jm_getHealth_0(HealthBar__uget_healthInterface(this)) * jm_getWidth_0(HealthBar__uget_allbinaryLayer(this))), jm_getMaxHealth_0(HealthBar__uget_healthInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthBar__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintXY_3__hOII__xGraphics_int_int(HealthBar__uget_animationInterface(this), l_graphics, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthBar__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(HealthBar__uget_animationInterface(this), l_graphics, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

