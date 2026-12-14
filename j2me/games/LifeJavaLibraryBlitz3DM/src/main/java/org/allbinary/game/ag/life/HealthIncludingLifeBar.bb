; jpackage org.allbinary.game.ag.life
; jclass HealthIncludingLifeBar extends Paintable implements HealthListenerInterface
; jfield HealthIncludingLifeBar animationInterface life healthInterface allbinaryLayer
Global HealthIncludingLifeBar__sinit% = 0
Function HealthIncludingLifeBar__clinit%()
    If (HealthIncludingLifeBar__sinit <> 0) Then
        Return 0
    EndIf
    HealthIncludingLifeBar__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function HealthIncludingLifeBar__initFields%(this%)
    Return 0
    Return 0
End Function
Function HealthIncludingLifeBar__s_createHealthIncludingLifeBar_5__pOOOII%(p_layerInterface%, p_life%, p_healthInterface%, p_location%, p_direction%)
    Local l_layerInterface%, l_life%, l_healthInterface%, l_location%, l_direction%
    HealthIncludingLifeBar__clinit()
    l_layerInterface = p_layerInterface
    l_life = p_life
    l_healthInterface = p_healthInterface
    l_location = p_location
    l_direction = p_direction
    Return HealthIncludingLifeBar__new_5(l_layerInterface, l_life, l_healthInterface, HealthBarTwodAnimation__new_2(l_layerInterface, l_location), l_direction)
    Return 0
    Return 0
End Function
Function HealthIncludingLifeBar__init_5%(this%, p_layerInterface%, p_life%, p_healthInterface%, p_animationInterface%, p_direction%)
    Local l_layerInterface%, l_life%, l_healthInterface%, l_animationInterface%, l_direction%
    l_layerInterface = p_layerInterface
    l_life = p_life
    l_healthInterface = p_healthInterface
    l_animationInterface = p_animationInterface
    l_direction = p_direction
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthIncludingLifeBar__initFields(this)
    HealthIncludingLifeBar__uset_allbinaryLayer(this, l_layerInterface)
    HealthIncludingLifeBar__uset_animationInterface(this, l_animationInterface)
    HealthIncludingLifeBar__uset_life(this, l_life)
    HealthIncludingLifeBar__uset_healthInterface(this, l_healthInterface)
    jm_addListener_1__hO(HealthIncludingLifeBar__uget_healthInterface(this), this)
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
Function HealthIncludingLifeBar__new_5%(p_layerInterface%, p_life%, p_healthInterface%, p_animationInterface%, p_direction%)
    Local this%
    HealthIncludingLifeBar__clinit()
    this = jnew(jcid_HealthIncludingLifeBar, jsize_HealthIncludingLifeBar)
    HealthIncludingLifeBar__init_5(this, p_layerInterface, p_life, p_healthInterface, p_animationInterface, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthIncludingLifeBar__m_onHealthChange_0%(this%)
    jm_onHealthChange_1__hI(HealthIncludingLifeBar__uget_animationInterface(this), jidiv(((((jm_getHealth_0(HealthIncludingLifeBar__uget_healthInterface(this)) + ((jm_getMaxHealth_0(HealthIncludingLifeBar__uget_healthInterface(this)) * jm_get_0(HealthIncludingLifeBar__uget_life(this)))))) * jm_getWidth_0(HealthIncludingLifeBar__uget_allbinaryLayer(this)))), ((jm_getMaxHealth_0(HealthIncludingLifeBar__uget_healthInterface(this)) + ((jm_getMaxHealth_0(HealthIncludingLifeBar__uget_healthInterface(this)) * jm_getStartLives_0(HealthIncludingLifeBar__uget_life(this))))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthIncludingLifeBar__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintXY_3__hOII__xGraphics_int_int(HealthIncludingLifeBar__uget_animationInterface(this), l_graphics, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthIncludingLifeBar__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(HealthIncludingLifeBar__uget_animationInterface(this), l_graphics, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

