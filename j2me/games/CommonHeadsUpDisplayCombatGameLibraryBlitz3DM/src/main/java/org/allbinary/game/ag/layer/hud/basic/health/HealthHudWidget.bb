; jpackage org.allbinary.game.ag.layer.hud.basic.health
; jclass HealthHudWidget extends BasicHud implements PaintableInterface HealthListenerInterface
; jfield HealthHudWidget healthScale animationInterface healthInterface max xArray gameTickTimeDelayHelper timeDelayHelper slowBeatTimeDelayHelper mediumBeatTimeDelayHelper fastBeatTimeDelayHelper
Global HealthHudWidget__sinit% = 0
Function HealthHudWidget__clinit%()
    If (HealthHudWidget__sinit <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__sinit = 1
    BasicHud__clinit()
    Return 0
    Return 0
End Function
Function HealthHudWidget__initFields%(this%)
    HealthHudWidget__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__uset_timeDelayHelper(this, NoTimeDelayHelper__sget_SINGLETON())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__uset_slowBeatTimeDelayHelper(this, TimeDelayHelper__new_1(1280))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__uset_mediumBeatTimeDelayHelper(this, TimeDelayHelper__new_1(640))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__uset_fastBeatTimeDelayHelper(this, TimeDelayHelper__new_1(320))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthHudWidget__init_4%(this%, p_animationInterface%, p_healthInterface%, p_location%, p_direction%)
    Local l_animationInterface%, l_healthInterface%, l_location%, l_direction%
    l_animationInterface = p_animationInterface
    l_healthInterface = p_healthInterface
    l_location = p_location
    l_direction = p_direction
    BasicHud__init_4(this, l_location, l_direction, 2, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__initFields(this)
    HealthHudWidget__uset_animationInterface(this, l_animationInterface)
    HealthHudWidget__uset_healthInterface(this, l_healthInterface)
    jm_addListener_1__hO(HealthHudWidget__uget_healthInterface(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__uset_healthScale(this, ((jidiv(jm_getMaxHealth_0(HealthHudWidget__uget_healthInterface(this)), 6)) + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onHealthChange_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__uset_updateMaxWidth(this, (jm_getMaxHealth_0(l_healthInterface) * 16))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__uset_updateMaxHeight(this, 16)
    HealthHudWidget__uset_xArray(this, jr_newArray(30))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthHudWidget__new_4%(p_animationInterface%, p_healthInterface%, p_location%, p_direction%)
    Local this%
    HealthHudWidget__clinit()
    this = jnew(jcid_HealthHudWidget, jsize_HealthHudWidget)
    HealthHudWidget__init_4(this, p_animationInterface, p_healthInterface, p_location, p_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HealthHudWidget__m_update_0%(this%)
    Local l_index%, jfirst_N70183%
    If (HealthHudWidget__uget_xArray(this) <> 0) Then
        l_index = 0
        jfirst_N70183 = 1
        Repeat
            If (Not jfirst_N70183) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70183 = 0
            If (Not (l_index < jr_alen(HealthHudWidget__uget_xArray(this)))) Then
                Exit
            EndIf
            jr_aset(HealthHudWidget__uget_xArray(this), l_index, (jm_getX_0(this) + ((l_index * 16))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HealthHudWidget__m_setX_1__pI%(this%, p_x%)
    Local l_x%
    l_x = p_x
    BasicHud__m_setX_1__hI(this, l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthHudWidget__m_onHealthChange_0%(this%)
    Local jt_0%
    HealthHudWidget__uset_max(this, (jidiv(jm_getHealth_0(HealthHudWidget__uget_healthInterface(this)), HealthHudWidget__uget_healthScale(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HealthHudWidget__uset_timeDelayHelper(this, NoTimeDelayHelper__sget_SINGLETON())
    jt_0 = (HealthHudWidget__uget_max(this) <= 1)
    If jt_0 Then
        jt_0 = (jm_isAlive_0(HealthHudWidget__uget_healthInterface(this)) <> 0)
    EndIf
    If jt_0 Then
        HealthHudWidget__uset_max(this, 1)
        If ((HealthHudWidget__uget_healthScale(this) - jm_getHealth_0(HealthHudWidget__uget_healthInterface(this))) > jidiv(((HealthHudWidget__uget_healthScale(this) * 2)), 3)) Then
            HealthHudWidget__uset_timeDelayHelper(this, HealthHudWidget__uget_slowBeatTimeDelayHelper(this))
        ElseIf ((HealthHudWidget__uget_healthScale(this) - jm_getHealth_0(HealthHudWidget__uget_healthInterface(this))) > jidiv(HealthHudWidget__uget_healthScale(this), 3)) Then
            HealthHudWidget__uset_timeDelayHelper(this, HealthHudWidget__uget_mediumBeatTimeDelayHelper(this))
        Else
            HealthHudWidget__uset_timeDelayHelper(this, HealthHudWidget__uget_fastBeatTimeDelayHelper(this))
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HealthHudWidget__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_index%, jfirst_N71174%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(HealthHudWidget__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N71174 = 1
    Repeat
        If (Not jfirst_N71174) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71174 = 0
        If (Not (l_index < HealthHudWidget__uget_max(this))) Then
            Exit
        EndIf
        If (jm_isTime_1__hL(HealthHudWidget__uget_timeDelayHelper(this), jgetf_startTime(HealthHudWidget__uget_gameTickTimeDelayHelper(this))) <> 0) Then
            jm_paintXY_3__hOII__xGraphics_int_int(HealthHudWidget__uget_animationInterface(this), l_graphics, jr_aget(HealthHudWidget__uget_xArray(this), l_index), jm_getY_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HealthHudWidget__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

