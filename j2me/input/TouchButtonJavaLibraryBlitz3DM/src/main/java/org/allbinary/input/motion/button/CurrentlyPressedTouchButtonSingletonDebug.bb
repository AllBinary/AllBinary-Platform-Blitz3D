; jpackage org.allbinary.input.motion.button
; jclass CurrentlyPressedTouchButtonSingletonDebug extends CurrentlyPressedTouchButtonSingleton
; jfield CurrentlyPressedTouchButtonSingletonDebug string listString appendText PRESSED_AND_FIRED PRESSED_AND_NOT_FIRED ASSOCIATED_RELEASED_AND_FIRED RELEASED_AND_FIRED RELEASED_AND_FIRED_2 RELEASED_AND_NOT_FIRED
Global CurrentlyPressedTouchButtonSingletonDebug__sinit% = 0
Global CurrentlyPressedTouchButtonSingletonDebug__sv_instanceC% = 0
Function CurrentlyPressedTouchButtonSingletonDebug__sget_instanceC%()
    CurrentlyPressedTouchButtonSingletonDebug__clinit()
    Return CurrentlyPressedTouchButtonSingletonDebug__sv_instanceC
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__sset_instanceC%(v%)
    CurrentlyPressedTouchButtonSingletonDebug__clinit()
    CurrentlyPressedTouchButtonSingletonDebug__sv_instanceC = v
    Return v
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__clinit%()
    If (CurrentlyPressedTouchButtonSingletonDebug__sinit <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__sinit = 1
    CurrentlyPressedTouchButtonSingleton__clinit()
    CurrentlyPressedTouchButtonSingletonDebug__sv_instanceC = CurrentlyPressedTouchButtonSingletonDebug__new_0()
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__initFields%(this%)
    CurrentlyPressedTouchButtonSingletonDebug__uset_string(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_listString(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_appendText(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_PRESSED_AND_FIRED(this, jr_str(jls_c2b25047bb493b71))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_PRESSED_AND_NOT_FIRED(this, jr_str(jls_959eb7f1095484ea))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_ASSOCIATED_RELEASED_AND_FIRED(this, jr_str(jls_a4be92419f0aa7d6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_RELEASED_AND_FIRED(this, jr_str(jls_b6c0ca60085b4328))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_RELEASED_AND_FIRED_2(this, jr_str(jls_84b3d578a4c94174))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_RELEASED_AND_NOT_FIRED(this, jr_str(jls_8ed174d1eb00c079))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__init_0%(this%)
    CurrentlyPressedTouchButtonSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CurrentlyPressedTouchButtonSingletonDebug__initFields(this)
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__new_0%()
    Local this%
    CurrentlyPressedTouchButtonSingletonDebug__clinit()
    this = jnew(jcid_CurrentlyPressedTouchButtonSingletonDebug, jsize_CurrentlyPressedTouchButtonSingletonDebug)
    CurrentlyPressedTouchButtonSingletonDebug__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__s_getInstance_0%()
    CurrentlyPressedTouchButtonSingletonDebug__clinit()
    Return CurrentlyPressedTouchButtonSingletonDebug__sget_instanceC()
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_appendTouchButtonInput_2__pSO%(this%, p_append%, p_touchButtonInput%)
    Local l_append%, l_touchButtonInput%, l_stringBuffer%
    l_append = p_append
    l_touchButtonInput = p_touchButtonInput
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(l_touchButtonInput))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_append)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_appendText(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_string(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentlyPressedTouchButtonSingletonDebug__uget_listString(this)), CurrentlyPressedTouchButtonSingletonDebug__uget_appendText(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_append_1__pS%(this%, p_append%)
    Local l_append%
    l_append = p_append
    CurrentlyPressedTouchButtonSingletonDebug__uset_appendText(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentlyPressedTouchButtonSingletonDebug__uget_appendText(this)), l_append)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_string(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentlyPressedTouchButtonSingletonDebug__uget_listString(this)), CurrentlyPressedTouchButtonSingletonDebug__uget_appendText(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_clearLog_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    CurrentlyPressedTouchButtonSingletonDebug__uset_appendText(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), GPoint__s_toStringStatic_3__hIII(l_x, l_y, 0)), jgetf_SPACE(CommonSeps__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_string(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentlyPressedTouchButtonSingletonDebug__uget_listString(this)), CurrentlyPressedTouchButtonSingletonDebug__uget_appendText(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndNotFired_0%(this%)
    jm_append_1__hS(this, CurrentlyPressedTouchButtonSingletonDebug__uget_RELEASED_AND_NOT_FIRED(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFired_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput(this, CurrentlyPressedTouchButtonSingletonDebug__uget_RELEASED_AND_FIRED(this), l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFired2_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput(this, CurrentlyPressedTouchButtonSingletonDebug__uget_RELEASED_AND_FIRED_2(this), l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_releaseAndFiredAssociated_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput(this, CurrentlyPressedTouchButtonSingletonDebug__uget_ASSOCIATED_RELEASED_AND_FIRED(this), l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_pressedAndFired_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput(this, CurrentlyPressedTouchButtonSingletonDebug__uget_PRESSED_AND_FIRED(this), l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_pressedAndNotFired_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    jm_appendTouchButtonInput_2__hSO__xString_TouchButtonInput(this, CurrentlyPressedTouchButtonSingletonDebug__uget_PRESSED_AND_NOT_FIRED(this), l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_removeAt_1__pI%(this%, p_index%)
    Local l_index%, l_touchButtonInput%
    l_index = p_index
    l_touchButtonInput = CurrentlyPressedTouchButtonSingleton__m_removeAt_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_listString(this, jm_toString_0(CurrentlyPressedTouchButtonSingletonDebug__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_string(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentlyPressedTouchButtonSingletonDebug__uget_listString(this)), CurrentlyPressedTouchButtonSingletonDebug__uget_appendText(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_touchButtonInput
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_remove_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%, l_isRemoved%
    l_touchButtonInput = p_touchButtonInput
    l_isRemoved = CurrentlyPressedTouchButtonSingleton__m_remove_1__hO__xTouchButtonInput(this, l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_listString(this, jm_toString_0(CurrentlyPressedTouchButtonSingletonDebug__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_string(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentlyPressedTouchButtonSingletonDebug__uget_listString(this)), CurrentlyPressedTouchButtonSingletonDebug__uget_appendText(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_isRemoved
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_add_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    CurrentlyPressedTouchButtonSingleton__m_add_1__hO__xTouchButtonInput(this, l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_listString(this, jm_toString_0(CurrentlyPressedTouchButtonSingletonDebug__uget_list(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingletonDebug__uset_string(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), CurrentlyPressedTouchButtonSingletonDebug__uget_listString(this)), CurrentlyPressedTouchButtonSingletonDebug__uget_appendText(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingletonDebug__m_toString_0%(this%)
    Return CurrentlyPressedTouchButtonSingletonDebug__uget_string(this)
    Return 0
    Return 0
End Function
; jstr jls_84b3d578a4c94174 "rel & fired 2"
; jstr jls_8ed174d1eb00c079 "rel & not fired"
; jstr jls_959eb7f1095484ea "pressed in button but not fired"
; jstr jls_a4be92419f0aa7d6 "assoc. rel & fired"
; jstr jls_b6c0ca60085b4328 "rel & fired 1"
; jstr jls_c2b25047bb493b71 "pressed & fired"

