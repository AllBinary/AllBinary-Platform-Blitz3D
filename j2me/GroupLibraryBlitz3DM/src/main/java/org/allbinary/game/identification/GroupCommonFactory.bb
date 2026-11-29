; jpackage org.allbinary.game.identification
; jclass GroupCommonFactory extends Object
; jfield GroupCommonFactory ID GROUP_NAME_LABEL ID_LABEL ADDING_LABEL TO_LABEL
Global GroupCommonFactory__sinit% = 0
Global GroupCommonFactory__sv_instance% = 0
Function GroupCommonFactory__sget_instance%()
    GroupCommonFactory__clinit()
    Return GroupCommonFactory__sv_instance
    Return 0
End Function
Function GroupCommonFactory__sset_instance%(v%)
    GroupCommonFactory__clinit()
    GroupCommonFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GroupCommonFactory__clinit%()
    If (GroupCommonFactory__sinit <> 0) Then
        Return 0
    EndIf
    GroupCommonFactory__sinit = 1
    Object__clinit()
    GroupCommonFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GroupCommonFactory__initFields%(this%)
    GroupCommonFactory__uset_ID(this, jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupCommonFactory__uset_GROUP_NAME_LABEL(this, jr_str(jls_aa7f9354d54ecc99))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupCommonFactory__uset_ID_LABEL(this, jr_str(jls_3294958b816f762c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupCommonFactory__uset_ADDING_LABEL(this, jr_str(jls_a9792fd5820b12f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GroupCommonFactory__uset_TO_LABEL(this, jr_str(jls_5bae7780a31bb89f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GroupCommonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GroupCommonFactory__initFields(this)
    Return 0
End Function
Function GroupCommonFactory__new_0%()
    Local this%
    GroupCommonFactory__clinit()
    this = jnew(jcid_GroupCommonFactory, jsize_GroupCommonFactory)
    GroupCommonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GroupCommonFactory__s_getInstance_0%()
    GroupCommonFactory__clinit()
    If (GroupCommonFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GroupCommonFactory__sset_instance(GroupCommonFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GroupCommonFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_3294958b816f762c " Id: "
; jstr jls_5bae7780a31bb89f " to: "
; jstr jls_a9792fd5820b12f0 "Adding: "
; jstr jls_aa7f9354d54ecc99 "Group Name: "

