; jpackage org.allbinary.input.motion.button
; jclass TouchScreenTypesFactory extends Object
; jfield TouchScreenTypesFactory FINGER NOTOUCH STYLUS UNDEFINED
Global TouchScreenTypesFactory__sinit% = 0
Global TouchScreenTypesFactory__sv_instance% = 0
Function TouchScreenTypesFactory__sget_instance%()
    TouchScreenTypesFactory__clinit()
    Return TouchScreenTypesFactory__sv_instance
    Return 0
End Function
Function TouchScreenTypesFactory__sset_instance%(v%)
    TouchScreenTypesFactory__clinit()
    TouchScreenTypesFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TouchScreenTypesFactory__clinit%()
    If (TouchScreenTypesFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchScreenTypesFactory__sinit = 1
    Object__clinit()
    TouchScreenTypesFactory__sv_instance = TouchScreenTypesFactory__new_0()
    Return 0
    Return 0
End Function
Function TouchScreenTypesFactory__initFields%(this%)
    TouchScreenTypesFactory__uset_FINGER(this, TouchScreenType__new_1(jr_str(jls_05d7a63454d2014f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchScreenTypesFactory__uset_NOTOUCH(this, TouchScreenType__new_1(jr_str(jls_0ad569f03688ca0b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchScreenTypesFactory__uset_STYLUS(this, TouchScreenType__new_1(jr_str(jls_f9eccd07c9abd3e6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchScreenTypesFactory__uset_UNDEFINED(this, TouchScreenType__new_1(jr_str(jls_ec0fc0100c4fc1ce)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchScreenTypesFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TouchScreenTypesFactory__initFields(this)
    Return 0
End Function
Function TouchScreenTypesFactory__new_0%()
    Local this%
    TouchScreenTypesFactory__clinit()
    this = jnew(jcid_TouchScreenTypesFactory, jsize_TouchScreenTypesFactory)
    TouchScreenTypesFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchScreenTypesFactory__s_getInstance_0%()
    TouchScreenTypesFactory__clinit()
    Return TouchScreenTypesFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_05d7a63454d2014f "Finger"
; jstr jls_0ad569f03688ca0b "No Touch"
; jstr jls_ec0fc0100c4fc1ce "Undefined"
; jstr jls_f9eccd07c9abd3e6 "Stylus"

