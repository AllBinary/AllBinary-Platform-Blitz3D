; jpackage org.allbinary.business.installer
; jclass DynamicInitDb extends InitDb
Global DynamicInitDb__sinit% = 0
Function DynamicInitDb__clinit%()
    If (DynamicInitDb__sinit <> 0) Then
        Return 0
    EndIf
    DynamicInitDb__sinit = 1
    InitDb__clinit()
    Return 0
    Return 0
End Function
Function DynamicInitDb__initFields%(this%)
    Return 0
    Return 0
End Function
Function DynamicInitDb__init_1%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    InitDb__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DynamicInitDb__initFields(this)
    jm_setHelper_1__hU(this, InitDbHelperFactory__s_getInstance_1__hO(l_abeClientInformation))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DynamicInitDb__new_1%(p_abeClientInformation%)
    Local this%
    DynamicInitDb__clinit()
    this = jnew(jcid_DynamicInitDb, jsize_DynamicInitDb)
    DynamicInitDb__init_1(this, p_abeClientInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DynamicInitDb__init_2%(this%, p_abeClientInformation%, p_databaseConnectionInfoInterface%)
    Local l_abeClientInformation%, l_databaseConnectionInfoInterface%
    l_abeClientInformation = p_abeClientInformation
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    InitDb__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DynamicInitDb__initFields(this)
    jm_setHelper_1__hU(this, InitDbHelperFactory__s_getInstance_2__hOO(l_abeClientInformation, l_databaseConnectionInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DynamicInitDb__new_2%(p_abeClientInformation%, p_databaseConnectionInfoInterface%)
    Local this%
    DynamicInitDb__clinit()
    this = jnew(jcid_DynamicInitDb, jsize_DynamicInitDb)
    DynamicInitDb__init_2(this, p_abeClientInformation, p_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

