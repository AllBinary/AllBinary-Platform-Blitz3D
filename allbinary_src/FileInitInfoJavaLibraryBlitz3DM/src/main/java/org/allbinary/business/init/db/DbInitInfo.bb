; jpackage org.allbinary.business.init.db
; jclass DbInitInfo extends DbConnectionInfo
; jfield DbInitInfo commonStrings directory httpData GET_URL PACKAGE initFileName hasRead
Global DbInitInfo__sinit% = 0
Function DbInitInfo__clinit%()
    If (DbInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    DbInitInfo__sinit = 1
    DbConnectionInfo__clinit()
    Return 0
    Return 0
End Function
Function DbInitInfo__initFields%(this%)
    DbInitInfo__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbInitInfo__uset_directory(this, Directory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbInitInfo__uset_httpData(this, HttpData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbInitInfo__uset_GET_URL(this, jr_str(jls_68d983b12c3241b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbInitInfo__uset_PACKAGE(this, jgetf_DBINITPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbInitInfo__uset_hasRead(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DbInitInfo__init_2%(this%, p_initFileName%, p_read%)
    Local l_initFileName%, l_read%
    l_initFileName = p_initFileName
    l_read = p_read
    DbConnectionInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DbInitInfo__initFields(this)
    DbInitInfo__uset_initFileName(this, l_initFileName)
    If (l_read <> 0) Then
        jm_updateIfNeeded_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setHasRead_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DbInitInfo__new_2%(p_initFileName%, p_read%)
    Local this%
    DbInitInfo__clinit()
    this = jnew(jcid_DbInitInfo, jsize_DbInitInfo)
    DbInitInfo__init_2(this, p_initFileName, p_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DbInitInfo__m_getUrl_0%(this%)
    Local l_url%
    l_url = DbConnectionInfo__m_getUrl_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        PreLogUtil__s_put_3__hSOS(jr_concat(jgetf_URL_LABEL(DbInitInfo__uget_httpData(this)), l_url), this, DbInitInfo__uget_GET_URL(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_url
    Return 0
    Return 0
End Function
Function DbInitInfo__m_write_0%(this%)
    Local l_PATH%, l_FILEABPATH%, l_newFile%, l_dataOutputStream%, l_cryptedJdbcDriver%, l_cryptedName%
    Local l_cryptedUserName%, l_cryptedPassword%, l_cryptedSchema%, l_cryptedServer%, l_cryptedPort%
    Local jsave_N73701%, jt_0%, l_e%
    l_PATH = AbPath__new_2(jr_concat(URLGLOBALS__s_getWebappPath_0(), DbInitInfo__uget_PACKAGE(this)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_create_1__hO(DbInitInfo__uget_directory(this), l_PATH)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_FILEABPATH = AbPath__new_2(jr_concat(URLGLOBALS__s_getWebappPath_0(), DbInitInfo__uget_PACKAGE(this)), DbInitInfo__uget_initFileName(this))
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
        Repeat
            l_cryptedJdbcDriver = jm_getBytes_0(jm_encrypt_1__hU(WeakCrypt__new_1(1), jm_getJdbcDriver_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cryptedName = jm_getBytes_0(jm_encrypt_1__hS(WeakCrypt__new_1(2), jm_getName_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cryptedUserName = jm_getBytes_0(jm_encrypt_1__hO(WeakCrypt__new_1(3), jm_getUserName_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cryptedPassword = jm_getBytes_0(jm_encrypt_1__hO(WeakCrypt__new_1(4), jm_getPassword_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cryptedSchema = jm_getBytes_0(jm_encrypt_1__hO(WeakCrypt__new_1(5), jm_getSchema_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cryptedServer = jm_getBytes_0(jm_encrypt_1__hO(WeakCrypt__new_1(6), jm_getServer_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_cryptedPort = jm_getBytes_0(jm_encrypt_1__hO(WeakCrypt__new_1(7), jm_getPort_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_cryptedJdbcDriver))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_cryptedName))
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
            jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_cryptedSchema))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_cryptedServer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_cryptedPort))
            If (jexc <> 0) Then
                Exit
            EndIf
            DbInitInfo__uset_hasRead(this, 0)
            Exit
        Forever
        jsave_N73701 = jexc
        jexc = 0
        jm_close_1__hO(StreamUtil__s_getInstance_0(), l_dataOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jexc = 0) Then
            jexc = jsave_N73701
        EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            PreLogUtil__s_putOE_4__hSOSU(jr_concat(jr_str(jls_4019d7478c759687), jm_toString_0(l_FILEABPATH)), this, jr_str(jls_efb2a684e4afb7d5), l_e)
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
Function DbInitInfo__m_load_0%(this%)
    Local l_FILEABPATH%, l_file%, l_iFile%, l_iData%, l_decryptedJdbcDriver%, l_decryptedName%
    Local l_decryptedUserName%, l_decryptedPassword%, l_decryptedSchema%, l_decryptedServer%
    Local l_decryptedPort%, l_stringUtil%, jsave_N75381%, jt_0%, l_e%
    l_FILEABPATH = AbPath__new_2(jr_concat(URLGLOBALS__s_getWebappPath_0(), DbInitInfo__uget_PACKAGE(this)), DbInitInfo__uget_initFileName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_file = AbFile__s_createAbFileFromAbPath_1__hO(l_FILEABPATH)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFile_0(l_file) <> 0) Then
            l_iFile = AbFileInputStream__s_createFromAbFile_1__hO(l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_iData = AbDataInputStream__new_1(l_iFile)
            If (jexc <> 0) Then
                Exit
            EndIf
            Repeat
                l_decryptedJdbcDriver = jr_newString1(DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_decryptedName = jr_newString1(DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData)))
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
                l_decryptedSchema = jr_newString1(DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_decryptedServer = jr_newString1(DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_decryptedPort = jr_newString1(DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setJdbcDriver_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(1), l_decryptedJdbcDriver))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setName_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(2), l_decryptedName))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setUserName_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(3), l_decryptedUserName))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setPassword_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(4), l_decryptedPassword))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setSchema_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(5), l_decryptedSchema))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setServer_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(6), l_decryptedServer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setPort_1__hU(this, jm_decrypt_1__hS(WeakCrypt__new_1(7), l_decryptedPort))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_stringUtil = StringUtil__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            Forever
            jsave_N75381 = jexc
            jexc = 0
            jm_close_1__hO(StreamUtil__s_getInstance_0(), l_iData)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jexc = 0) Then
                jexc = jsave_N75381
            EndIf
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            DbInitInfo__uset_hasRead(this, 0)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_45259f50fa6b595c), jm_toString_0(l_FILEABPATH)), this, jgetf_LOAD(DbInitInfo__uget_commonStrings(this)))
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
            PreLogUtil__s_putOE_4__hSOSU(jr_concat(jr_str(jls_18dc80fb77d19a42), jm_toString_0(l_FILEABPATH)), this, jgetf_LOAD(DbInitInfo__uget_commonStrings(this)), l_e)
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
Function DbInitInfo__m_setHasRead_1__pZ%(this%, p_value%)
    Local l_value%
    l_value = p_value
    DbInitInfo__uset_hasRead(this, l_value)
    Return 0
    Return 0
End Function
Function DbInitInfo__m_updateIfNeeded_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (DbInitInfo__uget_hasRead(this) = 0) Then
            DbInitInfo__uset_hasRead(this, 1)
            jm_load_0(this)
            If (jexc <> 0) Then
                Exit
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
            PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(DbInitInfo__uget_commonStrings(this)), this, jr_str(jls_c0bd7f226816d9ab), l_e)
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
Function DbInitInfo__m_getName_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_ade219425cdcce27), DbConnectionInfo__m_getName_0(this)), this, jr_str(jls_32132c89c9b17bc2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DbConnectionInfo__m_getName_0(this)
    Return 0
    Return 0
End Function
Function DbInitInfo__m_getUserName_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_ade219425cdcce27), jr_strOf(DbConnectionInfo__m_getUserName_0(this))), this, jr_str(jls_922d296caf20eea2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DbConnectionInfo__m_getUserName_0(this)
    Return 0
    Return 0
End Function
Function DbInitInfo__m_getPassword_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DbConnectionInfo__m_getPassword_0(this)
    Return 0
    Return 0
End Function
Function DbInitInfo__m_getSchema_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DbConnectionInfo__m_getSchema_0(this)
    Return 0
    Return 0
End Function
Function DbInitInfo__m_getServer_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DbConnectionInfo__m_getServer_0(this)
    Return 0
    Return 0
End Function
Function DbInitInfo__m_getPort_0%(this%)
    jm_updateIfNeeded_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DbConnectionInfo__m_getPort_0(this)
    Return 0
    Return 0
End Function
; jstr jls_18dc80fb77d19a42 "Failed Loading: "
; jstr jls_32132c89c9b17bc2 "getName"
; jstr jls_4019d7478c759687 "Failed Write: "
; jstr jls_45259f50fa6b595c "Not a File - Failed Loading: "
; jstr jls_68d983b12c3241b9 "getUrl"
; jstr jls_922d296caf20eea2 "getUserName"
; jstr jls_ade219425cdcce27 "Name: "
; jstr jls_c0bd7f226816d9ab "updateIfNeeded"
; jstr jls_efb2a684e4afb7d5 "write"

