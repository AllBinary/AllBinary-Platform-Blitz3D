; jpackage org.allbinary.logic.system.security.crypt.jcehelper
; jclass BaseSecretComposite extends Object
Global BaseSecretComposite__sinit% = 0
Global BaseSecretComposite__sv_NULL_SECRET_COMPOSITE% = 0
Function BaseSecretComposite__sget_NULL_SECRET_COMPOSITE%()
    BaseSecretComposite__clinit()
    Return BaseSecretComposite__sv_NULL_SECRET_COMPOSITE
    Return 0
End Function
Function BaseSecretComposite__sset_NULL_SECRET_COMPOSITE%(v%)
    BaseSecretComposite__clinit()
    BaseSecretComposite__sv_NULL_SECRET_COMPOSITE = v
    Return v
    Return 0
End Function
Function BaseSecretComposite__clinit%()
    If (BaseSecretComposite__sinit <> 0) Then
        Return 0
    EndIf
    BaseSecretComposite__sinit = 1
    Object__clinit()
    BaseSecretComposite__sv_NULL_SECRET_COMPOSITE = BaseSecretComposite__new_0()
    Return 0
    Return 0
End Function
Function BaseSecretComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseSecretComposite__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseSecretComposite__initFields(this)
    Return 0
End Function
Function BaseSecretComposite__new_0%()
    Local this%
    BaseSecretComposite__clinit()
    this = jnew(jcid_BaseSecretComposite, jsize_BaseSecretComposite)
    BaseSecretComposite__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseSecretComposite__m_encrypt_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    Return jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function BaseSecretComposite__m_decrypt_1__pA%(this%, p_array%)
    Local l_array%
    l_array = p_array
    Return jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

