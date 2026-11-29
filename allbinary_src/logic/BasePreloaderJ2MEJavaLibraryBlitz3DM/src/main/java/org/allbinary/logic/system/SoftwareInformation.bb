; jpackage org.allbinary.logic.system
; jclass SoftwareInformation extends Object
; jfield SoftwareInformation name shortName version
Global SoftwareInformation__sinit% = 0
Function SoftwareInformation__clinit%()
    If (SoftwareInformation__sinit <> 0) Then
        Return 0
    EndIf
    SoftwareInformation__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SoftwareInformation__initFields%(this%)
    Return 0
    Return 0
End Function
Function SoftwareInformation__init_3%(this%, p_name%, p_version%, p_shortName%)
    Local l_name%, l_version%, l_shortName%
    l_name = p_name
    l_version = p_version
    l_shortName = p_shortName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SoftwareInformation__initFields(this)
    SoftwareInformation__uset_name(this, l_name)
    SoftwareInformation__uset_version(this, l_version)
    SoftwareInformation__uset_shortName(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), l_shortName), KotlinUtil__s_getShortName_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SoftwareInformation__new_3%(p_name%, p_version%, p_shortName%)
    Local this%
    SoftwareInformation__clinit()
    this = jnew(jcid_SoftwareInformation, jsize_SoftwareInformation)
    SoftwareInformation__init_3(this, p_name, p_version, p_shortName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SoftwareInformation__m_getName_0%(this%)
    Return SoftwareInformation__uget_name(this)
    Return 0
    Return 0
End Function
Function SoftwareInformation__m_getVersion_0%(this%)
    Return SoftwareInformation__uget_version(this)
    Return 0
    Return 0
End Function
Function SoftwareInformation__m_toShortString_0%(this%)
    Return SoftwareInformation__uget_shortName(this)
    Return 0
    Return 0
End Function
Function SoftwareInformation__m_toString_0%(this%)
    Local l_NAME%, l_VERSION%, l_stringBuffer%
    l_NAME = jr_str(jls_ade219425cdcce27)
    l_VERSION = jr_str(jls_299b9fdc3e11d546)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_NAME)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_VERSION)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getVersion_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_299b9fdc3e11d546 "Version: "
; jstr jls_ade219425cdcce27 "Name: "

