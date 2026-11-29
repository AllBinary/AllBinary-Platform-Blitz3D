; jpackage org.allbinary.logic.system.security.crypt.jcehelper
; jclass AbBasicCrypt extends Object implements CryptInterface
; jfield AbBasicCrypt cipher secretKey algorithm key
Global AbBasicCrypt__sinit% = 0
Function AbBasicCrypt__clinit%()
    If (AbBasicCrypt__sinit <> 0) Then
        Return 0
    EndIf
    AbBasicCrypt__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbBasicCrypt__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbBasicCrypt__init_2%(this%, p_algorithm%, p_key%)
    Local l_algorithm%, l_key%, jt_0%, l_e%, l_commonStrings%
    l_algorithm = p_algorithm
    l_key = p_key
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbBasicCrypt__initFields(this)
    Repeat
        AbBasicCrypt__uset_algorithm(this, l_algorithm)
        AbBasicCrypt__uset_key(this, jm_getBytes_0(l_key))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_init_0(this)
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_0d588d742dfa58ee), l_e)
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
Function AbBasicCrypt__new_2%(p_algorithm%, p_key%)
    Local this%
    AbBasicCrypt__clinit()
    this = jnew(jcid_AbBasicCrypt, jsize_AbBasicCrypt)
    AbBasicCrypt__init_2(this, p_algorithm, p_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbBasicCrypt__m_init_0%(this%)
    Local l_sunJce%, l_keySpec%, l_keyFactory%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_sunJce = SunJCE__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Security__s_addProvider_1__hO(l_sunJce)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keySpec = jm_getInstance_2__hSA(KeySpecFactory__s_getInstance_0(), AbBasicCrypt__uget_algorithm(this), AbBasicCrypt__uget_key(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyFactory = SecretKeyFactory__s_getInstance_1__hS(AbBasicCrypt__uget_algorithm(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbBasicCrypt__uset_secretKey(this, jm_generateSecret_1__hO(l_keyFactory, l_keySpec))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbBasicCrypt__uset_cipher(this, Cipher__s_getInstance_1__hS(AbBasicCrypt__uget_algorithm(this)))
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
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
Function AbBasicCrypt__m_encrypt_1__pA%(this%, p_array%)
    Local l_array%, l_ivArray%, l_encrypted%, l_result%, l_index%, jfirst_N67833%, jfirst_N67968%
    Local jt_0%, l_e%
    l_array = p_array
    Repeat
        jm_init_2__hUO(AbBasicCrypt__uget_cipher(this), Cipher__sget_ENCRYPT_MODE(), AbBasicCrypt__uget_secretKey(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_ivArray = jm_getEncoded_0(AbBasicCrypt__uget_secretKey(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_encrypted = jm_doFinal_1__hA(AbBasicCrypt__uget_cipher(this), l_array)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jr_newArray((jr_alen(l_ivArray) + jr_alen(l_encrypted)))
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_830f009634c0c3d4), jr_strOfLong(jr_alen(l_ivArray))), this, jr_str(jls_53c82eba31f6d416))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N67833 = 1
        Repeat
            If (Not jfirst_N67833) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N67833 = 0
            If (Not (l_index < jr_alen(l_ivArray))) Then
                Exit
            EndIf
            jr_aset(l_result, l_index, jr_aget(l_ivArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N67968 = 1
        Repeat
            If (Not jfirst_N67968) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N67968 = 0
            If (Not (l_index < jr_alen(l_encrypted))) Then
                Exit
            EndIf
            jr_aset(l_result, (l_index + jr_alen(l_ivArray)), jr_aget(l_encrypted, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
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
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbBasicCrypt__m_decrypt_1__pA%(this%, p_array%)
    Local l_array%, l_ivArray%, l_index%, jfirst_N68380%, l_result%, jfirst_N68642%, l_decrypted%
    Local jt_0%, l_e%
    l_array = p_array
    Repeat
        jm_init_2__hUO(AbBasicCrypt__uget_cipher(this), Cipher__sget_DECRYPT_MODE(), AbBasicCrypt__uget_secretKey(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_ivArray = jr_newArray(8)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N68380 = 1
        Repeat
            If (Not jfirst_N68380) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68380 = 0
            If (Not (l_index < 8)) Then
                Exit
            EndIf
            jr_aset(l_ivArray, l_index, jr_aget(l_array, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_830f009634c0c3d4), jr_strOfLong(jr_alen(l_ivArray))), this, jr_str(jls_53c82eba31f6d416))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jr_newArray((jr_alen(l_array) - jr_alen(l_ivArray)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = jr_alen(l_ivArray)
        jfirst_N68642 = 1
        Repeat
            If (Not jfirst_N68642) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68642 = 0
            If (Not (l_index < jr_alen(l_array))) Then
                Exit
            EndIf
            jr_aset(l_result, (l_index - jr_alen(l_ivArray)), jr_aget(l_array, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_decrypted = jm_doFinal_1__hA(AbBasicCrypt__uget_cipher(this), l_result)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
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
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0d588d742dfa58ee "AbCrypt(alg,key)"
; jstr jls_1684857cc76e7747 "init Failed"
; jstr jls_53c82eba31f6d416 "encrypt"
; jstr jls_5bab3f834aac0bf1 "decrypt Failed"
; jstr jls_830f009634c0c3d4 "ivArray Length: "
; jstr jls_8d1ed60732e4dea1 "Encrypt Failed"
; jstr jls_9a2d8ce3ffdcdf21 "decrypt"

