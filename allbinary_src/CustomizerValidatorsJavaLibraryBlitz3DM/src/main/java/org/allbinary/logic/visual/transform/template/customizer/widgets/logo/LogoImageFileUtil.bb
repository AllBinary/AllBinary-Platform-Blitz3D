; jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.logo
; jclass LogoImageFileUtil extends Object
; jfield LogoImageFileUtil directory fileName imageFileAbPath
Global LogoImageFileUtil__sinit% = 0
Function LogoImageFileUtil__clinit%()
    If (LogoImageFileUtil__sinit <> 0) Then
        Return 0
    EndIf
    LogoImageFileUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LogoImageFileUtil__initFields%(this%)
    LogoImageFileUtil__uset_directory(this, Directory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogoImageFileUtil__init_2%(this%, p_imageAbPath%, p_imageFile%)
    Local l_imageAbPath%, l_imageFile%
    l_imageAbPath = p_imageAbPath
    l_imageFile = p_imageFile
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoImageFileUtil__initFields(this)
    LogoImageFileUtil__uset_fileName(this, l_imageFile)
    LogoImageFileUtil__uset_imageFileAbPath(this, l_imageAbPath)
    Return 0
    Return 0
End Function
Function LogoImageFileUtil__new_2%(p_imageAbPath%, p_imageFile%)
    Local this%
    LogoImageFileUtil__clinit()
    this = jnew(jcid_LogoImageFileUtil, jsize_LogoImageFileUtil)
    LogoImageFileUtil__init_2(this, p_imageAbPath, p_imageFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogoImageFileUtil__m_saveFiles_1__pO%(this%, p_fileItem%)
    Local l_fileItem%, l_originalImageFile%
    l_fileItem = p_fileItem
    If (LogoImageFileUtil__uget_fileName(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_f434b6b0d16846cb)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_create_1__hO(LogoImageFileUtil__uget_directory(this), LogoImageFileUtil__uget_imageFileAbPath(this)) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_c61cdc3ce667174e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_originalImageFile = AbFile__s_createAbFile_1__hS(jr_concat(jm_toString_0(LogoImageFileUtil__uget_imageFileAbPath(this)), LogoImageFileUtil__uget_fileName(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createNewFile_0(l_originalImageFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_2__hOO(FileUtil__s_getInstance_0(), ByteArrayInputStream__new_1(jm_get_0(l_fileItem)), l_originalImageFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_c61cdc3ce667174e "Unable to save file to non creatable directory"
; jstr jls_f434b6b0d16846cb "Image File Name Was Null"

