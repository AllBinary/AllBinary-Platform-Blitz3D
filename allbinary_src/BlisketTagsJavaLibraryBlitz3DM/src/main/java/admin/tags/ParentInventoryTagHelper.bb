; jpackage admin.tags
; jclass ParentInventoryTagHelper extends Object
Global ParentInventoryTagHelper__sinit% = 0
Global ParentInventoryTagHelper__sv_instance% = 0
Function ParentInventoryTagHelper__sget_instance%()
    ParentInventoryTagHelper__clinit()
    Return ParentInventoryTagHelper__sv_instance
    Return 0
End Function
Function ParentInventoryTagHelper__sset_instance%(v%)
    ParentInventoryTagHelper__clinit()
    ParentInventoryTagHelper__sv_instance = v
    Return v
    Return 0
End Function
Function ParentInventoryTagHelper__clinit%()
    If (ParentInventoryTagHelper__sinit <> 0) Then
        Return 0
    EndIf
    ParentInventoryTagHelper__sinit = 1
    Object__clinit()
    ParentInventoryTagHelper__sv_instance = ParentInventoryTagHelper__new_0()
    Return 0
    Return 0
End Function
Function ParentInventoryTagHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function ParentInventoryTagHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ParentInventoryTagHelper__initFields(this)
    Return 0
End Function
Function ParentInventoryTagHelper__new_0%()
    Local this%
    ParentInventoryTagHelper__clinit()
    this = jnew(jcid_ParentInventoryTagHelper, jsize_ParentInventoryTagHelper)
    ParentInventoryTagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ParentInventoryTagHelper__s_getInstance_0%()
    ParentInventoryTagHelper__clinit()
    Return ParentInventoryTagHelper__sget_instance()
    Return 0
    Return 0
End Function
Function ParentInventoryTagHelper__m_isValid_2__pOO%(this%, p_tagClass%, p_parentTag%)
    Local l_tagClass%, l_parentTag%, l_stringBuffer%
    l_tagClass = p_tagClass
    l_parentTag = p_parentTag
    If (l_parentTag = 0) Then
        jthrow(Exception__new_1(jr_str(jls_9921a217fc4e70b7)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf ((jisa(jclass(l_parentTag), jcid_HelperTag)) = 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_47a003e1fa1137a7))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_f198a7fc60e06608))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_78095e9ecffe3d1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4531a1e94b281398))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_classNameOf(l_parentTag))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(Exception__new_1(jm_toString_0(l_stringBuffer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4531a1e94b281398 "and not: "
; jstr jls_47a003e1fa1137a7 "Must have at least a "
; jstr jls_78095e9ecffe3d1e " as parent"
; jstr jls_9921a217fc4e70b7 "Must have parent tag."
; jstr jls_f198a7fc60e06608 "tags.HelperTag"

