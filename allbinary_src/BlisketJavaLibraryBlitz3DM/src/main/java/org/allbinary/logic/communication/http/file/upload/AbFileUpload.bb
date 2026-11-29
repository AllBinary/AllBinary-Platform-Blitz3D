; jpackage org.allbinary.logic.communication.http.file.upload
; jclass AbFileUpload extends FileUpload
Global AbFileUpload__sinit% = 0
Function AbFileUpload__clinit%()
    If (AbFileUpload__sinit <> 0) Then
        Return 0
    EndIf
    AbFileUpload__sinit = 1
    FileUpload__clinit()
    Return 0
    Return 0
End Function
Function AbFileUpload__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbFileUpload__init_1%(this%, p_fileItemFactory%)
    Local l_fileItemFactory%
    l_fileItemFactory = p_fileItemFactory
    FileUpload__init_1(this, l_fileItemFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbFileUpload__initFields(this)
    Return 0
    Return 0
End Function
Function AbFileUpload__new_1%(p_fileItemFactory%)
    Local this%
    AbFileUpload__clinit()
    this = jnew(jcid_AbFileUpload, jsize_AbFileUpload)
    AbFileUpload__init_1(this, p_fileItemFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbFileUpload__m_getItemIterator_1__pO%(this%, p_request%)
    Local l_request%
    l_request = p_request
    Return FileUpload__m_getItemIterator_1__hO(this, ServletRequestContext__new_1(l_request))
    Return 0
    Return 0
End Function

