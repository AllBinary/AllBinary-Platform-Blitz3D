; jpackage org.allbinary.game.input
; jclass InputFactory extends Object
; jfield InputFactory logUtil commonStrings KEY_CODE_LABEL DEVICE_ID_LABEL MAX inputIntegerArray NO_INPUT
Global InputFactory__sinit% = 0
Global InputFactory__sv_instance% = 0
Function InputFactory__sget_instance%()
    InputFactory__clinit()
    Return InputFactory__sv_instance
    Return 0
End Function
Function InputFactory__sset_instance%(v%)
    InputFactory__clinit()
    InputFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InputFactory__clinit%()
    If (InputFactory__sinit <> 0) Then
        Return 0
    EndIf
    InputFactory__sinit = 1
    Object__clinit()
    InputFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function InputFactory__initFields%(this%)
    InputFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFactory__uset_KEY_CODE_LABEL(this, jr_str(jls_ae8b85ac3f058559))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFactory__uset_DEVICE_ID_LABEL(this, jr_str(jls_18a918e87dd4e653))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFactory__uset_MAX(this, jm_getMin_0(SmallIntegerSingletonFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFactory__uset_inputIntegerArray(this, jr_newArray(InputFactory__uget_MAX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFactory__uset_NO_INPUT(this, Input__new_2(0, jgetf_UNKNOWN(InputFactory__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputFactory__s_getInstance_0%()
    InputFactory__clinit()
    If (InputFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        InputFactory__sset_instance(InputFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return InputFactory__sget_instance()
    Return 0
    Return 0
End Function
Function InputFactory__init_0%(this%)
    Local l_size%, l_index%, jfirst_N68488%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputFactory__initFields(this)
    l_size = jr_alen(InputFactory__uget_inputIntegerArray(this))
    l_index = 0
    jfirst_N68488 = 1
    Repeat
        If (Not jfirst_N68488) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68488 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(InputFactory__uget_inputIntegerArray(this), l_index, InputFactory__uget_NO_INPUT(this))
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
Function InputFactory__new_0%()
    Local this%
    InputFactory__clinit()
    this = jnew(jcid_InputFactory, jsize_InputFactory)
    InputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputFactory__m_add_2__pIO%(this%, p_id%, p_input%)
    Local l_id%, l_input%
    l_id = p_id
    l_input = p_input
    jr_aset(InputFactory__uget_inputIntegerArray(this), l_id, l_input)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputFactory__m_getInstanceById_1__pI%(this%, p_id%)
    Local l_id%
    l_id = p_id
    If (l_id < 0) Then
        l_id = (0 - l_id)
    EndIf
    If (l_id > jr_alen(InputFactory__uget_inputIntegerArray(this))) Then
        jm_putF_3__hSOS(InputFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_371a0a139d398962)), l_id)), this, jgetf_GET_INSTANCE(InputFactory__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return InputFactory__uget_NO_INPUT(this)
    EndIf
    Return jr_aget(InputFactory__uget_inputIntegerArray(this), l_id)
    Return 0
    Return 0
End Function
; jstr jls_18a918e87dd4e653 "DeviceId: "
; jstr jls_371a0a139d398962 "Warning id: "
; jstr jls_ae8b85ac3f058559 "KeyCode: "

