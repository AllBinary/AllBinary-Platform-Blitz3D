; jpackage org.allbinary.logic.communication.http.file.upload
; jclass HttpFilePermissions extends Object
; jfield HttpFilePermissions logUtil commonStrings file userRoles
Global HttpFilePermissions__sinit% = 0
Function HttpFilePermissions__clinit%()
    If (HttpFilePermissions__sinit <> 0) Then
        Return 0
    EndIf
    HttpFilePermissions__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HttpFilePermissions__initFields%(this%)
    HttpFilePermissions__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpFilePermissions__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpFilePermissions__uset_userRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HttpFilePermissions__init_1%(this%, p_fullPath%)
    Local l_fullPath%
    l_fullPath = p_fullPath
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HttpFilePermissions__initFields(this)
    HttpFilePermissions__uset_file(this, AbFile__s_createAbFileFromAbPath_1__hO(AbPath__new_2(jm_toFileSystemString_0(l_fullPath), jgetf_FILE(FileUploadData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(HttpFilePermissions__uget_logUtil(this), jr_concat(jr_str(jls_f9ee17996f4fea86), jm_toFileSystemString_0(l_fullPath)), this, jgetf_CONSTRUCTOR(HttpFilePermissions__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isFile_0(this) <> 0) Then
        jm_add_1__hU(HttpFilePermissions__uget_userRoles(this), jgetf_ADMINISTRATOR(BasicUserRoleFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(HttpFilePermissions__uget_logUtil(this), jr_concat(jr_str(jls_34ba8f276f5acb70), jr_strOf(HttpFilePermissions__uget_userRoles(this))), this, jgetf_CONSTRUCTOR(HttpFilePermissions__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function HttpFilePermissions__new_1%(p_fullPath%)
    Local this%
    HttpFilePermissions__clinit()
    this = jnew(jcid_HttpFilePermissions, jsize_HttpFilePermissions)
    HttpFilePermissions__init_1(this, p_fullPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HttpFilePermissions__m_isFile_0%(this%)
    Return jm_isFile_0(HttpFilePermissions__uget_file(this))
    Return 0
    Return 0
End Function
Function HttpFilePermissions__m_getUserRoles_0%(this%)
    Return HttpFilePermissions__uget_userRoles(this)
    Return 0
    Return 0
End Function
; jstr jls_34ba8f276f5acb70 "User Roles: "
; jstr jls_f9ee17996f4fea86 "Loading Privileges: "

