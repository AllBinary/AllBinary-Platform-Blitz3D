; jpackage org.allbinary.logic.system.os
; jclass NoOperatingSystem extends GenericOperatingSystem
Global NoOperatingSystem__sinit% = 0
Global NoOperatingSystem__sv_NO_OPERATING_SYSTEM% = 0
Function NoOperatingSystem__sget_NO_OPERATING_SYSTEM%()
    NoOperatingSystem__clinit()
    Return NoOperatingSystem__sv_NO_OPERATING_SYSTEM
    Return 0
End Function
Function NoOperatingSystem__sset_NO_OPERATING_SYSTEM%(v%)
    NoOperatingSystem__clinit()
    NoOperatingSystem__sv_NO_OPERATING_SYSTEM = v
    Return v
    Return 0
End Function
Function NoOperatingSystem__clinit%()
    If (NoOperatingSystem__sinit <> 0) Then
        Return 0
    EndIf
    NoOperatingSystem__sinit = 1
    GenericOperatingSystem__clinit()
    NoOperatingSystem__sv_NO_OPERATING_SYSTEM = GenericOperatingSystem__new_0()
    Return 0
    Return 0
End Function
Function NoOperatingSystem__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoOperatingSystem__init_0%(this%)
    GenericOperatingSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoOperatingSystem__initFields(this)
    Return 0
    Return 0
End Function
Function NoOperatingSystem__new_0%()
    Local this%
    NoOperatingSystem__clinit()
    this = jnew(jcid_NoOperatingSystem, jsize_NoOperatingSystem)
    NoOperatingSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

