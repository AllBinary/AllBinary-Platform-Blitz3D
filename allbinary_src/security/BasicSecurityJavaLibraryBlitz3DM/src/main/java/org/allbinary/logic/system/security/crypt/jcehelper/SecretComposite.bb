; jpackage org.allbinary.logic.system.security.crypt.jcehelper
; jclass SecretComposite extends BaseSecretComposite
; jfield SecretComposite byteUtil cipher secretKey key
Global SecretComposite__sinit% = 0
Function SecretComposite__clinit%()
    If (SecretComposite__sinit <> 0) Then
        Return 0
    EndIf
    SecretComposite__sinit = 1
    BaseSecretComposite__clinit()
    Return 0
    Return 0
End Function
Function SecretComposite__initFields%(this%)
    SecretComposite__uset_byteUtil(this, ByteUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SecretComposite__init_3%(this%, p_secretKey%, p_cipher%, p_key%)
    Local l_secretKey%, l_cipher%, l_key%
    l_secretKey = p_secretKey
    l_cipher = p_cipher
    l_key = p_key
    BaseSecretComposite__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SecretComposite__initFields(this)
    SecretComposite__uset_secretKey(this, l_secretKey)
    SecretComposite__uset_cipher(this, l_cipher)
    SecretComposite__uset_key(this, l_key)
    Return 0
    Return 0
End Function
Function SecretComposite__new_3%(p_secretKey%, p_cipher%, p_key%)
    Local this%
    SecretComposite__clinit()
    this = jnew(jcid_SecretComposite, jsize_SecretComposite)
    SecretComposite__init_3(this, p_secretKey, p_cipher, p_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SecretComposite__m_encrypt_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    l_array = jm_mutilate_1__hA(this, l_array)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hUO(SecretComposite__uget_cipher(this), Cipher__sget_ENCRYPT_MODE(), SecretComposite__uget_secretKey(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_doFinal_1__hA(SecretComposite__uget_cipher(this), l_array)
    Return 0
    Return 0
End Function
Function SecretComposite__m_decrypt_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    jm_init_2__hUO(SecretComposite__uget_cipher(this), Cipher__sget_DECRYPT_MODE(), SecretComposite__uget_secretKey(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_mutilate_1__hU(this, jm_doFinal_1__hA(SecretComposite__uget_cipher(this), l_array))
    Return 0
    Return 0
End Function
Function SecretComposite__m_mutilate_1__pA%(this%, p_array%)
    Local l_array%, l_index%, jfirst_N66844%, l_value%
    l_array = p_array
    l_index = 0
    jfirst_N66844 = 1
    Repeat
        If (Not jfirst_N66844) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66844 = 0
        If (Not (l_index < jr_alen(SecretComposite__uget_key(this)))) Then
            Exit
        EndIf
        l_value = jr_aget(SecretComposite__uget_key(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((l_value < 8) And (l_value > 0)) Then
            l_array = jm_xorByte_2__hAI(SecretComposite__uget_byteUtil(this), l_array, l_value)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_array
    Return 0
    Return 0
End Function

