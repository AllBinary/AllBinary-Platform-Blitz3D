; jpackage org.allbinary.math
; jclass AngleInfo extends Object
; jfield AngleInfo angleIncrementInfo angle frameUtil
Global AngleInfo__sinit% = 0
Global AngleInfo__sv_ANGLE% = 0
Function AngleInfo__sget_ANGLE%()
    AngleInfo__clinit()
    Return AngleInfo__sv_ANGLE
    Return 0
End Function
Function AngleInfo__sset_ANGLE%(v%)
    AngleInfo__clinit()
    AngleInfo__sv_ANGLE = v
    Return v
    Return 0
End Function
Function AngleInfo__clinit%()
    If (AngleInfo__sinit <> 0) Then
        Return 0
    EndIf
    AngleInfo__sinit = 1
    Object__clinit()
    AngleInfo__sv_ANGLE = jr_str(jls_339630d91ae3a8ce)
    Return 0
    Return 0
End Function
Function AngleInfo__initFields%(this%)
    AngleInfo__uset_angle(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleInfo__uset_frameUtil(this, FrameUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AngleInfo__s_getInstance_1__pI%(p_angleIncrement%)
    Local l_angleIncrement%
    AngleInfo__clinit()
    l_angleIncrement = p_angleIncrement
    Return AngleInfo__new_1(jm_getAt_1__hI(AngleIncrementInfoFactory__s_getInstance_0(), l_angleIncrement))
    Return 0
    Return 0
End Function
Function AngleInfo__init_1%(this%, p_angleIncrementInfo%)
    Local l_angleIncrementInfo%
    l_angleIncrementInfo = p_angleIncrementInfo
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleInfo__initFields(this)
    AngleInfo__uset_angleIncrementInfo(this, l_angleIncrementInfo)
    Return 0
    Return 0
End Function
Function AngleInfo__new_1%(p_angleIncrementInfo%)
    Local this%
    AngleInfo__clinit()
    this = jnew(jcid_AngleInfo, jsize_AngleInfo)
    AngleInfo__init_1(this, p_angleIncrementInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AngleInfo__m_adjustAngle_1__pI%(this%, p_frame%)
    Local l_frame%, l_newAngle%
    l_frame = p_frame
    l_newAngle = ((jm_getAngleIncrement_0(AngleInfo__uget_angleIncrementInfo(this)) * l_frame) - 90)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAngle_1__hI(this, jr_i16(jm_adjustAngleToFrameAngle_1__hI(AngleInfo__uget_frameUtil(this), l_newAngle)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AngleInfo__m_getAngle_0%(this%)
    Return AngleInfo__uget_angle(this)
    Return 0
    Return 0
End Function
Function AngleInfo__m_setAngle_1__pI%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    AngleInfo__uset_angle(this, l_angle)
    Return 0
    Return 0
End Function
Function AngleInfo__m_getAngleIncrementInfo_0%(this%)
    Return AngleInfo__uget_angleIncrementInfo(this)
    Return 0
    Return 0
End Function
Function AngleInfo__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AngleInfo__sget_ANGLE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendshort_1__hI(l_stringBuffer, AngleInfo__uget_angle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), jm_getAngleIncrementInfo_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_339630d91ae3a8ce "Angle: "

