; jpackage org.allbinary.logic.control.crypt.file
; jclass CryptFileReader extends Object
Global CryptFileReader__sinit% = 0
Function CryptFileReader__clinit%()
    If (CryptFileReader__sinit <> 0) Then
        Return 0
    EndIf
    CryptFileReader__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CryptFileReader__initFields%(this%)
    Return 0
    Return 0
End Function
Function CryptFileReader__init_2%(this%, p_decryptedExtension%, p_encryptedExtension%)
    Local l_decryptedExtension%, l_encryptedExtension%
    l_decryptedExtension = p_decryptedExtension
    l_encryptedExtension = p_encryptedExtension
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CryptFileReader__initFields(this)
    Return 0
    Return 0
End Function
Function CryptFileReader__new_2%(p_decryptedExtension%, p_encryptedExtension%)
    Local this%
    CryptFileReader__clinit()
    this = jnew(jcid_CryptFileReader, jsize_CryptFileReader)
    CryptFileReader__init_2(this, p_decryptedExtension, p_encryptedExtension)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CryptFileReader__m_get_1__pO%(this%, p_fileAbPath%)
    Local l_fileAbPath%
    l_fileAbPath = p_fileAbPath
    Return 0
    Return 0
    Return 0
End Function
Function CryptFileReader__m_getInputStream_1__pO%(this%, p_fileAbPath%)
    Local l_fileAbPath%
    l_fileAbPath = p_fileAbPath
    Return 0
    Return 0
    Return 0
End Function

