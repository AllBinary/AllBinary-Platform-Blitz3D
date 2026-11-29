; jpackage org.allbinary.logic.communication.http.file.upload
; jclass HttpFilePermissionsUtil extends Object
Global HttpFilePermissionsUtil__sinit% = 0
Global HttpFilePermissionsUtil__sv_instance% = 0
Function HttpFilePermissionsUtil__sget_instance%()
    HttpFilePermissionsUtil__clinit()
    Return HttpFilePermissionsUtil__sv_instance
    Return 0
End Function
Function HttpFilePermissionsUtil__sset_instance%(v%)
    HttpFilePermissionsUtil__clinit()
    HttpFilePermissionsUtil__sv_instance = v
    Return v
    Return 0
End Function
Function HttpFilePermissionsUtil__clinit%()
    If (HttpFilePermissionsUtil__sinit <> 0) Then
        Return 0
    EndIf
    HttpFilePermissionsUtil__sinit = 1
    Object__clinit()
    HttpFilePermissionsUtil__sv_instance = HttpFilePermissionsUtil__new_0()
    Return 0
    Return 0
End Function
Function HttpFilePermissionsUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function HttpFilePermissionsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HttpFilePermissionsUtil__initFields(this)
    Return 0
End Function
Function HttpFilePermissionsUtil__new_0%()
    Local this%
    HttpFilePermissionsUtil__clinit()
    this = jnew(jcid_HttpFilePermissionsUtil, jsize_HttpFilePermissionsUtil)
    HttpFilePermissionsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HttpFilePermissionsUtil__s_getInstance_0%()
    HttpFilePermissionsUtil__clinit()
    Return HttpFilePermissionsUtil__sget_instance()
    Return 0
    Return 0
End Function
Function HttpFilePermissionsUtil__m_create_1__pO%(this%, p_path%)
    Local l_path%, l_file%
    l_path = p_path
    l_file = AbFile__s_createAbFileFromAbPath_1__hO(l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFile_0(l_file) = 0) Then
        jm_createNewFile_0(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

