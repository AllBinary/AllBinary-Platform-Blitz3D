; jpackage org.allbinary.logic.system.security.licensing
; jclass StoreAppClientInformation extends AbeClientInformation implements LongArrayIdentifierInterface
; jfield StoreAppClientInformation longArrayIdentifier
Global StoreAppClientInformation__sinit% = 0
Function StoreAppClientInformation__clinit%()
    If (StoreAppClientInformation__sinit <> 0) Then
        Return 0
    EndIf
    StoreAppClientInformation__sinit = 1
    AbeClientInformation__clinit()
    Return 0
    Return 0
End Function
Function StoreAppClientInformation__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreAppClientInformation__init_5%(this%, p_name%, p_version%, p_specialName%, p_shortName%, p_longArrayIdentifier%)
    Local l_name%, l_version%, l_specialName%, l_shortName%, l_longArrayIdentifier%
    l_name = p_name
    l_version = p_version
    l_specialName = p_specialName
    l_shortName = p_shortName
    l_longArrayIdentifier = p_longArrayIdentifier
    AbeClientInformation__init_4(this, l_name, l_version, l_specialName, l_shortName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreAppClientInformation__initFields(this)
    StoreAppClientInformation__uset_longArrayIdentifier(this, l_longArrayIdentifier)
    Return 0
    Return 0
End Function
Function StoreAppClientInformation__new_5%(p_name%, p_version%, p_specialName%, p_shortName%, p_longArrayIdentifier%)
    Local this%
    StoreAppClientInformation__clinit()
    this = jnew(jcid_StoreAppClientInformation, jsize_StoreAppClientInformation)
    StoreAppClientInformation__init_5(this, p_name, p_version, p_specialName, p_shortName, p_longArrayIdentifier)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreAppClientInformation__m_getLongArrayIdentifier_0%(this%)
    Return StoreAppClientInformation__uget_longArrayIdentifier(this)
    Return 0
    Return 0
End Function

