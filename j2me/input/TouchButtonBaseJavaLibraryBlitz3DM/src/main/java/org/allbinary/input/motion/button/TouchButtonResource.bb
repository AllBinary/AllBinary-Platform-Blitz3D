; jpackage org.allbinary.input.motion.button
; jclass TouchButtonResource extends Object
; jfield TouchButtonResource RESOURCE HINT
Global TouchButtonResource__sinit% = 0
Function TouchButtonResource__clinit%()
    If (TouchButtonResource__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonResource__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonResource__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonResource__init_2%(this%, p_resource%, p_hint%)
    Local l_resource%, l_hint%
    l_resource = p_resource
    l_hint = p_hint
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonResource__initFields(this)
    TouchButtonResource__uset_RESOURCE(this, l_resource)
    TouchButtonResource__uset_HINT(this, l_hint)
    Return 0
    Return 0
End Function
Function TouchButtonResource__new_2%(p_resource%, p_hint%)
    Local this%
    TouchButtonResource__clinit()
    this = jnew(jcid_TouchButtonResource, jsize_TouchButtonResource)
    TouchButtonResource__init_2(this, p_resource, p_hint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

