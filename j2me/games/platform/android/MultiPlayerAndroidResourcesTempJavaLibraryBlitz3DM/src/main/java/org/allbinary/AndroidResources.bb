; jpackage org.allbinary
; jclass AndroidResources extends Object
; jfield AndroidResources drawable id layout raw string
Global AndroidResources__sinit% = 0
Global AndroidResources__sv_instance% = 0
Function AndroidResources__sget_instance%()
    AndroidResources__clinit()
    Return AndroidResources__sv_instance
    Return 0
End Function
Function AndroidResources__sset_instance%(v%)
    AndroidResources__clinit()
    AndroidResources__sv_instance = v
    Return v
    Return 0
End Function
Function AndroidResources__clinit%()
    If (AndroidResources__sinit <> 0) Then
        Return 0
    EndIf
    AndroidResources__sinit = 1
    Object__clinit()
    AndroidResources__sv_instance = AndroidResources__new_0()
    Return 0
    Return 0
End Function
Function AndroidResources__initFields%(this%)
    AndroidResources__uset_drawable(this, drawable__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidResources__uset_id(this, id__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidResources__uset_layout(this, layout__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidResources__uset_raw(this, raw__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidResources__uset_string(this, string__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AndroidResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AndroidResources__initFields(this)
    Return 0
End Function
Function AndroidResources__new_0%()
    Local this%
    AndroidResources__clinit()
    this = jnew(jcid_AndroidResources, jsize_AndroidResources)
    AndroidResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AndroidResources__s_getInstance_0%()
    AndroidResources__clinit()
    Return AndroidResources__sget_instance()
    Return 0
    Return 0
End Function

