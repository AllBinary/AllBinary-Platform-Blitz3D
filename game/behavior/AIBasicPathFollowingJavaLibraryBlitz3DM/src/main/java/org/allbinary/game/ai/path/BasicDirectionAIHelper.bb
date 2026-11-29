; jpackage org.allbinary.game.ai.path
; jclass BasicDirectionAIHelper extends Object
; jfield BasicDirectionAIHelper name angleInfo
Global BasicDirectionAIHelper__sinit% = 0
Function BasicDirectionAIHelper__clinit%()
    If (BasicDirectionAIHelper__sinit <> 0) Then
        Return 0
    EndIf
    BasicDirectionAIHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicDirectionAIHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicDirectionAIHelper__init_2%(this%, p_name%, p_angleInfo%)
    Local l_name%, l_angleInfo%
    l_name = p_name
    l_angleInfo = p_angleInfo
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicDirectionAIHelper__initFields(this)
    BasicDirectionAIHelper__uset_name(this, l_name)
    BasicDirectionAIHelper__uset_angleInfo(this, l_angleInfo)
    Return 0
    Return 0
End Function
Function BasicDirectionAIHelper__new_2%(p_name%, p_angleInfo%)
    Local this%
    BasicDirectionAIHelper__clinit()
    this = jnew(jcid_BasicDirectionAIHelper, jsize_BasicDirectionAIHelper)
    BasicDirectionAIHelper__init_2(this, p_name, p_angleInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicDirectionAIHelper__m_turnAI_1__pI%(this%, p_frame%)
    Local l_frame%, l_keyDirection%, l_directionAngle%, l_angle%, l_degrees%
    l_frame = p_frame
    l_keyDirection = ($FFFFFFFF)
    l_directionAngle = jm_getFrameAngle_1__hI(jm_getAngleIncrementInfo_0(BasicDirectionAIHelper__uget_angleInfo(this)), l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angle = jm_getAngle_0(BasicDirectionAIHelper__uget_angleInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_degrees = jr_iabs((l_directionAngle - l_angle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_degrees < 180) Then
        If (l_angle > l_directionAngle) Then
            l_keyDirection = Canvas__sget_LEFT()
        ElseIf (l_angle < l_directionAngle) Then
            l_keyDirection = Canvas__sget_RIGHT()
        EndIf
    Else
        If (l_angle > l_directionAngle) Then
            l_keyDirection = Canvas__sget_RIGHT()
        ElseIf (l_angle < l_directionAngle) Then
            l_keyDirection = Canvas__sget_LEFT()
        EndIf
    EndIf
    Return l_keyDirection
    Return 0
    Return 0
End Function
Function BasicDirectionAIHelper__m_getAIKeyPressed_1__pO%(this%, p_frame%)
    Local l_frame%, l_angle%
    l_frame = p_frame
    l_angle = jr_i16(jm_getFrameAngle_1__hI(jm_getAngleIncrementInfo_0(BasicDirectionAIHelper__uget_angleInfo(this)), jm_intValue_0(l_frame)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getAngle_0(BasicDirectionAIHelper__uget_angleInfo(this)) <> l_angle) Then
        Return jm_turnAI_1__hI(this, jm_intValue_0(l_frame))
    Else
        Return Canvas__sget_UP()
    EndIf
    Return 0
    Return 0
End Function
Function BasicDirectionAIHelper__m_getAIKeyPressedFromDirection_1__pO%(this%, p_geographicMapDirectionData%)
    Local l_geographicMapDirectionData%, l_keyDirection%, l_angleIncrementInfo%, l_directionFactory%
    l_geographicMapDirectionData = p_geographicMapDirectionData
    l_keyDirection = ($FFFFFFFF)
    l_angleIncrementInfo = jm_getAngleIncrementInfo_0(BasicDirectionAIHelper__uget_angleInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_directionFactory = DirectionFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_geographicMapDirectionData = jgetf_DOWN(l_directionFactory)) Then
        l_keyDirection = jm_getAIKeyPressed_1__hU(this, jgetf_DOWN_FRAME(l_angleIncrementInfo))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_geographicMapDirectionData = jgetf_UP(l_directionFactory)) Then
        l_keyDirection = jm_getAIKeyPressed_1__hU(this, jgetf_UP_FRAME(l_angleIncrementInfo))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_geographicMapDirectionData = jgetf_LEFT(l_directionFactory)) Then
        l_keyDirection = jm_getAIKeyPressed_1__hU(this, jgetf_LEFT_FRAME(l_angleIncrementInfo))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_geographicMapDirectionData = jgetf_RIGHT(l_directionFactory)) Then
        l_keyDirection = jm_getAIKeyPressed_1__hU(this, jgetf_RIGHT_FRAME(l_angleIncrementInfo))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_keyDirection
    Return 0
    Return 0
End Function
Function BasicDirectionAIHelper__m_getAngleInfoP_0%(this%)
    Return BasicDirectionAIHelper__uget_angleInfo(this)
    Return 0
    Return 0
End Function
Function BasicDirectionAIHelper__m_getName_0%(this%)
    Return BasicDirectionAIHelper__uget_name(this)
    Return 0
    Return 0
End Function

