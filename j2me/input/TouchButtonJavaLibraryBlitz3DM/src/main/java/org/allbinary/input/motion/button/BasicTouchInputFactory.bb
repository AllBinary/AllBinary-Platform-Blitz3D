; jpackage org.allbinary.input.motion.button
; jclass BasicTouchInputFactory extends Object
; jfield BasicTouchInputFactory logUtil SPECIAL_BUTTON_SEVEN_TESTING_ONLY SPECIAL_BUTTON_EIGHT_TESTING_ONLY SPECIAL_BUTTON_SIX SPECIAL_BUTTON_FIVE SPECIAL_BUTTON_FOUR SPECIAL_BUTTON_THREE SPECIAL_BUTTON_TWO SPECIAL_BUTTON_ONE UP LEFT RIGHT DOWN NONE initialized list
Global BasicTouchInputFactory__sinit% = 0
Global BasicTouchInputFactory__sv_instance% = 0
Function BasicTouchInputFactory__sget_instance%()
    BasicTouchInputFactory__clinit()
    Return BasicTouchInputFactory__sv_instance
    Return 0
End Function
Function BasicTouchInputFactory__sset_instance%(v%)
    BasicTouchInputFactory__clinit()
    BasicTouchInputFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicTouchInputFactory__clinit%()
    If (BasicTouchInputFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__sinit = 1
    Object__clinit()
    BasicTouchInputFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function BasicTouchInputFactory__initFields%(this%)
    BasicTouchInputFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_initialized(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTouchInputFactory__s_getInstance_0%()
    BasicTouchInputFactory__clinit()
    If (BasicTouchInputFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        BasicTouchInputFactory__sset_instance(BasicTouchInputFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return BasicTouchInputFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BasicTouchInputFactory__init_0%(this%)
    Local l_MAX%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__initFields(this)
    l_MAX = jgetf_MAX(InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_SPECIAL_BUTTON_SEVEN_TESTING_ONLY(this, TouchButtonInput__new_2((l_MAX - 41), jr_str(jls_1b397690bf878d7d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_SPECIAL_BUTTON_EIGHT_TESTING_ONLY(this, TouchButtonInput__new_2((l_MAX - 42), jr_str(jls_7078cb8b5972fe8f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_SPECIAL_BUTTON_SIX(this, TouchButtonInput__new_2((l_MAX - 30), jr_str(jls_e5545f5bd7435abf)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_SPECIAL_BUTTON_FIVE(this, TouchButtonInput__new_2((l_MAX - 31), jr_str(jls_107dc56793687a1d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_SPECIAL_BUTTON_FOUR(this, TouchButtonInput__new_2((l_MAX - 32), jr_str(jls_3b2cf978e453a153)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_SPECIAL_BUTTON_THREE(this, TouchButtonInput__new_2((l_MAX - 33), jr_str(jls_48b75b7b52e95554)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_SPECIAL_BUTTON_TWO(this, TouchButtonInput__new_2((l_MAX - 34), jr_str(jls_282befc6f5a16a3e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_SPECIAL_BUTTON_ONE(this, TouchButtonInput__new_2((l_MAX - 35), jr_str(jls_fd8b8ef444b6d26c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_UP(this, TouchButtonInput__new_2((l_MAX - 36), jr_str(jls_41f8d104632cd7a6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_LEFT(this, TouchButtonInput__new_2((l_MAX - 37), jr_str(jls_186155137cf15ead)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_RIGHT(this, TouchButtonInput__new_2((l_MAX - 38), jr_str(jls_b73964ebb7858b8f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_DOWN(this, TouchButtonInput__new_2((l_MAX - 39), jr_str(jls_417db8d6c4020a7b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTouchInputFactory__uset_NONE(this, TouchButtonInput__new_2((l_MAX - 40), jr_str(jls_b3b17725be46954e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTouchInputFactory__new_0%()
    Local this%
    BasicTouchInputFactory__clinit()
    this = jnew(jcid_BasicTouchInputFactory, jsize_BasicTouchInputFactory)
    BasicTouchInputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTouchInputFactory__m_init_1__pO%(this%, p_inputToGameKeyMapping%)
    Local l_inputToGameKeyMapping%
    l_inputToGameKeyMapping = p_inputToGameKeyMapping
    If (BasicTouchInputFactory__uget_initialized(this) = 0) Then
        BasicTouchInputFactory__uset_initialized(this, 1)
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_UP(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_LEFT(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_RIGHT(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_DOWN(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_TWO(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_FOUR(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_THREE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_ONE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_FIVE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_SIX(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_SIX(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_SEVEN_TESTING_ONLY(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO(BasicTouchInputFactory__uget_list(this), BasicTouchInputFactory__uget_SPECIAL_BUTTON_EIGHT_TESTING_ONLY(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateAllFromList_2__hOO(this, BasicTouchInputFactory__uget_list(this), l_inputToGameKeyMapping)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicTouchInputFactory__m_updateAll_1__pO%(this%, p_inputToGameKeyMapping%)
    Local l_inputToGameKeyMapping%
    l_inputToGameKeyMapping = p_inputToGameKeyMapping
    jm_updateAllFromList_2__hOO(this, BasicTouchInputFactory__uget_list(this), l_inputToGameKeyMapping)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTouchInputFactory__m_updateAllFromList_2__pOO%(this%, p_list%, p_inputToGameKeyMapping%)
    Local l_list%, l_inputToGameKeyMapping%, l_touchButtonInput%, l_index%, jfirst_N71622%
    l_list = p_list
    l_inputToGameKeyMapping = p_inputToGameKeyMapping
    jm_putF_3__hSOS(BasicTouchInputFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_size_0(l_list))), this, jr_str(jls_5fc76a0915591875))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchButtonInput = 0
    l_index = (jm_size_0(l_list) - 1)
    jfirst_N71622 = 1
    Repeat
        If (Not jfirst_N71622) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N71622 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_touchButtonInput = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_1__hO__xInputToGameKeyMapping(l_touchButtonInput, l_inputToGameKeyMapping)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTouchInputFactory__m_getList_0%(this%)
    Return BasicTouchInputFactory__uget_list(this)
    Return 0
    Return 0
End Function
; jstr jls_107dc56793687a1d "Button 5"
; jstr jls_186155137cf15ead "Left Button"
; jstr jls_1b397690bf878d7d "Button 7 - Testing Only May Cross Over Key Values"
; jstr jls_282befc6f5a16a3e "Button 2"
; jstr jls_3b2cf978e453a153 "Button 4"
; jstr jls_417db8d6c4020a7b "Down Button"
; jstr jls_41f8d104632cd7a6 "Up Button"
; jstr jls_48b75b7b52e95554 "Button 3"
; jstr jls_5fc76a0915591875 "updateAll"
; jstr jls_7078cb8b5972fe8f "Button 8 - Testing Only May Cross Over Key Values"
; jstr jls_b3b17725be46954e "No Button"
; jstr jls_b73964ebb7858b8f "Right Button"
; jstr jls_e5545f5bd7435abf "Button 6"
; jstr jls_fd8b8ef444b6d26c "Button 1"

