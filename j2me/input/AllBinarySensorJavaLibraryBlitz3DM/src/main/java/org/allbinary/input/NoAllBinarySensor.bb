; jpackage org.allbinary.input
; jclass NoAllBinarySensor extends AllBinarySensor
Global NoAllBinarySensor__sinit% = 0
Global NoAllBinarySensor__sv_instance% = 0
Function NoAllBinarySensor__sget_instance%()
    NoAllBinarySensor__clinit()
    Return NoAllBinarySensor__sv_instance
    Return 0
End Function
Function NoAllBinarySensor__sset_instance%(v%)
    NoAllBinarySensor__clinit()
    NoAllBinarySensor__sv_instance = v
    Return v
    Return 0
End Function
Function NoAllBinarySensor__clinit%()
    If (NoAllBinarySensor__sinit <> 0) Then
        Return 0
    EndIf
    NoAllBinarySensor__sinit = 1
    AllBinarySensor__clinit()
    NoAllBinarySensor__sv_instance = NoAllBinarySensor__new_0()
    Return 0
    Return 0
End Function
Function NoAllBinarySensor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoAllBinarySensor__s_getInstance_0%()
    NoAllBinarySensor__clinit()
    Return NoAllBinarySensor__sget_instance()
    Return 0
    Return 0
End Function
Function NoAllBinarySensor__init_0%(this%)
    AllBinarySensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoAllBinarySensor__initFields(this)
    Return 0
    Return 0
End Function
Function NoAllBinarySensor__new_0%()
    Local this%
    NoAllBinarySensor__clinit()
    this = jnew(jcid_NoAllBinarySensor, jsize_NoAllBinarySensor)
    NoAllBinarySensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

