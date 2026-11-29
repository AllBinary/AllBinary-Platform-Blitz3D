; jpackage org.allbinary.direction
; jclass DirectionFactory extends Object
; jfield DirectionFactory NAME LEFT RIGHT DOWN UP UP_LEFT UP_RIGHT DOWN_LEFT DOWN_RIGHT NOT_BORDERED_WITH NO_DIRECTION TOP BOTTOM ALL_DIRECTION
Global DirectionFactory__sinit% = 0
Global DirectionFactory__sv_instance% = 0
Function DirectionFactory__sget_instance%()
    DirectionFactory__clinit()
    Return DirectionFactory__sv_instance
    Return 0
End Function
Function DirectionFactory__sset_instance%(v%)
    DirectionFactory__clinit()
    DirectionFactory__sv_instance = v
    Return v
    Return 0
End Function
Function DirectionFactory__clinit%()
    If (DirectionFactory__sinit <> 0) Then
        Return 0
    EndIf
    DirectionFactory__sinit = 1
    Object__clinit()
    DirectionFactory__sv_instance = DirectionFactory__new_0()
    Return 0
    Return 0
End Function
Function DirectionFactory__initFields%(this%)
    DirectionFactory__uset_NAME(this, jr_str(jls_823d5f6b867f6d6a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_LEFT(this, Direction__new_4(jgetf_LEFT(CommonPhoneStrings__s_getInstance_0()), jr_str(jls_83c9f5692281bf59), 0, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_RIGHT(this, Direction__new_4(jgetf_RIGHT(CommonPhoneStrings__s_getInstance_0()), jr_str(jls_45ac78bf3d4882ac), 1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_DOWN(this, Direction__new_4(jgetf_DOWN(CommonPhoneStrings__s_getInstance_0()), jr_str(jls_96e44fa82e5a5263), 2, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_UP(this, Direction__new_4(jgetf_UP(CommonPhoneStrings__s_getInstance_0()), jr_str(jls_2bf8f791695c70ef), 3, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_NOT_BORDERED_WITH(this, Direction__new_4(jr_str(jls_302260c5d101bcb6), jr_str(jls_302260c5d101bcb6), 8, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_NO_DIRECTION(this, Direction__new_4(jr_str(jls_93fa730f09d3e164), jr_str(jls_93fa730f09d3e164), 9, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_TOP(this, Direction__new_4(jr_str(jls_6705777b712ee811), jr_str(jls_6705777b712ee811), 10, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_BOTTOM(this, Direction__new_4(jr_str(jls_1fabf63de5c96c78), jr_str(jls_1fabf63de5c96c78), 11, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_ALL_DIRECTION(this, Direction__new_4(jr_str(jls_cc07b3a08d334aec), jr_str(jls_cc07b3a08d334aec), 12, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectionFactory__s_getInstance_0%()
    DirectionFactory__clinit()
    Return DirectionFactory__sget_instance()
    Return 0
    Return 0
End Function
Function DirectionFactory__init_0%(this%)
    Local l_stringBuffer%, l_commonSeps%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__initFields(this)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_UP_LEFT(this, Direction__new_4(jr_str(jls_7bb870204465dbb6), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jm_getOtherName_0(DirectionFactory__uget_UP(this))), jgetf_SPACE(l_commonSeps)), jm_getOtherName_0(DirectionFactory__uget_LEFT(this)))), 4, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_UP_RIGHT(this, Direction__new_4(jr_str(jls_a58282bc12e8c363), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jm_getOtherName_0(DirectionFactory__uget_UP(this))), jgetf_SPACE(l_commonSeps)), jm_getOtherName_0(DirectionFactory__uget_RIGHT(this)))), 5, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_DOWN_LEFT(this, Direction__new_4(jr_str(jls_d7b9f49570250603), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jm_getOtherName_0(DirectionFactory__uget_DOWN(this))), jgetf_SPACE(l_commonSeps)), jm_getOtherName_0(DirectionFactory__uget_LEFT(this)))), 6, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectionFactory__uset_DOWN_RIGHT(this, Direction__new_4(jr_str(jls_8d67e3bd772f1311), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jm_getOtherName_0(DirectionFactory__uget_DOWN(this))), jgetf_SPACE(l_commonSeps)), jm_getOtherName_0(DirectionFactory__uget_RIGHT(this)))), 7, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectionFactory__new_0%()
    Local this%
    DirectionFactory__clinit()
    this = jnew(jcid_DirectionFactory, jsize_DirectionFactory)
    DirectionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1fabf63de5c96c78 "BOTTOM"
; jstr jls_2bf8f791695c70ef "NORTH"
; jstr jls_302260c5d101bcb6 "NOT_BORDERED_WITH"
; jstr jls_45ac78bf3d4882ac "EAST"
; jstr jls_6705777b712ee811 "TOP"
; jstr jls_7bb870204465dbb6 "UP LEFT"
; jstr jls_823d5f6b867f6d6a "DIRECTION"
; jstr jls_83c9f5692281bf59 "WEST"
; jstr jls_8d67e3bd772f1311 "DOWN RIGHT"
; jstr jls_93fa730f09d3e164 "NO_DIRECTION"
; jstr jls_96e44fa82e5a5263 "SOUTH"
; jstr jls_a58282bc12e8c363 "UP RIGHT"
; jstr jls_cc07b3a08d334aec "ALL_DIRECTION"
; jstr jls_d7b9f49570250603 "DOWN LEFT"

