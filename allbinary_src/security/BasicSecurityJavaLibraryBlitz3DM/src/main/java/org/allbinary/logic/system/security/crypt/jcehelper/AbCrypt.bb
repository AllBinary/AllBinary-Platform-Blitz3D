; jpackage org.allbinary.logic.system.security.crypt.jcehelper
; jclass AbCrypt extends Object implements CryptInterface
; jfield AbCrypt tsUtil secretComposite algorithm
Global AbCrypt__sinit% = 0
Function AbCrypt__clinit%()
    If (AbCrypt__sinit <> 0) Then
        Return 0
    EndIf
    AbCrypt__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbCrypt__initFields%(this%)
    AbCrypt__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbCrypt__uset_secretComposite(this, BaseSecretComposite__sget_NULL_SECRET_COMPOSITE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbCrypt__init_1%(this%, p_algorithm%)
    Local l_algorithm%
    l_algorithm = p_algorithm
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbCrypt__initFields(this)
    AbCrypt__uset_algorithm(this, l_algorithm)
    Return 0
    Return 0
End Function
Function AbCrypt__new_1%(p_algorithm%)
    Local this%
    AbCrypt__clinit()
    this = jnew(jcid_AbCrypt, jsize_AbCrypt)
    AbCrypt__init_1(this, p_algorithm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbCrypt__m_init_1__pS%(this%, p_keyAsString%)
    Local l_keyAsString%, l_commonStrings%, jt_0%, l_e%, l_key%, l_keySpec%, l_keyFactory%, l_secretKey%
    Local l_cipher%, jt_1%
    l_keyAsString = p_keyAsString
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Repeat
            Security__s_addProvider_1__hO__xBouncyCastleProvider(BouncyCastleProvider__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_0 = (jexc <> 0)
        If jt_0 Then
            jt_0 = (jr_catch(jcid_Exception))
        EndIf
        If jt_0 Then
            l_e = jexc
            jexc = 0
            PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(l_commonStrings), this, jgetf_INIT(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = jm_getByteArray_1__hS(AbCrypt__uget_tsUtil(this), l_keyAsString)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keySpec = jm_getInstance_2__hSA(KeySpecFactory__s_getInstance_0(), AbCrypt__uget_algorithm(this), l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyFactory = SecretKeyFactory__s_getInstance_1__hS(AbCrypt__uget_algorithm(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_secretKey = jm_generateSecret_1__hO__xKeySpec(l_keyFactory, l_keySpec)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_cipher = Cipher__s_getInstance_1__hS(AbCrypt__uget_algorithm(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbCrypt__uset_secretComposite(this, SecretComposite__new_3(l_secretKey, l_cipher, l_key))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jr_str(jls_1684857cc76e7747), this, jgetf_INIT(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbCrypt__m_encrypt_1__pA%(this%, p_array%)
    Local l_array%, jt_0%, l_e%
    l_array = p_array
    Repeat
        Return jm_encrypt_1__hA(AbCrypt__uget_secretComposite(this), l_array)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jr_str(jls_8d1ed60732e4dea1), this, jr_str(jls_53c82eba31f6d416), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbCrypt__m_decrypt_1__pA%(this%, p_array%)
    Local l_array%, jt_0%, l_e%
    l_array = p_array
    Repeat
        Return jm_decrypt_1__hA(AbCrypt__uget_secretComposite(this), l_array)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jr_str(jls_5bab3f834aac0bf1), this, jr_str(jls_9a2d8ce3ffdcdf21), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1684857cc76e7747 "init Failed"
; jstr jls_53c82eba31f6d416 "encrypt"
; jstr jls_5bab3f834aac0bf1 "decrypt Failed"
; jstr jls_8d1ed60732e4dea1 "Encrypt Failed"
; jstr jls_9a2d8ce3ffdcdf21 "decrypt"

