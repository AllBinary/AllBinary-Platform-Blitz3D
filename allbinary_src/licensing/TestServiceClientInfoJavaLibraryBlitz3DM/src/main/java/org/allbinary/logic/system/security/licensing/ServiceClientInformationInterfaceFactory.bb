; jpackage org.allbinary.logic.system.security.licensing
; jclass ServiceClientInformationInterfaceFactory extends Object
Global ServiceClientInformationInterfaceFactory__sinit% = 0
Global ServiceClientInformationInterfaceFactory__sv_instance% = 0
Function ServiceClientInformationInterfaceFactory__sget_instance%()
    ServiceClientInformationInterfaceFactory__clinit()
    Return ServiceClientInformationInterfaceFactory__sv_instance
    Return 0
End Function
Function ServiceClientInformationInterfaceFactory__sset_instance%(v%)
    ServiceClientInformationInterfaceFactory__clinit()
    ServiceClientInformationInterfaceFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ServiceClientInformationInterfaceFactory__clinit%()
    If (ServiceClientInformationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    ServiceClientInformationInterfaceFactory__sinit = 1
    Object__clinit()
    ServiceClientInformationInterfaceFactory__sv_instance = TestClientInformation__new_0()
    Return 0
    Return 0
End Function
Function ServiceClientInformationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ServiceClientInformationInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ServiceClientInformationInterfaceFactory__initFields(this)
    Return 0
End Function
Function ServiceClientInformationInterfaceFactory__new_0%()
    Local this%
    ServiceClientInformationInterfaceFactory__clinit()
    this = jnew(jcid_ServiceClientInformationInterfaceFactory, jsize_ServiceClientInformationInterfaceFactory)
    ServiceClientInformationInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ServiceClientInformationInterfaceFactory__s_getInstance_0%()
    ServiceClientInformationInterfaceFactory__clinit()
    Return ServiceClientInformationInterfaceFactory__sget_instance()
    Return 0
    Return 0
End Function

