; jpackage org.allbinary.business.forward
; jclass ForwardData extends Object
; jfield ForwardData PAGE NAME VALUE
Global ForwardData__sinit% = 0
Global ForwardData__sv_instance% = 0
Function ForwardData__sget_instance%()
    ForwardData__clinit()
    Return ForwardData__sv_instance
    Return 0
End Function
Function ForwardData__sset_instance%(v%)
    ForwardData__clinit()
    ForwardData__sv_instance = v
    Return v
    Return 0
End Function
Function ForwardData__clinit%()
    If (ForwardData__sinit <> 0) Then
        Return 0
    EndIf
    ForwardData__sinit = 1
    Object__clinit()
    ForwardData__sv_instance = ForwardData__new_0()
    Return 0
    Return 0
End Function
Function ForwardData__initFields%(this%)
    ForwardData__uset_PAGE(this, jr_str(jls_d85d131de2d53a34))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ForwardData__uset_NAME(this, jr_str(jls_31280469969816ee))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ForwardData__uset_VALUE(this, jr_str(jls_9f2d5165fddeb864))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ForwardData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ForwardData__initFields(this)
    Return 0
    Return 0
End Function
Function ForwardData__new_0%()
    Local this%
    ForwardData__clinit()
    this = jnew(jcid_ForwardData, jsize_ForwardData)
    ForwardData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ForwardData__s_getInstance_0%()
    ForwardData__clinit()
    Return ForwardData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_31280469969816ee "FORWARD_NAME"
; jstr jls_9f2d5165fddeb864 "FORWARD_VALUE"
; jstr jls_d85d131de2d53a34 "FORWARD_PAGE"

