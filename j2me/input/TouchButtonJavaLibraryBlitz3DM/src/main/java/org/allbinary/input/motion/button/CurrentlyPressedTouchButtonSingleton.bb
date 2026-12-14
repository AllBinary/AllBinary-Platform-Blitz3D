; jpackage org.allbinary.input.motion.button
; jclass CurrentlyPressedTouchButtonSingleton extends Object
; jfield CurrentlyPressedTouchButtonSingleton list
Global CurrentlyPressedTouchButtonSingleton__sinit% = 0
Global CurrentlyPressedTouchButtonSingleton__sv_instance% = 0
Function CurrentlyPressedTouchButtonSingleton__sget_instance%()
    CurrentlyPressedTouchButtonSingleton__clinit()
    Return CurrentlyPressedTouchButtonSingleton__sv_instance
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__sset_instance%(v%)
    CurrentlyPressedTouchButtonSingleton__clinit()
    CurrentlyPressedTouchButtonSingleton__sv_instance = v
    Return v
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__clinit%()
    If (CurrentlyPressedTouchButtonSingleton__sinit <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingleton__sinit = 1
    Object__clinit()
    CurrentlyPressedTouchButtonSingleton__sv_instance = CurrentlyPressedTouchButtonSingleton__new_0()
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__initFields%(this%)
    CurrentlyPressedTouchButtonSingleton__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__s_getInstance_0%()
    CurrentlyPressedTouchButtonSingleton__clinit()
    Return CurrentlyPressedTouchButtonSingleton__sget_instance()
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CurrentlyPressedTouchButtonSingleton__initFields(this)
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__new_0%()
    Local this%
    CurrentlyPressedTouchButtonSingleton__clinit()
    this = jnew(jcid_CurrentlyPressedTouchButtonSingleton, jsize_CurrentlyPressedTouchButtonSingleton)
    CurrentlyPressedTouchButtonSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__m_size_0%(this%)
    Return jm_size_0(CurrentlyPressedTouchButtonSingleton__uget_list(this))
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__m_removeAt_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_removeAt_1__hI(CurrentlyPressedTouchButtonSingleton__uget_list(this), l_index)
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__m_remove_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    Return jm_remove_1__hO__xTouchButtonInput(CurrentlyPressedTouchButtonSingleton__uget_list(this), l_touchButtonInput)
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__m_get_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jr_aget(jgetf_objectArray(CurrentlyPressedTouchButtonSingleton__uget_list(this)), l_index)
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__m_contains_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    Return jm_contains_1__hO__xTouchButtonInput(CurrentlyPressedTouchButtonSingleton__uget_list(this), l_touchButtonInput)
    Return 0
    Return 0
End Function
Function CurrentlyPressedTouchButtonSingleton__m_add_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    jm_add_1__hO__xTouchButtonInput(CurrentlyPressedTouchButtonSingleton__uget_list(this), l_touchButtonInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

