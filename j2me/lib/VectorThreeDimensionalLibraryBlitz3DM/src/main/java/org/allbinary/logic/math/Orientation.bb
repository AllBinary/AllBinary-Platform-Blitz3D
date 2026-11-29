; jpackage org.allbinary.logic.math
; jclass Orientation extends Object
; jfield Orientation yaw pitch roll
Global Orientation__sinit% = 0
Global Orientation__sv_NONE% = 0
Function Orientation__sget_NONE%()
    Orientation__clinit()
    Return Orientation__sv_NONE
    Return 0
End Function
Function Orientation__sset_NONE%(v%)
    Orientation__clinit()
    Orientation__sv_NONE = v
    Return v
    Return 0
End Function
Global Orientation__sv_SINGLETON% = 0
Function Orientation__sget_SINGLETON%()
    Orientation__clinit()
    Return Orientation__sv_SINGLETON
    Return 0
End Function
Function Orientation__sset_SINGLETON%(v%)
    Orientation__clinit()
    Orientation__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function Orientation__clinit%()
    If (Orientation__sinit <> 0) Then
        Return 0
    EndIf
    Orientation__sinit = 1
    Object__clinit()
    Orientation__sv_NONE = Orientation__new_3(0, 0, 0)
    Orientation__sv_SINGLETON = Orientation__new_3(0, 0, 0)
    Return 0
    Return 0
End Function
Function Orientation__initFields%(this%)
    Orientation__uset_yaw(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Orientation__uset_pitch(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Orientation__uset_roll(this, BasicDecimal__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Orientation__s_getInstance_3__pIII%(p_yaw%, p_pitch%, p_roll%)
    Local l_yaw%, l_pitch%, l_roll%
    Orientation__clinit()
    l_yaw = p_yaw
    l_pitch = p_pitch
    l_roll = p_roll
    jm_setint_1__hI(jgetf_yaw(Orientation__sget_SINGLETON()), l_yaw)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(jgetf_pitch(Orientation__sget_SINGLETON()), l_pitch)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(jgetf_roll(Orientation__sget_SINGLETON()), l_roll)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Orientation__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function Orientation__init_3%(this%, p_yaw%, p_pitch%, p_roll%)
    Local l_yaw%, l_pitch%, l_roll%
    l_yaw = p_yaw
    l_pitch = p_pitch
    l_roll = p_roll
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Orientation__initFields(this)
    jm_setint_1__hI(Orientation__uget_yaw(this), l_yaw)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(Orientation__uget_pitch(this), l_pitch)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setint_1__hI(Orientation__uget_roll(this), l_roll)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Orientation__new_3%(p_yaw%, p_pitch%, p_roll%)
    Local this%
    Orientation__clinit()
    this = jnew(jcid_Orientation, jsize_Orientation)
    Orientation__init_3(this, p_yaw, p_pitch, p_roll)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Orientation__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_014dca60ad6813bb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(Orientation__uget_yaw(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_37e6ea86e72e92f9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(Orientation__uget_pitch(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_21b4bb58f39485fd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(Orientation__uget_roll(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_014dca60ad6813bb "Y: "
; jstr jls_21b4bb58f39485fd " R: "
; jstr jls_37e6ea86e72e92f9 " P: "

