; jpackage org.allbinary.game.identification
; jclass GroupFactory extends Object
; jfield GroupFactory logUtil NULL_GROUP_ARRAY list index
Global GroupFactory__sinit% = 0
Global GroupFactory__sv_instance% = 0
Function GroupFactory__sget_instance%()
    GroupFactory__clinit()
    Return GroupFactory__sv_instance
    Return 0
End Function
Function GroupFactory__sset_instance%(v%)
    GroupFactory__clinit()
    GroupFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GroupFactory__clinit%()
    If (GroupFactory__sinit <> 0) Then
        Return 0
    EndIf
    GroupFactory__sinit = 1
    Object__clinit()
    GroupFactory__sv_instance = GroupFactory__new_0()
    Return 0
    Return 0
End Function
Function GroupFactory__initFields%(this%)
    GroupFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupFactory__uset_NULL_GROUP_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupFactory__uset_index(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GroupFactory__initFields(this)
    Return 0
End Function
Function GroupFactory__new_0%()
    Local this%
    GroupFactory__clinit()
    this = jnew(jcid_GroupFactory, jsize_GroupFactory)
    GroupFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GroupFactory__s_getInstance_0%()
    GroupFactory__clinit()
    Return GroupFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GroupFactory__m_getNextGroup_0%(this%)
    Local l_group%
    l_group = jr_aget(jgetf_objectArray(GroupFactory__uget_list(this)), GroupFactory__uget_index(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupFactory__uset_index(this, (GroupFactory__uget_index(this) + 1))
    Return l_group
    Return 0
    Return 0
End Function
Function GroupFactory__m_getNextGroupByName_1__pS%(this%, p_name%)
    Local l_name%, l_group%
    l_name = p_name
    l_group = jm_getNextGroup_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(l_group, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_group
    Return 0
    Return 0
End Function
Function GroupFactory__m_init_2__pIA%(this%, p_groups%, p_nameArray%)
    Local l_groups%, l_nameArray%, l_stringMaker%, l_stringUtil%, l_TEAM%, l_size%, l_name%
    l_groups = p_groups
    l_nameArray = p_nameArray
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_TEAM = jr_str(jls_e8d7450ec5016a91)
    jm_clear_0(GroupFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupFactory__uset_index(this, 0)
    l_size = jm_size_0(GroupFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_name = 0
    While (l_size < l_groups)
        l_name = jgetf_EMPTY_STRING(l_stringUtil)
        If (l_size < jr_alen(l_nameArray)) Then
            l_name = jr_aget(l_nameArray, l_size)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_name = jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(l_stringMaker, l_TEAM), l_size))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_add_1__hO__xGroup(GroupFactory__uget_list(this), Group__new_2(l_name, jr_i16(((l_size + 3)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = (l_size + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_e8d7450ec5016a91 "Team "

