; jpackage org.allbinary.game.combat.damage
; jclass AnimationDamageFloaters extends DamageFloaters
; jfield AnimationDamageFloaters logUtil layerInterface animationInterfaceArray circularIndexUtil dx dy
Global AnimationDamageFloaters__sinit% = 0
Function AnimationDamageFloaters__clinit%()
    If (AnimationDamageFloaters__sinit <> 0) Then
        Return 0
    EndIf
    AnimationDamageFloaters__sinit = 1
    DamageFloaters__clinit()
    Return 0
    Return 0
End Function
Function AnimationDamageFloaters__initFields%(this%)
    AnimationDamageFloaters__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnimationDamageFloaters__init_4%(this%, p_layerInterface%, p_animationInterfaceArray%, p_dx%, p_dy%)
    Local l_layerInterface%, l_animationInterfaceArray%, l_dx%, l_dy%, l_index%, jfirst_N71435%
    l_layerInterface = p_layerInterface
    l_animationInterfaceArray = p_animationInterfaceArray
    l_dx = p_dx
    l_dy = p_dy
    DamageFloaters__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationDamageFloaters__initFields(this)
    AnimationDamageFloaters__uset_animationInterfaceArray(this, l_animationInterfaceArray)
    l_index = (jr_alen(AnimationDamageFloaters__uget_animationInterfaceArray(this)) - 1)
    jfirst_N71435 = 1
    Repeat
        If (Not jfirst_N71435) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N71435 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_setFrame_1__hI(jr_aget(AnimationDamageFloaters__uget_animationInterfaceArray(this), l_index), (jm_getSize_0(jr_aget(AnimationDamageFloaters__uget_animationInterfaceArray(this), l_index)) - 1))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationDamageFloaters__uset_layerInterface(this, l_layerInterface)
    AnimationDamageFloaters__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(jr_alen(AnimationDamageFloaters__uget_animationInterfaceArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationDamageFloaters__uset_dx(this, l_dx)
    AnimationDamageFloaters__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function AnimationDamageFloaters__new_4%(p_layerInterface%, p_animationInterfaceArray%, p_dx%, p_dy%)
    Local this%
    AnimationDamageFloaters__clinit()
    this = jnew(jcid_AnimationDamageFloaters, jsize_AnimationDamageFloaters)
    AnimationDamageFloaters__init_4(this, p_layerInterface, p_animationInterfaceArray, p_dx, p_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationDamageFloaters__m_add_1__pI%(this%, p_damage%)
    Local l_damage%, l_i%
    l_damage = p_damage
    l_i = jm_getIndex_0(AnimationDamageFloaters__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(jr_aget(AnimationDamageFloaters__uget_animationInterfaceArray(this), l_i), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(AnimationDamageFloaters__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnimationDamageFloaters__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_viewPosition%, l_x%, l_y%, l_index%, jfirst_N72163%, l_animationInterface%
    Local l_delta%, jt_0%, l_e%, l_commonStrings%, l_canvasStrings%
    l_graphics = p_graphics
    Repeat
        l_viewPosition = jm_getViewPosition_0(AnimationDamageFloaters__uget_layerInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_x = jm_getX_0(l_viewPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = jm_getY_0(l_viewPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N72163 = 1
        Repeat
            If (Not jfirst_N72163) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72163 = 0
            If (Not (l_index < jr_alen(AnimationDamageFloaters__uget_animationInterfaceArray(this)))) Then
                Exit
            EndIf
            l_animationInterface = jr_aget(AnimationDamageFloaters__uget_animationInterfaceArray(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getFrame_0(l_animationInterface) < (jm_getAnimationSize_0(l_animationInterface) - 1)) Then
                l_delta = (jm_getFrame_0(l_animationInterface) * 20)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_paintXY_3__hOII__xGraphics_int_int(l_animationInterface, l_graphics, (l_x + AnimationDamageFloaters__uget_dx(this)), ((l_y - l_delta) + AnimationDamageFloaters__uget_dy(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_nextFrame_0(l_animationInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_canvasStrings = CanvasStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(AnimationDamageFloaters__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_PAINT(l_canvasStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

