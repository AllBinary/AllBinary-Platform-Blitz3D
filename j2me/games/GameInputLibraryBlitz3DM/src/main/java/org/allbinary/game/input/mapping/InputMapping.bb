; jpackage org.allbinary.game.input.mapping
; jclass InputMapping extends Object
; jfield InputMapping logUtil commonStrings hashtable mappedList
Global InputMapping__sinit% = 0
Function InputMapping__clinit%()
    If (InputMapping__sinit <> 0) Then
        Return 0
    EndIf
    InputMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputMapping__initFields%(this%)
    InputMapping__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMapping__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMapping__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMapping__uset_mappedList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputMapping__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputMapping__initFields(this)
    Return 0
    Return 0
End Function
Function InputMapping__new_0%()
    Local this%
    InputMapping__clinit()
    this = jnew(jcid_InputMapping, jsize_InputMapping)
    InputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputMapping__m_getTotalMapped_0%(this%)
    Return jm_size_0(InputMapping__uget_hashtable(this))
    Return 0
    Return 0
End Function
Function InputMapping__m_isDefaultNew_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function InputMapping__m_getDefault_0%(this%)
    Return InputToGameKeyMapping__s_getNullInstance_0()
    Return 0
    Return 0
End Function
Function InputMapping__m_removeAll_0%(this%)
    jm_clear_0(InputMapping__uget_hashtable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(InputMapping__uget_mappedList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputMapping__m_remove_2__pOO%(this%, p_input%, p_mappedToInput%)
    Local l_input%, l_mappedToInput%, l_stringBuffer%, l_stringUtil%, l_list%
    l_input = p_input
    l_mappedToInput = p_mappedToInput
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START_LABEL(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xInput(l_stringUtil, l_input))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_00a00d4ea91014b6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xInput(l_stringUtil, l_mappedToInput))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputMapping__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_3971a49ad1765d9d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_getMappedInput_1__hO__xInput(this, l_input)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hO__xInput(l_list, l_mappedToInput) <> 0) Then
        jm_remove_1__hO__xInput(l_list, l_mappedToInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_1__hO__xInput(InputMapping__uget_mappedList(this), l_mappedToInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_a01651f745d49c51))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xInput(l_stringUtil, l_input))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_00a00d4ea91014b6))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xInput(l_stringUtil, l_mappedToInput))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(InputMapping__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_3971a49ad1765d9d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_89cbe45bbe38a1af))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xInput(l_stringUtil, l_input))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_00a00d4ea91014b6))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xInput(l_stringUtil, l_mappedToInput))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(InputMapping__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_3971a49ad1765d9d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputMapping__m_addMapping_1__pO%(this%, p_inputToGameKeyMapping%)
    Local l_inputToGameKeyMapping%
    l_inputToGameKeyMapping = p_inputToGameKeyMapping
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(InputMapping__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputMapping__m_add_2__pOO%(this%, p_input%, p_mappedToInput%)
    Local l_input%, l_mappedToInput%, l_list%
    l_input = p_input
    l_mappedToInput = p_mappedToInput
    l_list = jm_getMappedInput_1__hO__xInput(this, l_input)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hO__xInput(l_list, l_mappedToInput) = 0) Then
        jm_add_1__hO__xInput(l_list, l_mappedToInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hO__xInput(InputMapping__uget_mappedList(this), l_mappedToInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputMapping__m_isMapped_1__pO%(this%, p_input%)
    Local l_input%
    l_input = p_input
    Return jm_contains_1__hO__xInput(InputMapping__uget_mappedList(this), l_input)
    Return 0
    Return 0
End Function
Function InputMapping__m_getMappedInput_1__pO%(this%, p_id%)
    Local l_id%, l_mappingInputCanBeNullList%, l_list%
    l_id = p_id
    l_mappingInputCanBeNullList = jm_get_1__hO__xInput(InputMapping__uget_hashtable(this), l_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_mappingInputCanBeNullList = 0) Then
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hOO__xInput_BasicArrayList(InputMapping__uget_hashtable(this), l_id, l_list)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_list
    EndIf
    Return l_mappingInputCanBeNullList
    Return 0
    Return 0
End Function
Function InputMapping__m_getHashtable_0%(this%)
    Return InputMapping__uget_hashtable(this)
    Return 0
    Return 0
End Function
; jstr jls_00a00d4ea91014b6 " == "
; jstr jls_3971a49ad1765d9d "InputMapping::remove"
; jstr jls_89cbe45bbe38a1af "Not Deleted: "
; jstr jls_a01651f745d49c51 "Removed: "

