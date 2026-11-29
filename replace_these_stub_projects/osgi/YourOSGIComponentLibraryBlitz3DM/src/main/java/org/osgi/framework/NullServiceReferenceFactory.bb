; jpackage org.osgi.framework
; jclass NullServiceReferenceFactory extends Object
; jfield NullServiceReferenceFactory NULL_SERVICE_REFERENCE
Global NullServiceReferenceFactory__sinit% = 0
Global NullServiceReferenceFactory__sv_instance% = 0
Function NullServiceReferenceFactory__sget_instance%()
    NullServiceReferenceFactory__clinit()
    Return NullServiceReferenceFactory__sv_instance
    Return 0
End Function
Function NullServiceReferenceFactory__sset_instance%(v%)
    NullServiceReferenceFactory__clinit()
    NullServiceReferenceFactory__sv_instance = v
    Return v
    Return 0
End Function
Function NullServiceReferenceFactory__clinit%()
    If (NullServiceReferenceFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullServiceReferenceFactory__sinit = 1
    Object__clinit()
    NullServiceReferenceFactory__sv_instance = NullServiceReferenceFactory__new_0()
    Return 0
    Return 0
End Function
Function NullServiceReferenceFactory__initFields%(this%)
    NullServiceReferenceFactory__uset_NULL_SERVICE_REFERENCE(this, NullServiceReference__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullServiceReferenceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullServiceReferenceFactory__initFields(this)
    Return 0
End Function
Function NullServiceReferenceFactory__new_0%()
    Local this%
    NullServiceReferenceFactory__clinit()
    this = jnew(jcid_NullServiceReferenceFactory, jsize_NullServiceReferenceFactory)
    NullServiceReferenceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullServiceReferenceFactory__s_getInstance_0%()
    NullServiceReferenceFactory__clinit()
    Return NullServiceReferenceFactory__sget_instance()
    Return 0
    Return 0
End Function

