; jpackage org.allbinary.string
; jclass CommonPhoneStrings extends Object
; jfield CommonPhoneStrings UP DOWN LEFT RIGHT ZERO ONE TWO THREE FOUR FIVE SIX SEVEN EIGHT NINE POUND STAR FIRE
Global CommonPhoneStrings__sinit% = 0
Global CommonPhoneStrings__sv_instance% = 0
Function CommonPhoneStrings__sget_instance%()
    CommonPhoneStrings__clinit()
    Return CommonPhoneStrings__sv_instance
    Return 0
End Function
Function CommonPhoneStrings__sset_instance%(v%)
    CommonPhoneStrings__clinit()
    CommonPhoneStrings__sv_instance = v
    Return v
    Return 0
End Function
Function CommonPhoneStrings__clinit%()
    If (CommonPhoneStrings__sinit <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__sinit = 1
    Object__clinit()
    CommonPhoneStrings__sv_instance = CommonPhoneStrings__new_0()
    Return 0
    Return 0
End Function
Function CommonPhoneStrings__initFields%(this%)
    CommonPhoneStrings__uset_UP(this, jr_str(jls_fbaedde498cdead4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_DOWN(this, jr_str(jls_c4e0e4e3118472be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_LEFT(this, jr_str(jls_684d325a7303f52e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_RIGHT(this, jr_str(jls_21507b40c80068ed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_ZERO(this, jr_str(jls_cfcd208495d565ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_ONE(this, jr_str(jls_c4ca4238a0b92382))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_TWO(this, jr_str(jls_c81e728d9d4c2f63))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_THREE(this, jr_str(jls_eccbc87e4b5ce2fe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_FOUR(this, jr_str(jls_a87ff679a2f3e71d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_FIVE(this, jr_str(jls_e4da3b7fbbce2345))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_SIX(this, jr_str(jls_1679091c5a880faf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_SEVEN(this, jr_str(jls_8f14e45fceea167a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_EIGHT(this, jr_str(jls_c9f0f895fb98ab91))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_NINE(this, jr_str(jls_45c48cce2e2d7fbd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_POUND(this, jr_str(jls_01abfc750a0c9421))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_STAR(this, jr_str(jls_3389dae361af79b0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonPhoneStrings__uset_FIRE(this, jr_str(jls_b7426fb9c3932995))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommonPhoneStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CommonPhoneStrings__initFields(this)
    Return 0
End Function
Function CommonPhoneStrings__new_0%()
    Local this%
    CommonPhoneStrings__clinit()
    this = jnew(jcid_CommonPhoneStrings, jsize_CommonPhoneStrings)
    CommonPhoneStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommonPhoneStrings__s_getInstance_0%()
    CommonPhoneStrings__clinit()
    Return CommonPhoneStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_01abfc750a0c9421 "#"
; jstr jls_1679091c5a880faf "6"
; jstr jls_21507b40c80068ed "RIGHT"
; jstr jls_3389dae361af79b0 "*"
; jstr jls_45c48cce2e2d7fbd "9"
; jstr jls_684d325a7303f52e "LEFT"
; jstr jls_8f14e45fceea167a "7"
; jstr jls_a87ff679a2f3e71d "4"
; jstr jls_b7426fb9c3932995 "FIRE"
; jstr jls_c4ca4238a0b92382 "1"
; jstr jls_c4e0e4e3118472be "DOWN"
; jstr jls_c81e728d9d4c2f63 "2"
; jstr jls_c9f0f895fb98ab91 "8"
; jstr jls_cfcd208495d565ef "0"
; jstr jls_e4da3b7fbbce2345 "5"
; jstr jls_eccbc87e4b5ce2fe "3"
; jstr jls_fbaedde498cdead4 "UP"

