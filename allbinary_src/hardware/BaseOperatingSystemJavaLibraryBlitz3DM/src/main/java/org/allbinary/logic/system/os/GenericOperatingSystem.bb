; jpackage org.allbinary.logic.system.os
; jclass GenericOperatingSystem extends Object implements OperatingSystemInterface
; jfield GenericOperatingSystem osName osArch osVersion characterSet scalable
Global GenericOperatingSystem__sinit% = 0
Function GenericOperatingSystem__clinit%()
    If (GenericOperatingSystem__sinit <> 0) Then
        Return 0
    EndIf
    GenericOperatingSystem__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__initFields%(this%)
    GenericOperatingSystem__uset_characterSet(this, CharacterSet__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericOperatingSystem__uset_scalable(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__init_0%(this%)
    Local l_systemProperties%, l_stringValidationUtil%, l_EMPTY_STRING%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericOperatingSystem__initFields(this)
    l_systemProperties = SystemProperties__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, jm_getName_0(l_systemProperties)) <> 0) Then
        GenericOperatingSystem__uset_osName(this, l_EMPTY_STRING)
    Else
        GenericOperatingSystem__uset_osName(this, jm_getName_0(l_systemProperties))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isEmpty_1__hU__xString(l_stringValidationUtil, jm_getArch_0(l_systemProperties)) <> 0) Then
        GenericOperatingSystem__uset_osArch(this, l_EMPTY_STRING)
    Else
        GenericOperatingSystem__uset_osArch(this, jm_getArch_0(l_systemProperties))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isEmpty_1__hU__xString(l_stringValidationUtil, jm_getVersion_0(l_systemProperties)) <> 0) Then
        GenericOperatingSystem__uset_osVersion(this, l_EMPTY_STRING)
    Else
        GenericOperatingSystem__uset_osVersion(this, jm_getVersion_0(l_systemProperties))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__new_0%()
    Local this%
    GenericOperatingSystem__clinit()
    this = jnew(jcid_GenericOperatingSystem, jsize_GenericOperatingSystem)
    GenericOperatingSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericOperatingSystem__m_getName_0%(this%)
    Return GenericOperatingSystem__uget_osName(this)
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_getVersion_0%(this%)
    Return GenericOperatingSystem__uget_osVersion(this)
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_getArch_0%(this%)
    Return GenericOperatingSystem__uget_osArch(this)
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_getCharacterSet_0%(this%)
    Return GenericOperatingSystem__uget_characterSet(this)
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_isOverScan_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_getOverScanXPercent_0%(this%)
    Return 100
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_getOverScanYPercent_0%(this%)
    Return 100
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_isScalable_0%(this%)
    Return GenericOperatingSystem__uget_scalable(this)
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_isAutoHide_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GenericOperatingSystem__m_toString_0%(this%)
    Local l_NEW_LINE%, l_osBuffer%
    l_NEW_LINE = jgetf_NEW_LINE(CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_osBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, jr_str(jls_53db75a4ebbb299a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, l_NEW_LINE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hO(l_osBuffer, jm_getArch_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, l_NEW_LINE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hO(l_osBuffer, jm_getVersion_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, l_NEW_LINE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), jm_getCharacterSet_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_osBuffer, l_NEW_LINE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_osBuffer)
    Return 0
    Return 0
End Function
; jstr jls_53db75a4ebbb299a "Operating System Info: ~000A"

