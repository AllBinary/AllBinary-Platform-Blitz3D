; jpackage org.allbinary.logic.control.crypt.file
; jclass CryptFileWriter extends Object
Global CryptFileWriter__sinit% = 0
Function CryptFileWriter__clinit%()
    If (CryptFileWriter__sinit <> 0) Then
        Return 0
    EndIf
    CryptFileWriter__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CryptFileWriter__initFields%(this%)
    Return 0
    Return 0
End Function
Function CryptFileWriter__init_2%(this%, p_decryptedExtension%, p_encryptedExtension%)
    Local l_decryptedExtension%, l_encryptedExtension%
    l_decryptedExtension = p_decryptedExtension
    l_encryptedExtension = p_encryptedExtension
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CryptFileWriter__initFields(this)
    Return 0
    Return 0
End Function
Function CryptFileWriter__new_2%(p_decryptedExtension%, p_encryptedExtension%)
    Local this%
    CryptFileWriter__clinit()
    this = jnew(jcid_CryptFileWriter, jsize_CryptFileWriter)
    CryptFileWriter__init_2(this, p_decryptedExtension, p_encryptedExtension)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CryptFileWriter__m_write_2__pOO%(this%, p_fileAbPath%, p_document%)
    Local l_fileAbPath%, l_document%
    l_fileAbPath = p_fileAbPath
    l_document = p_document
    Return 0
    Return 0
End Function

