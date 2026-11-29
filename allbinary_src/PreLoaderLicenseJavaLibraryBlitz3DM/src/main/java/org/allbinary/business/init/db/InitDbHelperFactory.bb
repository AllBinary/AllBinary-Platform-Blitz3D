; jpackage org.allbinary.business.init.db
; jclass InitDbHelperFactory extends Object
Global InitDbHelperFactory__sinit% = 0
Global InitDbHelperFactory__sv_CLASSNAME% = 0
Function InitDbHelperFactory__sget_CLASSNAME%()
    InitDbHelperFactory__clinit()
    Return InitDbHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function InitDbHelperFactory__sset_CLASSNAME%(v%)
    InitDbHelperFactory__clinit()
    InitDbHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Function InitDbHelperFactory__clinit%()
    If (InitDbHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    InitDbHelperFactory__sinit = 1
    Object__clinit()
    InitDbHelperFactory__sv_CLASSNAME = jr_str(jls_81e8f9d63cffffbc)
    Return 0
    Return 0
End Function
Function InitDbHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InitDbHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitDbHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InitDbHelperFactory__new_0%()
    Local this%
    InitDbHelperFactory__clinit()
    this = jnew(jcid_InitDbHelperFactory, jsize_InitDbHelperFactory)
    InitDbHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitDbHelperFactory__s_getInstance_2__pOO%(p_abeClientInformation%, p_databaseConnectionInfoInterface%)
    Local l_abeClientInformation%, l_databaseConnectionInfoInterface%, l_params%, l_classes%
    Local l_anyType%
    InitDbHelperFactory__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_databaseConnectionInfoInterface = p_databaseConnectionInfoInterface
    l_params = jr_newArray(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_classes = jr_newArray(1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_classes, 0, jr_str(jls_165845d33ca3df23))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_params, 0, l_databaseConnectionInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_anyType = jm_getInstance_4__hOSAA(AbeFactory__s_getInstance_0(), l_abeClientInformation, InitDbHelperFactory__uget_CLASSNAME(0), l_classes, l_params)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_anyType
    Return 0
    Return 0
End Function
Function InitDbHelperFactory__s_getInstance_1__pO%(p_abeClientInformation%)
    Local l_abeClientInformation%, l_anyType%
    InitDbHelperFactory__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_anyType = jm_getInstance_4__hOSNN(AbeFactory__s_getInstance_0(), l_abeClientInformation, InitDbHelperFactory__uget_CLASSNAME(0), 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_anyType
    Return 0
    Return 0
End Function
; jstr jls_165845d33ca3df23 "DatabaseConnectionInfoInterface"
; jstr jls_81e8f9d63cffffbc "org.allbinary.business.installer.InitDbCrypted"

