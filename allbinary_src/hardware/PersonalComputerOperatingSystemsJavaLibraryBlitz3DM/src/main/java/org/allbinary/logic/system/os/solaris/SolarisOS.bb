; jpackage org.allbinary.logic.system.os.solaris
; jclass SolarisOS extends GenericOperatingSystem
Global SolarisOS__sinit% = 0
Function SolarisOS__clinit%()
    If (SolarisOS__sinit <> 0) Then
        Return 0
    EndIf
    SolarisOS__sinit = 1
    GenericOperatingSystem__clinit()
    Return 0
    Return 0
End Function
Function SolarisOS__initFields%(this%)
    Return 0
    Return 0
End Function
Function SolarisOS__init_0%(this%)
    GenericOperatingSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SolarisOS__initFields(this)
    SolarisOS__uset_scalable(this, 1)
    Return 0
    Return 0
End Function
Function SolarisOS__new_0%()
    Local this%
    SolarisOS__clinit()
    this = jnew(jcid_SolarisOS, jsize_SolarisOS)
    SolarisOS__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SolarisOS__m_isAutoHide_0%(this%)
    Return 1
    Return 0
    Return 0
End Function

