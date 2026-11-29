; jpackage org.bouncycastle.jce.provider
; jclass BouncyCastleProvider extends Provider
Global BouncyCastleProvider__sinit% = 0
Global BouncyCastleProvider__sv_info% = 0
Function BouncyCastleProvider__sget_info%()
    BouncyCastleProvider__clinit()
    Return BouncyCastleProvider__sv_info
    Return 0
End Function
Function BouncyCastleProvider__sset_info%(v%)
    BouncyCastleProvider__clinit()
    BouncyCastleProvider__sv_info = v
    Return v
    Return 0
End Function
Global BouncyCastleProvider__sv_PROVIDER_NAME% = 0
Function BouncyCastleProvider__sget_PROVIDER_NAME%()
    BouncyCastleProvider__clinit()
    Return BouncyCastleProvider__sv_PROVIDER_NAME
    Return 0
End Function
Function BouncyCastleProvider__sset_PROVIDER_NAME%(v%)
    BouncyCastleProvider__clinit()
    BouncyCastleProvider__sv_PROVIDER_NAME = v
    Return v
    Return 0
End Function
Function BouncyCastleProvider__clinit%()
    If (BouncyCastleProvider__sinit <> 0) Then
        Return 0
    EndIf
    BouncyCastleProvider__sinit = 1
    Provider__clinit()
    BouncyCastleProvider__sv_info = jr_str(jls_a9ed582ec41f544a)
    BouncyCastleProvider__sv_PROVIDER_NAME = jr_str(jls_f85b7b377112c272)
    Return 0
    Return 0
End Function
Function BouncyCastleProvider__initFields%(this%)
    Return 0
    Return 0
End Function
Function BouncyCastleProvider__init_0%(this%)
    Provider__init_3(this, BouncyCastleProvider__sget_PROVIDER_NAME(), 1068792545, BouncyCastleProvider__sget_info())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BouncyCastleProvider__initFields(this)
    Return 0
    Return 0
End Function
Function BouncyCastleProvider__new_0%()
    Local this%
    BouncyCastleProvider__clinit()
    this = jnew(jcid_BouncyCastleProvider, jsize_BouncyCastleProvider)
    BouncyCastleProvider__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BouncyCastleProvider__m_setParameter_2__pSO%(this%, p_parameterName%, p_parameter%)
    Local l_parameterName%, l_parameter%
    l_parameterName = p_parameterName
    l_parameter = p_parameter
    Return 0
    Return 0
End Function
; jstr jls_a9ed582ec41f544a "BouncyCastle Security Provider v1.41"
; jstr jls_f85b7b377112c272 "BC"

