; jpackage org.allbinary.math
; jclass FrameUtil extends Object
Global FrameUtil__sinit% = 0
Global FrameUtil__sv_instance% = 0
Function FrameUtil__sget_instance%()
    FrameUtil__clinit()
    Return FrameUtil__sv_instance
    Return 0
End Function
Function FrameUtil__sset_instance%(v%)
    FrameUtil__clinit()
    FrameUtil__sv_instance = v
    Return v
    Return 0
End Function
Function FrameUtil__clinit%()
    If (FrameUtil__sinit <> 0) Then
        Return 0
    EndIf
    FrameUtil__sinit = 1
    Object__clinit()
    FrameUtil__sv_instance = FrameUtil__new_0()
    Return 0
    Return 0
End Function
Function FrameUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function FrameUtil__s_getInstance_0%()
    FrameUtil__clinit()
    Return FrameUtil__sget_instance()
    Return 0
    Return 0
End Function
Function FrameUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FrameUtil__initFields(this)
    Return 0
    Return 0
End Function
Function FrameUtil__new_0%()
    Local this%
    FrameUtil__clinit()
    this = jnew(jcid_FrameUtil, jsize_FrameUtil)
    FrameUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FrameUtil__m_getFrameForAngle_2__pII%(this%, p_angle%, p_angleIncrement%)
    Local l_angle%, l_angleIncrement%
    l_angle = p_angle
    l_angleIncrement = p_angleIncrement
    Return jidiv(jm_adjustAngleToFrameAngle_1__hI(this, l_angle), l_angleIncrement)
    Return 0
    Return 0
End Function
Function FrameUtil__m_getFrameAngle_2__pII%(this%, p_frame%, p_angleIncrement%)
    Local l_frame%, l_angleIncrement%, l_frameAngle%
    l_frame = p_frame
    l_angleIncrement = p_angleIncrement
    l_frameAngle = ((l_angleIncrement * l_frame) - 90)
    Return jm_adjustAngleToFrameAngle_1__hI(this, l_frameAngle)
    Return 0
    Return 0
End Function
Function FrameUtil__m_adjustAngleToFrameAngle_1__pI%(this%, p_currentAngle%)
    Local l_currentAngle%, l_angleFactory%
    l_currentAngle = p_currentAngle
    l_angleFactory = AngleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_currentAngle > 359) Then
        l_currentAngle = ((l_currentAngle - jgetf_TOTAL_ANGLE(l_angleFactory)))
        While (l_currentAngle > 359)
            l_currentAngle = ((l_currentAngle - jgetf_TOTAL_ANGLE(l_angleFactory)))
        Wend
    EndIf
    If (l_currentAngle < 0) Then
        l_currentAngle = ((l_currentAngle + jgetf_TOTAL_ANGLE(l_angleFactory)))
        While (l_currentAngle < 0)
            l_currentAngle = ((l_currentAngle + jgetf_TOTAL_ANGLE(l_angleFactory)))
        Wend
    EndIf
    Return l_currentAngle
    Return 0
    Return 0
End Function

