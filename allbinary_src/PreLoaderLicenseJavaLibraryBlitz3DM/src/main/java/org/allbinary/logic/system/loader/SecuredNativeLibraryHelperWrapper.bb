; jpackage org.allbinary.logic.system.loader
; jclass SecuredNativeLibraryHelperWrapper extends NativeLibraryHelperWrapper
; jfield SecuredNativeLibraryHelperWrapper securedNativeLibraryInterface
Global SecuredNativeLibraryHelperWrapper__sinit% = 0
Function SecuredNativeLibraryHelperWrapper__clinit%()
    If (SecuredNativeLibraryHelperWrapper__sinit <> 0) Then
        Return 0
    EndIf
    SecuredNativeLibraryHelperWrapper__sinit = 1
    NativeLibraryHelperWrapper__clinit()
    Return 0
    Return 0
End Function
Function SecuredNativeLibraryHelperWrapper__initFields%(this%)
    Return 0
    Return 0
End Function
Function SecuredNativeLibraryHelperWrapper__init_1%(this%, p_securedNativeLibraryInterface%)
    Local l_securedNativeLibraryInterface%
    l_securedNativeLibraryInterface = p_securedNativeLibraryInterface
    NativeLibraryHelperWrapper__init_1(this, jm_getLibraryName_0(l_securedNativeLibraryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SecuredNativeLibraryHelperWrapper__initFields(this)
    SecuredNativeLibraryHelperWrapper__uset_securedNativeLibraryInterface(this, l_securedNativeLibraryInterface)
    Return 0
    Return 0
End Function
Function SecuredNativeLibraryHelperWrapper__new_1%(p_securedNativeLibraryInterface%)
    Local this%
    SecuredNativeLibraryHelperWrapper__clinit()
    this = jnew(jcid_SecuredNativeLibraryHelperWrapper, jsize_SecuredNativeLibraryHelperWrapper)
    SecuredNativeLibraryHelperWrapper__init_1(this, p_securedNativeLibraryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SecuredNativeLibraryHelperWrapper__m_unlock_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    Return jm_unlock_1__hS(SecuredNativeLibraryHelperWrapper__uget_securedNativeLibraryInterface(this), jm_getKey_2__hOS(AbKeys__s_getInstance_0(), l_abeClientInformation, jm_getName_0(SecuredNativeLibraryHelperWrapper__uget_securedNativeLibraryInterface(this))))
    Return 0
    Return 0
End Function

