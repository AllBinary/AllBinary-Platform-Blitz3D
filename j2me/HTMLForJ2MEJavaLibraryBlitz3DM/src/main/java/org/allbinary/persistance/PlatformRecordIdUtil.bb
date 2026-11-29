; jpackage org.allbinary.persistance
; jclass PlatformRecordIdUtil extends Object
; jfield PlatformRecordIdUtil PLATFORM_SHORT_NAME
Global PlatformRecordIdUtil__sinit% = 0
Global PlatformRecordIdUtil__sv_instance% = 0
Function PlatformRecordIdUtil__sget_instance%()
    PlatformRecordIdUtil__clinit()
    Return PlatformRecordIdUtil__sv_instance
    Return 0
End Function
Function PlatformRecordIdUtil__sset_instance%(v%)
    PlatformRecordIdUtil__clinit()
    PlatformRecordIdUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PlatformRecordIdUtil__clinit%()
    If (PlatformRecordIdUtil__sinit <> 0) Then
        Return 0
    EndIf
    PlatformRecordIdUtil__sinit = 1
    Object__clinit()
    PlatformRecordIdUtil__sv_instance = PlatformRecordIdUtil__new_0()
    Return 0
    Return 0
End Function
Function PlatformRecordIdUtil__initFields%(this%)
    PlatformRecordIdUtil__uset_PLATFORM_SHORT_NAME(this, jr_str(jls_4c4ad5fca2e7a3f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlatformRecordIdUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformRecordIdUtil__initFields(this)
    Return 0
End Function
Function PlatformRecordIdUtil__new_0%()
    Local this%
    PlatformRecordIdUtil__clinit()
    this = jnew(jcid_PlatformRecordIdUtil, jsize_PlatformRecordIdUtil)
    PlatformRecordIdUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformRecordIdUtil__s_getInstance_0%()
    PlatformRecordIdUtil__clinit()
    Return PlatformRecordIdUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PlatformRecordIdUtil__m_getRecordId_2__pOS%(this%, p_abeClientInformation%, p_baseRecordId%)
    Local l_abeClientInformation%, l_baseRecordId%
    l_abeClientInformation = p_abeClientInformation
    l_baseRecordId = p_baseRecordId
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_toShortString_0(l_abeClientInformation)), jgetf_UNDERSCORE(CommonSeps__s_getInstance_0())), PlatformRecordIdUtil__uget_PLATFORM_SHORT_NAME(this)), l_baseRecordId))
    Return 0
    Return 0
End Function
; jstr jls_4c4ad5fca2e7a3f7 "HTML"

