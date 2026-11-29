; jpackage org.allbinary.game.input
; jclass PlatformKeyFactory extends Object
; jfield PlatformKeyFactory androidKeyFactory
Global PlatformKeyFactory__sinit% = 0
Global PlatformKeyFactory__sv_instance% = 0
Function PlatformKeyFactory__sget_instance%()
    PlatformKeyFactory__clinit()
    Return PlatformKeyFactory__sv_instance
    Return 0
End Function
Function PlatformKeyFactory__sset_instance%(v%)
    PlatformKeyFactory__clinit()
    PlatformKeyFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PlatformKeyFactory__clinit%()
    If (PlatformKeyFactory__sinit <> 0) Then
        Return 0
    EndIf
    PlatformKeyFactory__sinit = 1
    Object__clinit()
    PlatformKeyFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__initFields%(this%)
    PlatformKeyFactory__uset_androidKeyFactory(this, ActivityFractureControllerUtilFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformKeyFactory__initFields(this)
    Return 0
End Function
Function PlatformKeyFactory__new_0%()
    Local this%
    PlatformKeyFactory__clinit()
    this = jnew(jcid_PlatformKeyFactory, jsize_PlatformKeyFactory)
    PlatformKeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformKeyFactory__s_getInstance_0%()
    PlatformKeyFactory__clinit()
    If (PlatformKeyFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        PlatformKeyFactory__sset_instance(PlatformKeyFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return PlatformKeyFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_getString_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    Return AndroidGameKey__s_getString_1__hI(l_keyCode)
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_isSubmission_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_isSubmission_1__hO(PlatformKeyFactory__uget_androidKeyFactory(this), l_input)
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_isDelete_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_isDelete_1__hO(PlatformKeyFactory__uget_androidKeyFactory(this), l_input)
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_isBackSpace_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_isBackSpace_1__hO(PlatformKeyFactory__uget_androidKeyFactory(this), l_input)
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_isLeft_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_isLeft_1__hO(PlatformKeyFactory__uget_androidKeyFactory(this), l_input)
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_isRight_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_isRight_1__hO(PlatformKeyFactory__uget_androidKeyFactory(this), l_input)
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_isUp_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_isUp_1__hO(PlatformKeyFactory__uget_androidKeyFactory(this), l_input)
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_isDown_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_isDown_1__hO(PlatformKeyFactory__uget_androidKeyFactory(this), l_input)
    Return 0
    Return 0
End Function
Function PlatformKeyFactory__m_isEnter_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_isEnter_1__hO(PlatformKeyFactory__uget_androidKeyFactory(this), l_input)
    Return 0
    Return 0
End Function

