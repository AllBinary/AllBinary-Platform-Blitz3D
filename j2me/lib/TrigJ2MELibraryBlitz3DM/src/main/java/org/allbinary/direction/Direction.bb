; jpackage org.allbinary.direction
; jclass Direction extends Object
; jfield Direction name otherName value frameFactor
Global Direction__sinit% = 0
Global Direction__sv_directionArray% = 0
Function Direction__sget_directionArray%()
    Direction__clinit()
    Return Direction__sv_directionArray
    Return 0
End Function
Function Direction__sset_directionArray%(v%)
    Direction__clinit()
    Direction__sv_directionArray = v
    Return v
    Return 0
End Function
Function Direction__clinit%()
    If (Direction__sinit <> 0) Then
        Return 0
    EndIf
    Direction__sinit = 1
    Object__clinit()
    Direction__sv_directionArray = jr_newArray(13)
    Return 0
    Return 0
End Function
Function Direction__initFields%(this%)
    Return 0
    Return 0
End Function
Function Direction__init_4%(this%, p_name%, p_otherName%, p_value%, p_frameFactor%)
    Local l_name%, l_otherName%, l_value%, l_frameFactor%
    l_name = p_name
    l_otherName = p_otherName
    l_value = p_value
    l_frameFactor = p_frameFactor
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Direction__initFields(this)
    Direction__uset_name(this, l_name)
    Direction__uset_otherName(this, l_otherName)
    Direction__uset_value(this, l_value)
    Direction__uset_frameFactor(this, l_frameFactor)
    jr_aset(Direction__sget_directionArray(), l_value, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Direction__new_4%(p_name%, p_otherName%, p_value%, p_frameFactor%)
    Local this%
    Direction__clinit()
    this = jnew(jcid_Direction, jsize_Direction)
    Direction__init_4(this, p_name, p_otherName, p_value, p_frameFactor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Direction__s_getInstance_1__pI%(p_direction%)
    Local l_direction%
    Direction__clinit()
    l_direction = p_direction
    Return jr_aget(Direction__sget_directionArray(), l_direction)
    Return 0
    Return 0
End Function
Function Direction__m_getValue_0%(this%)
    Return Direction__uget_value(this)
    Return 0
    Return 0
End Function
Function Direction__m_getFrameFactor_0%(this%)
    Return Direction__uget_frameFactor(this)
    Return 0
    Return 0
End Function
Function Direction__m_getOtherName_0%(this%)
    Return Direction__uget_otherName(this)
    Return 0
    Return 0
End Function
Function Direction__m_getName_0%(this%)
    Return Direction__uget_name(this)
    Return 0
    Return 0
End Function
Function Direction__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bb28c10ecdaa09da))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ab59a34895edb2ee))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getOtherName_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_fd76f8f0567c8829))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, Direction__uget_value(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_ab59a34895edb2ee " Or: "
; jstr jls_bb28c10ecdaa09da "Direction: "
; jstr jls_fd76f8f0567c8829 " Value: "

