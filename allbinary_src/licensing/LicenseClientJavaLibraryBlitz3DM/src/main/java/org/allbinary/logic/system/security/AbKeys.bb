; jpackage org.allbinary.logic.system.security
; jclass AbKeys extends Object
; jfield AbKeys logUtil
Global AbKeys__sinit% = 0
Global AbKeys__sv_instance% = 0
Function AbKeys__sget_instance%()
    AbKeys__clinit()
    Return AbKeys__sv_instance
    Return 0
End Function
Function AbKeys__sset_instance%(v%)
    AbKeys__clinit()
    AbKeys__sv_instance = v
    Return v
    Return 0
End Function
Function AbKeys__clinit%()
    If (AbKeys__sinit <> 0) Then
        Return 0
    EndIf
    AbKeys__sinit = 1
    Object__clinit()
    AbKeys__sv_instance = AbKeys__new_0()
    Return 0
    Return 0
End Function
Function AbKeys__initFields%(this%)
    AbKeys__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbKeys__s_getInstance_0%()
    AbKeys__clinit()
    Return AbKeys__sget_instance()
    Return 0
    Return 0
End Function
Function AbKeys__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbKeys__initFields(this)
    Return 0
    Return 0
End Function
Function AbKeys__new_0%()
    Local this%
    AbKeys__clinit()
    this = jnew(jcid_AbKeys, jsize_AbKeys)
    AbKeys__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbKeys__m_getKey_2__pOS%(this%, p_abeClientInformation%, p_keyName%)
    Local l_abeClientInformation%, l_keyName%, jt_0%, jt_1%, jt_2%, jt_3%, l_e%, jt_4%
    l_abeClientInformation = p_abeClientInformation
    l_keyName = p_keyName
    Repeat
        jm_putF_3__hSOS(AbKeys__uget_logUtil(this), jr_concat(jr_str(jls_90dba19cdf98a78b), l_keyName), this, jr_str(jls_b21f95dc9f41b038))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_compareTo_1__hS(l_keyName, jr_str(jls_077d6e00050e4c0f)) = 0)
        If Not jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_keyName, jr_str(jls_54ba95893e0ab4b6)) = 0)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_compareTo_1__hS(l_keyName, jr_str(jls_6f679699dfcabe18)) = 0)
        EndIf
        jt_2 = jt_1
        If Not jt_2 Then
            jt_2 = (jm_compareTo_1__hS(l_keyName, jr_str(jls_6b8b127240b31c81)) = 0)
        EndIf
        If jt_2 Then
            Return jr_str(jls_986a5f19259009b5)
        EndIf
        Return jm_getKey_1__hS(jm_getLicenseInstance_1__hO(AbeLicenseInterfaceFactory__s_getInstance_0(), l_abeClientInformation), l_keyName)
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_4 = (jexc <> 0)
        If jt_4 Then
            jt_4 = (jr_catch(jcid_Exception))
        EndIf
        If jt_4 Then
            l_e = jexc
            jexc = 0
            jm_put_4__hSOSU(AbKeys__uget_logUtil(this), jr_str(jls_ab7fa79c79d2d774), this, jr_str(jls_4df1dd5020efd29f), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jthrow(LicensingException__new_1(jr_str(jls_b39481896dc6bba3)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_077d6e00050e4c0f "DirectX 8"
; jstr jls_4df1dd5020efd29f "getKey()"
; jstr jls_54ba95893e0ab4b6 "DirectX"
; jstr jls_6b8b127240b31c81 "System Drivers"
; jstr jls_6f679699dfcabe18 "Low Level"
; jstr jls_90dba19cdf98a78b "Getting Key: "
; jstr jls_986a5f19259009b5 "Temp For Input Library"
; jstr jls_ab7fa79c79d2d774 "Licensing Failure"
; jstr jls_b21f95dc9f41b038 "getKey"
; jstr jls_b39481896dc6bba3 "Unknown License Failure"

