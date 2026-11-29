; jpackage org.allbinary.game.input
; jclass AndroidAPI12KeyFactory extends AndroidAPI9KeyFactory
Global AndroidAPI12KeyFactory__sinit% = 0
Global AndroidAPI12KeyFactory__sv_instance12% = 0
Function AndroidAPI12KeyFactory__sget_instance12%()
    AndroidAPI12KeyFactory__clinit()
    Return AndroidAPI12KeyFactory__sv_instance12
    Return 0
End Function
Function AndroidAPI12KeyFactory__sset_instance12%(v%)
    AndroidAPI12KeyFactory__clinit()
    AndroidAPI12KeyFactory__sv_instance12 = v
    Return v
    Return 0
End Function
Function AndroidAPI12KeyFactory__clinit%()
    If (AndroidAPI12KeyFactory__sinit <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__sinit = 1
    AndroidAPI9KeyFactory__clinit()
    AndroidAPI12KeyFactory__sv_instance12 = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AndroidAPI12KeyFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidAPI12KeyFactory__s_getAPI12Instance_0%()
    AndroidAPI12KeyFactory__clinit()
    If (AndroidAPI12KeyFactory__sget_instance12() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        AndroidAPI12KeyFactory__sset_instance12(AndroidAPI12KeyFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AndroidAPI12KeyFactory__sget_instance12()
    Return 0
    Return 0
End Function
Function AndroidAPI12KeyFactory__init_0%(this%)
    AndroidAPI9KeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__initFields(this)
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_1(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_1(), jr_str(jls_aa48387a8f4007bc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_10(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_10(), jr_str(jls_0a7348a288f10437)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_11(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_11(), jr_str(jls_87cabbc758e36802)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_12(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_12(), jr_str(jls_ce0aac0b22ffa5c4)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_13(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_13(), jr_str(jls_8af6d15cec892ec7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_14(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_14(), jr_str(jls_4ab3a02d6f6fdabf)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_15(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_15(), jr_str(jls_327934846ce36081)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_16(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_16(), jr_str(jls_377da734dba18b9c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_2(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_2(), jr_str(jls_3d919b8f620ecd9c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_3(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_3(), jr_str(jls_d6dcc9198e7c93fd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_4(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_4(), jr_str(jls_d9890a7e961fddbd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_5(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_5(), jr_str(jls_9b2af54c48657932)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_6(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_6(), jr_str(jls_740a25d4e11a22dc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_7(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_7(), jr_str(jls_2cc362e966ea288c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_8(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_8(), jr_str(jls_11c78bf6ed647763)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI12KeyFactory__uset_KEYCODE_BUTTON_9(this, AndroidGameKey__new_2(KeyEvent__sget_KEYCODE_BUTTON_9(), jr_str(jls_52dbde9af7cd0e1d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidAPI12KeyFactory__new_0%()
    Local this%
    AndroidAPI12KeyFactory__clinit()
    this = jnew(jcid_AndroidAPI12KeyFactory, jsize_AndroidAPI12KeyFactory)
    AndroidAPI12KeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0a7348a288f10437 "BUTTON 10"
; jstr jls_11c78bf6ed647763 "BUTTON 8"
; jstr jls_2cc362e966ea288c "BUTTON 7"
; jstr jls_327934846ce36081 "BUTTON 15"
; jstr jls_377da734dba18b9c "BUTTON 16"
; jstr jls_3d919b8f620ecd9c "BUTTON 2"
; jstr jls_4ab3a02d6f6fdabf "BUTTON 14"
; jstr jls_52dbde9af7cd0e1d "BUTTON 9"
; jstr jls_740a25d4e11a22dc "BUTTON 6"
; jstr jls_87cabbc758e36802 "BUTTON 11"
; jstr jls_8af6d15cec892ec7 "BUTTON 13"
; jstr jls_9b2af54c48657932 "BUTTON 5"
; jstr jls_aa48387a8f4007bc "BUTTON 1"
; jstr jls_ce0aac0b22ffa5c4 "BUTTON 12"
; jstr jls_d6dcc9198e7c93fd "BUTTON 3"
; jstr jls_d9890a7e961fddbd "BUTTON 4"

