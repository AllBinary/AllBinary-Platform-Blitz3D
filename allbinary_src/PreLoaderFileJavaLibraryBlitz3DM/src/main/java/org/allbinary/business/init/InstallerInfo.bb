; jpackage org.allbinary.business.init
; jclass InstallerInfo extends Object
; jfield InstallerInfo logUtil
Global InstallerInfo__sinit% = 0
Global InstallerInfo__sv_instance% = 0
Function InstallerInfo__sget_instance%()
    InstallerInfo__clinit()
    Return InstallerInfo__sv_instance
    Return 0
End Function
Function InstallerInfo__sset_instance%(v%)
    InstallerInfo__clinit()
    InstallerInfo__sv_instance = v
    Return v
    Return 0
End Function
Global InstallerInfo__sv_INITFILENAME% = 0
Function InstallerInfo__sget_INITFILENAME%()
    InstallerInfo__clinit()
    Return InstallerInfo__sv_INITFILENAME
    Return 0
End Function
Function InstallerInfo__sset_INITFILENAME%(v%)
    InstallerInfo__clinit()
    InstallerInfo__sv_INITFILENAME = v
    Return v
    Return 0
End Function
Global InstallerInfo__sv_PACKAGE% = 0
Function InstallerInfo__sget_PACKAGE%()
    InstallerInfo__clinit()
    Return InstallerInfo__sv_PACKAGE
    Return 0
End Function
Function InstallerInfo__sset_PACKAGE%(v%)
    InstallerInfo__clinit()
    InstallerInfo__sv_PACKAGE = v
    Return v
    Return 0
End Function
Global InstallerInfo__sv_userName% = 0
Function InstallerInfo__sget_userName%()
    InstallerInfo__clinit()
    Return InstallerInfo__sv_userName
    Return 0
End Function
Function InstallerInfo__sset_userName%(v%)
    InstallerInfo__clinit()
    InstallerInfo__sv_userName = v
    Return v
    Return 0
End Function
Global InstallerInfo__sv_password% = 0
Function InstallerInfo__sget_password%()
    InstallerInfo__clinit()
    Return InstallerInfo__sv_password
    Return 0
End Function
Function InstallerInfo__sset_password%(v%)
    InstallerInfo__clinit()
    InstallerInfo__sv_password = v
    Return v
    Return 0
End Function
Global InstallerInfo__sv_hasRead% = 0
Function InstallerInfo__sget_hasRead%()
    InstallerInfo__clinit()
    Return InstallerInfo__sv_hasRead
    Return 0
End Function
Function InstallerInfo__sset_hasRead%(v%)
    InstallerInfo__clinit()
    InstallerInfo__sv_hasRead = v
    Return v
    Return 0
End Function
Function InstallerInfo__clinit%()
    If (InstallerInfo__sinit <> 0) Then
        Return 0
    EndIf
    InstallerInfo__sinit = 1
    Object__clinit()
    InstallerInfo__sv_instance = InstallerInfo__new_0()
    InstallerInfo__sv_INITFILENAME = jr_str(jls_d924b3aacae02034)
    InstallerInfo__sv_PACKAGE = jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0())
    InstallerInfo__sv_userName = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    InstallerInfo__sv_password = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    InstallerInfo__sv_hasRead = 0
    Return 0
    Return 0
End Function
Function InstallerInfo__initFields%(this%)
    InstallerInfo__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InstallerInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InstallerInfo__initFields(this)
    Return 0
    Return 0
End Function
Function InstallerInfo__new_0%()
    Local this%
    InstallerInfo__clinit()
    this = jnew(jcid_InstallerInfo, jsize_InstallerInfo)
    InstallerInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InstallerInfo__m_write_0%(this%)
    Local l_FILEABPATH%, l_newFile%, l_dataOutputStream%, l_cryptedUserName%, l_cryptedPassword%
    Local jt_0%, l_e%
    l_FILEABPATH = AbPath__new_2(jr_concat(URLGLOBALS__s_getMainPath_0(), InstallerInfo__sget_PACKAGE()), InstallerInfo__sget_INITFILENAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_newFile = AbFile__s_createAbFileFromAbPath_1__hO(l_FILEABPATH)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_createNewFile_0(l_newFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dataOutputStream = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_newFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_cryptedUserName = jm_getBytes_0(jm_encrypt_1__hO(WeakCrypt__new_1(1), jm_getUserName_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_cryptedPassword = jm_getBytes_0(jm_encrypt_1__hO(WeakCrypt__new_1(2), jm_getPassword_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_cryptedUserName))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_cryptedPassword))
        If (jexc <> 0) Then
            Exit
        EndIf
        InstallerInfo__sset_hasRead(0)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InstallerInfo__uget_logUtil(this), jr_str(jls_d7c8c85bf79bbe1b), this, jr_str(jls_efb2a684e4afb7d5))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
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
Function InstallerInfo__m_read_0%(this%)
    Local l_FILEABPATH%, l_file%, l_iFile%, l_iData%, l_decryptedUserName%, l_decryptedPassword%
    Local jt_0%, l_e%
    l_FILEABPATH = AbPath__new_2(jr_concat(URLGLOBALS__s_getMainPath_0(), InstallerInfo__sget_PACKAGE()), InstallerInfo__sget_INITFILENAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_file = AbFile__s_createAbFileFromAbPath_1__hO(l_FILEABPATH)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFile_0(l_file) <> 0) Then
            l_iFile = AbFileLocalInputStream__new_1(l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_iData = AbDataInputStream__new_1(l_iFile)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_decryptedUserName = jr_newString1(DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_decryptedPassword = jr_newString1(DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setUserName_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(1), l_decryptedUserName))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setPassword_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(2), l_decryptedPassword))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(InstallerInfo__uget_logUtil(this), jr_concat(jr_str(jls_45259f50fa6b595c), jm_toString_0(l_FILEABPATH)), this, jr_str(jls_ecae13117d6f0584))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InstallerInfo__uget_logUtil(this), jr_str(jls_d7c8c85bf79bbe1b), this, jr_str(jls_ecae13117d6f0584))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InstallerInfo__s_setHasRead_1__pZ%(p_value%)
    Local l_value%
    InstallerInfo__clinit()
    l_value = p_value
    InstallerInfo__sset_hasRead(l_value)
    Return 0
    Return 0
End Function
Function InstallerInfo__m_setUserName_1__pS%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    InstallerInfo__sset_userName(l_userName)
    Return 0
    Return 0
End Function
Function InstallerInfo__m_setPassword_1__pS%(this%, p_password%)
    Local l_password%
    l_password = p_password
    InstallerInfo__sset_password(l_password)
    Return 0
    Return 0
End Function
Function InstallerInfo__m_updateIfNeeded_0%(this%)
    Local jt_0%
    If (InstallerInfo__sget_hasRead() = 0) Then
        InstallerInfo__sset_hasRead(1)
        jm_read_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (InstallerInfo__sget_userName() = 0)
        If Not jt_0 Then
            jt_0 = (InstallerInfo__sget_password() = 0)
        EndIf
        If jt_0 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(InstallerInfo__uget_logUtil(this), jr_str(jls_d7c8c85bf79bbe1b), this, jr_str(jls_c0bd7f226816d9ab))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InstallerInfo__m_getUserName_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InstallerInfo__sget_userName()
    Return 0
    Return 0
End Function
Function InstallerInfo__m_getPassword_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InstallerInfo__sget_password()
    Return 0
    Return 0
End Function
Function InstallerInfo__m_isValid_2__pSS%(this%, p_userName%, p_password%)
    Local l_userName%, l_password%, jt_0%, jt_1%, jt_2%
    l_userName = p_userName
    l_password = p_password
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (InstallerInfo__uget_userName(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_compareTo_1__hS(InstallerInfo__uget_userName(this), l_userName) = 0)
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (InstallerInfo__uget_password(this) <> 0)
    EndIf
    jt_2 = jt_1
    If jt_2 Then
        jt_2 = (jm_compareTo_1__hS(InstallerInfo__uget_password(this), l_password) = 0)
    EndIf
    If jt_2 Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_45259f50fa6b595c "Not a File - Failed Loading: "
; jstr jls_c0bd7f226816d9ab "updateIfNeeded"
; jstr jls_d7c8c85bf79bbe1b "Failed"
; jstr jls_d924b3aacae02034 "installerdata.dat"
; jstr jls_ecae13117d6f0584 "read"
; jstr jls_efb2a684e4afb7d5 "write"

